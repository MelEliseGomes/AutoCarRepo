
public class Caminhoes {
	
	// Atributo
	int toneladaCargaAt;
	
	// Método construtor: define o que será passado no objeto
	public Caminhoes(int toneladaPar){
		this.toneladaCargaAt = toneladaPar;
	}
	
	//Getters
		public int pegarTonelada(){
			return toneladaCargaAt;
		}
		
		//Setters: Alterar os valores
		public void alterarTonelada(int toneladaPar){
			this.toneladaCargaAt = toneladaPar;
		}
		
}
