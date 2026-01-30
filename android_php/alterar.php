<?php
require('conexao.php');

// Obter os dados do formulário
$cpf = $_POST['cpf'];
$novoNomeSocial = $_POST['novoNomeSocial']; 
$novaSenha = $_POST['novaSenha'];
$novoEmail = $_POST['novoEmail'];
$novoTelefone = $_POST['novoTelefone'];

// Preparar e vincular
$stmt = $con->prepare("UPDATE Vitima SET Nome_social_vit=?, Senha_vit=?, Email_vit=?, Tel_vit=? WHERE CPF_vit=?");
$stmt->bind_param("ssssi", $novoNomeSocial, $novaSenha, $novoEmail, $novoTelefone, $cpf);

// Executar a consulta
if ($stmt->execute()) {
    echo "Registro atualizado com sucesso!";
} else {
    echo "Erro ao atualizar o registro: " . $stmt->error;
}

// Fechar a conexão
$stmt->close();
$con->close();
?>