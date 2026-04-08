package jogoDaVida;

import processing.core.PApplet;
import setup.IProcessingApp;

public class TesteTA implements IProcessingApp {

    private int numLinhas = 40;
    private int numColunas = 40;
    private int numEstados = 4;
    private int raioVizinhos = 1;
    private AutomatoCelular ac;
    private int delayTime = 500; //ms
    private int probabidadeDeEstarMorta = 80; //de 0 a 100

    @Override
    public void setup(PApplet p) {
        ac = new AutomatoCelular(p,numLinhas,numColunas,numEstados,raioVizinhos, probabidadeDeEstarMorta);
        ac.inicRandom();
    }

    @Override
    public void draw(PApplet p, float dt) {
        ac.display(p);
        ac.updateCelulas(p);
        p.delay(delayTime);
    }

    public void mousePressed(PApplet p) {

        //ac.updateCelulas(p);

        /*
        Celula celula = ac.pixel2Celula(p.mouseX, p.mouseY);
        celula.setEstado(numEstados-1);

        Celula[] vizinho = celula.getVizinhos();
        for (int i = 0; i < vizinho.length; i++) {
            vizinho[i].setEstado(numEstados-1);
        }
        */
    }

}
