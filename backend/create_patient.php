<?php
include "db.php";

$data = json_decode(file_get_contents("php://input"), true);

if (!$data) {
    echo json_encode([
        "status" => "error",
        "message" => "No data received"
    ]);
    exit;
}

// Get values (ONLY existing columns)
$patient_id = $data['patient_id'] ?? '';
$name = $data['name'] ?? '';
$address = $data['address'] ?? '';
$phone_number = $data['phone_number'] ?? '';
$image_url = $data['image_url'] ?? null;

// Auto-generate patient_id if empty
if (empty($patient_id)) {
    $patient_id = "P" . rand(1000, 9999);
}

// Insert query (NO age, sex, medical_history) - Matches User provided code
$query = "INSERT INTO patients 
          (patient_id, name, address, phone_number, image_url)
          VALUES (?, ?, ?, ?, ?)";

$stmt = mysqli_prepare($conn, $query);

if ($stmt) {
    mysqli_stmt_bind_param(
        $stmt,
        "sssss",
        $patient_id,
        $name,
        $address,
        $phone_number,
        $image_url
    );

    if (mysqli_stmt_execute($stmt)) {
        echo json_encode([
            "status" => "success",
            "patient_id" => $patient_id,
            "name" => $name,
            "address" => $address,
            "phone_number" => $phone_number,
            "image_url" => $image_url,
            // [Inject] Return input values for missing columns to keep Android App happy
            "age" => $data['age'] ?? "N/A",
            "sex" => $data['sex'] ?? "N/A",
            "medical_history" => $data['medical_history'] ?? ""
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => mysqli_error($conn)
        ]);
    }

    mysqli_stmt_close($stmt);
} else {
    echo json_encode([
        "status" => "error",
        "message" => mysqli_error($conn)
    ]);
}
?>
