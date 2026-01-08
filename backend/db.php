<?php
header("Content-Type: application/json");
error_reporting(0); // Suppress warnings/notices to prevent invalid JSON

$host = "127.0.0.1";
$user = "root";
$password = "";
$database = "icu_handover";

$conn = mysqli_connect($host, $user, $password, $database);

if (!$conn) {
    echo json_encode([
        "status" => "error",
        "message" => "Database connection failed"
    ]);
    exit;
}
?>
