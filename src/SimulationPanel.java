import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SimulationPanel extends JPanel {

    List<CorpoCeleste> corpos = new ArrayList<>();

    public SimulationPanel() {
        CorpoCeleste sol = new CorpoCeleste(1000.0);
        sol.position = new Vetor2D(0, 5);
        sol.velocidade = new Vetor2D(0, 0);
        sol.raio = 30;
        sol.cor = new Color(255, 200, 50);
        corpos.add(sol);
        CorpoCeleste terra = new CorpoCeleste(200.0);
        terra.position = new Vetor2D(0, 200);
        terra.velocidade = new Vetor2D(7, 0);
        terra.raio = 15;
        terra.cor = new Color(100, 149, 237);
        corpos.add(terra);
        CorpoCeleste marte = new CorpoCeleste(100);
        marte.position = new Vetor2D(0, 550);
        marte.velocidade = new Vetor2D(3, 0);
        marte.raio = 10;
        marte.cor = new Color(200, 80, 60);
        corpos.add(marte);

        Timer timer = new Timer(16, e -> {
            List<CorpoCeleste> corpo = new ArrayList<>();
            List<CorpoCeleste> corposParaRemover = new ArrayList<>();
            for (CorpoCeleste corpoA : corpos) {
                for (CorpoCeleste corpoB : corpos) {
                    // REGRA DE SOBREVIVÊNCIA 1: Um planeta não atrai a si mesmo!
                    if (corpoA == corpoB) {

                        continue; // Pula para o próximo Corpo B
                    }
                    if (corposParaRemover.contains(corpoA) || corposParaRemover.contains(corpoB)) {
                        continue;
                    }

                    Vetor2D direction = corpoB.position.sub(corpoA.position);
                    double realDistance = direction.mag();
                    if (realDistance > 5) {
                        double G = 5.0;
                        double forca = G * ((corpoA.massa * corpoB.massa) / (realDistance * realDistance));
                        Vetor2D vector = direction.normalize();

                        Vetor2D finaForce = vector.mult(forca);
                        corpoA.aplicarForca(finaForce);


                    }
                    if (realDistance <=  (corpoA.raio + corpoB.raio)) {
                        Vetor2D pA = corpoA.velocidade.mult(corpoA.massa);
                        Vetor2D pB = corpoB.velocidade.mult(corpoB.massa);
                        pA.add(pB);
                        corpoA.velocidade = pA.div(corpoA.massa + corpoB.massa);
                        corpoA.massa += corpoB.massa;
                        corpoA.raio = (int) Math.sqrt((corpoA.raio * corpoA.raio) +  (corpoB.raio * corpoB.raio));



                        corposParaRemover.add(corpoB);
                        continue;


                    }

                    // REGRA DE SOBREVIVÊNCIA 2: A Matemática que você já sabe
                    // 1. Descubra a direção: corpoB.position.sub(corpoA.position)
                    // 2. Descubra a distânciaReal usando mag()
                    // 3. if (distanciaReal > 5) { ... calcule a Força de Newton e aplique no corpoA! }
                }
            }
            corpos.removeAll(corposParaRemover);
            for (CorpoCeleste c: corpos) {
                c.atualizar(0.5);

            }




            repaint();
        });
        timer.start();

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Anti-aliasing (já aproveitamos para ativar aqui)
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Pinta o fundo do espaço
        g2.setColor(new Color(5, 5, 15)); // azul quase preto
        g2.fillRect(0, 0, getWidth(), getHeight());


        double totalMass = 0;
        double centerMassX = 0;
        double centerMassY = 0;

        for (CorpoCeleste c : corpos) {
            totalMass += c.massa;
            centerMassX += c.position.x * c.massa;
            centerMassY += c.position.y * c.massa;
        }

        centerMassX /= totalMass;
        centerMassY /= totalMass;

        double centroX = getWidth() / 2.0 - centerMassX;
        double centroY = getHeight() / 2.0 + centerMassY;

        for (CorpoCeleste corpo : corpos) {
            corpo.draw(g2, centroX, centroY);
        }

        Toolkit.getDefaultToolkit().sync();
    }

}
