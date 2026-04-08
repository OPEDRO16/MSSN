package TPC3.B;

import TPC3.setup.IProcessingApp;
import processing.core.PApplet;
import processing.core.PVector;

import java.util.ArrayList;

public class ChaosGameRestrictedEstrela implements IProcessingApp {

    private float x, y;
    private ArrayList<PVector> points;
    private int ultimovertice = 5, penultimovertice = 5, direcao;
    private PApplet p;
    private PVector X ;

    @Override
    public void setup(PApplet p) {
        this.p = p;
        initializeVertices();
        initializeRandomPoint();
        drawVertices();
        p.background(0);
    }

    @Override
    public void draw(PApplet p, float dt) {
        for (int i = 0; i != 300; i++) {
            direcao = getNextDirection();

            PVector T = points.get(direcao);

            x = PApplet.lerp(x, T.x, 0.5f);
            y = PApplet.lerp(y, T.y, 0.5f);

            X = new PVector(x, y);
            p.stroke(p.color(255));

            p.point(X.x, X.y);
        }
    }

    private int getNextDirection() {
        int newDirection = ultimovertice;

        if (ultimovertice == 5) {
            // Se ainda não houve escolha, escolhe aleatoriamente
            newDirection = (int) Math.floor(p.random(points.size()));
            ultimovertice = newDirection;
        } else if (penultimovertice == 5) {
            // Se há um vértice anterior, mas não um penúltimo
            newDirection = (int) Math.floor(p.random(points.size()));
            penultimovertice = ultimovertice;
            ultimovertice = newDirection;
        } else if (ultimovertice == penultimovertice) {
            // Se ultimos 2 iguais escolhe aleatoriamente, mas não pode ser vizinho do ultimo
            int tentativa = (int) Math.floor(p.random(points.size()));
            while (isNeighbor(tentativa, ultimovertice)) {
                tentativa = (int) Math.floor(p.random(points.size()));
            }
            newDirection = tentativa;
            penultimovertice = ultimovertice;
            ultimovertice = newDirection;
        } else {
            //ultimos 2 não iguais
            newDirection = (int) Math.floor(p.random(points.size()));
            penultimovertice = ultimovertice;
            ultimovertice = newDirection;
        }

        return newDirection;
    }

    //metodo q verifica os vizinhos
    private boolean isNeighbor(int v1, int v2) {
        return (v1 == 0 && v2 == 1) || (v1 == 1 && v2 == 0) ||
                (v1 == 1 && v2 == 2) || (v1 == 2 && v2 == 1) ||
                (v1 == 2 && v2 == 3) || (v1 == 3 && v2 == 2) ||
                (v1 == 3 && v2 == 4) || (v1 == 4 && v2 == 3) ||
                (v1 == 4 && v2 == 0) || (v1 == 0 && v2 == 4);
    }

    private void initializeVertices() {
        points = new ArrayList<>();

        float centroX = (float) p.width / 2;
        float centroY = (float) p.height / 2;
        float r = (float) p.height /2;

        for (int i = 0; i < 5; i++) {
            float angulo = (2*PApplet.PI * i) / 5;           // Ângulo para cada vértice, função pesquisada online
            float x = centroX + (r * PApplet.cos(angulo));   // Cálculo da coordenada x
            float y = centroY + (r * PApplet.sin(angulo));   // Cálculo da coordenada y
            points.add(new PVector(x, y));
        }
    }

    private void initializeRandomPoint() {
        float x = p.random(p.width);
        float y = p.random(p.height);
        X = new PVector(x, y);
        p.stroke(255);
        p.point(X.x, X.y);
    }

    private void drawVertices() {
        p.stroke(255);
        for(PVector p1 : points){
            p.point(p1.x, p1.y);
        }
    }

    @Override
    public void mousePressed(PApplet p) {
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