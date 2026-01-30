package juego;

import java.awt.Image;
import entorno.Entorno;
import java.util.Random;

public class Gnomos {
	double x, y, ancho, alto, escala, velocidad;
	Image imagen;
	boolean tocapiso = false, cambioDireccion = false, murio = false;
	int gravedad = 4, direccion;

	Random random= new Random();
	
	
	public Gnomos(double x, double y, double escala, double velocidad) {
		Random rand= new Random();
		direccion = rand.nextInt();
		this.x = x;
		this.y = y;
		this.escala = escala;
		this.velocidad=velocidad;
		imagen = entorno.Herramientas.cargarImagen("assets/gnomo.png");
		ancho = imagen.getWidth(null)*escala;
		alto = imagen.getHeight(null)*escala;
	}
	
	public double bordeArriba() {
		return y-(alto/2);
	}

	public double bordeAbajo() {
		return y+(alto/2);
	}

	public double bordeIzq() {
		return x-(ancho/2);
	}

	public double bordeDer() {
		return x+(ancho/2);
	}

	public void dibujar(Entorno e) {
			e.dibujarImagen(this.imagen, this.x, this.y, 0, this.escala);
			
	}
	 public void moverHorizontal() { // Movimiento horizontal en base a la direccion (random)
	        if (direccion == 0) {
	            x = x + velocidad * 1.2;
	        } else {
	            x = x - velocidad * 1.2;
	        }
	    }

	    public void moverVer() { 
	        if (!tocapiso) {
	            y = y + gravedad; //Movimiento vertical 
	            if (cambioDireccion = false) {
	            	 Random rand = new Random();
	 	            direccion = rand.nextInt(2);  //Cambio de direccion SOLO CUANDO NO HAYA CAMBIADO ANTES
	 	            cambioDireccion = true; 
	            }
	           
	        }
	        }

	    public void actualizarGnomos() {  //Cuando el gnomo hijo de mil puta esta en el aire Y NO CAMBIO SU DIRECCION TODAVIA
	        if (tocapiso && !cambioDireccion) {
	            Random rand = new Random();
	            direccion = rand.nextInt(2);   //Cambio de direccion OTRA VEZ 
	            cambioDireccion = true;  
	        }
	    }
	    
	    
	    //colisiones necesarias para gnomo.
	   
	    
	    
		public boolean colisionGnomoTortuga(Gnomos gnomo, Tortuga tortuga) {
			return gnomo.bordeDer() > tortuga.bordeIzq() &&
			           gnomo.bordeIzq() < tortuga.bordeDer() &&
			           gnomo.bordeAbajo() > tortuga.bordeArriba() &&
			           gnomo.bordeArriba() < tortuga.bordeAbajo();
		}
	    
		public boolean colisionGnomoPersonaje(Gnomos gnomo, Jugador1 jugador) { 
		    return gnomo.bordeDer() > jugador.bordeIzq() &&
		           gnomo.bordeIzq() < jugador.bordeDer() &&
		           gnomo.bordeAbajo() > jugador.bordeArriba() &&
		           gnomo.bordeArriba() < jugador.bordeAbajo();
		           
		}
	    
		
		
		
}