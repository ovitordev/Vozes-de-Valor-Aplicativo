<?php
header('Content-Type: application/json'); // Define o tipo de conteúdo como JSON
include 'conexao.php'; // Inclui o arquivo de conexão com o banco de dados

// Verifica se o método de requisição é GET
if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    // Consulta para selecionar as informações da hospedagem com inner join entre Vitima, Hospedagem e Acolhedor
    $sql = "SELECT v.CPF_vit AS 'CPF_da_Vitima',
                   v.Nome_vit AS 'Nome_da_Vitima',
                   h.id_hosp AS 'ID_da_Hospedagem',
                   h.Data_hosp AS 'Data_da_Hospedagem',
                   h.Hospedada_com_filhos AS 'Hospedada_com_Filhos',
                   h.Filhos_hospedados AS 'Numero_de_Filhos_Hospedados',
                   a.CPF_acol AS 'CPF_do_Acolhedor',
                   a.Nome_acol AS 'Nome_do_Acolhedor'
            FROM Vitima v
            INNER JOIN Hospedagem h ON v.CPF_vit = h.vit_CPFh
            INNER JOIN Acolhedor a ON h.acol_CPFh = a.CPF_acol";

    $result = mysqli_query($con, $sql);
    $hospedagens = array();

    // Verifica se a consulta retornou resultados
    if ($result) {
        // Coleta os dados de cada linha resultante
        while ($row = mysqli_fetch_assoc($result)) {
            $hospedagens[] = $row;
        }

        // Retorna os dados em formato JSON
        echo json_encode($hospedagens);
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