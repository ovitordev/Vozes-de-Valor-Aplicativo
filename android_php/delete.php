<?php
require('conexao.php');

// Obtém e sanitiza o CPF do usuário
$cpf = mysqli_real_escape_string($con, $_POST['cpf']);

// Verifica se o CPF foi fornecido
if (empty($cpf)) {
    echo json_encode(array("erro" => "CPF não fornecido."));
    exit();
}

// Query para excluir o usuário com base no CPF
$sql = "DELETE FROM Vitima WHERE CPF_vit = ?";
$stmt = mysqli_prepare($con, $sql);
mysqli_stmt_bind_param($stmt, "s", $cpf);

// Executa a query e verifica o resultado
if (mysqli_stmt_execute($stmt)) {
    echo json_encode(array("mensagem" => "Usuário excluído com sucesso."));
} else {
    echo json_encode(array("erro" => "Erro ao excluir usuário."));
}

// Fecha a conexão
mysqli_stmt_close($stmt);
mysqli_close($con);
?>
