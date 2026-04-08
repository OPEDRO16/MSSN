package physics;

import processing.core.PApplet;
import processing.core.PVector;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.List;

public class ParticleSystem extends Body{

    private List<Particle> particles;
    private PSControl psc;
    private float lifetime;
    public PVector particleSpeed;

    public ParticleSystem(PVector pos, PVector vel, float mass, float radius, int color, float lifetime, PVector particleSpeed, PSControl psc) {
        super(pos, vel, mass, radius, color);
        this.lifetime = lifetime;
        this.psc = psc;
        this.particles = new ArrayList<Particle>();
        this.particleSpeed = particleSpeed;
    }

    public PSControl getPsc() {
        return psc;
    }

    public void move(float dt, float speedUp){
        super.move(dt * speedUp);
        addParticles(dt);
        for(int i=particles.size()-1;i>=0;i--){
            Particle p = particles.get(i);
            p.move(dt);
            if(p.isDead()){
                particles.remove(i);
            }
        }
    }

    private void addParticle() {
        float vx = (float) (particleSpeed.x*Math.random()-0.5);
        float vy = (float)(particleSpeed.y*Math.random()-0.5);
        Particle particle = new Particle(pos, new PVector(vx,vy), radius, color, lifetime);
        particles.add(particle);
    }


    private void addParticles(float dt){
        float particlesPerFrame = psc.getFlow()*dt;
        int n = (int)particlesPerFrame;
        float f = particlesPerFrame - n;
        for(int i=0; i<n; i++){
            addParticle();
        }
        if (Math.random()<f){
            addParticle();
        }
    }

    @Override
    public void display(PApplet p, SubPlot plt) {
        super.display(p, plt);
        for (Particle particle : particles) {
            particle.display(p, plt);
        }
    }

}
