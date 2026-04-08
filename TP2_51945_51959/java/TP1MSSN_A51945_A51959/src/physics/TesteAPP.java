//package physics;
//
//import processing.core.PApplet;
//import processing.core.PVector;
//import setup.IProcessingApp;
//
//public class TesteAPP implements IProcessingApp {
//
//    private Body b;
//    private Agua agua;
//    private Ar ar;
//    private float mass = 10f;
//    private float radius = 10f;
//    private float g = 9.8f;
//    private float speedUP = 5;
//
//    public TesteAPP(){
//
//    }
//
//    @Override
//    public void setup(PApplet p) {
//        b = new Body(new PVector((float) p.width /2,0),new PVector(), mass, radius, p.color(100,200,100));
//        agua = new Agua(100, p.color(0,255,255));
//        ar = new Ar();
//    }
//
//    @Override
//    public void draw(PApplet p, float dt) {
//        float weight = mass*g;
//        b.applyForce(new PVector(0,weight));
//
//        PVector drag = ar.drag(b);
//        b.applyForce(drag);
//
//        b.move(dt*speedUP);
//
//        agua.display(p);
//        b.display(p);
//    }
//
//    @Override
//    public void mousePressed(PApplet p) {
//
//    }
//
//    @Override
//    public void keyPressed(PApplet p) {
//
//    }
//}
