package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.EsperarElemento;
import com.empresa.qabdd.models.DatosFiltroOferta;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import com.empresa.qabdd.utils.FiltroOfertaMapper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import java.time.Duration;

/**
 * Aplica los filtros de oferta navegando directamente a la URL con los parámetros
 * de consulta del portal (estrategia estable frente a los checkboxes del SPA).
 */
public class AplicarFiltrosOferta implements Task {

    private static final Duration TIMEOUT_ACTUALIZACION = Duration.ofSeconds(30);

    private final DatosFiltroOferta datos;

    public AplicarFiltrosOferta(DatosFiltroOferta datos) {
        this.datos = datos;
    }

    public static AplicarFiltrosOferta con(DatosFiltroOferta datos) {
        return Tasks.instrumented(AplicarFiltrosOferta.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String url = FiltroOfertaMapper.urlOferta(datos.aFiltros());
        actor.attemptsTo(
                Open.url(url),
                EsperarElemento.seaVisible(BetowaOfertaUI.RESUMEN_RESULTADOS, TIMEOUT_ACTUALIZACION),
                EsperarElemento.seaVisible(BetowaOfertaUI.TARJETAS_PROGRAMA, TIMEOUT_ACTUALIZACION)
        );
    }
}
