package jogoDaVida;

import processing.core.PApplet;

import java.util.Random;

public class AutomatoCelular {
    private int numLinhas,numColunas,numEstados,raioVizinhos, larguraCelula, alturaCelula;
    private Celula[][] celulas;
    private int[] cores;
    private int probabilidade;


    public AutomatoCelular(PApplet p, int numLinhas , int numColunas , int numEstados , int raioVizinhos, int probabilidade){
        this.numLinhas = numLinhas;
        this.numColunas = numColunas;
        this.numEstados = numEstados;
        this.raioVizinhos = raioVizinhos;
        this.probabilidade = probabilidade;
        celulas = new Celula[numLinhas][numColunas];
        cores = new int[numEstados];
        larguraCelula = p.width/numColunas;
        alturaCelula = p.height/numLinhas;
        criarCelulas();
        setCoresEstado(p);
    }

    public void updateCelulas(PApplet p){

        int[][] novosEstados = new int[numLinhas][numColunas];

        for (int i = 0; i < numLinhas; i++){
            for (int j = 0; j < numColunas; j++){
                Celula cell = celulas[i][j];
                int nVizinhos = nVizinhosVivos(cell);

                if (cell.getEstado() == 1) {
                    if (nVizinhos < 2) {
                        novosEstados[i][j] = 2; //isolamento
                    } else if (nVizinhos > 3){
                        novosEstados[i][j] = 3; //superpopulação
                    } else {
                        novosEstados[i][j] = 1;
                    }
                } else {
                    if (nVizinhos == 3) {
                        novosEstados[i][j] = 1;

                    } else {
                        novosEstados[i][j] = 0;
                    }
                }
            }
        }

        for (int i = 0; i < numLinhas; i++) {
            for (int j = 0; j < numColunas; j++) {
                celulas[i][j].setEstado(novosEstados[i][j]);
            }
        }

    }

    private int nVizinhosVivos(Celula cell){

        Celula[] vizinhos = cell.getVizinhos();
        int contador = 0;

        for (int i = 0; i < vizinhos.length; i++){

            if (vizinhos[i] != cell && vizinhos[i].getEstado() == 1) //pq conta a própria célula como vizinha
                contador++;

        }

        return contador;

    }

    private void criarCelulas(){
        for (int i = 0; i < numLinhas; i++) {
            for (int j = 0; j < numColunas; j++) {
                celulas[i][j] = new Celula(this,i,j);
            }
        }
        setVizinhosMoore();
    }

    public void setCoresEstado(PApplet p){
        /*for (int i = 0; i < numEstados; i++) {
            cores[i] = p.color(p.random(255), p.random(255), p.random(255));
        }*/
        cores[0] = p.color(50);
        cores[1] = p.color(0, 100, 50);
        cores[2] = p.color(107,63,160);
        cores[3] = p.color(255,255,0);
    }

    public int[] getCoresEstado(){
        return cores;
    }

    public void inicRandom(){
        for (int i = 0; i < numLinhas; i++) {

            for (int j = 0; j < numColunas; j++) {
                //celulas[i][j].setEstado((int)(numEstados*Math.random()));
                celulas[i][j].setEstado(calcularProbabilidade());
            }
        }
        //placeGlider(celulas, 15, 15);
    }

    private void placeGlider(Celula[][] celulas, int i, int j) {

        //padrão do glider
        celulas[i][j + 1].setEstado(1);
        celulas[i + 1][j + 2].setEstado(1);
        celulas[i + 2][j].setEstado(1);
        celulas[i + 2][j + 1].setEstado(1);
        celulas[i + 2][j + 2].setEstado(1);
    }

    private int calcularProbabilidade(){

        Random rdm = new Random();

        if (rdm.nextInt(100) < probabilidade)
            return 0;
        else
            return 1;

    }

    public Celula pixel2Celula(int x, int y){
        int linha = y/alturaCelula;
        int coluna = x/alturaCelula;
        if(linha >= numLinhas){
            linha = numLinhas-1;
        }
        if(coluna >= numColunas){
            coluna = numColunas-1;
        }
        return celulas[linha][coluna];
    }

    private void setVizinhosMoore(){
        int numVizinhos = (2*raioVizinhos+1)*(2*raioVizinhos+1);
        for (int i = 0; i < numLinhas; i++) {
            for (int j = 0; j < numColunas; j++) {
                Celula[] vizinho = new Celula[numVizinhos];
                int n = 0;
                for (int ii = -raioVizinhos; ii <= raioVizinhos; ii++) {
                    int linha = (i + ii + numLinhas) % numLinhas;
                    for (int jj = -raioVizinhos; jj <= raioVizinhos; jj++) {
                        int coluna = (j + jj + numColunas) % numColunas;
                        vizinho[n++] = celulas[linha][coluna];

                    }
                }
                celulas[i][j].setVizinhos(vizinho);
            }
        }
    }

    public int getLarguraCelula(){
        return larguraCelula;
    }

    public int getAlturaCelula(){
        return alturaCelula;
    }

    public void display(PApplet p){
        for (int i = 0; i < numLinhas; i++) {
            for (int j = 0; j < numColunas; j++) {
                celulas[i][j].display(p);
            }
        }
    }
}
