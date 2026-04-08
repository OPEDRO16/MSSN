package TPC3.C;

import ExercicioC.LSystem;
import ExercicioC.Rule;
import ExercicioC.Turtle;
import processing.core.PApplet;
import processing.core.PVector;
import TPC3.setup.IProcessingApp;
import tools.SubPlot;

public class ForestApp implements IProcessingApp {

    private LSystem lsys1, lsys2, lsys3, lsys4;
    private Rule[] rules1, rules2, rules3, rules4;
    private final double[] window = {0, 10, 0, 10};
    private final float[] viewport = {0, 0, 1, 1};
    private SubPlot plt;
    private Turtle turtle1, turtle2, turtle3, turtle4;
    private PVector pos1 = new PVector(2, 5f);
    private PVector pos2 = new PVector(4, 1f);
    private PVector pos3 = new PVector(5, 6f);
    private PVector pos4 = new PVector(8, 3f);

    @Override
    public void setup(PApplet p) {

        plt = new SubPlot(window, viewport, p.width, p.height);
        p.background(0, 150, 100);

        rules1 = new Rule[2];
        rules1[0] = new Rule('F', "G[+F]-F");
        rules1[1] = new Rule('G', "GG");

        rules2 = new Rule[1];
        rules2[0] = new Rule('F', "FF+[+F-F-F]-[-F+F+F]");

        rules3 = new Rule[2];
        rules3[0] = new Rule('X', "F[+X][-X]FX");
        rules3[1] = new Rule('F', "FF");

        rules4 = new Rule[2];
        rules4[0] = new Rule('X', "F-[[X]+X]+F[+FX]-X");
        rules4[1] = new Rule('F', "FF");

        turtle1 = new Turtle(2.5f, 3.14f/8, 5);
        turtle2 = new Turtle(0.9f, 3.14f/8, 4);
        turtle3 = new Turtle(1.5f, 3.14f/8, 5);
        turtle4 = new Turtle(1.5f, 3.14f/8, 5);

        lsys1 = new LSystem("F", rules1);
        lsys2 = new LSystem("F", rules2);
        lsys3 = new LSystem("X", rules3);
        lsys4 = new LSystem("X", rules4);

    }

    @Override
    public void draw(PApplet p, float dt) {
        p.pushStyle();
        p.fill(0);
        p.textSize(24);
        p.text("Clique com o lmb para aumentar as àrvores", (float) p.width /18, (float) p.height /20*19);
        p.popStyle();
        whenDrawn(lsys1, turtle1, pos1, p, plt);
        whenDrawn(lsys2, turtle2, pos2, p, plt);
        whenDrawn(lsys3, turtle3, pos3, p, plt);
        whenDrawn(lsys4, turtle4, pos4, p, plt);
    }

    @Override
    public void mousePressed(PApplet p) {
        whenPressed(lsys1, turtle1);
        whenPressed(lsys2, turtle2);
        whenPressed(lsys3, turtle3);
        whenPressed(lsys4, turtle4);
    }

    @Override
    public void keyPressed(PApplet p) {
        whenPressed(lsys1, turtle1);
        whenPressed(lsys2, turtle2);
        whenPressed(lsys3, turtle3);
    }

    @Override
    public void mouseDragged(PApplet p) {

    }

    @Override
    public void mouseReleased(PApplet p) {

    }

    private void whenDrawn(LSystem lsys, Turtle turtle, PVector position, PApplet p, SubPlot plt){
        p.pushMatrix();
        turtle.setPos(position, 3.14f/2, p, plt);
        turtle.render(lsys, p, plt);
        p.popMatrix();
    }

    private void whenPressed(LSystem lsys, Turtle turtle){
        lsys.nextGeneration();
        turtle.scaling(0.5f);
        turtle.addIteration();
        System.out.println(lsys.getSequence());
    }

}
