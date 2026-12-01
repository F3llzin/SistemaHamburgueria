public class Bebida extends ItemCardapio {
    private int volumeMl;
    private boolean gelada;

    public Bebida(int id, String nome, double precoBase, int volumeMl, boolean gelada) {
        super(id, nome, precoBase);
        this.volumeMl = volumeMl > 0 ? volumeMl : 350;
        this.gelada = gelada;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public boolean setVolumeMl(int volumeMl) {
        if (volumeMl > 0) {
            this.volumeMl = volumeMl;
            return true;
        }
        return false;
    }

    public boolean isGelada() {
        return gelada;
    }

    public void setGelada(boolean gelada) {
        this.gelada = gelada;
    }

    @Override
    public double calcularPrecoFinal() {
        if (volumeMl > 350) {
            return getPrecoBase() + 3.0;
        }
        return getPrecoBase();
    }
}