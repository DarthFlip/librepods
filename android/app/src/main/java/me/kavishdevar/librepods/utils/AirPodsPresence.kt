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

package me.kavishdevar.librepods.utils

import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.content.Context
import android.os.ParcelUuid

/**
 * Whether this phone has any AirPods to look after. Everything that costs power - the
 * foreground service, the BLE scan - is gated on this, so a phone that has never been
 * paired with AirPods runs none of it.
 *
 * Reads only what the stack already has cached; it never starts an SDP query.
 */
object AirPodsPresence {
    val AAP_UUID: ParcelUuid = ParcelUuid.fromString("74ec2172-0bad-4d01-8f77-997b2be0722a")

    fun isAirPods(context: Context, device: BluetoothDevice?): Boolean {
        if (device == null) return false
        return try {
            if (device.uuids?.contains(AAP_UUID) == true) return true
            val savedMac = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
                .getString("mac_address", "").orEmpty()
            savedMac.isNotEmpty() && savedMac == device.address &&
                device.bondState == BluetoothDevice.BOND_BONDED
        } catch (e: SecurityException) {
            false
        }
    }

    /** Bluetooth is on and at least one bonded device is a pair of AirPods. */
    fun hasBonded(context: Context): Boolean {
        return try {
            val adapter = context.getSystemService(BluetoothManager::class.java)?.adapter
                ?: return false
            adapter.isEnabled && adapter.bondedDevices.orEmpty().any { isAirPods(context, it) }
        } catch (e: SecurityException) {
            false
        }
    }
}
