<?php
header('Content-Type: application/json');
$pdo = new PDO("mysql:host=localhost;dbname=comeat;charset=utf8", "ilyass", "Pass123!");

$id_user = $_GET['id_utilisateur'];

$stmt = $pdo->prepare("
    SELECT r.*, s.libelle as specialite 
    FROM Repas r
    INNER JOIN Inscription i ON r.id = i.id_repas
    INNER JOIN Specialite s ON r.id_specialite = s.id
    WHERE i.id_utilisateur = ?
    ORDER BY r.date_repas ASC
");
$stmt->execute([$id_user]);
echo json_encode($stmt->fetchAll(PDO::FETCH_ASSOC));
?>
