import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CorpoCeleste  {

    Vetor2D position = new Vetor2D(0, 0);
    Vetor2D velocidade = new Vetor2D(0, 0);
    Vetor2D aceleration = new Vetor2D(0, 0);

    List<Vetor2D> rastro = new ArrayList<>();
    double massa;
    int raio;

    Color cor;

    public CorpoCeleste(double massa) {
        this.massa = massa;
    }

    public void aplicarForca(Vetor2D forca) {
        Vetor2D acelerationMake = forca.div(this.massa);
        this.aceleration.add(acelerationMake);
    }

    public void atualizar(double dt) {
        Vetor2D a = aceleration.mult(dt);
        velocidade.add(a);
        Vetor2D b = velocidade.mult(dt);
        position.add(b);
        aceleration.x = 0;
        aceleration.y = 0;

        rastro.add(new Vetor2D(position.x, position.y));
        if (rastro.size() > 1000) {
            rastro.remove(0);

        }
    }

    public void draw(Graphics2D g, double centroX, double centroY) {

        double telaX = centroX + position.x;
        double telaY = centroY - position.y;

        // ----------- RASTRO -----------
        for (int i = 0; i < rastro.size(); i++) {

            Vetor2D v = rastro.get(i);

            double rastroX = centroX + v.x;
            double rastroY = centroY - v.y;

            float alpha = (float) i / rastro.size();

            g.setColor(new Color(
                    cor.getRed(),
                    cor.getGreen(),
                    cor.getBlue(),
                    (int)(alpha * 120)
            ));

            g.fillOval((int) rastroX, (int) rastroY, 2, 2);
        }

        // ----------- GLOW -----------

        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f));
        g.setColor(cor);
        g.fillOval((int) telaX - raio*2, (int) telaY - raio*2, raio*4, raio*4);

        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        g.fillOval((int) telaX - (int)(raio*1.5), (int) telaY - (int)(raio*1.5),
                (int)(raio*3), (int)(raio*3));

        // ----------- NÚCLEO -----------

        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        g.setColor(cor);
        g.fillOval((int) telaX - raio, (int) telaY - raio, raio*2, raio*2);
    }}
