<?php
ini_set('display_errors', 1);
ini_set('display_startup_errors', 1);
error_reporting(E_ALL);

header('Content-Type: application/json');

$pdo = new PDO("mysql:host=localhost;dbname=comeat;charset=utf8", "ilyass", "Pass123!");

$email = $_GET['email'] ?? '';
$mdp = $_GET['mdp'] ?? '';

$stmt = $pdo->prepare("SELECT id, pseudo, email FROM Utilisateur WHERE email = ? AND mdp = ?");
$stmt->execute([$email, $mdp]);
$user = $stmt->fetch(PDO::FETCH_ASSOC);

if ($user) {
    echo json_encode($user);
} else {
    http_response_code(401);
    echo json_encode(["error" => "Identifiants incorrects"]);
}
?>
