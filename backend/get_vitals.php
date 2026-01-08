<?php
include "db.php";

$patient_id = $_GET['patient_id'] ?? '';

if (empty($patient_id)) {
    echo json_encode([]);
    exit;
}

// Get the latest vital record
$sql = "SELECT * FROM patient_vitals WHERE patient_id = ? ORDER BY created_at DESC LIMIT 1";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "s", $patient_id);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

if ($row = mysqli_fetch_assoc($result)) {
    echo json_encode($row);
} else {
    echo json_encode(null);
}
?>
