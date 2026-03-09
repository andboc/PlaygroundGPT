# MediTrac

MediTrac è una app Android **offline-first** (Kotlin + Jetpack Compose + Material 3) per la gestione dei farmaci personali.

## Architettura
- UDF/MVVM modulare.
- UI in Compose (no XML), Navigation Compose.
- DI con Hilt.
- Persistenza locale con Room.
- Preferenze con DataStore.
- Coroutines + Flow.
- Reminder precisi via AlarmManager, job persistenti non time-critical via WorkManager.

## Moduli
- `app`: entrypoint, navigation, wiring DI/use case.
- `core-common`: modelli dominio, repository interfaces, use case.
- `core-ui`: primitives condivise.
- `core-designsystem`: tema Material 3 e componenti riusabili.
- `core-database`: schema Room, DAO, implementazioni repository.
- `core-notifications`: receiver reminder + quick actions + boot receiver.
- `core-scheduling`: scheduler allarmi.
- `data-drugcatalog`: provider catalogo farmaci (mock iniziale).
- `feature-*`: schermate verticali.

## Flussi principali
1. **Aggiunta farmaco**: manuale da `AddMedicationScreen` oppure con scansione (predisposta).
2. **Dashboard**: sezioni "Prossime 6 ore", "Oggi", "Scorte basse" con CTA "Segna assunta".
3. **Reminder**: `AlarmManager` -> `DoseReminderReceiver` -> notifica con azioni "Assunta", "Posticipa", "Salta".
4. **Riavvio dispositivo**: `BootCompletedReceiver` ricrea gli allarmi.

## Disclaimer dominio
- L'app **non prescrive terapie** e **non sostituisce indicazioni mediche**.
- Le informazioni da cataloghi online sono da considerarsi informative.
- Funzionamento progettato per scenari offline.

## TODO integrazione provider reale
- Implementare `DrugCatalogDataSource` con API catalogo farmaci reale.
- Gestire fallback locale + cache sincronizzata.
- Mapping codici EAN/Data Matrix a SKU/pack reali.
- Gestire limiti API, retry, osservabilità e qualità dato.
