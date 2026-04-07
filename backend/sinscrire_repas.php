<?php
header('Content-Type: application/json');
try {
    $pdo = new PDO("mysql:host=localhost;dbname=comeat;charset=utf8", "ilyass", "Pass123!");
    
    $id_user = $_POST['id_utilisateur'];
    $id_repas = $_POST['id_repas'];

    $stmt = $pdo->prepare("INSERT INTO Inscription (id_utilisateur, id_repas) VALUES (?, ?)");
    
    if ($stmt->execute([$id_user, $id_repas])) {
        echo json_encode(["status" => "success", "message" => "Inscription validée"]);
    }
} catch (PDOException $e) {
    if ($e->getCode() == 23000) {
        echo json_encode(["status" => "error", "message" => "Vous êtes déjà inscrit à ce repas"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Erreur : " . $e->getMessage()]);
    }
}
?>
