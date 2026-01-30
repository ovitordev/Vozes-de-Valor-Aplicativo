package Cadastro;

import java.util.ArrayList;

public class Arraylist {

    private static final ArrayList<Usuario> lista = new ArrayList<>();

    public ArrayList<Usuario> getlista() {
        return lista;
    }

    public void Criar(Usuario usuario) throws Exception{
        if(CheckUser(usuario)){
            getlista().add(usuario);
        }else{
            throw new Exception("Id de usuário ou email já existentes.");
        }
    }

    public boolean CheckUser(Usuario usuario) {
        String nome = usuario.getId_usuario(), email = usuario.getEmail();
        for (int i = 0; i < this.getlista().size(); i++) {
            if(this.getlista().get(i).getId_usuario().equalsIgnoreCase(nome.toUpperCase()) || this.getlista().get(i).getEmail().equalsIgnoreCase(email.toUpperCase())){
                return false;
            }
        }
        return true;
    }

    public Usuario Ler(String nome) {
        for (int i = 0; i < this.getlista().size(); i++) {
            if (this.getlista().get(i).getId_usuario().equals(nome)) {
                Usuario usuario = this.getlista().get(i);
                return usuario;
            }
        }
        return null;
    }

    public boolean login(String nome, String senha) {
        for (int i = 0; i < this.getlista().size(); i++) {
            if (this.getlista().get(i).getId_usuario().equals(nome) && this.getlista().get(i).getSenha().equals(senha)) {
                return true;
            }
        }
        return false;
    }

    public void mudarsenha(String email, String senha) throws Exception {
        for (int i = 0; i < this.getlista().size(); i++) {
            if (this.getlista().get(i).getEmail().equals(email)) {
                this.getlista().get(i).setSenha(senha);
            } else {
                throw new Exception("Email não encontrado");
            }
        }
    }
}
