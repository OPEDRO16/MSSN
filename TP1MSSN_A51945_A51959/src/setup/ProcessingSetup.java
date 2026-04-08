package setup;
import dla.DLAApp;
import jogoDaVida.TesteTA;
import processing.core.PApplet;

public class ProcessingSetup extends PApplet{

    private static IProcessingApp app;
    private int lastUpdateTime;

    @Override
    public void setup(){
        app.setup(this);
        lastUpdateTime = millis();
    }

    @Override
    public void draw(){
        int now = millis();
        float dt = (now - lastUpdateTime)/100f;
        lastUpdateTime = now;
        app.draw(this, dt);
    }

    @Override
    public void settings(){
        size(800, 600);
    }

    public static void main(String[] args) {

        /*Trabalho realizado por:
            - Gianni Floriddia: A51945
            - Pedro Marques: A51959
            32D, 17/10/2024
         */
        //app = new DLAApp();
        app = new TesteTA();
        PApplet.main(ProcessingSetup.class);

    }

}
