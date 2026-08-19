# language: es
@perfil
Característica: Cierre de sesión

  Antecedentes:
    Dado que Jaime inició sesión con el usuario "jaime"

  Escenario: Cerrar sesión regresa al login
    Cuando pulsa el botón de cerrar sesión
    Entonces debería regresar a la pantalla de login

  Escenario: El botón atrás no reingresa al dashboard tras cerrar sesión
    Cuando pulsa el botón de cerrar sesión
    Y presiona el botón atrás del sistema
    Entonces no debería reingresar al dashboard