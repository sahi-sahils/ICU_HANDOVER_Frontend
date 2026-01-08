<?php
include "db.php";

// Table: duty_roster
$sql1 = "CREATE TABLE IF NOT EXISTS duty_roster (
    id INT AUTO_INCREMENT PRIMARY KEY,
    roster_date VARCHAR(50) NOT NULL,
    shift VARCHAR(20) NOT NULL,
    staff_name VARCHAR(100),
    role VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)";

// Table: tasks
$sql2 = "CREATE TABLE IF NOT EXISTS tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(50),
    description TEXT,
    is_completed BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)";

// Table: handovers
$sql3 = "CREATE TABLE IF NOT EXISTS handovers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(50),
    given_by VARCHAR(100),
    taken_by VARCHAR(100),
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)";

$results = [];

if (mysqli_query($conn, $sql1)) {
    $results[] = "Table 'duty_roster' ready";
} else {
    $results[] = "Error 'duty_roster': " . mysqli_error($conn);
}

if (mysqli_query($conn, $sql2)) {
    $results[] = "Table 'tasks' ready";
} else {
    $results[] = "Error 'tasks': " . mysqli_error($conn);
}

if (mysqli_query($conn, $sql3)) {
    $results[] = "Table 'handovers' ready";
} else {
    $results[] = "Error 'handovers': " . mysqli_error($conn);
}

echo json_encode([
    "status" => "success",
    "results" => $results
]);
?>
