package h1;

public class Bruch {
    public int zaehler, nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        int r = -1;
        int q = -1;

        if (x < y) {
            q = x;
            x = y;
            y = q;
        }

        while (true) {
            if (r == -1) {
                r = x % y;
                if (r==0) {
                    return y;
                }
            }
            
            if ((y%r) != 0) {
                q = y;
                y = r;
                r = q % r;
            } else {
                return r;
            }
        }
    }

    public void shorten() {
        int ggt = ggT(zaehler, nenner);
        zaehler = zaehler / ggt;
        nenner = nenner / ggt;
    }

    public boolean hasSameValueAs(Bruch b) {
        if ((zaehler * nenner) == b.zaehler) {
            return true;
        }

        return false;
    }
}
