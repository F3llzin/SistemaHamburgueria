public class Hamburguer extends ItemCardapio {
    private String pontoCarne;
    private int qtdAdicionais;

    public Hamburguer(int id, String nome, double precoBase, String pontoCarne, int qtdAdicionais) {
        super(id, nome, precoBase);
        this.pontoCarne = (pontoCarne != null && !pontoCarne.trim().isEmpty()) ? pontoCarne.trim() : "Ao ponto";
        this.qtdAdicionais = Math.max(0, qtdAdicionais);
    }

    public String getPontoCarne() {
        return pontoCarne;
    }

    public boolean setPontoCarne(String pontoCarne) {
        if (pontoCarne != null && !pontoCarne.trim().isEmpty()) {
            this.pontoCarne = pontoCarne.trim();
            return true;
        }
        return false;
    }

    public int getQtdAdicionais() {
        return qtdAdicionais;
    }

    public boolean setQtdAdicionais(int qtdAdicionais) {
        if (qtdAdicionais >= 0) {
            this.qtdAdicionais = qtdAdicionais;
            return true;
        }
        return false;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() + (qtdAdicionais * 4.0);
    }
}