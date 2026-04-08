package TPC2.d;

import agentesAutonomos.*;
import physics.Body;
import processing.core.PApplet;
import processing.core.PVector;
import TPC2.setup.IProcessingApp;
import tools.SubPlot;
import java.util.ArrayList;
import java.util.List;

public class ExecicioDApp implements IProcessingApp {

    private Boid wander, seeker, pursuiter, boid;
    private Flock flock;
    private float[] sacWeights = {(float) 1, (float) 1, (float) 1};
    private double[] window = {-10, 10, -10, 10};
    private float[] view1 = {0.02f, 0.51f, 0.47f, 0.47f}; // Plot 1
    private float[] view2 = {0.51f, 0.51f, 0.47f, 0.47f}; // Plot 2
    private float[] view3 = {0.51f, 0.02f, 0.47f, 0.47f}; // Plot 3
    private float[] view4 = {0.02f, 0.02f, 0.47f, 0.47f}; // Plot 4
    private SubPlot plt1, plt2, plt3, pltnotes;
    private Body target;
    private int ix = 0;
    float centerX = (float) (window[0] + window[1]) / 2;
    float centerY = (float) (window[2] + window[3]) / 2;

    private String text,text2,text3,text4;

    @Override
    public void setup(PApplet p) {
        // Create subplots for the upper section
        plt1 = new SubPlot(window, view1, p.width, p.height);
        plt2 = new SubPlot(window, view2, p.width, p.height);
        plt3 = new SubPlot(window, view3, p.width, p.height);
        pltnotes = new SubPlot(window, view4, p.width, p.height);

        //Plot 2 - Comportamento Wander - boid wander a vermelho e boid que persegue a verde
        wander = new Boid(new PVector(centerX, centerY), 0.5f, 0.5f, p.color(255, 0, 0), plt2, p);
        wander.addBehavior(new Wander(3f));
        pursuiter = new Boid(new PVector(p.random((float) window[0], (float) window[1]), p.random((float) window[2], (float) window[3])), 0.5f, 0.5f, p.color(0, 255, 0), plt2, p);
        pursuiter.addBehavior(new Pursuit(2f));
        pursuiter.addBehavior(new Wander(1f));
        List<Body> allTrackingBodies = new ArrayList<>();
        allTrackingBodies.add(wander);
        pursuiter.setEye(new Eye(pursuiter, allTrackingBodies));

        //Plot 1 -
        target = new Body(new PVector(), new PVector(), 1f, 0.3f, p.color(0));
        seeker = new Boid(new PVector(p.random((float) window[0], (float) window[1]), p.random((float) window[2], (float) window[3])), 0.5f, 0.5f, p.color(0, 0, 255), plt1, p);
        seeker.addBehavior(new Seek(1f));
        seeker.addBehavior(new Flee(1f));

        //Plot 3
        flock = new Flock(200, 0.1f, 0.3f, p.color(0, 100, 200), sacWeights, p, plt3);

        allTrackingBodies = new ArrayList<>();
        allTrackingBodies.add(target);
        seeker.setEye(new Eye(seeker, allTrackingBodies));

        //bloco de notas
        text = "Notas:\n";
        text2 = "Primeiro plot (Exercicio1): \n" + "  - clique 'P' para aumentar a velocidade (Plus); \n" + "  - clique 'L' para diminuir (Less); \n" + "  - clique 'T' para alternar entre fugir e perseguir;" ;
        text3 = "Segundo plot (Exercicio2): \n" + "  - Broid a vermelho: realiza behavior wander; \n" + "  - Broid a verde: realiza behavior Pursuit no vermelho \n" + "     porem, com um pouco de wander;";
        text4 = "Terceiro plot (Extra): \n" + "  - Flock;";
    }

    @Override
    public void draw(PApplet p, float dt) {
        p.background(255);

        // Display the subplots
        float[] bb2 = plt2.getBoundingBox();
        p.fill(190, 170, 45, 64);
        p.rect(bb2[0], bb2[1], bb2[2], bb2[3]);

        float[] bb1 = plt1.getBoundingBox();
        p.fill(120, 170, 150, 64);
        p.rect(bb1[0], bb1[1], bb1[2], bb1[3]);

        float[] bb3 = plt3.getBoundingBox();
        p.fill(45, 170, 120, 64);
        p.rect(bb3[0], bb3[1], bb3[2], bb3[3]);

        float[] bb4 = pltnotes.getBoundingBox();
        p.fill(238, 173, 45);
        p.rect(bb4[0], bb4[1], bb4[2], bb4[3]);

        wander.applyBehavior(0,dt);
        pursuiter.applyBehaviors(dt);
        seeker.applyBehavior(ix, dt);

        wander.display(p, plt2);
        pursuiter.display(p, plt2);
        seeker.display(p, plt1);
        target.display(p, plt1);

        flock.applyBehavior(dt);
        flock.display(p, plt3);

        // Draw notes
        p.pushStyle();
        p.fill(255);
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(25);
        p.text(text, bb4[0] + 10, bb4[1] + 10, bb4[2] - 20, bb4[3] - 20);
        p.popStyle();

        p.pushStyle();
        p.fill(255);
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(15);
        p.text(text2, bb4[0] + 10, bb4[1] + 40, bb4[2] - 20, bb4[3] - 20);
        p.popStyle();

        p.pushStyle();
        p.fill(255);
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(15);
        p.text(text3, bb4[0] + 10, bb4[1] + 120, bb4[2] - 20, bb4[3] - 20);
        p.popStyle();

        p.pushStyle();
        p.fill(255);
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(15);
        p.text(text4, bb4[0] + 10, bb4[1] + 200, bb4[2] - 20, bb4[3] - 20);
        p.popStyle();

    }

    @Override
    public void mousePressed(PApplet p) {
        if (plt1.isInside(p.mouseX, p.mouseY)) {
            double[] w = plt1.getWorldCoord(p.mouseX, p.mouseY);
            target.setPos(new PVector((float) w[0], (float) w[1]));
        }
    }

    @Override
    public void keyPressed(PApplet p) {
        if (p.key == 't' || p.key == 'T') {
            ix = (ix + 1) % 2;
        }
        if (p.key == 'p' || p.key == 'P') {
            seeker.updateSpeed(1);
        }
        if (p.key == 'l' || p.key == 'L') {
            seeker.updateSpeed(2);
        }
    }
}
