# Flowdiagram

Het flowdiagram toont de belangrijkste gebruikersflow in de Android-app.

```mermaid
flowchart TD
    Start([App starten]) --> LocalNetwork{Lokale netwerkmachtiging?}
    LocalNetwork -->|Android 36- of lager| MicCheck
    LocalNetwork -->|Android 37+ geweigerd| RequestLocal[Vraag lokale netwerkmachtiging]
    RequestLocal -->|Geweigerd| LocalBlocked[App blijft geblokkeerd]
    RequestLocal -->|Toegekend| MicCheck

    MicCheck{Microfoonmachtiging?}
    MicCheck -->|Geweigerd| RequestMic[Vraag RECORD_AUDIO]
    RequestMic -->|Geweigerd| Home
    RequestMic -->|Toegekend| Home
    MicCheck -->|Toegekend| Home

    Home[HomeScreen / projecten laden] --> ProjectList{Projecten aanwezig?}
    ProjectList -->|Ja| SelectProject[Selecteer project]
    ProjectList -->|Nee| CreateProject[Nieuw project aanmaken]
    CreateProject --> PostProject[POST /projects]
    PostProject --> ReloadProjects[GET /projects]
    ReloadProjects --> SelectProject

    SelectProject --> LoadBuildings[GET /woningen/project/projectId]
    LoadBuildings --> BuildingList{Woningen aanwezig?}
    BuildingList -->|Ja| SelectBuilding[Selecteer woning]
    BuildingList -->|Nee| CreateBuilding[Nieuwe woning toevoegen]
    CreateBuilding --> PostBuilding[POST /woningen]
    PostBuilding --> ReloadBuildings[GET /woningen/project/projectId]
    ReloadBuildings --> SelectBuilding

    SelectBuilding --> LoadBuilding[GET /woningen/woningId]
    LoadBuilding --> LoadNotes[GET /notities/woningen/woningId]
    LoadNotes --> NotesScreen[Bouwlogboek]
    NotesScreen -->|Nieuwe notitie| PostNote[POST /notities]
    PostNote --> ReloadNotes[GET /notities/woningen/woningId]
    ReloadNotes --> NotesScreen
```
