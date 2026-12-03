import java.util.ArrayList;

public class GestionDeNombres {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> nombres = new ArrayList<>();
		
		nombres.add("Ander");
		nombres.add("Unai");
		nombres.add("Iñigo");
		
		System.out.println("Nombres en la lista");
		
		for (String nombre : nombres) {
			System.out.println("-" + nombre);
		}
		
		System.out.println("El primer nombre es:" + nombres.get(0));
		
		nombres.set(1, "María");
		System.out.println("Despues de cambiar, la lista es: " + nombres);
		
		nombres.remove("Iñigo");
		System.out.println("Despues de eliminar, la lista es: " + nombres);
		
		System.out.println("La lista tiene " + nombres.size() + " elementos");
	}

}
