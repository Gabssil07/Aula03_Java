import javax.swing.JOptionPane;

public class exercicio10 {
    public static void main(String[] args) {
        // Usuário e senha cadastrados no sistema
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        // Solicitar dados de login
        String usuario = JOptionPane.showInputDialog("Digite o usuário:");
        String senha = JOptionPane.showInputDialog("Digite a senha:");

        // Verificar credenciais
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            JOptionPane.showMessageDialog(null, 
                "Login realizado com sucesso! Bem-vindo, " + usuario + ".");
        } else {
            JOptionPane.showMessageDialog(null, 
                "Usuário ou senha incorretos. Acesso negado!");
        }
    }
}
