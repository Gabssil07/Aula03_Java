import javax.swing.JOptionPane;

public class exercicio9 {
    public static void main(String[] args) {
        // Ler saldo
        double saldo = Double.parseDouble(
            JOptionPane.showInputDialog("Digite o saldo da conta:")
        );

        // Calcular reajuste de 1%
        double saldoReajustado = saldo * 1.01;

        // Exibir resultado
        JOptionPane.showMessageDialog(null, 
            "Saldo original: R$ " + saldo +
            "\nSaldo com reajuste de 1%: R$ " + saldoReajustado);
    }
}
