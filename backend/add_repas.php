<?php
header('Content-Type: application/json');
ini_set('display_errors', 1); 

$pdo = new PDO("mysql:host=localhost;dbname=comeat;charset=utf8", "ilyass", "Pass123!");

$date = $_POST['date_repas'];
$heure = $_POST['heure_repas'];
$couverts = $_POST['nb_couvert'];
$id_spec = $_POST['id_specialite'];

$stmt = $pdo->prepare("INSERT INTO Repas (date_repas, heure_repas, nb_couvert, id_specialite) VALUES (?, ?, ?, ?)");

if ($stmt->execute([$date, $heure, $couverts, $id_spec])) {
    echo json_encode(["status" => "success"]);
} else {
    echo json_encode(["status" => "error", "info" => $pdo->errorInfo()]);
}
?>
