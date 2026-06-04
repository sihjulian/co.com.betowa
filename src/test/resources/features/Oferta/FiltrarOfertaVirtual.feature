# language: es
@betowa @oferta @virtual @cp02
Característica: Filtrado de oferta educativa virtual en Betowa
  Como ciudadano interesado en formación virtual SENA
  Quiero filtrar cursos virtuales por duración
  Para encontrar programas cortos de 48 horas

  Antecedentes:
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles

  @filtros-virtual-48h
  Escenario: Filtrar programas virtuales con duración de 48 horas
    Cuando navega a la oferta virtual
    Y aplica el filtro de duración 48 horas en la oferta virtual
    Entonces el listado debe mostrar solo programas que cumplen los filtros seleccionados
    Y el resumen de resultados debe reflejar los filtros aplicados
