public class Main {
    public static void main(String[] args) {
        CameraAlbergo c1 = new CameraAlbergo(1, 40, 75, 110);
        System.out.println("Costo camera numero " + c1.getnCamera() + ": " + c1.calcCosto(11, 'D'));
    }
}