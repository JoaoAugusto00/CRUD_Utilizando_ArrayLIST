
public class Paciente {
	
	private String Nome; 
	private String Altura;
	private String Sexo;
	private String Peso;
	private String IMC;
	public Paciente(String nome, String altura, String sexo, String peso, String iMC) {
		super();
		Nome = nome;
		Altura = altura;
		Sexo = sexo;
		Peso = peso;
		IMC = iMC;
	}
	public String getNome() {
		return Nome;
	}
	public void setNome(String nome) {
		Nome = nome;
	}
	public String getAltura() {
		return Altura;
	}
	public void setAltura(String altura) {
		Altura = altura;
	}
	public String getSexo() {
		return Sexo;
	}
	public void setSexo(String sexo) {
		Sexo = sexo;
	}
	public String getPeso() {
		return Peso;
	}
	public void setPeso(String peso) {
		Peso = peso;
	}
	public String getIMC() {
		return IMC;
	}
	public void setIMC(String iMC) {
		IMC = iMC;
	}
	
	
	
}
