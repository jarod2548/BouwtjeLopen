# Entity Relationship Diagram

Het ERD volgt de gegevensmodellen in de shared DTO’s en domainklassen.

```mermaid
erDiagram
    PROJECT {
        string id PK
        string name
    }

    WONING {
        string id PK
        string naam
        string adres
        enum type "APPARTEMENT | HUIS"
        boolean hasLogbook
        string project_id FK
    }

    NOTITIE {
        string id PK
        string woning_id FK
        string titel
        string tekst
        enum urgentie "GEEN | LAAG | MIDDEL | HOOG"
    }

    PROJECT ||--o{ WONING : "heeft"
    WONING ||--o{ NOTITIE : "heeft"
```
