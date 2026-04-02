package br.com.agenda.servlet.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import br.com.agenda.servlet.modelo.MédicoAdd;
import br.com.agenda.servlet.conexao.ConnectionFactory;

public class ContatoMed {

    private final Connection connection;

        public ContatoMed() throws SQLException {
            ConnectionFactory CF = new ConnectionFactory();
            this.connection = CF.getConnection();
	}

	public ContatoMed(Connection connection) {
            this.connection = connection;
	}

	public void adiciona(MédicoAdd medico) {
		try {
			String sql = "insert into Medicos (CRM, Nome, Salario, Especialidade) values (?,?,?,?)";
			PreparedStatement stmt = connection.prepareStatement(sql);

			stmt.setString(1, medico.getCRM());
			stmt.setString(2, medico.getNome());
			stmt.setDouble(3, medico.getSalario());
			stmt.setString(4, medico.getEspecialidade());

			stmt.execute();
			stmt.close();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public List<MédicoAdd> getLista() {
		try {
			List<MédicoAdd> medicos = new ArrayList<>();
                    try (PreparedStatement stmt = this.connection.prepareStatement("select * from Medicos"); 
                            
                        ResultSet rs = stmt.executeQuery()) {
                        
                        while(rs.next()) {
                            MédicoAdd medico = new MédicoAdd();
                            //popula o objeto Medico
                            medico.setCRM(rs.getString("CRM"));
                            medico.setNome(rs.getString("Nome"));
                            medico.setSalario(rs.getDouble("Salario"));
                            medico.setEspecialidade(rs.getString("Especialidade"));
                            
                            //adiciona o medico na lista
                            medicos.add(medico);
                        }
                        
                    }

                    return medicos;
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void exclui(MédicoAdd medico) {
		String sql = "delete from Medicos where Cod_Med=?";
		try {
			PreparedStatement stmt = this.connection.prepareStatement(sql);
			stmt.setInt(1, medico.getCod_Med());
			stmt.execute();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void atualiza(MédicoAdd medico) {
		String sql = "update Medicos set CRM = ?, Nome = ?, Salario = ?, Especialidade = ? where Cod_Med = ?";
		try {
			PreparedStatement stmt = this.connection.prepareStatement(sql);
			stmt.setString(1, medico.getCRM());
			stmt.setString(2, medico.getNome());
			stmt.setDouble(3, medico.getSalario());
			stmt.setString(4, medico.getEspecialidade());
			stmt.setInt(5, medico.getCod_Med());

			stmt.execute();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
}
