<?php
include "db.php";

$patient_id = $_GET['patient_id'] ?? '';

if (empty($patient_id)) {
    echo json_encode(["status" => "error", "message" => "Patient ID is required"]);
    exit;
}

// Fetch the LATEST report for this patient
$query = "SELECT * FROM isbar_reports WHERE patient_id = ? ORDER BY created_at DESC LIMIT 1";
$stmt = mysqli_prepare($conn, $query);

if ($stmt) {
    mysqli_stmt_bind_param($stmt, "s", $patient_id);
    mysqli_stmt_execute($stmt);
    $result = mysqli_stmt_get_result($stmt);

    if ($row = mysqli_fetch_assoc($result)) {
        // Return the data directly
        echo json_encode($row);
    } else {
        // No report found, return empty or specific status
        echo json_encode(["status" => "empty", "message" => "No ISBAR report found"]);
    }
    mysqli_stmt_close($stmt);
} else {
    echo json_encode(["status" => "error", "message" => "Database error: " . mysqli_error($conn)]);
}
?>
