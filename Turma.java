package com.Escola.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Turma {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int codigo;
	private int ano;
	private String periodo;
	
	public Turma () {
	}
	public Turma(int codigo, int ano, String periodo) {
		this.codigo = codigo;
		this.ano = ano;
		this.periodo = periodo;
	}
	public Long getId() {
		return id;
	}
	public int getCodigo() {
		return codigo;
	}
	public int getAno() {
		return ano;
	}
	public String getPeriodo() {
		return periodo;
	}
	
}
