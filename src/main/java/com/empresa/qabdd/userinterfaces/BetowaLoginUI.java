package com.empresa.qabdd.userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("https://betowa.sena.edu.co/iniciar-sesion")
public class BetowaLoginUI extends PageObject {

    // En el DOM las etiquetas se renderizan después de los controles, por lo que
    // los selectores se anclan a la estructura: el campo de contraseña es type=password,
    // y tanto el número como el selector de tipo de documento lo preceden.
    public static final Target INPUT_CONTRASENA =
            Target.the("Campo contraseña")
                    .located(By.xpath("//input[@type='password']"));

    public static final Target INPUT_NUMERO_DOCUMENTO =
            Target.the("Campo número de documento")
                    .located(By.xpath("//input[@type='password']/preceding::input[1]"));

    public static final Target BTN_TIPO_DOCUMENTO =
            Target.the("Selector tipo de documento")
                    .located(By.xpath(
                            "//input[@type='password']/preceding::input[1]/preceding::button[1]"));

    public static final Target OPCION_CEDULA_CIUDADANIA =
            Target.the("Opción Cédula de Ciudadanía")
                    .located(By.xpath(
                            "//*[@role='option' and contains(.,'Cédula de Ciudadanía')]"));

    public static final Target BTN_INICIAR_SESION =
            Target.the("Botón iniciar sesión")
                    .located(By.xpath("//button[normalize-space()='Iniciar sesión']"));

    public static final Target TITULO_LOGIN =
            Target.the("Título iniciar sesión")
                    .located(By.xpath("//h1[contains(.,'Iniciar sesión')]"));

    public static final Target MENSAJE_ERROR_LOGIN =
            Target.the("Mensaje de error de autenticación")
                    .located(By.xpath(
                            "//*[contains(.,'no son válidas') "
                                    + "or contains(.,'algo salió mal') "
                                    + "or contains(.,'Credenciales incorrectas')]"));
}
