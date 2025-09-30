
public class ClassePrincipal {
	
	//Onde o programa deve ser executado
	//Metodo = public/private + tipo
	public static void main(String[] args) {
		
		// Construtor obriga passar toneladas
		Caminhoes cam_obj_1 = new Caminhoes(5);
		
		System.out.println(cam_obj_1.pegarTonelada()); //sysout + ctrl + Space
		
		cam_obj_1.alterarTonelada(7);
		
		System.out.println(cam_obj_1.pegarTonelada());
		
		//Construtor vazio
		Carros c1 = new Carros();
		c1.setPortas(3);
		
		
		
		
	}
}

