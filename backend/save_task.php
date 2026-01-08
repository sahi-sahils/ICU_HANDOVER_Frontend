<?php
include "db.php";

$data = json_decode(file_get_contents("php://input"), true);

$patient_id = $data['patient_id'] ?? '';
$description = $data['description'] ?? '';
$is_completed = isset($data['is_completed']) ? (int)$data['is_completed'] : 0;
$id = $data['id'] ?? null;

if ($id) {
    // Update
    $sql = "UPDATE tasks SET description = ?, is_completed = ? WHERE id = ?";
    $stmt = mysqli_prepare($conn, $sql);
    mysqli_stmt_bind_param($stmt, "sii", $description, $is_completed, $id);
} else {
    // Create
    $sql = "INSERT INTO tasks (patient_id, description, is_completed) VALUES (?, ?, ?)";
    $stmt = mysqli_prepare($conn, $sql);
    mysqli_stmt_bind_param($stmt, "ssi", $patient_id, $description, $is_completed);
}

if (mysqli_stmt_execute($stmt)) {
    echo json_encode(["status" => "success", "message" => "Task saved"]);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
}
?>
