public class Vetor2D {
    double x;
    double y;

    void add (Vetor2D v){
        x += v.x;
        y += v.y;
    }

    Vetor2D mult (double escalar){
        return new Vetor2D(this.x * escalar, this.y * escalar);
    }

    Vetor2D div (double escalar){
        return new Vetor2D(this.x / escalar, this.y / escalar);
    }

    Vetor2D sub (Vetor2D outro) {
        return new Vetor2D(this.x - outro.x, this.y - outro.y);
    }

    public double mag () {
        return Math.sqrt(x * x + y * y);
    }

    Vetor2D normalize() {
        double mg = mag();
        if (mg != 0) {
            return this.div (mg);
        } else {
            return new Vetor2D(0, 0);
        }

    }

    public Vetor2D(double x, double y) {
        this.x = x;
        this.y = y;
    }


}
