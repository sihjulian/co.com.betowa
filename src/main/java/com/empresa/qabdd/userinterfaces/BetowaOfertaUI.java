package com.empresa.qabdd.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BetowaOfertaUI {

    public static final Target FILTRO_MODALIDAD_PRESENCIAL =
            Target.the("Filtro modalidad presencial")
                    .located(By.id("filter-modality-P"));

    public static final Target FILTRO_MODALIDAD_VIRTUAL =
            Target.the("Filtro modalidad virtual")
                    .located(By.id("filter-modality-V"));

    public static final Target FILTRO_NIVEL_TECNOLOGO =
            Target.the("Filtro nivel tecnólogo")
                    .located(By.id("filter-level-10"));

    public static final Target FILTRO_NIVEL_TECNICO =
            Target.the("Filtro nivel técnico")
                    .located(By.id("filter-level-6"));

    public static final Target FILTRO_DURACION_48_HORAS =
            Target.the("Filtro duración 48 horas")
                    .located(By.id("filter-duration-48"));

    public static final Target RESUMEN_RESULTADOS =
            Target.the("Resumen de programas encontrados")
                    .located(By.xpath(
                            "//*[contains(normalize-space(),'programas encontrados')]"));

    public static final Target REGION_FILTROS_APLICADOS =
            Target.the("Región filtros aplicados")
                    .located(By.xpath(
                            "(//*[contains(@aria-label,'Filtros aplicados')])[1]"));

    public static final Target CHIPS_FILTRO_MODALIDAD =
            Target.the("Chips de modalidad en filtros aplicados")
                    .located(By.xpath("//*[contains(@aria-label,'Modalidad:')]"));

    public static final Target BTN_MOSTRAR_MAS_DURACION =
            Target.the("Mostrar más opciones de duración")
                    .located(By.xpath(
                            "//*[@id='filter-heading-duration']"
                                    + "/ancestor::div[contains(@class,'')][1]"
                                    + "//button[contains(normalize-space(),'Mostrar más')]"));

    public static final Target BTN_ABRIR_FILTROS =
            Target.the("Abrir panel de filtros de búsqueda")
                    .located(By.xpath(
                            "//button[contains(@aria-label,'Filtros de búsqueda')"
                                    + " or normalize-space()='Filtros de búsqueda']"));

    public static final Target TARJETAS_PROGRAMA =
            Target.the("Tarjetas de programas visibles")
                    .located(By.xpath(
                            "//li[.//article[contains(@aria-label,'Ver detalles del programa')]]"));

    private BetowaOfertaUI() {
    }
}
