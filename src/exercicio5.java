import javax.swing.JOptionPane;

public class exercicio5 {
    public static void main(String[] args) {
        // Solicita o salário
        String salarioStr = JOptionPane.showInputDialog("Digite o salário:");
        double salario = Double.parseDouble(salarioStr);

        // Solicita o valor da prestação
        String prestacaoStr = JOptionPane.showInputDialog("Digite o valor da prestação:");
        double prestacao = Double.parseDouble(prestacaoStr);

        // Verifica se a prestação é maior que 20% do salário
        if (prestacao > 0.2 * salario) {
            JOptionPane.showMessageDialog(null, "Empréstimo não pode ser concedido.");
        } else {
            JOptionPane.showMessageDialog(null, "Empréstimo pode ser concedido.");
        }
    }
}
