import java.util.Random;

import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN = 10;
    private final int SEPARACION = 40;
    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        /*
         * for (int i = 0; i < TOTAL_CARTAS; i++) {
         * Carta carta=cartas[i];
         * carta.mostrar(pnl, , );
         * }
         */
        int posicion = MARGEN + TOTAL_CARTAS * SEPARACION;
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN);
            posicion -= SEPARACION;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        String resultado = "No se encontraron grupos";
        // calcular los contadres de las cartas
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        // validar si hubo grupos
        boolean hayGrupos = false;
        for (int contador : contadores) {
            if (contador >= 2) {
                hayGrupos = true;
                break;
            }
        }

        // obtener los grupos
        if (hayGrupos) {
            resultado = "Se hallaron los siguientes grupos:\n";

            for (int i = 0; i < contadores.length; i++) {
                int contador = contadores[i];
                if (contador >= 2) {
                    resultado += Grupo.values()[contador] + " de " + NombreCarta.values()[i] + "\n";
                }

            }
        }

        return resultado;
    }  

public String getEscaleras() {
    String resultado = "No se encontraron escaleras";

    int[][] cartasPorPinta = new int[4][13]; 
   
    for (Carta carta : cartas) {
        int valor = carta.obtenerValor();       
        int pinta = carta.getPinta().ordinal(); 
        cartasPorPinta[pinta][valor - 1] = 1;   
    }

    String escalerasEncontradas = "";
    for (int p = 0; p < cartasPorPinta.length; p++) {
        int contador = 0;
        int inicio = -1;

        for (int v = 0; v < 13; v++) {
            if (cartasPorPinta[p][v] == 1) {
                if (contador == 0) {
                    inicio = v; 
                }
                contador++;
            } else {
                if (contador >= 3) {
                    
                    for (int i = inicio; i <= v - 1; i++) {
                        String nombreCarta;
                        if (i + 1 == 1) nombreCarta = "AS";
                        else if (i + 1 == 11) nombreCarta = "JACK";
                        else if (i + 1 == 12) nombreCarta = "QUEEN";
                        else if (i + 1 == 13) nombreCarta = "KING";
                        else nombreCarta = String.valueOf(i + 1);

                        escalerasEncontradas += nombreCarta + " de " + Pinta.values()[p] + ", ";
                    }
                    escalerasEncontradas = escalerasEncontradas.substring(0, escalerasEncontradas.length() - 2) + "\n";
                }
                contador = 0;
            }
        }
        
        if (contador >= 3) {
            for (int i = inicio; i <= 12; i++) {
                String nombreCarta;
                if (i + 1 == 1) nombreCarta = "AS";
                else if (i + 1 == 11) nombreCarta = "JACK";
                else if (i + 1 == 12) nombreCarta = "QUEEN";
                else if (i + 1 == 13) nombreCarta = "KING";
                else nombreCarta = String.valueOf(i + 1);

                escalerasEncontradas += nombreCarta + " de " + Pinta.values()[p] + ", ";
            }
            escalerasEncontradas = escalerasEncontradas.substring(0, escalerasEncontradas.length() - 2) + "\n";
        }
    }

    if (!escalerasEncontradas.equals("")) {
        resultado = "Se hallaron las siguientes escaleras:\n" + escalerasEncontradas;
    }

    return resultado;
    }

public int puntaje() {

    boolean[] usadas = new boolean[TOTAL_CARTAS];
    
    int[] contadores = new int[NombreCarta.values().length];
    for (Carta carta : cartas) {
        contadores[carta.getNombre().ordinal()]++;
    }
    for (int i = 0; i < TOTAL_CARTAS; i++) {
        Carta carta = cartas[i];
        if (contadores[carta.getNombre().ordinal()] >= 2) {
            usadas[i] = true; 
        }
    }

    //identificar cartas en escaleras 
    int[][] cartasPorPinta = new int[4][13]; 
    for (int i = 0; i < TOTAL_CARTAS; i++) {
        int valor = cartas[i].obtenerValor();
        int pinta = cartas[i].getPinta().ordinal();
        cartasPorPinta[pinta][valor - 1] = 1;
    }

    for (int p = 0; p < 4; p++) {
        int contador = 0;
        int inicio = -1;
        for (int v = 0; v < 13; v++) {
            if (cartasPorPinta[p][v] == 1) {
                if (contador == 0) inicio = v;
                contador++;
            } else {
                if (contador >= 3) {
                    for (int j = 0; j < TOTAL_CARTAS; j++) {
                        int valor = cartas[j].obtenerValor();
                        if (cartas[j].getPinta().ordinal() == p && valor - 1 >= inicio && valor - 1 <= v - 1) {
                            usadas[j] = true;
                        }
                    }
                }
                contador = 0;
            }
        }
        if (contador >= 3) {

            for (int j = 0; j < TOTAL_CARTAS; j++) {
                int valor = cartas[j].obtenerValor();
                if (cartas[j].getPinta().ordinal() == p && valor - 1 >= inicio && valor - 1 <= 12) {
                    usadas[j] = true;
                }
            }
        }
    }

    //calcular el puntaje solo de las cartas NOO usadas
    int puntaje = 0;
    for (int i = 0; i < TOTAL_CARTAS; i++) {
        if (!usadas[i]) {
            int valor = cartas[i].obtenerValor();
            if (valor == 1 || valor >= 11) {
                puntaje += 10;
            } else {
                puntaje += valor;
            }
        }
    }

    return puntaje;
    }

}
