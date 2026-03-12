package br.com.fiapride.model;

public class Veiculo {

	private String pessoa;
	private String placa;
	private double gas;

	public Veiculo(String pessoa, String placa) {
		this.setPessoa(pessoa);
		this.setPlaca(placa);
		this.setGas(0);
	}

	public String getPessoa() {
		return this.pessoa;
	}

	public String getPlaca() {
		return this.placa;
	}

	public double getGas() {
		return this.gas;
	}

	public void gas(double quantidade) {
		this.gas += quantidade;
	}
	
	public void gastar(double quantidade) {
		this.gas -= quantidade;

		if (this.gas < 0) {
			this.gas = 0;
		}
	}

	private void setPessoa(String pessoa) {
		this.pessoa = pessoa;
	}

	private void setPlaca(String placa) {
		this.placa = placa;
	}

	private void setGas(double volume) {
		this.gas = volume;
		if (this.gas < 0.0) {
			this.gas = 0.0;
		}
	}
}