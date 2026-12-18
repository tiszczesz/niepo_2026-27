<?php
session_start();
session_regenerate_id(true);
$_SESSION['aktywna'] = true;

header("Location: strona.php");
exit;