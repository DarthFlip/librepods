/*
    LibrePods - AirPods liberated from Apple’s ecosystem
    Copyright (C) 2025 LibrePods contributors

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/

@file:OptIn(ExperimentalEncodingApi::class)

package me.kavishdevar.librepods.receivers

import android.bluetooth.BluetoothA2dp
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHeadset
import android.bluetooth.BluetoothProfile
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import kotlin.io.encoding.ExperimentalEncodingApi
import me.kavishdevar.librepods.services.ACTION_AIRPODS_SEEN
import me.kavishdevar.librepods.services.AirPodsService
import me.kavishdevar.librepods.services.ServiceManager
import me.kavishdevar.librepods.utils.AirPodsPresence

/**
 * Starts the service only when there are AirPods for it to serve: at boot if a pair is
 * already bonded, and when a pair connects. On a phone with no AirPods this receiver runs,
 * finds nothing, and returns.
 *
 * The three Bluetooth actions are ones the stack sends with FLAG_RECEIVER_INCLUDE_BACKGROUND,
 * so they reach this receiver while the app is not running, with no platform allowance.
 * The profile ones cover a first pairing, where the ACL is up before the UUIDs are known.
 */
class BootReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || ServiceManager.getService() != null) return
        var device: BluetoothDevice? = null
        val wanted = when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED -> AirPodsPresence.hasBonded(context)

            BluetoothDevice.ACTION_ACL_CONNECTED,
            BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED,
            BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED -> {
                device = intent.getParcelableExtra(
                    BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java
                )
                val connected = intent.action == BluetoothDevice.ACTION_ACL_CONNECTED ||
                    intent.getIntExtra(BluetoothProfile.EXTRA_STATE, -1) ==
                    BluetoothProfile.STATE_CONNECTED
                connected && AirPodsPresence.isAirPods(context, device)
            }

            else -> false
        }
        if (!wanted) return
        try {
            val start = Intent(context, AirPodsService::class.java)
            if (device != null) {
                start.setAction(ACTION_AIRPODS_SEEN).putExtra(BluetoothDevice.EXTRA_DEVICE, device)
            }
            context.startForegroundService(start)
        } catch (e: Exception) {
            Log.w("BootReceiver", "Could not start AirPodsService for ${intent?.action}", e)
        }
    }
}
