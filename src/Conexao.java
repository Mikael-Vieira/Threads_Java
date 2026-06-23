import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
	private Connection con;
	private String servidor;
	private String porta;
	private String database;
	private String usuario;
	private String senha;
	
	public Conexao(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			
		}
		this.con = null;
	}

	public Connection Conecta(String servidor,
								String porta,
							 	String database,
							 	String usuario,
							 	String senha){
		
		this.servidor = servidor;
		this.porta = porta;
		this.database = database;
		this.usuario = usuario;
		this.senha = senha;
		
		String URL = "jdbc:mysql://" + this.servidor + ":" + this.porta + "/" + this.database;
		try {
			this.con = DriverManager.getConnection(URL, this.usuario, this.senha);
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		return this.con;
	}
	
	public void Executa(String SQL){
		try {
			Statement Comando = this.con.createStatement();
			Comando.execute(SQL);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			System.out.println(e.getErrorCode());
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public ResultSet ExecutaConsulta(String SQL){
		ResultSet Resultado = null;
		try {
			Statement Comando = this.con.createStatement();
			Resultado = Comando.executeQuery(SQL);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return Resultado;
	}

}
