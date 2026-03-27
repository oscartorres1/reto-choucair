# language: es
Característica: Automatización Demo Web Shop Tricentis

  Esquema del escenario: Registro de usuario
    Dado que el usuario ingresa a la pagina de Demo Web Shop
    Cuando el usuario da clic en Register
    Y el usuario ingresa los datos de registro "<nombre>" "<apellido>" "<correo>" "<contrasena>"
    Y el usuario da clic en el boton Register
    Entonces el usuario valida el mensaje de registro exitoso

    Ejemplos:
      | nombre | apellido | correo                  | contrasena  |
      | Oscar  | Torres   | oscar.test@gmail.com    | Test1234!   |

  Esquema del escenario: Compra de producto
    Dado que el usuario ingresa a la pagina de Demo Web Shop
    Cuando el usuario inicia sesion con "<correo>" y "<contrasena>"
    Y el usuario navega a Computers y selecciona Desktops
    Y el usuario agrega el primer producto al carrito
    Y el usuario va al carrito y procede al checkout
    Y el usuario ingresa los datos de facturacion
    Y el usuario selecciona tarjeta de credito como metodo de pago
    Y el usuario ingresa los datos de la tarjeta
    Y el usuario confirma la orden
    Entonces el usuario valida el mensaje de compra exitosa

    Ejemplos:
      | correo                  | contrasena  |
      | oscar.test@gmail.com    | Test1234!   |