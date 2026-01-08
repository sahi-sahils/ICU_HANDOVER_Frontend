<?php
include "db.php";

if (!$conn) {
    die("Connection failed: " . mysqli_connect_error());
}

$sql = "ALTER TABLE patients 
ADD COLUMN age VARCHAR(10) AFTER name,
ADD COLUMN sex VARCHAR(10) AFTER age,
ADD COLUMN medical_history TEXT AFTER phone_number";

if (mysqli_query($conn, $sql)) {
    echo "Table 'patients' updated successfully. Added age, sex, medical_history.";
} else {
    echo "Error updating table: " . mysqli_error($conn);
}

mysqli_close($conn);
?>
