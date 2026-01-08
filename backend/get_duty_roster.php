<?php
include "db.php";

$date = isset($_GET['date']) ? $_GET['date'] : '';

if (empty($date)) {
    echo json_encode(["status" => "error", "message" => "Date is required"]);
    exit;
}

$sql = "SELECT staff_name, role, shift FROM duty_roster WHERE roster_date = ?";
$stmt = mysqli_prepare($conn, $sql);
mysqli_stmt_bind_param($stmt, "s", $date);
mysqli_stmt_execute($stmt);
$result = mysqli_stmt_get_result($stmt);

$roster = [];
while ($row = mysqli_fetch_assoc($result)) {
    $roster[] = $row;
}

echo json_encode([
    "status" => "success",
    "date" => $date,
    "roster" => $roster
]);
?>
