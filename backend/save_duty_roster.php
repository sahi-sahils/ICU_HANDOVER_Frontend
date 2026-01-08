<?php
include "db.php";

$data = json_decode(file_get_contents("php://input"), true);

$date = $data['date'] ?? '';
$shift = $data['shift'] ?? '';
$staff_name = $data['staff_name'] ?? '';
$role = $data['role'] ?? '';

if (empty($date) || empty($shift)) {
    echo json_encode(["status" => "error", "message" => "Date and shift are required"]);
    exit;
}

// Simple logic: insert or update
// For simplicity, we just insert. A real app might check for existing.
$sql = "INSERT INTO duty_roster (roster_date, shift, staff_name, role) VALUES (?, ?, ?, ?)";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "ssss", $date, $shift, $staff_name, $role);

if (mysqli_stmt_execute($stmt)) {
    echo json_encode(["status" => "success", "message" => "Roster saved"]);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
}
?>
