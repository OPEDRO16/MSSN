package agentesAutonomos;

import physics.PSControl;

public class DNA {
    public float maxSpeed;
    public float maxForce;
    public float visionDistance;
    public float visionSafaDistance;
    public float visionAngle;
    public float deltaTPursuit;
    public float radiusArrive;
    public float deltaTWander;
    public float radiusWander;
    public float deltaPhiWander;

    public DNA() {
        //Physics
        maxSpeed = random(3,5);
        maxForce = random(4,7);
        //Vision
        visionDistance = random(2,2);
        visionSafaDistance = (float) (0.5*visionDistance);
        visionAngle = (float) Math.PI * 0.8f;
        //Pursuit
        deltaTPursuit = random(0.5f,1f);
        //Arrive
        radiusArrive = random(3,5);
        //Wander
        deltaTWander = random(1f,1f);
        radiusWander = random(3f,3f);
        deltaPhiWander = (float)Math.PI/8;

    }

    public float getMaxSpeed(){
        return maxSpeed;
    }

    public static float random(float min, float max) {
        return (float) (min + (max-min)*Math.random());
    }
}
