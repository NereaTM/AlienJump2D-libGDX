package com.svalero.alienjump.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorRanking {

    private static final String PREFS_NAME = "alienjump_ranking";
    private static final int MAX_ENTRADAS = 10;

    // Cada entrada del ranking tiene un nombre y una puntuación
    public static class Entrada implements Comparable<Entrada> {
        public final String nombre;
        public final int puntuacion;

        public Entrada(String nombre, int puntuacion) {
            this.nombre = nombre;
            this.puntuacion = puntuacion;
        }

        @Override
        public int compareTo(Entrada otra) {
            // Ordeno de mayor a menor puntuación
            return Integer.compare(otra.puntuacion, this.puntuacion);
        }
    }

    // Devuelve la lista de entradas ordenada de mayor a menor puntuación
    public static List<Entrada> getEntradas() {
        Preferences prefs = Gdx.app.getPreferences(PREFS_NAME);
        List<Entrada> lista = new ArrayList<>();
        for (int i = 0; i < MAX_ENTRADAS; i++) {
            String nombre = prefs.getString("nombre_" + i, null);
            if (nombre == null) break;
            int pts = prefs.getInteger("puntos_" + i, 0);
            lista.add(new Entrada(nombre, pts));
        }
        Collections.sort(lista);
        return lista;
    }

    // Devuelve true si la puntuación es suficiente para entrar en el top 10
    public static boolean esTopTen(int puntuacion) {
        List<Entrada> lista = getEntradas();
        if (lista.size() < MAX_ENTRADAS) return true;
        return puntuacion > lista.get(lista.size() - 1).puntuacion;
    }

    // Guarda una nueva entrada y se queda solo con el top 10
    public static void guardar(String nombre, int puntuacion) {
        List<Entrada> lista = getEntradas();
        // Si el nombre está vacío lo guardo como "???"
        lista.add(new Entrada(nombre.trim().isEmpty() ? "???" : nombre.trim(), puntuacion));
        Collections.sort(lista);
        if (lista.size() > MAX_ENTRADAS) lista = lista.subList(0, MAX_ENTRADAS);

        Preferences prefs = Gdx.app.getPreferences(PREFS_NAME);
        prefs.clear();
        for (int i = 0; i < lista.size(); i++) {
            prefs.putString("nombre_" + i, lista.get(i).nombre);
            prefs.putInteger("puntos_" + i, lista.get(i).puntuacion);
        }
        prefs.flush();
    }
}
