# Android-componenten

```mermaid
flowchart TB
    subgraph AndroidPlatform["Android platform"]
        Manifest[AndroidManifest.xml]
        Activity[MainActivity]
        Application[BouwtjeLopenApplication]
        Koin[Koin dependency container]
        PermissionGate[LocalNetworkPermissionGate]
        Compose[Jetpack Compose]
        Navigation[Navigation Compose]
        AudioRecord[Android AudioRecord]
        Network[Ktor Client / Android HTTP-stack]
    end

    subgraph SharedModule["Shared module"]
        App[App composable]
        Home[HomeScreen]
        ProjectScreen[ProjectScreen]
        WoningScreen[WoningScreen]
        ApiClients[ProjectApi / WoningApi / NotitieApi]
        Recorder[MicrophoneRecorder]
        AndroidRecorder[AndroidMicrophoneRecorder]
    end

    Application -->|startKoin| Koin
    Koin -->|registreert| AndroidRecorder
    AndroidRecorder -. implementeert .-> Recorder
    AndroidRecorder --> AudioRecord

    Manifest --> Activity
    Manifest --> Application
    Activity --> PermissionGate
    PermissionGate --> App

    App --> Compose
    App --> Navigation
    Navigation --> Home
    Navigation --> ProjectScreen
    Navigation --> WoningScreen

    Home --> ApiClients
    ProjectScreen --> ApiClients
    WoningScreen --> ApiClients
    ApiClients --> Network
```
