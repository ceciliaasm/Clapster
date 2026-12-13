package com.example.clapster.util;

import android.util.Base64;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class Seguridad {

    public static String cifrar(String contrasena) { //se cifra la contraseña con la variable sal
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        String salTexto = Base64.encodeToString(sal, Base64.NO_WRAP);
        return salTexto + ":" + huella(salTexto, contrasena);
    }

    public static boolean coincide(String contrasena, String guardada) { //comprueba que sea la misma contraseña
        String[] partes = guardada.split(":");
        if (partes.length != 2) return false;
        return huella(partes[0], contrasena).equals(partes[1]);
    }

    private static String huella(String sal, String contrasena) { //calcula huella digital HASH SHA-256
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] resultado = md.digest((sal + contrasena).getBytes(StandardCharsets.UTF_8)); //se cifra la contraseña
            return Base64.encodeToString(resultado, Base64.NO_WRAP); //se codifica
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
