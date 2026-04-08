package agentesAutonomos;

import physics.Body;
import processing.core.PApplet;
import processing.core.PVector;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Flock {
    private List<Boid> boids;

    public Flock(int nboids, float mass, float radius, int color, float[] sacWeights, PApplet p, SubPlot plt) {
        double[] w = plt.getWindow();
        boids = new ArrayList<Boid>();
        for (int i = 0; i < nboids; i++) {
            float x = p.random((float) w[0], (float)w[1]);
            float y = p.random((float) w[2], (float)w[3]);
            Boid b = new Boid(new PVector(x, y),mass,radius,color,plt,p);
            b.addBehavior(new Separate(sacWeights[0]));
            b.addBehavior(new Align(sacWeights[1]));
            b.addBehavior(new Cohesion(sacWeights[2]));
            boids.add(b);
        }

        List<Body> bodies = boidList2BodyList(boids);
        for (Boid b : boids) {
            b.setEye(new Eye(b,bodies));
        }
    }

    public List<Body> boidList2BodyList() {
        return boidList2BodyList(boids);
    }

    private List<Body> boidList2BodyList(List<Boid> boids) {
        List<Body> bodies = new ArrayList<Body>();
        for(Boid b : boids) {
            bodies.add(b);
        }
        return bodies;

    }

    public void applyBehavior(float dt){
        for (Boid b : boids) {
            b.applyBehaviors(dt);
        }
    }

    public Boid getBoid(int n) {
        return boids.get(n);
    }

    public void display(PApplet p,SubPlot plt) {
        for (Boid b : boids) {
            b.display(p, plt);
        }
    }

    public List<Boid> getBoids() {
        return boids;
    }

    public void killBoid(PApplet p,int n){
        Boid b = getBoid(n);
        boids.remove(b);
        b.setColor(p.color(0,0,255,0));

    }
}
