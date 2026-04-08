package TPC2.setup;

import TPC2.c.ExercicioCApp;
import TPC2.d.ExecicioDApp;
import TPC2.e.ExercicioEApp;
import processing.core.PApplet;

import javax.swing.*;

public class ProcessingSetup extends PApplet {

    private static IProcessingApp app;
    private int lastUpdateTime;

    @Override
    public void setup() {
        app.setup(this);
        lastUpdateTime = millis();
    }

    @Override
    public void draw() {
        int now = millis();
        float dt = (now - lastUpdateTime) / 1000f;
        lastUpdateTime = now;
        app.draw(this, dt);
    }

    @Override
    public void mousePressed() {
        app.mousePressed(this);
    }

    @Override
    public void keyPressed() {
        app.keyPressed(this);
    }

    @Override
    public void settings() {
        size(800, 600);
    }

    private static IProcessingApp selectApp() {
        String[] options = {"Exercicio_C","Exercicio_D","Exercicio_E"};
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Selecione um exercicio:",
                "TPC2_GianniFloriddia_PedroMarques",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice != null) {
            switch (choice) {
                case "Exercicio_C":
                    return new ExercicioCApp();
                case "Exercicio_D":
                    return new ExecicioDApp();
                case "Exercicio_E":
                    return new ExercicioEApp();
            }
        }
        return null;
    }

    public static void main(String[] args) {
        app = selectApp();
        if (app != null) {
            PApplet.main(ProcessingSetup.class);
        } else {
            System.out.println("Sem exercicio selecionado. A Sair...");
        }
    }
}
