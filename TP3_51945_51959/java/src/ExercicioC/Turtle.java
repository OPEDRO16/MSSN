package ExercicioC;

import processing.core.PApplet;
import processing.core.PVector;
import tools.SubPlot;

public class Turtle {

    private float len;
    private float angle;
    private int nMax, sum;

    public Turtle(float len, float angle, int nMax){
        this.len = len;
        this.angle = angle;
        this.nMax = nMax;
        sum = 0;
    }

    public void setPos(PVector position, float orientation, PApplet p, SubPlot plt){
        float[] pp = plt.getPixelCoord(position.x, position.y);
        p.translate(pp[0], pp[1]);
        p.rotate(-orientation);
    }

    public void scaling(float s){
        len *= s;
    }

    public void setLen(float lenght){
        len = lenght;
    }


    public void render(LSystem lsys, PApplet p, SubPlot plt){
        if (sum <= nMax) {
            p.stroke(0);
            p.stroke(p.color(47, 69, 56));
            float[] lenPix = plt.getVectorCoord(len, len);
            for (int i = 0; i < lsys.getSequence().length(); i++){
                char c = lsys.getSequence().charAt(i);
                if (c == 'F' || c == 'G'){
                    p.line(0, 0, lenPix[0], 0);
                    p.translate(lenPix[0], 0);
                }
                else if (c == 'f') p.translate(lenPix[0],0);
                else if (c == '+') p.rotate(angle);
                else if (c == '-') p.rotate(-angle);
                else if (c == '[') p.pushMatrix();
                else if (c == ']') p.popMatrix();
            }
        }
    }

    public void addIteration(){
        sum++;
    }

}
