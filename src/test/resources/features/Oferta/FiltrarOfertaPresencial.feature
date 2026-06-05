# language: es
@betowa @oferta @presencial @cp01
Característica: Filtrado de oferta educativa presencial en Betowa
  Como ciudadano interesado en formación SENA
  Quiero filtrar la oferta presencial por nivel tecnólogo y duración
  Para encontrar programas acordes a mi perfil

  Antecedentes:
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles

  @filtros-tecnologo-48h
  Escenario: Filtrar programas presenciales tecnólogo con duración de 48 horas
    Cuando navega a la oferta presencial y a distancia
    Y aplica los filtros de modalidad "presencial", nivel "tecnólogo" y duración "48 horas"
    Entonces el listado debe mostrar programas con modalidad "presencial", nivel "tecnólogo" y duración "48 horas"
    Y el resumen de resultados debe reflejar modalidad "presencial", nivel "tecnólogo" y duración "48 horas"
