package ExercicioC;

import processing.core.PApplet;
import processing.core.PVector;
import TPC3.setup.IProcessingApp;
import tools.SubPlot;

public class TestLSystemApp implements IProcessingApp {

    private LSystem lsys;
    private Rule[] rules;
    private double[] window = {0, 10, 0, 10};
    private float[] viewport = {0, 0, 1, 1};
    private SubPlot plt;
    private Turtle turtle;

    @Override
    public void setup(PApplet p) {

        plt = new SubPlot(window, viewport, p.width, p.height);
        p.background(0);

        rules = new Rule[1];
        rules[0] = new Rule('F', "FF+[+F-F-F]-[-F+F+F]");

        turtle = new Turtle(2.5f, 3.14f/8, 4);

        lsys = new LSystem("F", rules);

        System.out.println(lsys.getSequence());

    }

    @Override
    public void draw(PApplet p, float dt) {
        turtle.setPos(new PVector(5, 0.5f), 3.14f/2, p, plt);
        turtle.render(lsys, p, plt);
    }

    @Override
    public void mousePressed(PApplet p) {
        lsys.nextGeneration();
        turtle.scaling(0.5f);
        System.out.println(lsys.getSequence());
    }

    @Override
    public void keyPressed(PApplet p) {
        lsys.nextGeneration();
        turtle.scaling(0.5f);
        System.out.println(lsys.getSequence());
    }

    @Override
    public void mouseDragged(PApplet p) {

    }

    @Override
    public void mouseReleased(PApplet p) {

    }

}
