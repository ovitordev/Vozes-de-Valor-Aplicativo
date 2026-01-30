package Cadastro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAO {

    private Connection con = null;

    private static Connection conecta() {
        String driver = "com.mysql.cj.jdbc.Driver";
        String URL = "jdbc:mysql://localhost:3306/VDV";
        String user = "root";
        String password = "root";

        Connection con = null;
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(URL, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    public DAO() {

    }

    public List<String[]> consReq(String tipo) throws Exception {
        String sql = "select * from Requisicoes where tipo_req = ? and status_req != 'Aprovada'";
        List<String[]> requisicoes = new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            con = conecta();
            stmt = con.prepareStatement(sql);
            stmt.setString(1, tipo);
            rs = stmt.executeQuery();

            while (rs.next()) {
                String id = String.valueOf(rs.getInt("Id_req"));
                String vitCPF = rs.getString("vit_CPFr");
                String desc = rs.getString("desc_req");
                String status = rs.getString("status_req");

                // Adiciona cada linha como um array de String na lista
                requisicoes.add(new String[]{id, vitCPF, tipo, desc, status});
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Erro ao carregar dados.");
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (stmt != null) {
                stmt.close();
            }
            if (con != null) {
                con.close();
            }
        }

        return requisicoes;
    }

    public void aceitarAcolhimento(int id_req, String cpfv, String cpfa, String data_hosp, int vitcomfilhos, int vitfilhos) throws Exception {
        String sql1 = "update requisicoes set status_req = 'Aprovada' where Id_req = ?";
        String sql2 = "insert into hospedagem (Data_hosp, Hospedada_com_filhos, Filhos_hospedados, vit_CPFh, acol_CPFh) values ('" + data_hosp + "', ?, ?, ?, ?)";
        PreparedStatement stmt1 = null;
        PreparedStatement stmt2 = null;
        try {
            con = conecta();

            stmt1 = con.prepareStatement(sql1);
            stmt2 = con.prepareStatement(sql2);

            stmt1.setInt(1, id_req);
            stmt2.setInt(1, vitcomfilhos);
            stmt2.setInt(2, vitfilhos);
            stmt2.setString(3, cpfv);
            stmt2.setString(4, cpfa);

            stmt1.executeUpdate();
            stmt2.executeUpdate();

            stmt1.close();
            stmt2.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Erro ao aceitar requisição");
        }
    }

    public String[] consVit(String CPF_vit) throws Exception {
        String sql = "select * from Vitima where CPF_vit = " + CPF_vit, cpf = null, nome_vit = null, data_nasc_vit = null, Email_vit = null, Tel_vit1 = null, Tel_vit2 = null, Tel_vit3 = null, CEP_vit = null, Num_vit = null, Comp_vit = null, Filhos_vit = null, Renda_vit = null;

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            con = conecta();

            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                cpf = (rs.getString("CPF_vit"));
                nome_vit = (rs.getString("Nome_vit"));
                data_nasc_vit = (rs.getString("Data_nasc_vit"));
                Email_vit = (rs.getString("Email_vit"));
                Tel_vit1 = (rs.getString("Tel_vit"));
                Tel_vit2 = (rs.getString("Tel_emerg1_vit"));
                Tel_vit3 = (rs.getString("Tel_emerg2_vit"));
                Num_vit = (rs.getString("Numero_vit"));
                Comp_vit = (rs.getString("Complemento_vit"));
                CEP_vit = (rs.getString("CEP_vit"));
                Filhos_vit = (rs.getString("Filhos_vit"));
                Renda_vit = (rs.getString("Renda_desc_vit"));
            }
            rs.close();
            stmt.close();
            con.close();

            if (cpf == null) {
                throw new Exception("Usuário vítima não encontrada no sistema.\\nVerifique se o CPF e senha estão corretos.");
            }

            String vit[] = {nome_vit, data_nasc_vit, Email_vit, Tel_vit1, Tel_vit2, Tel_vit3, CEP_vit, Num_vit, Comp_vit, Filhos_vit, Renda_vit};
            return vit;
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Erro ao encontrar a vítima no sistema.");
        }
    }

    // Função para verificar se o campo está vazio e retornar NULL se estiver
    public String checkEmptyString(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value;
    }

// Exemplo de uso ao preparar dados para inserção
    public void inserirVitima(String[] dados) throws Exception {
        String sql = "INSERT INTO Vitima (CPF_vit, Nome_vit, Nome_social_vit, Genero_vit, Data_nasc_vit, Email_vit, Tel_vit, "
                + "Tel_emerg1_vit, Tel_emerg2_vit, Senha_vit, Rua_vit, Numero_vit, Complemento_vit, CEP_vit, Bairro_vit, "
                + "Filhos_vit, Renda_desc_vit) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = null;
        try {
            con = conecta();
            stmt = con.prepareStatement(sql);

            // Usando a função para substituir valores vazios por NULL
            stmt.setString(1, checkEmptyString(dados[0])); // CPF_vit
            stmt.setString(2, checkEmptyString(dados[1])); // Nome_vit
            stmt.setString(3, checkEmptyString(dados[2])); // Nome_social_vit
            stmt.setString(4, checkEmptyString(dados[3])); // Genero_vit
            stmt.setString(5, checkEmptyString(dados[4])); // Data_nasc_vit
            stmt.setString(6, checkEmptyString(dados[5])); // Email_vit
            stmt.setString(7, checkEmptyString(dados[6])); // Tel_vit
            stmt.setString(8, checkEmptyString(dados[7])); // Tel_emerg1_vit
            stmt.setString(9, checkEmptyString(dados[8])); // Tel_emerg2_vit
            stmt.setString(10, checkEmptyString(dados[9])); // Senha_vit
            stmt.setString(11, checkEmptyString(dados[10])); // Rua_vit
            stmt.setString(12, checkEmptyString(dados[11])); // Numero_vit
            stmt.setString(13, checkEmptyString(dados[12])); // Complemento_vit
            stmt.setString(14, checkEmptyString(dados[13])); // CEP_vit
            stmt.setString(15, checkEmptyString(dados[14])); // Bairro_vit
            stmt.setString(16, checkEmptyString(dados[15])); // Filhos_vit
            stmt.setString(17, checkEmptyString(dados[16])); // Renda_desc_vit

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Erro ao inserir dados da vítima.");
        } finally {
            if (stmt != null) {
                stmt.close();
            }
            if (con != null) {
                con.close();
            }
        }
    }

    public String[] consAcol(String CPF_acol) throws Exception {
        String sql = "select * from Acolhedor where CPF_acol = " + CPF_acol, cpf = null, nome_acol = null, genero_acol = null, data_nasc_acol = null, Email_acol = null, Tel_acol1 = null, Tel_acol2 = null, Tel_acol3 = null, CEP_acol = null, Num_acol = null, Comp_acol = null, Filhos_acol = null, mora_filhos_acol = null, Renda_acol = null, Situacao_aux_acol = null, Meses_acolh_acol = null;

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            con = conecta();

            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                cpf = (rs.getString("CPF_acol"));
                nome_acol = (rs.getString("Nome_acol"));
                genero_acol = (rs.getString("Genero_acol"));
                data_nasc_acol = (rs.getString("Data_nasc_acol"));
                Email_acol = (rs.getString("Email_acol"));
                Tel_acol1 = (rs.getString("Tel_acol"));
                Tel_acol2 = (rs.getString("Tel_emerg1_acol"));
                Tel_acol3 = (rs.getString("Tel_emerg2_acol"));
                Num_acol = (rs.getString("Numero_acol"));
                Comp_acol = (rs.getString("Complemento_acol"));
                CEP_acol = (rs.getString("CEP_acol"));
                Filhos_acol = (rs.getString("Filhos_acol"));
                Renda_acol = (rs.getString("Renda_desc_acol"));
                mora_filhos_acol = (rs.getString("Mora_com_filhos"));
                Situacao_aux_acol = (rs.getString("Situacao_auxilio_acol"));
                Meses_acolh_acol = (rs.getString("Meses_acolhimento_acol"));
            }
            rs.close();
            stmt.close();
            con.close();

            if (cpf == null) {
                throw new Exception("Usuário acolhedor não encontrada no sistema.\\nVerifique se o CPF e senha estão corretos.");
            }

            String acol[] = {nome_acol, genero_acol, data_nasc_acol, Email_acol, Tel_acol1, Tel_acol2, Tel_acol3, CEP_acol, Num_acol, Comp_acol, Filhos_acol, mora_filhos_acol, Renda_acol, Situacao_aux_acol, Meses_acolh_acol};
            return acol;
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Erro ao encontrar a vítima no sistema.");
        }
    }
}
