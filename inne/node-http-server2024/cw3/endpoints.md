# Dokumentacja endpointów

Serwer nasłuchuje na porcie `3000`.

Uwaga ogólna: większość tras w `src/routes.ts` sprawdza tylko dokładny adres URL i nie ogranicza dopuszczalnych metod HTTP. Przeważnie opisano metody przeznaczone do użycia. Wyjątkiem jest `POST /result`, dla którego metoda jest jawnie wymuszana.

Adres bazowy:

```text
http://localhost:3000
```

## `GET /`

Zwraca prostą stronę HTML.

- Metoda: `GET`
- Odpowiedź: `200 OK`
- `Content-Type: text/html`
- Treść: `<h2>Hello, World!</h2>`

## `GET /about`

Zwraca stronę informacyjną HTML.

- Metoda: `GET`
- Odpowiedź: `200 OK`
- `Content-Type: text/html`
- Treść: `<h2>About Us</h2>`

## `GET /api/users`

Zwraca listę użytkowników z `src/data.ts`.

- Metoda: `GET`
- Odpowiedź: `200 OK`
- `Content-Type: application/json`

Przykładowa odpowiedź:

```json
[
  { "name": "John", "age": 25 },
  { "name": "Jane", "age": 27 },
  { "name": "Jim", "age": 30 },
  { "name": "Olo", "age": 22 }
]
```

## `GET /index`

Zwraca plik `public/index.html`.

- Metoda: `GET`
- Odpowiedź:
  - `200 OK` i zawartość pliku HTML,
  - `Content-Type: text/html`.
- Jeśli plik nie istnieje, Node może zakończyć obsługę błędem odczytu pliku.

Strona odwołuje się do zasobów pod `/public/style.css`, `/public/script.js`, `/public/firma.png`.

## `GET /form`

Zwraca formularz z `public/form.html`.

- Metoda: `GET`
- Odpowiedź:
  - `200 OK` i zawartość pliku HTML,
  - `Content-Type: text/html`.
- Formularz wysyła dane do `POST /result`.

## `POST /result`

Przyjmuje dane formularza z nagłówkiem `application/x-www-form-urlencoded`, zapisuje poprawny rekord do `data.txt` i przekierowuje użytkownika z powrotem do formularza.

- Metoda: `POST`
- `Content-Type`: `application/x-www-form-urlencoded`

Oczekiwana kolejność pól:

```text
firstname=...&lastname=...&age=...&date=...
```

Wszystkie pola są odczytywane na podstawie kolejności wartości, a nie nazw pól.

Zapisany obiekt JSON ma postać:

```json
{
  "firstname": "Jan",
  "lastname": "Kowalski",
  "age": "25",
  "data": "2026-12-11"
}
```

Każdy rekord jest dopisywany jako osobna linia do pliku `data.txt`.

Odpowiedzi i przekierowania:

- Dane poprawne i kompletne:
  - `302 Found`
  - nagłówek `Location: /form`
- Dane niekompletne (`firstname`, `lastname` lub `age` jest puste albo przekazano mniej niż cztery wartości):
  - `302 Found`
  - nagłówek `Location: /form`

Przykład żądania:

```http
POST /result HTTP/1.1
Host: localhost:3000
Content-Type: application/x-www-form-urlencoded

firstname=Jan&lastname=Kowalski&age=25&date=2026-12-11
```

Uwaga: wartości formularza nie są dekodowane URL, więc np. spacje kodowane jako `+` nie są zamieniane na zwykłe spacje.

## `GET /getinfo`

Odczytuje rekordy zapisane w `data.txt` i zwraca je jako tablicę JSON.

- Metoda: `GET`
- Odpowiedź: `200 OK`
- `Content-Type: text/html`
- Treść: tablica obiektów typu `User`

Przykładowa odpowiedź:

```json
[
  {
    "firstname": "Jan",
    "lastname": "Kowalski",
    "age": "25",
    "data": "2026-12-11"
  }
]
```

Puste linie w `data.txt` są pomijane. Każda niepusta linia musi zawierać poprawny JSON.

## `/public/*`

Endpoint pozwala pobrać plik statyczny z katalogu `public` lub inną ścieżkę rozpoczynającą się od `/public/`.

- Ścieżka: dowolny adres zaczynający się od `/public/`
- Metoda: brak ograniczenia w kodzie tras
- Typy odpowiedzi:
  - `200 OK`
  - `404 Not Found`, gdy plik nie istnieje

Obsługiwane rozszerzenia i typy `Content-Type`:

| Rozszerzenie | Content-Type |
| --- | --- |
| `.css` | `text/css` |
| `.png` | `image/png` |
| `.jpeg` | `image/jpeg` |
| `.jpg` | `image/jpeg` |
| `.js` | `text/javascript` |

Dla innych rozszerzeń używany jest domyślny typ `text/plain`.

Przykładowe endpointy statyczne:

- `GET /public/style.css`
- `GET /public/script.js`
- `GET /public/poczta.jpg`
- `GET /public/firma.png`

Gdy plik nie istnieje, odpowiedź ma postać:

- `404 Not Found`
- `Content-Type: text/html`
- Treść: `<h2>File Not Found</h2>`

## Nieznana ścieżka

Każda ścieżka, która nie pasuje do żadnej z powyższych tras, zwraca stronę błędu.

- Metoda: dowolna, o ile ścieżka nie została wcześniej dopasowana
- Odpowiedź: `404 Not Found`
- `Content-Type: text/html`
- Treść: `<h2>Page Not Found</h2>`
