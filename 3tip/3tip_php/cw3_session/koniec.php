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