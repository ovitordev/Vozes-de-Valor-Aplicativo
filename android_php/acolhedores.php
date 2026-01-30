<?php
header('Content-Type: application/json'); // Define o tipo de conteúdo como JSON
include 'conexao.php'; // Inclui o arquivo de conexão com o banco de dados

// Verifica se o método de requisição é GET
if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    // Consulta para selecionar as informações do acolhedor
    $sql = "SELECT CPF_acol, Nome_acol, Rua_acol, Numero_acol, Bairro_acol, CEP_acol,
            Complemento_acol, Regiao_acol, Meses_acolhimento_acol FROM Acolhedor";

    $result = mysqli_query($con, $sql);
    $acolhedores = array();

    // Verifica se a consulta retornou resultados
    if ($result) {
        // Coleta os dados de cada acolhedor
        while ($row = mysqli_fetch_assoc($result)) {
            $acolhedores[] = $row;
        }
        
        // Retorna os dados em formato JSON
        echo json_encode($acolhedores);
    } else {
        // Se a consulta falhar, retorna um erro
        echo json_encode(array("erro" => "Erro: " . mysqli_error($con)));
    }
} else {
    // Se o método não for suportado, retorna um erro
    echo json_encode(array("erro" => "Método não suportado"));
}

// Fecha a conexão com o banco de dados
mysqli_close($con);
?>