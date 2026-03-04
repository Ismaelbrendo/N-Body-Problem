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
        if (rastro.size() > 10000) {
            rastro.remove(0);

        }
    }

    public void draw(Graphics g, double centroX, double centroY) {
        double telaX = centroX + position.x;
// O y da tela é INVERTIDO em relação ao y do mundo (por isso o sinal de MENOS)
        double telaY = centroY - position.y;
        for (Vetor2D v : rastro) {
            double rastroX = centroX + v.x;
            double rastroY = centroY - v.y;

            g.fillOval((int) rastroX, (int) rastroY, 2, 2);
        }

        g.fillOval((int) telaX - raio, (int)telaY - raio, raio * 2, raio * 2);


    }
}
