<?php
header('Content-Type: application/json'); // Define o tipo de conteúdo como JSON
include 'conexao.php'; // Inclui o arquivo de conexão com o banco de dados

// Verifica se o método de requisição é GET
if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    // Consulta para selecionar todas as informações da tabela Requisicoes
    $sql = "SELECT * FROM Requisicoes";

    $result = mysqli_query($con, $sql);
    $requisicoes = array();

    // Verifica se a consulta retornou resultados
    if ($result) {
        // Coleta os dados de cada linha resultante
        while ($row = mysqli_fetch_assoc($result)) {
            $requisicoes[] = $row;
        }

        // Retorna os dados em formato JSON
        echo json_encode($requisicoes);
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