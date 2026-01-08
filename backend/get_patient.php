<?php
include "db.php";

// Check connection
if (!$conn) {
    echo json_encode([
        "status" => "error",
        "message" => "Database connection failed"
    ]);
    exit;
}

// Get patient_id from GET request (e.g., ?id=P001) or POST
$patient_id = $_GET['id'] ?? '';

if (!$patient_id) {
    echo json_encode([
        "status" => "error",
        "message" => "Patient ID is required"
    ]);
    exit;
}

// Prepare Query
$query = "SELECT * FROM patients WHERE patient_id = ?";
$stmt = mysqli_prepare($conn, $query);
mysqli_stmt_bind_param($stmt, "s", $patient_id);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

if ($row = mysqli_fetch_assoc($result)) {
    echo json_encode([
        "status" => "success",
        "data" => $row
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Patient not found"
    ]);
}
?>
