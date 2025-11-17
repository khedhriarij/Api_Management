package com.gestion_api.gestion_api.utilities;

import java.time.LocalDateTime;


public class Validation {
    public static void verifieApi(LocalDateTime date) {
      
        if (date == null) {
            throw new IllegalArgumentException("La date ne peut pas être nulle");
        }
    }
}
