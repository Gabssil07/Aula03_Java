import javax.swing.JOptionPane;

public class exercicio6 {
    public static void main(String[] args) {
        double media1 = (8 + 9 + 7) / 3.0;
        double media2 = (4 + 5 + 6) / 3.0;
        double soma = media1 + media2;
        double mediaDasMedias = soma / 2.0;

        String resultado = "Média de 8, 9 e 7 = " + media1 +
                          "\nMédia de 4, 5 e 6 = " + media2 +
                          "\nSoma das médias = " + soma +
                          "\nMédia das médias = " + mediaDasMedias;

        JOptionPane.showMessageDialog(null, resultado);
    }
}
