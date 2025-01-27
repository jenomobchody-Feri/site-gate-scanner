# Workers and faces: camera gate

![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3DDC84) ![on-device](https://img.shields.io/badge/inference-on--device-orange)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Watches the live camera at the site gate and reports one decision per worker per cooldown window.

A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

## Architecture

```
  CameraX preview --> ImageAnalysis (throttled) --> FaceEngine.worker
                                                    |
                         FaceGallery.identify  <----+--> cooldown --> decision text
```

Files:

- `App.kt`
- `FaceSdk.kt`
- `GateController.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.78 | similarity needed to count as the same worker |
| `Policy.LIVENESS` | 0.50 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 6 | seconds before the same worker can trigger again |
| `Policy.MAX_FAILS` | 4 | failed tries before it hands over to a person |

## Build and run

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Deploy to a phone, not an emulator.
- [ ] Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## See also

- FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.
- Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
