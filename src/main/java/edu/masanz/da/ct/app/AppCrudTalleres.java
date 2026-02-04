package edu.masanz.da.ct.app;

import edu.masanz.da.ct.dao.DaoTallerMap;
import edu.masanz.da.ct.dto.Taller;
import edu.masanz.da.ct.gui.Gui;

import java.util.Map;

public class AppCrudTalleres {

    private DaoTallerMap dao;

    public AppCrudTalleres() {
        dao = new DaoTallerMap();
    }

    public void run() {

        Gui.printMenu();
        int opcion = Gui.leerOpcion();

        while (opcion != 0) {
            switch (opcion) {
                case 1:
                    insertarTaller();
                    break;
                case 2:
                    actualizarTaller();
                    break;
                case 3:
                    borrarTaller();
                    break;
                case 4:
                    buscarTaller();
                    break;
                case 5:
                    listarResumenTalleres();
                    break;

            }
            Gui.printMenu();
            opcion = Gui.leerOpcion();
        }

        System.out.println("FIN");
    }

    private void insertarTaller() {
        Taller taller = Gui.leerTaller();
        int numero = dao.insertTaller(taller);
        Gui.mostrarTaller(numero, taller);
    }

    private void actualizarTaller() {
        int numero = Gui.leerNumero();
        Taller taller = Gui.leerTaller();
        boolean resultado = dao.updateTaller(numero, taller);
        Gui.mostrarResultado(resultado);
    }
    private void borrarTaller() {
        int numero = Gui.leerNumero();
        boolean resultado = dao.deleteTaller(numero);
        Gui.mostrarResultado(resultado);
    }

    private void buscarTaller() {
        int numero = Gui.leerNumero();
        Taller taller = dao.getTaller(numero);
        Gui.mostrarTaller(taller);
    }

    private void listarResumenTalleres() {
        Map<Integer, Taller> lista = dao.getTalleresNumerados();
        for (Map.Entry<Integer, Taller> entry : lista.entrySet()) {
            Gui.mostrarResumenTaller(entry.getKey(), entry.getValue());
        }
    }


}
