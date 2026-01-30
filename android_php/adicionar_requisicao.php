<?php
include 'conexao.php'; // Inclua seu arquivo de conexão ao banco de dados

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    // Novos dados recebidos da requisição POST
    $vitCpf = $_POST['vitCpf'];            // CPF da vítima
    $tipoReq = $_POST['tipo_req'];          // Tipo de requisição
    $descReq = $_POST['acolCpf'];           // Descrição da requisição (CPF do acolhedor)
    $statusReq = $_POST['status_req'];      // Status da requisição
    $mensReq = $_POST['mens_req'] = null;          // Mensagem da requisição

    // Query para inserir na tabela Requisicoes
    $sql = "INSERT INTO Requisicoes (vit_CPFr, tipo_req, desc_req, status_req, mens_req) 
            VALUES (?, ?, ?, ?, ?)";
    $stmt = $con->prepare($sql);
    $stmt->bind_param("sssss", $vitCpf, $tipoReq, $descReq, $statusReq, $mensReq);

    if ($stmt->execute()) {
        echo json_encode(['success' => true, 'message' => 'Requisição adicionada com sucesso']);
    } else {
        echo json_encode(['success' => false, 'error' => $stmt->error]);
    }

    $stmt->close();
    mysqli_close($con); // Fecha a conexão com o banco de dados
}
?>
