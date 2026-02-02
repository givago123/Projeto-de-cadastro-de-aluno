package entities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class RegistroAcademico {
	
	private static final SimpleDateFormat sft = new SimpleDateFormat("dd/MM");
	
	private String nomeDoAluno;
	private Integer numeroDaMatricula;
	private Date dataDeNascimento;
	private Integer anoDeMatricula;
	private Double mensalidade;

	
	public RegistroAcademico(String nomeDoAluno, Integer numeroDaMatricula, Date dataDeNascimento,
			Integer anoDeMatricula) {
		this.nomeDoAluno = nomeDoAluno;
		this.numeroDaMatricula = numeroDaMatricula;
		this.dataDeNascimento = dataDeNascimento;
		this.anoDeMatricula = anoDeMatricula;
	}


	public RegistroAcademico(String nomeDoAluno, Integer numeroDaMatricula, Date dataDeNascimento,
			Integer anoDeMatricula, Double mensalidade) {
		this.nomeDoAluno = nomeDoAluno;
		this.numeroDaMatricula = numeroDaMatricula;
		this.dataDeNascimento = dataDeNascimento;
		this.anoDeMatricula = anoDeMatricula;
		this.mensalidade = mensalidade;
	
	}


	public String getNomeDoAluno() {
		return nomeDoAluno;
	}

	public void setNomeDoAluno(String nomeDoAluno) {
		this.nomeDoAluno = nomeDoAluno;
	}

	public Integer getNumeroDaMatricula() {
		return numeroDaMatricula;
	}

	public void setNumeroDaMatricula(Integer numeroDaMatricula) {
		this.numeroDaMatricula = numeroDaMatricula;
	}

	public Date getDataDeNascimento() {
		return dataDeNascimento;
	}

	public void setDataDeNascimento(Date dataDeNascimento) {
		this.dataDeNascimento = dataDeNascimento;
	}

	public Integer getAnoDeMatricula() {
		return anoDeMatricula;
	}

	public void setAnoDeMatricula(Integer anoDeMatricula) {
		this.anoDeMatricula = anoDeMatricula;
	}

	public Double getMensalidade() {
		return mensalidade;
	}

	public void setMensalidade(Double mensalidade) {
		this.mensalidade = mensalidade;
	}


	public Double calculoMensalidade() {
			return mensalidade *= 0.5;
	}

	@Override
	public String toString() {
		return "Nome do Aluno: " + nomeDoAluno + ","
				+ "\nNumero da Matricula: " + numeroDaMatricula + ","
				+ "\nData de Nascimento: " + sft.format(dataDeNascimento) + ","
				+ "\nAno de Matricula: " + anoDeMatricula + ","
				+ "\nMensalidade: R$ ";
	}

}
