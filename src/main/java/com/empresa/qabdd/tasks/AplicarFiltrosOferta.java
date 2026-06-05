package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.AbrirPanelFiltrosSiNecesario;
import com.empresa.qabdd.interactions.DesplegarMasOpcionesDuracion;
import com.empresa.qabdd.interactions.EsperarElemento;
import com.empresa.qabdd.interactions.EsperarFiltroEnDom;
import com.empresa.qabdd.interactions.SeleccionarFiltroCheckbox;
import com.empresa.qabdd.models.DatosFiltroOferta;
import com.empresa.qabdd.userinterfaces.BetowaOfertaUI;
import com.empresa.qabdd.utils.FiltroOfertaMapper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;
import java.util.Map;

public class AplicarFiltrosOferta implements Task {

    private static final Duration TIMEOUT_ACTUALIZACION = Duration.ofSeconds(25);

    private final DatosFiltroOferta datos;

    public AplicarFiltrosOferta(DatosFiltroOferta datos) {
        this.datos = datos;
    }

    public static AplicarFiltrosOferta con(DatosFiltroOferta datos) {
        return Tasks.instrumented(AplicarFiltrosOferta.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<Target, Boolean> orden = FiltroOfertaMapper.ordenDeAplicacion(datos.aFiltros());

        for (Map.Entry<Target, Boolean> entrada : orden.entrySet()) {
            Target filtro = entrada.getKey();
            actor.attemptsTo(AbrirPanelFiltrosSiNecesario.paraFiltro(filtro));
            if (filtro.getName().toLowerCase().contains("48 horas")) {
                actor.attemptsTo(
                        DesplegarMasOpcionesDuracion.siAplica(),
                        EsperarFiltroEnDom.paraTarget(filtro)
                );
            } else {
                actor.attemptsTo(EsperarFiltroEnDom.paraTarget(filtro));
            }
            actor.attemptsTo(SeleccionarFiltroCheckbox.siNoEstaActivo(filtro));
            esperarActualizacionResultados(actor);
        }
    }

    private <T extends Actor> void esperarActualizacionResultados(T actor) {
        actor.attemptsTo(
                EsperarElemento.seaVisible(BetowaOfertaUI.RESUMEN_RESULTADOS, TIMEOUT_ACTUALIZACION),
                EsperarElemento.seaVisible(BetowaOfertaUI.TARJETAS_PROGRAMA, TIMEOUT_ACTUALIZACION)
        );
    }
}
