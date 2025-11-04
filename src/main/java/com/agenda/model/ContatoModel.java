package com.agenda.model;
import java.util.Date;

public class ContatoModel {
	private String nome;
	private String endereco;
	private String email;
	private Date dataNascimento;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	@Override
	public String toString() {
		return "Contato: " + nome + "\r" + "Endereço: " + endereco + "\r" + "E-mail: "
				+ email + "\r" + "Data de Nascimento: " + dataNascimento;
	}

}
