package com.gestion_api.gestion_api.utilities;

public class Tools {

    public static boolean verifParametre(Object id) {
        try {
            Long.parseLong(id.toString());
            return true;
        } catch (NumberFormatException e) {
            System.out.println("paramètre invalide : l'id doit être un nombre");
            return false;
        }
    }
}
