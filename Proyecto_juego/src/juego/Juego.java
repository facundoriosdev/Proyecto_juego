package juego;


import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
	Jugador1 jugador1;
	Fondo fondo;
	Casagnomos casa;
	
	List<Fuego> fuegos;
	List<Isla> islas;
	List<Gnomos> gnomos;
    List<Tortuga> tortugas;
	
	int ultimognomo = 0, gnomoSalv = 0, gnomoPer = 0, tortugasEliminada = 0, puntaje = 0; 
	
	//ints para las condiciones de victoria y derrota
	boolean ganaste = false, perdiste = false, perdistecaida = false, tocastetortuga = false;
	
	// Variables y métodos propios de cada grupo
	// ...
	
	Juego()
	{
		// Inicializa todos los objetos
		this.entorno = new Entorno(this, "El Jardín de los Gnomos", 800, 600);
		this.jugador1 = new Jugador1(430, 450, 2.8);
	    this.casa = new Casagnomos(408, 40, 3);
	    this.fondo = new Fondo(400, 300, 1);
		this.islas = new ArrayList<>();
	    this.gnomos = new ArrayList<>();
	    this.fuegos = new ArrayList<>();
	    this.tortugas = new ArrayList<>();
		
		// Inicializar lo que haga falta para el juego
		// ...
	    
	    // Creador de islas
	    int k = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                this.islas.add(new Isla((j * entorno.ancho() / (i + 1) - 1 + (10 * j)), 100 * i, 3.5));
                k = k + 1;
            }
		}

		// Inicia el juego!
	
		this.entorno.iniciar();
	}
	
	// Todas las colisiones necesarias

	
	public void muertejugador() {
        if (jugador1.y >= 600) {
        	perdistecaida = true;
        }
        for (Tortuga tortuga : tortugas) {
            if (tortuga.colisionjugadortortuga(jugador1, tortuga)) {
                tocastetortuga = true;
            }
        }
    }

	// Creador de gnomos
	public void crearGnomos() {
        if (gnomos.size() < 4) {
            if (this.entorno.tiempo() % 100 == 0) {
                gnomos.add(new Gnomos(408, 55, 2.5, 1));
            }
        }
	}
	// Movimiento de gnomos
	public void moverGnomos() {
            for (Gnomos gnomo : gnomos) {
                if (gnomo != null) {
                    boolean estaSobreIsla = false;
                    for (Isla isla : islas) {
                        if (isla.colisionPisoGnomo(gnomo, isla)) {
                            gnomo.tocapiso = true;
                            estaSobreIsla = true;
                            break;
                        }
                    }
                    if (!estaSobreIsla) {
                        gnomo.tocapiso = false;
                    }
                    gnomo.moverHorizontal();
                    gnomo.moverVer();
                    gnomo.actualizarGnomos();
                }
            }
        }

	// Destructor de gnomos cuando interactuan con otros objetos o el entorno
	public void destruirGnomos() {
        for (Tortuga t : tortugas) {
            for (Gnomos g : gnomos) {
                if ((g.colisionGnomoTortuga(g, t))) {
                    g.murio = true;
                    gnomoPer = gnomoPer + 1;
                    puntaje = puntaje - 50;
                }
            }
        }
        for (Gnomos g : gnomos) {
        	if(g.y>=350) {
            if ((g.colisionGnomoPersonaje(g, jugador1))) {
                g.murio = true;
                gnomoSalv = gnomoSalv + 1;
                puntaje = puntaje + 50;
            }
        	}
        }
        for (Gnomos g : gnomos) {
            if (g.y > 800) {
                g.murio = true;
                gnomoPer = gnomoPer + 1;
                puntaje = puntaje - 50;
            }
        }
        for (int i = 0; i < gnomos.size(); i++) {
            if (gnomos.get(i).murio) {
                gnomos.remove(i);
            }
        }
    }
	
	// Creador de tortugas
	public void creartortugas() {
		if (this.entorno.tiempo() % 50 == 0) {
			if (tortugas.size() < 3) {
            int random = (int) (Math.random() * 7);
            if (random == 0) {
                tortugas.add(new Tortuga(280, 60, 2.5));
            }
            if (random == 1) {
                tortugas.add(new Tortuga(550, 60, 2.5));
            }
            if (random == 2) {
                tortugas.add(new Tortuga(200, 60, 2.5));
            }
            if (random == 3) {
                tortugas.add(new Tortuga(630, 60, 2.5));
            }
            if (random == 4) {
                tortugas.add(new Tortuga(140, 60, 2.5));
            }
            if (random == 5) {
                tortugas.add(new Tortuga(714, 60, 2.5));
            }
            if (random == 6) {
                tortugas.add(new Tortuga(100, 60, 2.5));
            }
            if (random == 7) {
                tortugas.add(new Tortuga(760, 60, 2.5));
        }
		}
		}
    }
	
	// Movimiento de tortugas
	public void movertortugas() {
        for (Tortuga t : tortugas) {
            for (Isla i : islas) {
                if (i.tortugatocaIsla(t, i)) {
                    t.tocapiso = true;
                    break;
                }
            }
        }
    }
	public void destruirtortugas() {
        for (Tortuga t : tortugas) {
            for (Fuego f : fuegos) {
                if (t.tortugaTocaFuego(t, f)) {
                    t.murio = true;
                    f.murio = true;
                    tortugasEliminada ++;
                    puntaje = puntaje + 100;
                }
            }
        }
        for (int i = 0; i < tortugas.size(); i++) {
            if (tortugas.get(i).murio) {
                tortugas.remove(i);
            }
        }
        for (int i = 0; i < fuegos.size(); i++) {
            if (fuegos.get(i).murio) {
                fuegos.remove(i);
            }
        }
    }
	
	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick()
	{

		// Procesamiento de un instante de tiempo
		// ...
		//DIBUJO DE LAS CLASES
		if (ganaste) {
			fondo.dibujar3(entorno);
			return;
		}
		if (perdiste) {
			fondo.dibujar2(entorno);
			return;
		}
		if(perdistecaida) {
			fondo.dibujar5(entorno);
			return;
		}
		if(tocastetortuga) {
			fondo.dibujar4(entorno);
			return;
		}
		
		
		
		 else {
			 	fondo.dibujar1(entorno);
	            casa.dibujar(entorno);
	            jugador1.dibujar(entorno);
	            creartortugas();
	            for (Tortuga t : tortugas) {
	                t.dibujar(entorno);
	                t.moverVer();
	            }
	            // SET DE LOS MOVIMIENTOS Y CREACION
	            jugador1.MoverVer();
	            moverGnomos();
	            crearGnomos();
	            creartortugas();
	            movertortugas();
	            destruirGnomos();
	            destruirtortugas();
	            muertejugador();
	            
	          
	            for (Tortuga t : tortugas) {
	                t.dibujar(entorno);
	            }
	            
	         // GENERACION DE ISLAS[]
	            for (Isla e : islas) {
	                e.dibujar(entorno);
	            }

	            for (Isla isla : islas) {
	                if (isla.colisionPiso(jugador1, isla)) {
	                    jugador1.tocapiso = true;
	                    break;
	                } else if (isla.colisionTecho(jugador1, isla)) {
	                    jugador1.enSalto = false;
	                } else if (isla.colisionLadoIzq(jugador1, isla)) {
	                    jugador1.x = isla.bordeIzq() - jugador1.ancho / 2;
	                } else if (isla.colisionLadoDer(jugador1, isla)) {
	                    jugador1.x = isla.bordeDer() + jugador1.ancho / 2;
	                } else {
	                    jugador1.tocapiso = false;
	                }
	            }
	            // GENERACION DE GNOMOS
	            for (Gnomos gnomo : gnomos) {
	                gnomo.dibujar(entorno);

	            }
	            // GENERACION DE TORTUGAS
	            for (Tortuga t : tortugas) {

	                for (Isla i : islas) {
	                    if (i.tortugatocaIsla(t, i)) {

	                        if (i.tocaislaBordeTortuga(t, i)) {
	                            t.tocapiso = true;
	                            t.moverInicial(1, entorno);

	                        } else {

	                            t.tocapiso = true;
	                            t.cambiarDireccion(1, entorno);
	                        }
	                    }
	                }
	            }
	         // GENERACION DE FUEGO
	            for (Fuego fuego : fuegos) {
	                fuego.actualizar();
	                fuego.dibujar(entorno);
	            }

	            // chequearTeclas(){}
	            if (entorno.estaPresionada(entorno.TECLA_DERECHA)) {
	                jugador1.MoverHor(4, entorno);
	                jugador1.direccion = 1;
	            }
	            if (entorno.estaPresionada(entorno.TECLA_IZQUIERDA)) {
	                jugador1.MoverHor(-4, entorno);
	                jugador1.direccion = -1;
	            }
	            if (entorno.sePresiono(entorno.TECLA_ARRIBA)) {
	                jugador1.saltar();
	            }
	            if (entorno.sePresiono('c')) {
	                Fuego fuego = new Fuego(jugador1.x, jugador1.y, 1, jugador1.getDireccion());
	                fuegos.add(fuego);
	            }
	            
	            if (gnomoPer >= 10) {
	            	perdiste = true;
	            }
	            if (gnomoSalv >= 10) {
	            	ganaste = true;
	            }
		// AYUDA PARA LAS COORDENADAS DEL MOUSE Y SET DEL TIEMPO
        // entorno.escribirTexto(""+entorno.getFrames(),200,20);
		
		this.entorno.cambiarFont("Calibri", 15, Color.black);
		entorno.escribirTexto("Gnomos salvados: " + gnomoSalv, 10, 20);
		entorno.escribirTexto("Gnomos perdidos: " + gnomoPer, 10, 35);
		entorno.escribirTexto("Tortugas eliminadas: " + tortugasEliminada, 10, 50);
		entorno.escribirTexto("Puntaje: " + puntaje, 10, 65);
		 } 
    }

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Juego juego = new Juego();
    }
}
	
	           