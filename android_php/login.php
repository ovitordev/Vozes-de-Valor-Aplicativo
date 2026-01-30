<?php
require('conexao.php');

// Captura e sanitiza os dados de entrada
$cpfL = mysqli_real_escape_string($con, $_POST["cpfL"]);
$senhaL = mysqli_real_escape_string($con, $_POST["senhaL"]);

// Consulta para verificar se o CPF e a senha correspondem a um usuário existente
$sql = "SELECT Nome_vit, Nome_social_vit, Email_vit, CPF_vit, Tel_vit, Senha_vit FROM Vitima WHERE CPF_vit='$cpfL' AND Senha_vit='$senhaL'";
$resultado = mysqli_query($con, $sql);

// Verifica se há resultados
if (mysqli_num_rows($resultado) > 0) {
    $linha = mysqli_fetch_assoc($resultado);
    $Nome_vit = $linha["Nome_vit"];
    $Nome_social_vit = $linha["Nome_social_vit"];
    $Email_vit = $linha["Email_vit"];
    $CPF_vit = $linha["CPF_vit"];
    $Tel_vit = $linha["Tel_vit"];
    $Senha_vit = $linha["Senha_vit"];

    // Retorna o nome, e-mail, CPF e telefone como JSON
    $response = array(
        "Nome_vit" => $Nome_vit, 
        "Nome_social_vit" => $Nome_social_vit,
        "Email_vit" => $Email_vit,
        "CPF_vit" => $CPF_vit,
        "Tel_vit" => $Tel_vit,
        "Senha_vit" => $Senha_vit
    );
    echo json_encode($response);
} else {
    // Retorna um erro se o usuário não for encontrado
    echo json_encode(array("erro" => "Usuário não encontrado ou senha incorreta"));
}

// Fecha a conexão com o banco de dados
mysqli_close($con);
?>