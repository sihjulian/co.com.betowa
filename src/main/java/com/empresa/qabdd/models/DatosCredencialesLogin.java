package com.empresa.qabdd.models;

import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

/**
 * Credenciales de inicio de sesión Betowa.
 * La contraseña se lee de serenity.conf (betowa.login.password) o variable de entorno.
 */
public class DatosCredencialesLogin {

    private static final String PASSWORD_PLACEHOLDER = "XXXXXXX";

    private final String tipoDocumento;
    private final String numeroDocumento;
    private final String contrasena;

    public DatosCredencialesLogin(String tipoDocumento, String numeroDocumento, String contrasena) {
        this.tipoDocumento = validarNoVacio(tipoDocumento, "tipo de documento");
        this.numeroDocumento = validarNoVacio(numeroDocumento, "número de documento");
        this.contrasena = resolverContrasena(contrasena);
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public String getContrasena() {
        return contrasena;
    }

    private static String resolverContrasena(String contrasenaFeature) {
        EnvironmentVariables variables = SystemEnvironmentVariables.createEnvironmentVariables();
        String desdeConfig = variables.getProperty("betowa.login.password");

        if (desdeConfig != null && !desdeConfig.isBlank() && !PASSWORD_PLACEHOLDER.equals(desdeConfig)) {
            return desdeConfig.trim();
        }
        if (contrasenaFeature != null && !contrasenaFeature.isBlank()
                && !PASSWORD_PLACEHOLDER.equals(contrasenaFeature)) {
            return contrasenaFeature.trim();
        }
        throw new IllegalStateException(
                "Configure la contraseña real en serenity.conf (betowa.login.password) "
                        + "o reemplace XXXXXXX en el feature antes de ejecutar el login.");
    }

    private static String validarNoVacio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacío");
        }
        return valor.trim();
    }
}
