package juego;

import java.awt.Image;
import entorno.Entorno;
import java.util.Random;

public class Fondo {
	double x, y, ancho, alto, escala ;
	Image imagen1, imagen2, imagen3, imagen4, imagen5;
	
	public Fondo(double x, double y, double escala) {
		this.x = x;
		this.y = y;
		this.escala = escala;
		imagen1 = entorno.Herramientas.cargarImagen("assets/fondo1.png");
		imagen2 = entorno.Herramientas.cargarImagen("assets/fondo2.png");
		imagen3 = entorno.Herramientas.cargarImagen("assets/fondo3.png");
		imagen4 = entorno.Herramientas.cargarImagen("assets/fondo4.png");
		imagen5 = entorno.Herramientas.cargarImagen("assets/fondo5.png");
		ancho = imagen1.getWidth(null)*escala;
		alto = imagen1.getHeight(null)*escala;
	}
		
	public void dibujar1(Entorno e) {
			e.dibujarImagen(this.imagen1, this.x, this.y, 0, this.escala);
	}		
	public void dibujar2(Entorno e) {
		e.dibujarImagen(this.imagen2, this.x, this.y, 0, this.escala);
}		
	public void dibujar3(Entorno e) {
		e.dibujarImagen(this.imagen3, this.x, this.y, 0, this.escala);
}	
	public void dibujar4(Entorno e) {
		e.dibujarImagen(this.imagen4, this.x, this.y, 0, this.escala);
}		

	public void dibujar5(Entorno e) {
		e.dibujarImagen(this.imagen5, this.x, this.y, 0, this.escala);
}	
}