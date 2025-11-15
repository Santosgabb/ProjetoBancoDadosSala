package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	// classe conecta cm o banco
	private static final String URL = "jdbc:mysql://localhost:3306/meuBancoUsuario";
	private static final String USUARIO = "root";
	private static final String SENHA = "@Gr2304";

	// metodo que conecta cm banco d dados
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, SENHA);
	}

}
