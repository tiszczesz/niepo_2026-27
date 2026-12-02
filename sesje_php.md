# Sesje w PHP — prosty przykład

Przykład pokazuje rozpoczęcie sesji, ochronę strony przed dostępem bez sesji
oraz jej zakończenie. Zapisz poniższe pliki w jednym katalogu obsługiwanym przez
serwer PHP:

```text
index.php
start.php
strona.php
koniec.php
```

## 1. Rozpoczęcie sesji

W `index.php` umieść przycisk rozpoczynający sesję:

```php
<!doctype html>
<html lang="pl">
<head>
    <meta charset="UTF-8">
    <title>Sesje PHP</title>
</head>
<body>
    <h1>Przykład sesji</h1>
    <form action="start.php" method="post">
        <button type="submit">Rozpocznij sesję</button>
    </form>
</body>
</html>
```

Plik `start.php` rozpoczyna sesję i zapisuje w niej informację, że została
uruchomiona. Następnie przekierowuje przeglądarkę na chronioną stronę:

```php
<?php
session_start();
session_regenerate_id(true);
$_SESSION['aktywna'] = true;

header('Location: strona.php');
exit;
```

`session_start()` musi być wywołane przed wysłaniem jakiegokolwiek HTML-a.
PHP zapisuje dane sesji po stronie serwera, a przeglądarce przekazuje
identyfikator sesji w ciasteczku.

## 2. Blokowanie dostępu bez sesji

Na samym początku pliku `strona.php`, przed HTML-em, sprawdź, czy sesja została
rozpoczęta:

```php
<?php
session_start();

if (empty($_SESSION['aktywna'])) {
    header('Location: index.php');
    exit;
}
?>
<!doctype html>
<html lang="pl">
<head>
    <meta charset="UTF-8">
    <title>Strona chroniona</title>
</head>
<body>
    <h1>Strona dostępna po rozpoczęciu sesji</h1>
    <p>Sesja jest aktywna.</p>

    <form action="koniec.php" method="post">
        <button type="submit">Zakończ sesję</button>
    </form>
</body>
</html>
```

Samo ukrycie linku do strony nie wystarczy — kontrolę trzeba wykonać na serwerze
przy każdym wejściu na chronioną stronę.

## 3. Zakończenie sesji

Plik `koniec.php` usuwa dane sesji, unieważnia ciasteczko z identyfikatorem
sesji i przekierowuje z powrotem:

```php
<?php
session_start();
$_SESSION = [];

if (ini_get('session.use_cookies')) {
    $parametry = session_get_cookie_params();
    setcookie(
        session_name(),
        '',
        time() - 42000,
        $parametry['path'],
        $parametry['domain'],
        $parametry['secure'],
        $parametry['httponly']
    );
}

session_destroy();

header('Location: index.php');
exit;
```

Przycisk kończący sesję wysyła żądanie `POST`, dzięki czemu samo otwarcie
przypadkowego linku nie wyloguje użytkownika.

> **Uwaga:** to przykład mechanizmu sesji, a nie logowania. Ponieważ każdy może
> kliknąć „Rozpocznij sesję”, w prawdziwej aplikacji uruchomienie sesji powinno
> następować dopiero po sprawdzeniu danych logowania.
