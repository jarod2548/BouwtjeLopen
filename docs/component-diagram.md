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
        HttpClient[Ktor HttpClient]
        Audio[MicrophoneRecorder]
        AndroidAudio[AndroidMicrophoneRecorder]
    end

    subgraph Shared["Shared module"]
        Domain[Domainmodel]
        DTO[DTO-mapping]
        Theme[UI-theme]
    end

    subgraph Server["Ktor-server"]
        Netty[Netty:8080]
        RootRoute["GET /"]
        ProjectRoutes["Bedoelde routes: /projects"]
        WoningRoutes["Bedoelde routes: /woningen"]
        NotitieRoutes["Bedoelde routes: /notities"]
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
    HttpClient -->|HTTP JSON| Netty

    ProjectApi --> DTO
    WoningApi --> DTO
    NotitieApi --> DTO
    DTO --> Domain

    AndroidAudio -. implementeert .-> Audio
    MainActivity -. Koin singleton .-> AndroidAudio

    Netty --> RootRoute
    Netty -. nog te implementeren .-> ProjectRoutes
    Netty -. nog te implementeren .-> WoningRoutes
    Netty -. nog te implementeren .-> NotitieRoutes
```
