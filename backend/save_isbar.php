<?php
include "db.php";

// Check connection
if (!$conn) {
    echo json_encode(["status" => "error", "message" => "Database connection failed"]);
    exit;
}

// Get JSON input
$data = json_decode(file_get_contents("php://input"), true);

if (!$data) {
    echo json_encode(["status" => "error", "message" => "No data received"]);
    exit;
}

// Extract fields (Using null coalescing operator ?? to handle missing optional fields)
$patient_id = $data['patient_id'] ?? ''; // Link to patient
// Identity
$name = $data['name'] ?? '';
$age = $data['age'] ?? '';
$sex = $data['sex'] ?? '';
$bed_no = $data['bed_no'] ?? '';
$location = $data['location'] ?? '';
$shift = $data['shift'] ?? '';
// Situation
$condition_desc = $data['condition_desc'] ?? '';
$comorbidities = $data['comorbidities'] ?? '';
// Background
$history = $data['history'] ?? '';
$medications = $data['medications'] ?? '';
$test_results = $data['test_results'] ?? '';
$management = $data['management'] ?? '';
$reason_for_shifting = $data['reason_for_shifting'] ?? '';
// Assessment
$airway = $data['airway'] ?? '';
$breathing = $data['breathing'] ?? '';
$circulation = $data['circulation'] ?? '';
$disability = $data['disability'] ?? '';
$vitals = $data['vitals'] ?? '';
$complaints_last_shift = $data['complaints_last_shift'] ?? '';
$events_last_shift = $data['events_last_shift'] ?? '';
$current_issues = $data['current_issues'] ?? '';
$procedure_done = $data['procedure_done'] ?? '';
$events_current_shift = $data['events_current_shift'] ?? '';
$meds_changed = $data['meds_changed'] ?? '';
$interpretation = $data['interpretation'] ?? '';
$diagnosis = $data['diagnosis'] ?? '';
// Recommendation
$opinion_needed = $data['opinion_needed'] ?? '';
$procedures_todo = $data['procedures_todo'] ?? '';
$investigations = $data['investigations'] ?? '';
$monitoring = $data['monitoring'] ?? '';
$opinion_pending = $data['opinion_pending'] ?? '';
$orders_pending = $data['orders_pending'] ?? '';
$counselling_done = $data['counselling_done'] ?? '';
$outcome = $data['outcome'] ?? '';
$handed_over_to = $data['handed_over_to'] ?? '';

// Prepare SQL
$query = "INSERT INTO isbar_reports (
    patient_id, name, age, sex, bed_no, location, shift,
    condition_desc, comorbidities,
    history, medications, test_results, management, reason_for_shifting,
    airway, breathing, circulation, disability, vitals, complaints_last_shift,
    events_last_shift, current_issues, procedure_done, events_current_shift,
    meds_changed, interpretation, diagnosis,
    opinion_needed, procedures_todo, investigations, monitoring,
    opinion_pending, orders_pending, counselling_done, outcome, handed_over_to
) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

$stmt = mysqli_prepare($conn, $query);

if ($stmt) {
    mysqli_stmt_bind_param($stmt, "ssssssssssssssssssssssssssssssssssss", 
        $patient_id, $name, $age, $sex, $bed_no, $location, $shift,
        $condition_desc, $comorbidities,
        $history, $medications, $test_results, $management, $reason_for_shifting,
        $airway, $breathing, $circulation, $disability, $vitals, $complaints_last_shift,
        $events_last_shift, $current_issues, $procedure_done, $events_current_shift,
        $meds_changed, $interpretation, $diagnosis,
        $opinion_needed, $procedures_todo, $investigations, $monitoring,
        $opinion_pending, $orders_pending, $counselling_done, $outcome, $handed_over_to
    );

    if (mysqli_stmt_execute($stmt)) {
        echo json_encode(["status" => "success", "message" => "ISBAR report saved successfully"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Execute failed: " . mysqli_error($conn)]);
    }
    mysqli_stmt_close($stmt);
} else {
    echo json_encode(["status" => "error", "message" => "Prepare failed: " . mysqli_error($conn)]);
}
?>
