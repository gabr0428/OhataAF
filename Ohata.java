
import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
// Importa classes necessárias para trabalhar com banco de dados JDBC.

public class Ohata {

    public static void main(String[] args) {

        
        User user = new User();

        // Chama o método verificarUsuario passando login e senha
        // O método retorna true se o usuário existir no banco
        boolean logado = user.verificarUsuario("seuLogin", "suaSenha");

        // Se logado for true, mostra o nome do usuário
        if (logado) {
            System.out.println("Usuário encontrado: " + user.nome);
        } else {
            // Caso contrário, login ou senha estão incorretos
            System.out.println("Login ou senha incorretos.");
        }
    }
}

// Classe User responsável por conectar ao banco e validar login
class User {

    public String nome = ""; 
    // Vai guardar o nome que vem do banco

    public boolean result = false; 
    // Indica se o login foi encontrado (true ou false)

    public Connection conectarBD() {
        // Método responsável por conectar ao MySQL

        Connection conn = null; // Objeto que representará a conexão

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            // String de conexão: endereço do servidor + login e senha do MySQL
            String url = "jdbc:mysql://127.0.0.1/test?user=lopes&password=123";

           
            conn = DriverManager.getConnection(url);

        } catch (Exception e) {
         
            e.printStackTrace();
        }

        return conn; 
        // Retorna a conexão aberta
    }

    public boolean verificarUsuario(String login, String senha) {
        // Recebe login e senha digitados para pesquisar no banco

        String sql = ""; 
        // Variável onde vamos montar o comando SQL

        Connection conn = conectarBD(); 
        // Abre a conexão com o banco MySQL

        // Monta a consulta SQL
        sql += "SELECT nome FROM usuarios ";       // Seleciona o campo nome
        sql += "WHERE login = '" + login + "' ";   // Compara o login
        sql += "AND senha = '" + senha + "';";     // Compara a senha

        try {
            
            Statement st = conn.createStatement();

            // Executa o select 
            ResultSet rs = st.executeQuery(sql);

           
            if (rs.next()) {
                result = true; 
                nome = rs.getString("nome"); 
            }

        } catch (Exception e) {
            // Caso algum erro ocorra na consulta
            e.printStackTrace();
        }

        return result; 
        // Retorna true se encontrou o usuário, false se não encontrou
    }
}
