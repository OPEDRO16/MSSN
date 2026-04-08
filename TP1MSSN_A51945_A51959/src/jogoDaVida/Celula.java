package jogoDaVida;

import processing.core.PApplet;

public class Celula {
    private int linha,coluna,estado;
    private Celula[] vizinhos;
    private AutomatoCelular ac;

    public Celula(AutomatoCelular ac,int linha, int coluna) {
        this.ac = ac;
        this.linha = linha;
        this.coluna = coluna;
        this.estado = 0;
        this.vizinhos = null;
    }

    public void setVizinhos(Celula[] vizinhos) {
        this.vizinhos = vizinhos;
    }

    public Celula[] getVizinhos() {
        return vizinhos;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getEstado() {
        return estado;
    }

    public void display(PApplet p){
        p.fill(ac.getCoresEstado()[estado]);
        p.rect(coluna*ac.getLarguraCelula(),linha*ac.getAlturaCelula(),ac.getLarguraCelula(),ac.getAlturaCelula());
    }
}
