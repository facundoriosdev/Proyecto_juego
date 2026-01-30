package juego;

import java.awt.Image;
import java.util.Random;
import entorno.Entorno;


public class Tortuga {
	double x, y, ancho, alto, escala, direccion, velocidadCaida;
	Image imagen, imagenizq;
	boolean tocapiso, estaenaire, movimiento, murio;
	Random random= new Random();
	
	
	public Tortuga(double x, double y, double escala) {
		Random rand= new Random();
		direccion = rand.nextInt(2);
		this.x = x;
		this.y = y;
		this.escala = escala;
		imagen = entorno.Herramientas.cargarImagen("assets/Tortuga.png");
		imagenizq = entorno.Herramientas.cargarImagen("assets/tortugaizq.png");
		ancho = imagen.getWidth(null)*escala;
		alto = imagen.getHeight(null)*escala;

		velocidadCaida = 0;
		
		tocapiso= false;
		estaenaire= false;
		movimiento=false;
		murio = false;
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
		if (direccion == 1) {
            e.dibujarImagen(this.imagenizq, this.x, this.y, 0, this.escala);
        } 
		else 
            e.dibujarImagen(this.imagen, this.x, this.y, 0, this.escala);
        }
	
	public void moverVer() {
		if(!tocapiso) {
			y=y+3+velocidadCaida;
			velocidadCaida += 0.2;
		}
		if (tocapiso) {
			velocidadCaida = 0;
		}
	}
	
	public void cambiarDireccion(double horizontal, Entorno e) {
		
		
		if(direccion%2==0) {
			
			x=x+horizontal*-1;	
			direccion=1;
		}
		else {
			x=x+horizontal*1;
			direccion=0;
		}
	}
		

	
	public void moverInicial(double horizontal, Entorno e) {
		
		if(direccion%2==0) {
			x=x+horizontal*1;		
		}
		if (direccion%2!=0) {
			x=x+horizontal*-1;
		}
		
	}
	public boolean colisionjugadortortuga(Jugador1 j, Tortuga t) {
        return t.bordeDer() > j.bordeIzq() && t.bordeIzq() < j.bordeDer() && j.bordeAbajo() > t.bordeArriba()
                && j.bordeArriba() < t.bordeAbajo();
	}
	
	public boolean tortugaTocaFuego(Tortuga t, Fuego f) {
        return t.bordeDer() > f.bordeIzq() && t.bordeIzq() < f.bordeDer() && t.bordeAbajo() > f.bordeArriba()
                && t.bordeArriba() < f.bordeAbajo();
    }
}
		
		
		
	
	



