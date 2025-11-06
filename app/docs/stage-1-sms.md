# Stage 1 — Local SMS Capture

## 🎯 Goal
Blank app that can receive and display incoming text messages from a pre-selected number, even when the app is closed.

---

## 🧩 Key Tasks
- [x] Set up Android Studio project in Kotlin
- [x] Request `RECEIVE_SMS` and `READ_SMS` runtime permissions
- [x] Implement a manifest-registered `BroadcastReceiver` for `SMS_RECEIVED_ACTION`
- [x] Filter by sender and display with Toast + Logcat
- [x] Verify that the receiver works in background and on real device

---

## ⚙️ Implementation Notes
**Core files**
- `MainActivity.kt` — requests permissions and SMS role
- `SmsReceiver.kt` — handles incoming messages
- `AndroidManifest.xml` — declares permissions + receiver

## Testing
**Emulated device**
- Run app
- Use menu to simulate receiving text messages
- Toast on screen and Logcat message

**Physical Device**
- Pair Android phone (USB or wifi)
- Run app, grant SMS permissions
- On receiving text messages, you should see a Toast on the device and a log in Logcat
- Confirm this works when not in the app

