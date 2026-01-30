<?php
include 'conexao.php'; // Inclua o arquivo de conexão ao banco de dados

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    // Recebe os dados do aplicativo
    $dataHospedagem = date("Y-m-d"); // Data de hoje
    $cpfVitima = $_POST['cpfUsuario']; // CPF da vítima do SharedPreferences
    $acolhedorSelecionado = $_POST['acolhedor']; // CPF do acolhedor selecionado
    $hospedadaComFilhos = $_POST['hospedadaComFilhos']; // Hospedada com filhos (boolean)
    $filhosHospedados = $_POST['filhosHospedados']; // Número de filhos hospedados

    // Insere os dados na tabela de Hospedagem
    $query = "INSERT INTO Hospedagem (vit_CPFh, acol_CPFh, Data_hosp, Hospedada_com_filhos, Filhos_hospedados) 
              VALUES ('$cpfVitima', '$acolhedorSelecionado', '$dataHospedagem', '$hospedadaComFilhos',
              '$filhosHospedados')";
    
    if (mysqli_query($con, $query)) {
        echo "Hospedagem adicionada com sucesso";
    } else {
        echo "Erro ao adicionar hospedagem: " . mysqli_error($con);
    }

    mysqli_close($con); // Fecha a conexão com o banco de dados
}
?>