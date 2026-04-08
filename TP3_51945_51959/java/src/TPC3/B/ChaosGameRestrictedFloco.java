package TPC3.B;

import java.util.ArrayList;
import processing.core.PApplet;
import processing.core.PVector;
import TPC3.setup.IProcessingApp;

public class ChaosGameRestrictedFloco implements IProcessingApp {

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
            switch (direcao) {
                case 0:
                    p.stroke(p.color(255, 255, 0));
                    break;
                case 1:
                    p.stroke(p.color(0, 255, 255));
                    break;
                case 2:
                    p.stroke(p.color(255, 0, 255));
                    break;
                case 3:
                    p.stroke(p.color(0, 255, 0));
                    break;
            }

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
                (v1 == 3 && v2 == 0) || (v1 == 0 && v2 == 3);
    }

    private void initializeVertices() {
        points = new ArrayList<>();

        PVector A = new PVector((float) 0, (float) 0);
        PVector B = new PVector((float) p.width, (float) 0);
        PVector C = new PVector((float) p.width, (float) p.height);
        PVector D = new PVector((float) 0,  (float) p.height );


        points.add(A);
        points.add(B);
        points.add(C);
        points.add(D);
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