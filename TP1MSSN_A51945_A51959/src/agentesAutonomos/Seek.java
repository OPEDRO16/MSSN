package agentesAutonomos;

import physics.Body;
import processing.core.PVector;

public class Seek extends Behavior {
    Body bodyTarget;

    public Seek(float weight) {
        super(weight);
    }

    @Override
    public PVector getDesiredVelocity(Boid me){
        bodyTarget = me.eye.target;
        PVector vd = PVector.sub(bodyTarget.getPos(),me.getPos());
        return vd;
    }

    public Body getTarget() {
        return bodyTarget;
    }
}
