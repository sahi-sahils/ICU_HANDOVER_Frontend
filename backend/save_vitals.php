<?php
include "db.php";

$data = json_decode(file_get_contents("php://input"), true);

if (!$data) {
    echo json_encode(["status" => "error", "message" => "No data received"]);
    exit;
}

$patient_id = $data['patient_id'] ?? '';
$bpm = $data['bpm'] ?? '';
$spo2 = $data['spo2'] ?? '';
$resp_rate = $data['resp_rate'] ?? '';
$bp = $data['bp'] ?? '';
$temp = $data['temp'] ?? '';
$urine_output = $data['urine_output'] ?? '';

if (empty($patient_id)) {
    echo json_encode(["status" => "error", "message" => "Patient ID is required"]);
    exit;
}

$query = "INSERT INTO patient_vitals (patient_id, bpm, spo2, resp_rate, bp, temp, urine_output) VALUES (?, ?, ?, ?, ?, ?, ?)";
$stmt = mysqli_prepare($conn, $query);

if ($stmt) {
    mysqli_stmt_bind_param($stmt, "sssssss", $patient_id, $bpm, $spo2, $resp_rate, $bp, $temp, $urine_output);
    
    if (mysqli_stmt_execute($stmt)) {
        echo json_encode(["status" => "success", "message" => "Vitals saved successfully"]);
    } else {
        echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
    }
    mysqli_stmt_close($stmt);
} else {
    echo json_encode(["status" => "error", "message" => mysqli_error($conn)]);
}
?>
