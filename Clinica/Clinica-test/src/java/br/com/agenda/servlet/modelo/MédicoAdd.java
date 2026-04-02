package br.com.agenda.servlet.modelo;

public class MédicoAdd {
	private int Cod_Med;
	private String CRM;
	private String Nome;
	private double Salario;
	private String Especialidade;

	public int getCod_Med() {
		return Cod_Med;
	}

	public void setCod_Med(int Cod_Med) {
		this.Cod_Med = Cod_Med;
	}
        
	public String getCRM() {
		return CRM;
	}

	public void setCRM(String CRM) {
		this.CRM = CRM;
	}

	public String getNome() {
		return Nome;
	}

	public void setNome(String Nome) {
		this.Nome = Nome;
	}

	public String getEspecialidade() {
		return Especialidade;
	}

	public void setEspecialidade(String Especialidade) {
		this.Especialidade = Especialidade;
	}

	public double getSalario() {
		return Salario;
	}

	public void setSalario(double Salario) {
		this.Salario = Salario;
	}
}
