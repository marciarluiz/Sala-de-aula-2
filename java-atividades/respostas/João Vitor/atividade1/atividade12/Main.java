public class Main {
    public static void main(String[] args) {
        Produto webcam = new Produto("Webcam", 320.00, 12);
        Produto headset = new Produto("Headset", 259.90, 6);

        webcam.mostrarEstoque();
        headset.mostrarEstoque();

        webcam.adicionarEstoque(6);
        webcam.retirarEstoque(4);
        webcam.retirarEstoque(100); // mais do que existe em estoque

        webcam.mostrarEstoque();
        headset.mostrarEstoque();
    }
}
