package TPC3.setup;

import TPC3.B.ChaosGameSimples;
import TPC3.B.ChaosGameInterativo;
import TPC3.B.ChaosGameRestrictedFloco;
import TPC3.B.ChaosGameRestrictedEstrela;
import TPC3.B.ChaosGameVicsek;

import TPC3.C.ForestApp;

import TPC3.D.MandelBrotApp;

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
    public void mouseReleased() {app.mouseReleased(this);}

    @Override
    public void mouseDragged() {app.mouseDragged(this);}

    @Override
    public void settings() {
        size(800, 600);
    }

    private static IProcessingApp selectApp() {
        String[] options = {"Exercicio_B - Chaos principal","Exercicio_B - Chaos Interativo","Exercicio_B - Chaos Vicsek","Exercicio_B - Chaos Restricted Floco", "Exercicio_B - Chaos Restricted Estrela", "Exercicio_C","Exercicio_D_Arco_Iris"};
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Selecione um exercicio:",
                "TPC3_GianniFloriddia_PedroMarques",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice != null) {
            switch (choice) {
                case "Exercicio_B - Chaos principal":
                    return new ChaosGameSimples();
                case "Exercicio_B - Chaos Interativo":
                    return new ChaosGameInterativo();
                case "Exercicio_B - Chaos Vicsek":
                    return new ChaosGameVicsek();
                case "Exercicio_B - Chaos Restricted Floco":
                    return new ChaosGameRestrictedFloco();
                case "Exercicio_B - Chaos Restricted Estrela":
                    return new ChaosGameRestrictedEstrela();
                case "Exercicio_C":
                    return new ForestApp();
                case "Exercicio_D_Arco_Iris":
                    return new MandelBrotApp();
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
