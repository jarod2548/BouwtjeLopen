# Systeemdiagram

```mermaid
flowchart LR
    UserGebruiker[Gebruiker] -->|Bedient| AndroidApp[Android-app]

    subgraph Device["Android-apparaat"]
        AndroidApp
        ComposeUI[Compose UI]
        SharedLogic[Shared Kotlin/JVM/KMP-logica]
        KtorClient[Ktor Client]
        Mic[Microfoon via AudioRecord]
        AndroidApp --> ComposeUI
        AndroidApp --> SharedLogic
        SharedLogic --> KtorClient
        SharedLogic --> Mic
    end

    subgraph BackEnd["Aparte backend (buiten deze repository)"]
        GoAPI[Go API]
        ProjectEndpoint["/projects - client verwacht"]
        WoningEndpoint["/woningen - client verwacht"]
        NotitieEndpoint["/notities - client verwacht"]
        GoAPI --> ProjectEndpoint
        GoAPI --> WoningEndpoint
        GoAPI --> NotitieEndpoint
    end

    subgraph Data["Gegevensmodel"]
        Project[(Project)]
        Woning[(Woning)]
        Notitie[(Notitie)]
        ProjectEndpoint -. data .-> Project
        WoningEndpoint -. data .-> Woning
        NotitieEndpoint -. data .-> Notitie
        Project -->|1:N| Woning
        Woning -->|1:N| Notitie
    end

    KtorClient -->|HTTP JSON; basis-URL instelbaar| GoAPI
```

De client is momenteel geconfigureerd met `http://10.0.2.2:8080`, het gebruikelijke hostadres vanuit een Android-emulator. De Go-backend moet op dat adres bereikbaar zijn tijdens lokale ontwikkeling, of de basis-URL moet worden aangepast. Backenddeployment, opslag en netwerkbeveiliging zijn buiten deze repository.
