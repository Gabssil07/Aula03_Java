import javax.swing.JOptionPane;

public class exercicio7 {
    public static void main(String[] args) {
        // Lê ano de nascimento e ano atual
        int anoNascimento = Integer.parseInt(
            JOptionPane.showInputDialog("Digite o ano de nascimento:")
        );
        int anoAtual = Integer.parseInt(
            JOptionPane.showInputDialog("Digite o ano atual:")
        );

        // Calcula idade
        int idade = anoAtual - anoNascimento;

        // Verifica a idade
        if (idade >= 18) {
            String nome = JOptionPane.showInputDialog("Digite seu nome:");
            JOptionPane.showMessageDialog(null, 
                nome + ", sua entrada foi permitida.");
        } else {
            JOptionPane.showMessageDialog(null, 
                "Você tem " + idade + " anos. Sua entrada NÃO foi permitida.");
        }
    }
}
