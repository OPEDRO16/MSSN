package TPC2.c;

import physics.CelestialBody;
import physics.PSControl;
import physics.ParticleSystem;
import processing.core.PApplet;
import processing.core.PVector;
import TPC2.setup.IProcessingApp;
import tools.SubPlot;

public class ExercicioCApp implements IProcessingApp {

    private float sunMass = 1.989e30f, earthMass = 5.97e24f, distEarthSun = 1.496e11f, earthSpeed = 3e4f, speedUp = 60*60*24*30;
    private float distSunMars = 2.279e11f;
    private SubPlot plt;
    private float[] viewport = {0,0,1,1};
    private double[] window = {-1.2*distSunMars, 1.2*distSunMars, -1.2*distSunMars, 1.2*distSunMars};
    private CelestialBody sun, earth, mars, venus, mercury,inventus;
    private ParticleSystem asteroids;

    //direçao media, disperçao, velmin, velmax
    private float[] velParams = {PApplet.radians(180),PApplet.radians(20),10,20};
    private float[] lifetimeParams = {5,10};
    private float[] radiusParams= {distEarthSun / 5,distEarthSun / 2.5f};
    private float flow = 50;
    private PSControl psc;


    @Override
    public void setup(PApplet p) {
        plt = new SubPlot(window, viewport, p.width, p.height);
        sun = new CelestialBody(new PVector(), new PVector(), sunMass, distEarthSun / 3, p.color(255, 128, 0));
        mercury = new CelestialBody(new PVector(0, 5.791e10f), new PVector(4.79e4f, 0), 3.301e23f, distEarthSun / 20, p.color(169, 169, 169));
        venus = new CelestialBody(new PVector(0, 1.082e11f), new PVector(3.5e4f, 0), 4.867e24f, distEarthSun / 18, p.color(250, 100, 50));
        earth = new CelestialBody(new PVector(0, distEarthSun), new PVector(earthSpeed, 0), earthMass, distEarthSun / 18, p.color(0, 90, 180));
        mars = new CelestialBody(new PVector(0, distSunMars), new PVector(2.41e4f, 0), 6.39e23f, distEarthSun / 25, p.color(255, 100, 100));
        inventus = new CelestialBody(new PVector(0, 1.302e11f), new PVector(-3.51e4f, 0), 3.301e23f, distEarthSun / 18, p.color(20,30,145));


        psc = new PSControl(velParams,lifetimeParams,radiusParams,flow,p.color(0));
        asteroids = new ParticleSystem(new PVector(0, distEarthSun+500), new PVector(2.41e4f, 0), 6.39e23f, distEarthSun / 40, p.color(0),1/2e1f ,new PVector(1,0), psc);
        asteroids.particleSpeed = asteroids.getPos();

    }

    @Override
    public void draw(PApplet p, float dt) {

        p.fill(255, 32);

        float[] pp = plt.getBoundingBox();
        p.noStroke();
        p.rect(pp[0], pp[1], pp[2], pp[3]);

        sun.display(p, plt);

        planetdraw(mercury,p , dt);
        planetdraw(venus,p , dt);
        planetdraw(earth, p, dt);
        planetdraw(mars, p, dt);
        planetdraw(inventus,p,dt);


        PVector f = sun.attraction(asteroids);
        asteroids.applyForce(f);

        asteroids.move(dt, speedUp);

        asteroids.display(p, plt);

    }

    private void planetdraw(CelestialBody planet,PApplet p, float dt){
        PVector f = sun.attraction(planet);
        planet.applyForce(f);

        planet.move(dt * speedUp);

        planet.display(p, plt);
    }

    @Override
    public void mousePressed(PApplet p) {

    }

    @Override
    public void keyPressed(PApplet p) {

    }
}
