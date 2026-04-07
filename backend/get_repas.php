<?php
header('Content-Type: application/json');
$pdo = new PDO("mysql:host=localhost;dbname=comeat;charset=utf8", "ilyass", "Pass123!");

$id_user = isset($_GET['id_utilisateur']) ? $_GET['id_utilisateur'] : 1; 

$stmt = $pdo->prepare("
    SELECT r.id, r.date_repas, r.heure_repas, r.nb_couvert, s.libelle as specialite,
    (SELECT COUNT(*) FROM Inscription WHERE id_repas = r.id AND id_utilisateur = ?) as est_inscrit
    FROM Repas r
    INNER JOIN Specialite s ON r.id_specialite = s.id
");
$stmt->execute([$id_user]);
$repas = $stmt->fetchAll(PDO::FETCH_ASSOC);

echo json_encode($repas);
