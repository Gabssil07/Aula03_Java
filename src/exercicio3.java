import javax.swing.JOptionPane;

public class exercicio3 {
    public static void main(String[] args) {
        double media1 = (8 + 9 + 7) / 3.0;
        double media2 = (4 + 5 + 6) / 3.0;

        String resultado = "Média 1: " + media1 +
                          "\nMédia 2: " + media2 +
                          "\nSoma: " + (media1 + media2) +
                          "\nMédia das médias: " + ((media1 + media2) / 2);

        JOptionPane.showMessageDialog(null, resultado);
    }
}
