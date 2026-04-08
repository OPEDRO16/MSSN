package TPC2.e;

import agentesAutonomos.*;
import physics.Body;
import processing.core.PApplet;
import processing.core.PVector;
import TPC2.setup.IProcessingApp;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.List;

public class ExercicioEApp implements IProcessingApp {
    private Flock flock1,flock2,flock3;
    private Boid predator;
    private Boid leader;
    private Boid monitoredBoid;
    private float[] sacWeights = {1f, 1f, 1f};
    private double[] window = {-10, 10, -10, 10};
    private float[] view1 = {0.02f, 0.27f, 0.47f, 0.70f}; // Plot 1
    private float[] view2 = {0.51f, 0.27f, 0.47f, 0.70f}; // Plot 2
    private float[] view3 = {0.02f, 0.02f, 0.96f, 0.23f}; // Plot 3
    private SubPlot plt1,plt2,pltnotes;
    float centerX = (float) (window[0] + window[1]) / 2;
    float centerY = (float) (window[2] + window[3]) / 2;
    float radius;
    private String text,text2,text3;
    private List<Body> allTrackingBodies1 = new ArrayList<>(),allTrackingBodies2 = new ArrayList<>();
    private List<Boid> flock2bodies = new ArrayList<>();

    @Override
    public void setup(PApplet p) {
        // Create subplots for the upper section
        plt1 = new SubPlot(window, view1, p.width, p.height);
        plt2 = new SubPlot(window, view2, p.width, p.height);
        pltnotes = new SubPlot(window, view3, p.width, p.height);

        //exercicio 1
        flock1 = new Flock(100,0.1f,0.3f, p.color(0, 100, 200), sacWeights, p, plt1);
        predator = new Boid(new PVector(p.random((float) window[0], (float) window[1]), p.random((float) window[2], (float) window[3])), 0.5f, 0.5f, p.color(0, 255, 0), plt1, p);
        predator.addBehavior(new Seek(2f));
        predator.addBehavior(new Flee(1f));
        allTrackingBodies1 = flock1.boidList2BodyList();
        predator.setEye(new Eye(predator, allTrackingBodies1));

        //exercicio 2
        flock2 = new Flock(100,0.1f,0.3f, p.color(0, 100, 200), sacWeights, p, plt2);
        for (int i = 0; i < 100; i++) {
            flock2.getBoid(i).addBehavior(new Flee(0.10f));
        }
        flock3 = new Flock(50,0.1f,0.3f, p.color(200, 100, 0), sacWeights, p, plt2);
        allTrackingBodies2 = flock3.boidList2BodyList();
        for (int i = 0; i < 100; i++) {
            flock2.getBoid(i).setEye(new Eye(flock2.getBoid(i), allTrackingBodies2));
        }

        //bloco de notas
        text = "Notas:\n";
        text2 = "Primeiro plot (Exercicio1): \n" + "  - Boid predador a seguir uma presa que pertence ao Flock";
        text3 = "Segundo plot (Exercicio5): \n" + "  - Dois flock, um com apenas 50 boids (laranjas), e um com 100 boids(azuis) que fogem do grupo menor de seres.";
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

        float[] bb3 = pltnotes.getBoundingBox();
        p.fill(238,173,45);
        p.rect(bb3[0], bb3[1], bb3[2], bb3[3]);

        //ex1
        flock1.applyBehavior(dt);
        flock1.display(p, plt1);
        predator.applyBehaviors(dt);
        predator.display(p, plt1);
        predator.getEye().display(p, plt1);

        //ex2
        flock2.applyBehavior(dt);
        flock2.display(p, plt2);
        flock3.applyBehavior(dt);
        for (int i = 0; i < 100; i++) {
            flock2.getBoid(i).applyBehaviors(dt);
        }
        flock3.display(p, plt2);

        // Draw notes
        p.pushStyle();
        p.fill(255); // Define a cor do texto
        p.textAlign(PApplet.LEFT, PApplet.TOP); // Alinha o texto à esquerda e ao topo
        p.textSize(25);// Define o tamanho da fonte
        p.text(text, bb3[0] + 10, bb3[1] + 10, bb3[2] - 20, bb3[3] - 20); // Texto com margens dentro do retângulo
        p.popStyle();

        p.pushStyle();
        p.fill(255); // Define a cor do texto
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(15);// Define o tamanho da fonte
        p.text(text2, bb3[0] + 10, bb3[1] + 40, bb3[2] - 20, bb3[3] - 20); // Texto com margens dentro do retângulo
        p.popStyle();

        p.pushStyle();
        p.fill(255); // Define a cor do texto
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(15);// Define o tamanho da fonte
        p.text(text3, bb3[0] + 10, bb3[1] + 80, bb3[2] - 20, bb3[3] - 20); // Texto com margens dentro do retângulo
        p.popStyle();
    }

    @Override
    public void mousePressed(PApplet p) {
        
    }

    @Override
    public void keyPressed(PApplet p) {

    }
}
