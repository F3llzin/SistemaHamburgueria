public class Cliente {
    private int id;
    private String nome;
    private String telefone;
    private String endereco;

    public Cliente(int id, String nome, String telefone, String endereco) {
        this.id = id;
        this.nome = (nome != null && !nome.trim().isEmpty()) ? nome.trim() : "Cliente";
        this.telefone = (telefone != null && !telefone.trim().isEmpty()) ? telefone.trim() : "Não informado";
        this.endereco = endereco != null ? endereco.trim() : "";
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
            return true;
        }
        return false;
    }

    public String getTelefone() {
        return telefone;
    }

    public boolean setTelefone(String telefone) {
        if (telefone != null && !telefone.trim().isEmpty()) {
            this.telefone = telefone.trim();
            return true;
        }
        return false;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco != null ? endereco.trim() : "";
    }
}