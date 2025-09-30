
public class Automotores {
	//  Classe pai: herança
	float quantidadeCombustivelAt;
	String marcaAt;
	String modeloAt;
	
	// Construtores:
	public Automotores(){
		
	}
	
	public void setQuantidadeCombustivel(float p){
		this.quantidadeCombustivelAt = p;
	}
	
	public void setMarca(String p){
		this.marcaAt = p;
	}
	
	public void setModelo(String p){
		this.modeloAt = p;
	}
	
	public float getQuantidadeCombustivel(){
		return quantidadeCombustivelAt;
	}
	
	
}
