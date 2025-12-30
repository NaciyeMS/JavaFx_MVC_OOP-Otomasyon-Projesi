package config;

import java.lang.invoke.StringConcatFactory;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	private static final String DATABASE_NAME="kutuphane";
	private static final String DB_URL="jdbc:mysql://localhost/" + DATABASE_NAME +
			"?useSSL=false&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";
	private static final String DB_USER="root";
	private static final String DB_PASSWORD="";
	
	private static Connection connection;
	private DatabaseConnection() {}
	
	public static Connection getConnection() {
		try {
			if(connection==null||connection.isClosed()) {
				connection=DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
				System.out.println("mysql veri tabanına başarılı bağlantı");
			}
		} catch (SQLException e) {
			System.err.println("mysql veri tabanına bağlantı gerçekleşmiyor");
			e.printStackTrace();
		}
		return connection;
	}
	public static void closeConnection() {
		if(connection!=null) {
			try {
				connection.close();
				System.out.println("kapatıldı");
			} catch (SQLException e) {
				System.out.println("bağlanı kapatılamadı");
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
	}


}
