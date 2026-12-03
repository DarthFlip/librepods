# Changelog

Changes on the `megalife` branch of this fork (the LibrePods build shipped in the
MegaLife F1 firmware). Upstream LibrePods releases are listed at
https://github.com/librepods-org/librepods/releases.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Fixed
- Switching the AirPods to Off works. The app offered Off (on by default) but never told
  the AirPods to allow it, so they answered every request for Off with Transparency, and a
  stem hold whose cycle includes Off kept landing back on Transparency. The app now sends
  its Off setting to the AirPods each time they connect.

## [1.0.0-rc10] - 2026-08-27

Shipped in the S22M_H_2.5.0 firmware as versionCode 75. Earlier history is in the
upstream release notes.
