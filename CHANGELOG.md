# Changelog

Changes on the `megalife` branch of this fork (the LibrePods build shipped in the
MegaLife F1 firmware). Upstream LibrePods releases are listed at
https://github.com/librepods-org/librepods/releases.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Fixed
- The AirPods' case battery (and each bud's own level) shows in Settings' Bluetooth device
  details again. The levels were only handed to Android when the app lacked the privileged
  Bluetooth permission, which is exactly when Android refuses them; as a system app it has
  the permission, so nothing was ever written and Android showed one level, the lower bud.
  The case shows while at least one bud is in it; otherwise it is hidden instead of 0 %.

## [1.0.0-rc11] - 2026-10-04 (branch `megalife-b2`, MegaLife B2)

versionCode 76. Includes everything under Unreleased below.

### Changed
- The service starts only when AirPods are bonded (at boot, or when a pair connects) and
  stops when Bluetooth is off or the last pair is unpaired. It used to run from every boot.
- The lid scan runs only while the screen is on, and restarts after a Bluetooth toggle.
- No SDP queries to devices that are not AirPods; no INTERNET permission.
- Hebrew and Yiddish translations; Spanish and French completed; text that was hardcoded
  in English moved to resources.

## [Unreleased]

### Fixed
- A head movement during a call no longer hangs it up. Head-gesture detection now
  stops as soon as a call is answered, and a gesture can only answer or reject a
  call that is still ringing.
- The app's noise-control selector now follows changes made by holding the AirPods
  stem, including after the AirPods have disconnected and reconnected.
- The AirPods battery notification no longer stays on screen after the AirPods
  disconnect.

### Changed
- Head gestures (nod to answer, shake to decline) are now off by default, and are
  turned off once on upgrade for existing users. Users can turn them back on.
- The AirPods battery notification can be swiped away; it stays hidden until the
  AirPods next connect, and battery updates no longer re-alert.

## [1.0.0-rc10] - 2026-08-27

Shipped in the S22M_H_2.5.0 firmware as versionCode 75. The version bump is not on
this branch; the closest commit is `65036ad`.

### Changed
- The app opens on the device screen instead of the onboarding carousel.

## [1.0.0-rc9] - 2026-08-26

### Removed
- Reverted the lid close/open reliability changes from rc8.

## [1.0.0-rc8] - 2026-08-26

### Fixed
- AirPods whose identity key went missing are recovered instead of every
  advertisement being dropped.
- The app no longer crashes on a null Bluetooth address, and skips the
  unsupported-device check on MegaLife builds.
- A failed overlay video no longer crashes the app.
- The quick settings tile no longer offers noise control on models without it.

### Changed
- Premium features are enabled by the build instead of a boot-time script.
- The launcher entry moved onto an activity alias.
- Lid close/open detection fires more reliably (reverted in rc9).
