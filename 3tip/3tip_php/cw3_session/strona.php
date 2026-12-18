<?php
session_start();
//brak sesji
if(empty($_SESSION['aktywna'])){
    header('Location: index.php');
    exit;
}
?>
<!-- jest sesja -->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>Strona dostępna po rozpoczęciu sesji</h1>
    <p>Sesja jest aktywna.</p>

    <form action="koniec.php" method="post">
        <button type="submit">Zakończ sesję</button>
    </form>
</body>
</html>