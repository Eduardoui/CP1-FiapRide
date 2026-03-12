package br.com.fiapride;
import br.com.fiapride.model.*;

public class SistemaPrincipal {
	
	public static void main(String[] args) {
		System.out.println(" Iniciando sistema Fiapride ");
		System.out.println("............................");
		
		Veiculo v1 = new Veiculo("Roberto", "CCC-4321");
		Veiculo v2 = new Veiculo("Jéssica", "BBB-1234");
		Veiculo v3 = new Veiculo("Lorena", "CBA-2143");
		
		v1.gas(200.0);
		v1.gastar(50.0);
		
		v2.gas(150.0);
		v2.gastar(70.0);
		
		v3.gas(300.0);
		v3.gastar(10.0);
		
		System.out.println("Dono: " + v1.getPessoa());
		System.out.println("Placa: " + v1.getPlaca());
		System.out.println("Gasolina: " + v1.getGas());
		System.out.println("-------------------");
		
		System.out.println("Dona: " + v2.getPessoa());
		System.out.println("Placa: " + v2.getPlaca());
		System.out.println("Gasolina: " + v2.getGas());
		System.out.println("-------------------");
		
		System.out.println("Dona: " + v3.getPessoa());
		System.out.println("Placa: " + v3.getPlaca());
		System.out.println("Gasolina: " + v3.getGas());
		System.out.println("-------------------");
		
	}
}