package br.com.agenda.servlet.modelo;

public class PacienteAdd {
	private int Cod_Pac;
	private String Nome;
	private String RG;
	private String CPF;
	private String Endereco;
	private String Telefone;
	private String Nascimento;

	public int getCod_Pac() {
		return Cod_Pac;
	}

	public void setCod_Pac(int Cod_Pac) {
		this.Cod_Pac = Cod_Pac;
	}
        
	public String getNome() {
		return Nome;
	}

	public void setNome(String Nome) {
		this.Nome = Nome;
	}

	public String getRG() {
		return RG;
	}

	public void setRG(String RG) {
		this.RG = RG;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String CPF) {
		this.CPF = CPF;
	}

	public String getEndereco() {
		return Endereco;
	}

	public void setEndereco(String Endereco) {
		this.Endereco = Endereco;
	}
        
	public String getTelefone() {
		return Telefone;
	}

	public void setTelefone(String Telefone) {
		this.Telefone = Telefone;
	}
        
	public String getNascimento() {
		return Nascimento;
	}

	public void setNascimento(String Nascimento) {
		this.Nascimento = Nascimento;
	}
}
