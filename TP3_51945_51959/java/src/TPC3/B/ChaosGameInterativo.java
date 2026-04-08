package TPC3.B;

import TPC3.setup.IProcessingApp;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

import java.util.ArrayList;

public class ChaosGameInterativo implements IProcessingApp {

    private float x, y;
    private ArrayList<PVector> points;
    private ArrayList<Integer> cores;
    private PApplet p;
    private PVector X ;
    private boolean finalizarCriacao = false;
    private static final int TEMPO_MAXIMO_ALERTA = 30;
    private int tempoAlerta;

    @Override
    public void setup(PApplet p) {
        this.p = p;
        points = new ArrayList<>();
        cores = new ArrayList<>();
        initializeRandomPoint();
        p.background(0);
    }

    @Override
    public void draw(PApplet p, float dt) {
        if (!finalizarCriacao) { // Enquanto não finaliza a criação
            if (!(p.frameCount - tempoAlerta < TEMPO_MAXIMO_ALERTA)){
                p.background(0);
                drawVertices();
                p.pushStyle();
                p.fill(255);
                p.textSize(24);
                p.text("Clique com o lmb para criar vértice e com rmb para finalizar criação", (float) p.width /18, (float) p.height /20*19);
                p.popStyle();
            }
        } else {
            for (int i = 0; i != 250; i++) {
                int direcao = (int) Math.floor(p.random(points.size()));
                PVector T = points.get(direcao);

                x = PApplet.lerp(x, T.x, 0.5f);
                y = PApplet.lerp(y, T.y, 0.5f);

                X = new PVector(x, y);
                p.pushStyle();
                p.stroke(cores.get(direcao));
                p.point(X.x, X.y);
                p.popStyle();
            }
        }
    }

    private void initializeRandomPoint() {
        float x = p.random(p.width);
        float y = p.random(p.height);
        X = new PVector(x, y);
        p.pushStyle();
        p.stroke(255);
        p.point(X.x, X.y);
        p.popStyle();
    }

    private void drawVertices() {
        p.pushStyle();
        p.stroke(255);
        for(PVector p1 : points){
            p.point(p1.x, p1.y);
        }
        p.popStyle();
    }

    @Override
    public void mousePressed(PApplet p) {
        if (p.mouseButton == PConstants.LEFT && !finalizarCriacao) { // Verifica se foi o botão esquerdo
            PVector novo = new PVector((float) p.mouseX, p.mouseY);
            cores.add(p.color(p.random(255), p.random(255), p.random(255)));
            points.add(novo);
        } else if (p.mouseButton == PConstants.RIGHT && !finalizarCriacao && points.size()>=3) {  // Verifica se foi o botão direito
            finalizarCriacao = true;
        } else if (p.mouseButton == PConstants.RIGHT && points.size()<3 && !finalizarCriacao) {
            // Exibe uma mensagem de alerta se o número de pontos for menor que 3
            p.pushStyle();
            p.fill(255, 0, 0);
            p.textSize(24);
            p.textAlign(PConstants.CENTER, PConstants.CENTER);
            p.text("Por favor, crie pelo menos 3 pontos!", (float) p.width / 2, (float) p.height / 2);
            p.popStyle();
            tempoAlerta = p.frameCount;
        }
    }

    @Override
    public void keyPressed(PApplet p) {
    }

    @Override
    public void mouseDragged(PApplet p) {

    }

    @Override
    public void mouseReleased(PApplet p) {

    }
}