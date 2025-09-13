package crud_java;

import java.sql.Connection;

import javax.swing.JOptionPane;

public class conexao {
	public Connection conectaBD() {
		Connection conn = null;
		
		try {
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
		}
	}
}
