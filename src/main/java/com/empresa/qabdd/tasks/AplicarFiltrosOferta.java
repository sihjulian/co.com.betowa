package com.empresa.qabdd.tasks;

import com.empresa.qabdd.interactions.AbrirPanelFiltrosSiNecesario;
import com.empresa.qabdd.interactions.DesplegarMasOpcionesDuracion;
import com.empresa.qabdd.interactions.EsperarElemento;
import com.empresa.qabdd.interactions.EsperarFiltroEnDom;
import com.empresa.qabdd.interactions.SeleccionarFiltroCheckbox;
import com.empresa.qabdd.models.CriteriosValidacionOferta;
import com.empresa.qabdd.models.FiltrosOferta;
import com.empresa.qabdd.models.SesionVariable;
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

    private final FiltrosOferta filtros;
    private final CriteriosValidacionOferta criteriosValidacion;

    public AplicarFiltrosOferta(FiltrosOferta filtros, CriteriosValidacionOferta criteriosValidacion) {
        this.filtros = filtros;
        this.criteriosValidacion = criteriosValidacion;
    }

    public static AplicarFiltrosOferta con(FiltrosOferta filtros, CriteriosValidacionOferta criterios) {
        return Tasks.instrumented(AplicarFiltrosOferta.class, filtros, criterios);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(SesionVariable.CRITERIOS_VALIDACION.toString(), criteriosValidacion);

        Map<Target, Boolean> orden = FiltroOfertaMapper.ordenDeAplicacion(filtros);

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
