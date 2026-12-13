package com.example.clapster.util;
import android.content.Context;

public class Sesion {

    private static final String ARCHIVO = "sesion";
    private static final String CLAVE_USUARIO = "usuarioId";

    public static void iniciar(Context context, int usuarioId) { //iniciar sesión
        context.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE)
                .edit()
                .putInt(CLAVE_USUARIO, usuarioId)
                .apply();
    }

    public static int usuarioActual(Context context) {// devuelve el usuario actual
        return context.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE)
                .getInt(CLAVE_USUARIO, -1);
    }

    public static boolean haySesion(Context context) { // si hay sesión
        return usuarioActual(context) != -1;
    }

    public static void cerrar(Context context) {// cerrar sesión
        context.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE)
                .edit()
                .remove(CLAVE_USUARIO)
                .apply();
    }
}