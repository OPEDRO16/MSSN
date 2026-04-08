package TPC3.D;

import TPC3.setup.IProcessingApp;
import fractals.MandlebrotSet;
import processing.core.PApplet;
import tools.SubPlot;

public class MandelBrotApp implements IProcessingApp {
    private double[] window = {-2,2,-2,2};
    private float[] viewport = {0,0,1,1};
    private SubPlot plt;
    private MandlebrotSet ms;
    private int mx0,my0,mx1,my1;



    @Override
    public void setup(PApplet p) {
        plt = new SubPlot(window, viewport, p.width, p.height);
        ms = new MandlebrotSet(300,plt);
    }

    @Override
    public void draw(PApplet p, float dt) {
        ms.display(p,plt);
        displayNewWindow(p);
        p.pushStyle();
        p.fill(0);
        p.textSize(24);
        p.text("pressione com o lbm e arraste para visualização aproximada", (float) p.width /18, (float) p.height /20*19);
        p.popStyle();
    }

    private void displayNewWindow(PApplet p){
        p.pushStyle();
        p.noFill();
        p.strokeWeight(3);
        p.stroke(0);
        p.rect(mx0,my0,mx1-mx0,my1-my0);
        p.popStyle();
    }

    @Override
    public void mousePressed(PApplet p) {
        mx0 = p.mouseX;
        my0 = p.mouseY;
    }

    @Override
    public void keyPressed(PApplet p) {
    }

    @Override
    public void mouseDragged(PApplet p) {
        mx1 = p.mouseX;
        my1 = p.mouseY;
    }

    @Override
    public void mouseReleased(PApplet p) {
        double[] xy0 = plt.getWorldCoord(mx0,my0);
        double[] xy1 = plt.getWorldCoord(p.mouseX,p.mouseY);
        double xmin = Math.min(xy0[0],xy1[0]);
        double xmax = Math.max(xy0[0],xy1[0]);
        double ymin = Math.min(xy0[1],xy1[1]);
        double ymax = Math.max(xy0[1],xy1[1]);
        double[] window = {xmin,xmax,ymin,ymax};
        plt = new SubPlot(window, viewport, p.width, p.height);
        mx0 = my0 = mx1 = my1 = 0;
    }
}
