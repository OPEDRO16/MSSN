package TPC3.B;

import java.util.ArrayList;
import processing.core.PApplet;
import processing.core.PVector;
import TPC3.setup.IProcessingApp;

public class ChaosGameSimples implements IProcessingApp {

    private float x, y;
    private ArrayList<PVector> points;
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
        for (int i = 0; i != 250; i++) {
            int direcao = (int) Math.floor(p.random(points.size()));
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
            }

            p.point(X.x, X.y);
        }
    }

    private void initializeVertices() {
        points = new ArrayList<>();

        PVector A = new PVector((float) p.width / 2, 0);
        PVector B = new PVector((float) 0, p.height);
        PVector C = new PVector((float) p.width, p.height);

        points.add(A);    // Vértice A
        points.add(B);    // Vértice B
        points.add(C);    // Vértice C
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