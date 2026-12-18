# SZA Helpdesk

Backend systemu zgłoszeń serwisowych (ticketów) napisany w Spring Boot 4 i Javie 21 jako projekt
zaliczeniowy. REST API pozwala zakładać zgłoszenia, nadawać im priorytet i przeprowadzać je
przez kolejne statusy.

Statusy to `NEW`, `IN_PROGRESS`, `RESOLVED` i `CLOSED`, a priorytety `LOW`, `MEDIUM`, `HIGH`
i `CRITICAL`. Zamkniętego zgłoszenia nie można otworzyć ponownie. Nieznany status albo priorytet
również jest odrzucany. Takie błędy wracają jako `400` we wspólnym formacie, który buduje
`GlobalExceptionHandler`.

Encja `Ticket` nie wychodzi poza warstwę serwisu: API przyjmuje i zwraca DTO
(`TicketRequestDto`, `TicketResponseDto`).

## Przykład

```http
PATCH /api/tickets/1/status?status=CLOSED
HTTP/1.1 200

PATCH /api/tickets/1/status?status=IN_PROGRESS
HTTP/1.1 400
{
  "status": 400,
  "error": "Bad Request",
  "message": "Nieprawidlowa zmiana statusu z CLOSED na IN_PROGRESS"
}
```

## Uruchomienie

Wymagana jest Java 21. Maven jest dołączony jako wrapper.

```bash
./mvnw spring-boot:run   # API pod http://localhost:8080
./mvnw test              # 11 testów JUnit
```

Testy obejmują serwis (odczyt i usuwanie, także nieistniejącego zgłoszenia), kontroler (kody
odpowiedzi dla listy, odczytu, tworzenia i usuwania) oraz start kontekstu aplikacji.

Baza to H2 w pamięci, więc po restarcie dane są tracone. Konsola H2 jest pod `/h2-console`
(JDBC URL `jdbc:h2:mem:helpdeskdb`, użytkownik `sa`).

## API

| Metoda | Ścieżka | Opis |
|--------|---------|------|
| GET | `/api/tickets` | lista zgłoszeń, opcjonalne filtry `status`, `priority`, `title` |
| GET | `/api/tickets/{id}` | jedno zgłoszenie |
| POST | `/api/tickets` | nowe zgłoszenie |
| PUT | `/api/tickets/{id}` | edycja |
| PATCH | `/api/tickets/{id}/status?status=...` | zmiana statusu |
| DELETE | `/api/tickets/{id}` | usunięcie |

## Znane ograniczenia

- Przejścia między statusami nie są jeszcze pełną maszyną stanów: można na przykład przejść
  z `NEW` od razu do `RESOLVED`.
- `PATCH /status` bez parametru `status` (na przykład z wartością w treści żądania) zwraca `500`
  zamiast `400`, bo `MissingServletRequestParameterException` trafia do ogólnego handlera.
- Brakuje testów dla reguł zmiany statusu i priorytetu.
- H2 w pamięci zamiast trwałej bazy, na przykład PostgreSQL.

## Licencja

MIT
