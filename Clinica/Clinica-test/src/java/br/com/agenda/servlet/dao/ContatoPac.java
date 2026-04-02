package br.com.agenda.servlet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.agenda.servlet.modelo.PacienteAdd;
import br.com.agenda.servlet.conexao.ConnectionFactory;

public class ContatoPac {

    private final Connection connection;

        public ContatoPac() throws SQLException {
            ConnectionFactory CF = new ConnectionFactory();
            this.connection = CF.getConnection();
	}

	public ContatoPac(Connection connection) {
            this.connection = connection;
	}

	public void adiciona(PacienteAdd paciente) {
		try {
			String sql = "insert into pacientes (Nome, RG, CPF, Endereco, Telefone, Nascimento) values (?,?,?,?,?,?)";
			PreparedStatement stmt = connection.prepareStatement(sql);

			stmt.setString(1, paciente.getNome());
			stmt.setString(2, paciente.getRG());
			stmt.setString(3, paciente.getCPF());
			stmt.setString(4, paciente.getEndereco());
			stmt.setString(5, paciente.getTelefone());
			stmt.setString(6, paciente.getNascimento());

			stmt.execute();
			stmt.close();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public List<PacienteAdd> getLista() {
		try {
			List<PacienteAdd> pacientes = new ArrayList<>();
                    try (PreparedStatement stmt = this.connection.prepareStatement("select * from pacientes"); 
                            
                        ResultSet rs = stmt.executeQuery()) {
                        
                        while(rs.next()) {
                            PacienteAdd paciente = new PacienteAdd();
                            //popula o objeto pacientes
                            paciente.setNome(rs.getString("Nome"));
                            paciente.setRG(rs.getString("RG"));
                            paciente.setCPF(rs.getString("CPF"));
                            paciente.setEndereco(rs.getString("Endereco"));
                            paciente.setTelefone(rs.getString("Telefone"));
                            paciente.setNascimento(rs.getString("Nascimento"));
                            
                            //adiciona o Paciente na lista
                            pacientes.add(paciente);
                        }
                        
                    }

                    return pacientes;
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void exclui(PacienteAdd paciente) {
		String sql = "delete from pacientes where Cod_Pac=?";
		try {
			PreparedStatement stmt = this.connection.prepareStatement(sql);
			stmt.setInt(1, paciente.getCod_Pac());
			stmt.execute();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void atualiza(PacienteAdd paciente) {
		String sql = "update pacientes set Nome = ?, RG = ?, CPF = ?, Endereco = ?, Telefone = ?, Nascimento = ? where Cod_Pac = ?";
		try {
			PreparedStatement stmt = this.connection.prepareStatement(sql);
			stmt.setString(1, paciente.getNome());
			stmt.setString(2, paciente.getRG());
			stmt.setString(3, paciente.getCPF());
			stmt.setString(4, paciente.getEndereco());
			stmt.setString(5, paciente.getTelefone());
			stmt.setString(6, paciente.getNascimento());
			stmt.setInt(7, paciente.getCod_Pac());

			stmt.execute();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
}
