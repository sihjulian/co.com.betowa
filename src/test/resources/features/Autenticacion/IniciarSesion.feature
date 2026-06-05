# language: es
@betowa @login @cp05
Característica: Inicio de sesión en Betowa
  Como usuario registrado en Betowa
  Quiero iniciar sesión con mi documento y contraseña
  Para acceder a los servicios de inscripción

  Antecedentes:
    Dado que el usuario accede al portal oficial Betowa
    Y cierra los modales o avisos iniciales si están visibles

  @login-cedula
  Escenario: Iniciar sesión con cédula de ciudadanía
    Cuando el usuario inicia sesión con tipo de documento "Cédula de Ciudadanía", número "1033801613" y contraseña "XXXXXXX"
    Entonces el sistema debe indicar que el inicio de sesión fue "exitoso"
