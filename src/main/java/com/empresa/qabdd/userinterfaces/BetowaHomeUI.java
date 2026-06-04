package com.empresa.qabdd.userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("https://betowa.sena.edu.co/")
public class BetowaHomeUI extends PageObject {

    public static final Target BTN_CERRAR_BANNERS_PROMOCIONALES =
            Target.the("Cerrar banners promocionales")
                    .located(By.cssSelector("button[aria-label='Cerrar banners promocionales']"));

    public static final Target BTN_CERRAR_MODAL =
            Target.the("Cerrar modal promocional")
                    .located(By.cssSelector("button[aria-label='Cerrar modal']"));

    public static final Target BTN_CERRAR_AVISO =
            Target.the("Cerrar aviso inferior SOFIA Plus")
                    .located(By.cssSelector("button[aria-label='Cerrar aviso']"));

    public static final Target LINK_OFERTA_PRESENCIAL =
            Target.the("Oferta presencial y a distancia")
                    .located(By.xpath(
                            "//a[contains(@href,'modality=P') and contains(.,'Presencial')]"));

    public static final Target LINK_OFERTA_VIRTUAL =
            Target.the("Oferta virtual")
                    .located(By.xpath(
                            "//a[contains(@href,'modality=V') and contains(.,'Virtual')]"));

    public static final Target REGION_OFERTA_EDUCATIVA =
            Target.the("Sección Nuestra Oferta Educativa")
                    .located(By.cssSelector("[aria-label='Nuestra Oferta Educativa'],"
                            + " region[aria-label='Nuestra Oferta Educativa']"));

    public static final Target TITULO_HOME =
            Target.the("Título principal del home")
                    .located(By.xpath(
                            "//h1[contains(.,'aprender') or contains(.,'Aprender')]"));

}
