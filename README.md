# BLE-HID-Peripheral-for-Android
[![Build Status](https://travis-ci.org/kshoji/BLE-HID-Peripheral-for-Android.svg?branch=master)](https://travis-ci.org/kshoji/BLE-HID-Peripheral-for-Android)

## BLE HID over GATT Profile for Android

This library provides BLE HID Peripheral feature to Android devices. <br/>
Android device will behave as:

- BLE Mouse (relative position / absolute position)
- BLE Keyboard
- BLE Joystick

The sample Keyboard screen provides a full on-screen keyboard:

- **Windows** layout: Esc, F1–F12, letters, numbers, symbols, Bksp, Tab, Caps, Enter, Shift, Ctrl, Win, Alt, Menu, Space, and navigation keys
- **Mac** layout: the same HID keys with Mac labels such as `esc`, `del`, `return`, `ctrl`, `opt`, and `cmd`
- Switch layouts with the **Windows / Mac** control in the top-right of the Keyboard screen
- Shift is one-shot; Ctrl / Win / Alt (or ctrl / cmd / opt) stay latched for shortcuts such as `Ctrl+C` or `Cmd+C`

HID usage IDs are shared across hosts. On macOS, Win/Cmd is Command and Alt/Opt is Option. On Linux, Win/Cmd is Super.

Windows layout:

![Windows keyboard layout](docs/screenshots/keyboard-windows.png)

Mac layout:

![Mac keyboard layout](docs/screenshots/keyboard-mac.png)

Tested connection:

- Android(Peripheral) <--> Android(Central)
    - Relative Position Mouse, Keyboard
- Android(Peripheral) <--> OS X(Central)
    - Absolute Position Mouse, Relative Position Mouse, Keyboard

Currently, connection with iOS central is not tested yet.

Requirements
------------

- **API Level 21 or later** and **Bluetooth LE Peripheral feature** will be needed.

Repository Overview
-------------------

- Library Project: `lib`
- Sample Project: `app`

LICENSE
=======
[Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0)
