import javax.swing.JOptionPane;

public class exercicio4 {
    public static void main(String[] args) {
        int anoNascimento = Integer.parseInt(
                JOptionPane.showInputDialog("Digite o ano de nascimento:"));
        int anoAtual = Integer.parseInt(
                JOptionPane.showInputDialog("Digite o ano atual:"));

        int idade = anoAtual - anoNascimento;

        if (idade >= 18) {
            String nome = JOptionPane.showInputDialog("Digite seu nome:");
            JOptionPane.showMessageDialog(null,
                    nome + ", sua entrada foi permitida.");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Você tem " + idade + " anos. Entrada não permitida.");
        }
    }
}
