# Architectuurdocumentatie BouwtjeLopen

Deze map beschrijft de architectuur van BouwtjeLopen, met de Android/Kotlin-Multiplatform-app als client en een apart beheerde Go-backend.

- [Flowdiagram](flow-diagram.md)
- [Componentdiagram](component-diagram.md)
- [Entity Relationship Diagram](erd.md)
- [Android-componenten](android-component.md)
- [Permissies](permissions.md)
- [Systeemdiagram](system-diagram.md)

## Backend en API

De app gebruikt Ktor Client voor HTTP-verkeer. De backend is een afzonderlijke Go-service en maakt geen deel uit van deze repository. De client verwacht de routes `/projects`, `/woningen` en `/notities`; de backendimplementatie en eventuele opslaglaag zijn hier niet beschikbaar om te controleren.

De huidige `ApiConfig.BASE_URL` is `http://10.0.2.2:8080`, een ontwikkeladres dat vanuit een Android-emulator naar de hostmachine verwijst. Stel dit adres af op waar de Go-backend bereikbaar is voor het doelplatform. De repository bevat ook een Ktor `:server`-module, maar die is niet de aparte Go-backend en wordt niet beschreven als onderdeel van de systeemarchitectuur.
