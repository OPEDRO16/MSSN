package fractals;

import processing.core.PApplet;
import tools.Complex;
import tools.SubPlot;

public class MandlebrotSet {
    private int niter;
    private int x0, y0;
    private int dimx, dimy;

    public MandlebrotSet(int niter, SubPlot plt) {
        this.niter = niter;
        float[] bb = plt.getBoundingBox();
        x0 = (int) bb[0];
        y0 = (int) bb[1];
        dimx = (int) bb[2];
        dimy = (int) bb[3];
    }

    public void display(PApplet p, SubPlot plt) {
        int tt = p.millis();
        p.loadPixels();
        for (int xx = x0; xx < x0 + dimx; xx++) {
            for (int yy = y0; yy < y0 + dimy; yy++) {
                double[] cc = plt.getWorldCoord(xx, yy);
                Complex c = new Complex(cc);
                Complex x = new Complex();
                int i;
                for (i = 0; i < niter; i++) {
                    x.mult(x).add(c);
                    if (x.norm() > 2) {
                        break;
                    }
                }

                // Novo esquema de coloração
                int color;
                if (i == niter) {
                    color = p.color(255); // Preto para pontos dentro do conjunto
                } else {
                    // Usando gradiente baseado na norma de escape
                    float t = PApplet.map((float) i / niter, 0, 1, 0, 1);
                    color = interpolateColor(p, t);
                }
                p.pixels[yy * p.width + xx] = color;
            }
        }
        p.updatePixels();
        System.out.println(p.millis() - tt);
    }

    // Função para interpolar cores de um gradiente
    private int interpolateColor(PApplet p, float t) {
        int[] colors = {
                p.color(255, 0, 0),
                p.color(255, 127, 0),
                p.color( 255, 255, 0),
                p.color(0, 255, 0),
                p.color(0, 0, 255),
                p.color(46, 43, 95),
                p.color(139, 0, 255)
        };

        int index1 = (int) (t * (colors.length - 1)); // Índice inicial
        int index2 = PApplet.min(index1 + 1, colors.length - 1); // Próximo índice
        float frac = t * (colors.length - 1) - index1; // Fração entre as cores

        return p.lerpColor(colors[index1], colors[index2], frac); // Interpolação
    }
}
