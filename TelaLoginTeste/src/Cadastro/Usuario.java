package Cadastro;

public class Usuario {

    private String id_usuario;
    private String senha;
    private String email;

    public Usuario(String id_usuario, String senha, String email) {
        setId_usuario(id_usuario);
        setSenha(senha);
        setEmail(email);
    }

    public String getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(String id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}
