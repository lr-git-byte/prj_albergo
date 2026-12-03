public class CameraAlbergo {
    private int nCamera;
    private double singola;
    private double doppia;
    private double tripla;

    public CameraAlbergo(int n, int s, int d, int t) {
        nCamera = n;
        singola = s;
        doppia = d;
        tripla = t;
    }

    public int getnCamera() {
        return nCamera;
    }

    public double getSingola() {
        return singola;
    }

    public double getDoppia() {
        return doppia;
    }

    public double getTripla() {
        return tripla;
    }

    public String display() {
        String txt = "";
        txt += "nCamera: " + nCamera;
        txt += ", singola: " + singola;
        txt += ", doppia: " + doppia;
        txt += ", tripla: " + tripla;
        return txt;
    }

    private double getCameraPrice(char t) {
        double p = singola;
        if (t == 'D') {
            p = doppia;
        } else if (t == 'T') {
            p = tripla;
        }
        return p;
    }

    public double calcCosto(int n, char t) {
        if (n < 1) return 0;
        double p = getCameraPrice(t) * n;
        if (n < 4) {
            p += p * 0.05;
        } else if (n > 10) {
            p -= p * 0.1;
        }
        return p;
    }
}
