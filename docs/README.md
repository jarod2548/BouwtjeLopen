# Architectuurdocumentatie BouwtjeLopen

Deze map beschrijft de huidige en bedoelde architectuur van BouwtjeLopen.

- [Flowdiagram](flow-diagram.md)
- [Componentdiagram](component-diagram.md)
- [Entity Relationship Diagram](erd.md)
- [Android-componenten](android-component.md)
- [Permissies](permissions.md)
- [Systeemdiagram](system-diagram.md)

## Huidige status

De Android/Kotlin-Multiplatform-client is aanwezig en communiceert via Ktor HTTP naar `http://10.0.2.2:8080`. In de huidige servermodule bestaat alleen het Ktor-startpunt met `GET /`; de routes `/projects`, `/woningen` en `/notities` worden door de client gebruikt, maar zijn nog niet in de servermodule geïmplementeerd.
