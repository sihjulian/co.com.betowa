# language: es
@betowa @oferta @presencial @cp04
Característica: Filtrado de oferta presencial técnica en Betowa
  Como ciudadano interesado en formación técnica presencial
  Quiero filtrar programas de nivel técnico
  Para localizar programas presenciales titulados

  Antecedentes:
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles

  @filtros-tecnico
  Escenario: Filtrar programas presenciales de nivel técnico
    Cuando navega a la oferta presencial y a distancia
    Y aplica los filtros de modalidad "presencial", nivel "técnico" y duración "N/A"
    Entonces el listado debe mostrar programas con modalidad "presencial", nivel "técnico" y duración "N/A"
    Y el resumen de resultados debe reflejar modalidad "presencial", nivel "técnico" y duración "N/A"
