<?php
include "db.php";

$patient_id = $_GET['patient_id'] ?? '';

if (empty($patient_id)) {
    $sql = "SELECT id, description, is_completed FROM tasks";
    $stmt = mysqli_prepare($conn, $sql);
} else {
    $sql = "SELECT id, description, is_completed FROM tasks WHERE patient_id = ?";
    $stmt = mysqli_prepare($conn, $sql);
    mysqli_stmt_bind_param($stmt, "s", $patient_id);
}

mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

$tasks = [];
while ($row = mysqli_fetch_assoc($result)) {
    $row['is_completed'] = (bool)$row['is_completed'];
    $tasks[] = $row;
}

echo json_encode([
    "status" => "success",
    "tasks" => $tasks
]);
?>
