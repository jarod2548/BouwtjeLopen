# Componentdiagram

```mermaid
flowchart LR
    subgraph Android["Android-app"]
        MainActivity[MainActivity]
        App[Compose App]
        Navigation[Navigation]
        Home[HomeScreen]
        Project[ProjectScreen]
        Woning[WoningScreen]
        ProjectApi[ProjectApi]
        WoningApi[WoningApi]
        NotitieApi[NotitieApi]
        HttpClient[Ktor Client]
        Audio[MicrophoneRecorder]
        AndroidAudio[AndroidMicrophoneRecorder]
    end

    subgraph Shared["Shared module"]
        Domain[Domainmodel]
        DTO[DTO-mapping]
        Theme[UI-theme]
    end

    subgraph Backend["Aparte Go-backend"]
        GoAPI[Go API]
        ProjectRoutes["Client verwacht: /projects"]
        WoningRoutes["Client verwacht: /woningen"]
        NotitieRoutes["Client verwacht: /notities"]
    end

    MainActivity --> App
    App --> Navigation
    Navigation --> Home
    Navigation --> Project
    Navigation --> Woning

    Home --> ProjectApi
    Project --> ProjectApi
    Project --> WoningApi
    Woning --> WoningApi
    Woning --> NotitieApi

    ProjectApi --> HttpClient
    WoningApi --> HttpClient
    NotitieApi --> HttpClient
    HttpClient -->|HTTP JSON| GoAPI

    ProjectApi --> DTO
    WoningApi --> DTO
    NotitieApi --> DTO
    DTO --> Domain

    AndroidAudio -. implementeert .-> Audio
    MainActivity -. Koin singleton .-> AndroidAudio

    GoAPI --> ProjectRoutes
    GoAPI --> WoningRoutes
    GoAPI --> NotitieRoutes
```
