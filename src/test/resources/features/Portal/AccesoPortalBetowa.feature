# language: es
@betowa @portal @cp03
Característica: Acceso al portal principal Betowa
  Como visitante del portal SENA
  Quiero acceder al home y ver las modalidades de formación
  Para conocer las opciones de oferta educativa

  @acceso-home-oferta
  Escenario: Visualizar oferta educativa en el home tras cerrar avisos
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles
    Entonces debe visualizar la sección de oferta educativa con modalidades "Virtual" y "Presencial"
