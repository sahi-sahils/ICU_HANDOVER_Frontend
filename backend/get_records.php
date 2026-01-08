<?php
include "db.php";

$patient_id = $_GET['patient_id'] ?? '';

if (empty($patient_id)) {
    echo json_encode([]);
    exit;
}

$sql = "SELECT * FROM patient_records WHERE patient_id = ? ORDER BY created_at DESC";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "s", $patient_id);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

$records = array();
while ($row = mysqli_fetch_assoc($result)) {
    $records[] = $row;
}

echo json_encode($records);
?>
