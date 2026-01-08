<?php
include "db.php";

$sql = "CREATE TABLE IF NOT EXISTS patient_vitals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(50) NOT NULL,
    bpm VARCHAR(50),
    spo2 VARCHAR(50),
    resp_rate VARCHAR(50),
    bp VARCHAR(50),
    temp VARCHAR(50),
    urine_output VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)";

if (mysqli_query($conn, $sql)) {
    echo "Table 'patient_vitals' created successfully";
} else {
    echo "Error creating table: " . mysqli_error($conn);
}
?>
