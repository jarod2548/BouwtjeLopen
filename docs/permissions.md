# Permissies

```mermaid
flowchart TD
    Start([Android start] ) --> Manifest{Permissies in manifest}

    Manifest --> Internet[INTERNET]
    Manifest --> Local[ACCESS_LOCAL_NETWORK]
    Manifest --> Mic[RECORD_AUDIO]
    Manifest --> Camera[CAMERA]
    Manifest --> Feature["camera-feature required=false"]

    Local -->|Android 37+| RequestLocal[Runtime request]
    Local -->|Android 36- of lager| SkipLocal[Automatisch toegestaan]
    RequestLocal -->|Geweigerd| Blocked[Lokale netwerkfunctie geblokkeerd]
    RequestLocal -->|Toegekend| RequestMic
    SkipLocal --> RequestMic

    RequestMic{RECORD_AUDIO controleren} -->|Nog niet toegestaan| AskMic[Runtime request]
    RequestMic -->|Al toegestaan| MicReady
    AskMic -->|Toegewezen| MicReady
    AskMic -->|Geweigerd| MicUnavailable[Microfoon niet beschikbaar]

    Internet --> Api[App kan HTTP-verkeer starten naar Go-backend]
    MicReady[AndroidMicrophoneRecorder gestart]
    Camera --> CameraStatus["Camera is gedeclareerd; ontbreekt momenteel als actie in de aangehaalde UI-flow"]
```

| Permission / feature | Gebruik in de code | Android-gate |
|---|---|---|
| `INTERNET` | HTTP-verzoeken via Ktor Client naar de aparte Go-backend | Geen runtime-request |
| `ACCESS_LOCAL_NETWORK` | Toegang tot het lokale netwerk | Runtime-request op Android SDK 37+ |
| `RECORD_AUDIO` | `AndroidMicrophoneRecorder` gebruikt `AudioRecord` | Runtime-request |
| `CAMERA` | Gedeclareerd; wordt momenteel niet aangeroepen in de bekeken UI-flow | Runtime-request indien later gebruikt |
| `android.hardware.camera` | Optionele hardware; de app vereist geen camera | Geen blokkade voor apparaten zonder camera |
