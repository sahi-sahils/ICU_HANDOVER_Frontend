<?php
include "db.php";

$patient_id = $_GET['patient_id'] ?? '';

if (empty($patient_id)) {
    echo json_encode(["status" => "error", "message" => "Patient ID is required"]);
    exit;
}

$sql = "SELECT given_by, taken_by, details, created_at FROM handovers WHERE patient_id = ? ORDER BY created_at DESC";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "s", $patient_id);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

$handovers = [];
while ($row = mysqli_fetch_assoc($result)) {
    $handovers[] = $row;
}

echo json_encode([
    "status" => "success",
    "patient_id" => $patient_id,
    "handovers" => $handovers
]);
?>
