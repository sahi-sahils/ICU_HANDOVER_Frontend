<?php
include "db.php";

$data = json_decode(file_get_contents("php://input"), true);

$patient_id = $data['patient_id'] ?? '';
$given_by = $data['given_by'] ?? '';
$taken_by = $data['taken_by'] ?? '';
$details = $data['details'] ?? '';

if (empty($patient_id)) {
    echo json_encode(["status" => "error", "message" => "Patient ID is required"]);
    exit;
}

$sql = "INSERT INTO handovers (patient_id, given_by, taken_by, details) VALUES (?, ?, ?, ?)";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "ssss", $patient_id, $given_by, $taken_by, $details);

if (mysqli_stmt_execute($stmt)) {
    echo json_encode(["status" => "success", "message" => "Handover saved"]);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
}
?>
