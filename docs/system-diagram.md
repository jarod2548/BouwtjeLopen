# Systeemdiagram

```mermaid
flowchart LR
    UserGebruiker[Gebruiker] -->|Bedient| AndroidApp[Android-app]

    subgraph Device["Android-apparaat"]
        AndroidApp
        ComposeUI[Compose UI]
        SharedLogic[Shared Kotlin/JVM/KMP-logica]
        KtorClient[Ktor HTTP-client]
        Mic[Microfoon via AudioRecord]
        AndroidApp --> ComposeUI
        AndroidApp --> SharedLogic
        SharedLogic --> KtorClient
        SharedLogic --> Mic
    end

    subgraph BackEnd["Lokale backend"]
        KtorServer[Ktor Netty-server]
        RootEndpoint["GET / - huidig root-endpoint"]
        ProjectEndpoint["GET/POST /projects - client verwacht"]
        WoningEndpoint["GET/POST /woningen - client verwacht"]
        NotitieEndpoint["GET/POST /notities - client verwacht"]
        KtorServer --> RootEndpoint
        KtorServer -. nog te implementeren .-> ProjectEndpoint
        KtorServer -. nog te implementeren .-> WoningEndpoint
        KtorServer -. nog te implementeren .-> NotitieEndpoint
    end

    subgraph Data["Gegevensmodel"]
        Project[(Project)]
        Woning[(Woning)]
        Notitie[(Notitie)]
        ProjectEndpoint -. beheren .-> Project
        WoningEndpoint -. beheren .-> Woning
        NotitieEndpoint -. beheren .-> Notitie
        Project -->|1:N| Woning
        Woning -->|1:N| Notitie
    end

    KtorClient -->|HTTP JSON op poort 8080| KtorServer
```
