<?php
include "db.php";

// Check connection
if (!$conn) {
    echo json_encode(["status" => "error", "message" => "Database connection failed"]);
    exit;
}

$sql = "SELECT * FROM patients";
$result = mysqli_query($conn, $sql);

if ($result) {
    $patients = array();
    while($row = mysqli_fetch_assoc($result)) {
        $patients[] = $row;
    }
    echo json_encode($patients);
} else {
    echo json_encode(["status" => "error", "message" => "Error fetching patients: " . mysqli_error($conn)]);
}
?>
