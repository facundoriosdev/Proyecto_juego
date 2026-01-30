package juego;
import java.awt.Image;

import entorno.Entorno;

public class Isla {
	
		
		double x, y, ancho, alto, escala;
		Image imagen;
		
		public Isla(double x, double y, double escala) {
			
			this.x = x;
			this.y = y;
			this.escala = escala;
			imagen = entorno.Herramientas.cargarImagen("assets/isla.png");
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
		
		
		public boolean colisionLadoDer(Jugador1 jugador1, Isla isla) {
		    return jugador1.bordeIzq() <= isla.bordeDer() && 
		           jugador1.bordeDer() > isla.bordeDer() && 
		           jugador1.bordeAbajo() > isla.bordeArriba() && 
		           jugador1.bordeArriba() < isla.bordeAbajo();
		}
		
		
		public boolean colisionLadoIzq(Jugador1 jugador1, Isla isla) {
		    return jugador1.bordeDer() >= isla.bordeIzq() && 
		           jugador1.bordeIzq() < isla.bordeIzq() && 
		           jugador1.bordeAbajo() > isla.bordeArriba() && 
		           jugador1.bordeArriba() < isla.bordeAbajo();
		}
		
		public boolean colisionPiso(Jugador1 jugador1, Isla isla) {
		    return Math.abs (jugador1.bordeAbajo() - isla.bordeArriba()) < 2 && 
		    (jugador1.bordeDer() > isla.bordeIzq() && jugador1.bordeIzq() < isla.bordeDer());
		}
		
		public boolean colisionTecho(Jugador1 jugador1, Isla isla) {
		    return Math.abs (jugador1.bordeArriba() - isla.bordeAbajo()) < 7 && 
		    (jugador1.bordeDer() > isla.bordeIzq() && jugador1.bordeIzq() < isla.bordeDer());
		}
		
		public boolean tortugatocaIsla(Tortuga tortuga, Isla i) {
	        return Math.abs(tortuga.bordeAbajo() - i.bordeArriba()) < 5
	                && (tortuga.bordeDer() > i.bordeIzq() && tortuga.bordeIzq() < i.bordeDer());
	    }
		
		public boolean tocaislaBordeTortuga(Tortuga tortuga, Isla i) {
			return (tortuga.bordeIzq() >= i.bordeIzq() && tortuga.bordeDer() <= i.bordeDer());
		}
		
		 public boolean colisionPisoGnomo(Gnomos gnomo, Isla isla) {
			    return Math.abs(gnomo.bordeAbajo() - isla.bordeArriba()) < 2 && 
			           (gnomo.bordeDer() > isla.bordeIzq() && gnomo.bordeIzq() < isla.bordeDer());
			}
}
