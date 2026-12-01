public abstract class ItemCardapio {
    private int id;
    private String nome;
    private double precoBase;
    private boolean disponivel;

    public ItemCardapio(int id, String nome, double precoBase) {
        this.id = id;
        this.nome = (nome != null && !nome.trim().isEmpty()) ? nome.trim() : "Item sem nome";
        this.precoBase = precoBase > 0 ? precoBase : 1.0;
        this.disponivel = true;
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

    public double getPrecoBase() {
        return precoBase;
    }

    public boolean setPrecoBase(double precoBase) {
        if (precoBase > 0) {
            this.precoBase = precoBase;
            return true;
        }
        return false;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void alternarDisponibilidade() {
        this.disponivel = !this.disponivel;
    }

    public abstract double calcularPrecoFinal();
}