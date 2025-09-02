import javax.swing.JOptionPane;

public class exercicio8 {
    public static void main(String[] args) {
        // Ler salário e prestação
        double salario = Double.parseDouble(
            JOptionPane.showInputDialog("Digite o seu salário:")
        );
        double prestacao = Double.parseDouble(
            JOptionPane.showInputDialog("Digite o valor da prestação:")
        );

        // Verificar se a prestação é maior que 20% do salário
        if (prestacao > (salario * 0.2)) {
            JOptionPane.showMessageDialog(null, 
                "Empréstimo não pode ser concedido.");
        } else {
            JOptionPane.showMessageDialog(null, 
                "Empréstimo pode ser concedido.");
        }
    }
}
