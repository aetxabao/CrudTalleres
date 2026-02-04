package edu.masanz.da.ct.dao;

import edu.masanz.da.ct.dto.Taller;

import java.util.HashMap;
import java.util.Map;

public class DaoTallerMap {

    private static int contador = 1;

    private Map<Integer, Taller> mapa;

    public DaoTallerMap() {
        mapa = new HashMap<>();
        initData();
    }

    private void initData() {
        insertTaller(new Taller("Cocina Vietnamita",
                "Aprende a cocinar desde rollitos vietnamitas hasta el famoso pho",
                45.0, "2026-02-07", "20:00", 8));
        insertTaller(new Taller("Yoga para torpes",
                "Empieza a hacer yoga aunque no seas muy ágil",
                25.0, "2026-02-10", "17:30", 16));
        insertTaller(new Taller("Juegos en familia",
                "Ven a pasar un rato y jugar con tu familia",
                10.0, "2026-02-14", "11:30", 6));
    }

    public int insertTaller(Taller taller) {
        mapa.put(contador++, taller);
        return contador - 1;
    }

    public boolean updateTaller(int numero, Taller taller) {
        mapa.put(numero, taller);
        return true;
    }

    public boolean deleteTaller(int numero) {
        return mapa.remove(numero) != null;
    }

    public Taller getTaller(int numero) {
        return mapa.get(numero);
    }

    public Map<Integer,Taller> getTalleresNumerados() {
        return mapa;
    }
}
