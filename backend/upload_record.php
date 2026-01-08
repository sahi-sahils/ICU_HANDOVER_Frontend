<?php
include "db.php";

// backend/uploads/ folder
$target_dir = "uploads/";
if (!file_exists($target_dir)) {
    mkdir($target_dir, 0777, true);
}

$response = array();

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $patient_id = $_POST['patient_id'] ?? '';
    
    if (isset($_FILES['file']) && !empty($patient_id)) {
        $file_name = basename($_FILES["file"]["name"]);
        // Unique name to prevent overwrite
        $target_file = $target_dir . time() . "_" . $file_name;
        
        if (move_uploaded_file($_FILES["file"]["tmp_name"], $target_file)) {
            // Save to DB
            $sql = "INSERT INTO patient_records (patient_id, file_path) VALUES (?, ?)";
            $stmt = mysqli_prepare($conn, $sql);
            mysqli_stmt_bind_param($stmt, "ss", $patient_id, $target_file);
            
            if (mysqli_stmt_execute($stmt)) {
                $response['status'] = 'success';
                $response['message'] = 'File uploaded successfully';
                $response['file_path'] = $target_file;
            } else {
                $response['status'] = 'error';
                $response['message'] = 'Database error: ' . mysqli_error($conn);
            }
        } else {
            $response['status'] = 'error';
            $response['message'] = 'Error uploading file';
        }
    } else {
        $response['status'] = 'error';
        $response['message'] = 'Missing file or patient_id';
    }
} else {
    $response['status'] = 'error';
    $response['message'] = 'Invalid request method';
}

echo json_encode($response);
?>
