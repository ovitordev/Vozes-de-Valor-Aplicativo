<?php
require('conexao.php');

$Nome_vit = $_POST["Nome_vit"];
$Nome_social_vit = $_POST["Nome_social_vit"] === 'null' ? null : $_POST["Nome_social_vit"];
$Genero_vit = $_POST["Genero_vit"];
$CPF_vit = $_POST["CPF_vit"];
$Senha_vit = $_POST["Senha_vit"];
$Data_nasc_vit = $_POST["Data_nasc_vit"];
$Email_vit = $_POST["Email_vit"];
$Tel_vit = $_POST["Tel_vit"];
$Tel_emerg1_vit = $_POST["Tel_emerg1_vit"] === 'null' ? null : $_POST["Tel_emerg1_vit"];
$Tel_emerg2_vit = $_POST["Tel_emerg2_vit"] === 'null' ? null : $_POST["Tel_emerg2_vit"];
$Rua_vit = $_POST["Rua_vit"];
$Numero_vit = $_POST["Numero_vit"];
$Complemento_vit = $_POST["Complemento_vit"] === 'null' ? null : $_POST["Complemento_vit"];
$CEP_vit = $_POST["CEP_vit"];
$Bairro_vit = $_POST["Bairro_vit"];
$Filhos_vit = $_POST["Filhos_vit"];
$Renda_desc_vit = $_POST["Renda_desc_vit"] === 'null' ? null : $_POST["Renda_desc_vit"];

// Verifica se o CPF já existe
$checkCPF = "SELECT * FROM Vitima WHERE CPF_vit = '$CPF_vit'";
$result = mysqli_query($con, $checkCPF);
if (mysqli_num_rows($result) > 0) {
    echo "O CPF já está cadastrado.";
    exit();
}

// Verifica se o Email já existe
$checkEmail = "SELECT * FROM Vitima WHERE Email_vit = '$Email_vit'";
$result = mysqli_query($con, $checkEmail);
if (mysqli_num_rows($result) > 0) {
    echo "O Email já está cadastrado.";
    exit();
}

// Verifica se o Tel_vit já existe
$checkTel = "SELECT * FROM Vitima WHERE Tel_vit = '$Tel_vit'";
$result = mysqli_query($con, $checkTel);
if (mysqli_num_rows($result) > 0) {
    echo "O Telefone já está cadastrado.";
    exit();
}

// Verifica se o Tel_emerg1_vit já existe
$checkTelEmerg1 = "SELECT * FROM Vitima WHERE Tel_emerg1_vit = '$Tel_emerg1_vit'";
$result = mysqli_query($con, $checkTelEmerg1);
if (mysqli_num_rows($result) > 0) {
    echo "O Telefone de Emergência 1 já está cadastrado.";
    exit();
}

// Verifica se o Tel_emerg2_vit já existe
$checkTelEmerg2 = "SELECT * FROM Vitima WHERE Tel_emerg2_vit = '$Tel_emerg2_vit'";
$result = mysqli_query($con, $checkTelEmerg2);
if (mysqli_num_rows($result) > 0) {
    echo "O Telefone de Emergência 2 já está cadastrado.";
    exit();
}

$sql = "INSERT INTO Vitima (Nome_vit, Nome_social_vit, Genero_vit, CPF_vit, Senha_vit, Data_nasc_vit,
 Email_vit, Tel_vit, Tel_emerg1_vit, Tel_emerg2_vit, Rua_vit, Numero_vit, Complemento_vit, CEP_vit,
  Bairro_vit, Filhos_vit, Renda_desc_vit)
 VALUES ('$Nome_vit', " . ($Nome_social_vit ? "'$Nome_social_vit'" : "NULL") . ", '$Genero_vit', '$CPF_vit', '$Senha_vit', '$Data_nasc_vit',
  '$Email_vit', '$Tel_vit', " . ($Tel_emerg1_vit ? "'$Tel_emerg1_vit'" : "NULL") . ", " . ($Tel_emerg2_vit ? "'$Tel_emerg2_vit'" : "NULL") . ",
  '$Rua_vit', '$Numero_vit', " . ($Complemento_vit ? "'$Complemento_vit'" : "NULL") . ", '$CEP_vit', '$Bairro_vit', '$Filhos_vit', " . ($Renda_desc_vit ? "'$Renda_desc_vit'" : "NULL") . ")";

  if (mysqli_query($con, $sql)) {
    echo json_encode(array("status" => "Incluido com sucesso", "Nome_vit" => $Nome_vit, "Email_vit" => $Email_vit, "CPF_vit" => $CPF_vit, "Tel_vit" => $Tel_vit));
} else {
    // Exibe a mensagem de erro se a inserção falhar
    echo json_encode(array("erro" => "Erro: " . mysqli_error($con)));
}

mysqli_close($con);
?>