package dla;

import processing.core.PApplet;
import processing.core.PVector;

import java.util.List;
import java.util.Random;

public class Walker {

    public enum State{
        STOPPED,
        WANDER
    }

    private PVector pos;
    private State state;
    private int color;
    private float radius;
    public static int num_wanders = 0, num_stopped = 0;
    private static int som = 0, dim = 255, stickness = 50;

    public Walker(PApplet p){

        pos = new PVector(p.width/2, p.height/2);
        PVector r = PVector.random2D();
        r.mult(p.width/2);
        pos.add(r);
        radius = 6;

        setState(p, State.WANDER);
    }

    public Walker(PApplet p, PVector pos){
        this.pos = pos;
        this.radius = 50;
        setState(p, State.STOPPED);
        color = p.color(0);
    }

    private void setState(PApplet p, State state) {
        this.state = state;
        if (state == State.STOPPED){
            changeColor(p);
            num_stopped++;
        } else {
            color = p.color(255);
            num_wanders++;
        }
    }

    public State getState() {
        return state;
    }

    public void updateState(PApplet p, List<Walker> walkers){
        if (state == State.STOPPED){
            return;
        }
        for (Walker w : walkers){
            if (w.state == State.STOPPED){
                float dist = PVector.dist(pos, w.pos);
                if (dist < w.radius + this.radius){
                    stickness(p);
                    break;
                }
            }
        }
    }

    public void stickness(PApplet p){

        Random rdm = new Random();
        int random = rdm.nextInt(100);

        if (random < stickness){
            setState(p, State.STOPPED);
            num_wanders--;
        }
        /* Observa-se que quanto menor for o
            valor da stickness mais perto um do
            outro os walkers irão ficar.
            Ficam "uns em cima dos outros"...
         */

    }

    public void wander(PApplet p){
        PVector step = PVector.random2D();
        pos.add(step);
        pos.lerp(new PVector(p.width/2, p.height/2), 0.0002f); //vai-se aproximando aos poucos ao centro
        pos.x = PApplet.constrain(pos.x, 0, p.width);
        pos.y = PApplet.constrain(pos.y, 0, p.height);
    }

    public void display(PApplet p){
        p.fill(color);
        p.circle(pos.x, pos.y, 2*radius);
    }

    private void changeColor(PApplet p){

        if (Walker.som < 255)
            Walker.som++;
        else
            Walker.som = 0;

        if (Walker.dim > 0)
            Walker.dim--;
        else
            Walker.dim = 255;

        //vai fazendo um degradê de vermelho a azul
        //e quando chega ao máximo valor de vermelho
        //volta ao azul e recomeça
        color = p.color(dim, 0, som);

    }

    public void changeSize(PApplet p) {

        float distToCenter = PVector.dist(pos, new PVector(p.width / 2, p.height / 2));

        float maxRadius = 6;
        float minRadius = 1;

        // Mapeia a distância ao centro para um valor entre minRadius e maxRadius
        // distToCenter varia entre 0 e metade da largura da tela
        radius = PApplet.map(distToCenter, 0, p.width / 2, maxRadius, minRadius);

        radius = PApplet.constrain(radius, minRadius, maxRadius);
    }

}
