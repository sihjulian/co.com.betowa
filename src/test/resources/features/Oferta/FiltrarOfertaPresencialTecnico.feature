# language: es
@betowa @oferta @presencial @cp04
Característica: Filtrado de oferta presencial técnica en Betowa
  Como ciudadano interesado en formación técnica presencial
  Quiero filtrar programas técnicos por duración
  Para localizar cursos presenciales de 48 horas

  Antecedentes:
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles

  @filtros-tecnico-48h
  Escenario: Filtrar programas presenciales técnico con duración de 48 horas
    Cuando navega a la oferta presencial y a distancia
    Y aplica los filtros de modalidad presencial, nivel técnico y duración 48 horas
    Entonces el listado debe mostrar solo programas que cumplen los filtros seleccionados
    Y el resumen de resultados debe reflejar los filtros aplicados
