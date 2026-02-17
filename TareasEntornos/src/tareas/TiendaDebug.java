package tareas;

import java.util.ArrayList;

public class TiendaDebug {
	public static void main(String[] args) {
		
		ArrayList<Double> precios = new ArrayList<>();
		
		precios.add(40.0);
		precios.add(60.0);
		precios.add(100.0);
		
		double total = calcularTotal(precios);
		total = aplicarDescuento(total, true);
		double media = calcularMedia(precios);
		
		System.out.println("TOTAL FINAL: " + total);
		System.out.println("PRECIO MEDIO: " + media);
	}

	public static double calcularTotal(ArrayList<Double> precios) {
		
		//Si no se quita el "igual" del menor o igual, se sale del rango máximo
		double total = 0;
		for (int i = 0; i < precios.size(); i++) {
			total += precios.get(i);
		}
		return total;
	}

	public static double aplicarDescuento(double total, boolean vip) {
		
		//Deberia ser if (vip == true), de la otra manera estamos asignando ese valor siempre
		if (vip == true) {
			total = total - total * 15 / 100;
		}
		if (total > 150) {
			total = total - 20;
		}
		return total;
	}

	public static double calcularMedia(ArrayList<Double> precios) {
		
		double suma = 0;
		for (Double p : precios) {
			suma += p;
		}
		
		//Se debería quitar el -1 ya que si no
		//si solo existiese un elemento estariamos dividiendo entre 0
		return suma / (precios.size() - 1);
	}
}
