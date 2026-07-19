# LlanquihueTourApp EFT
## Descripcion

LlanquihueTourAppS9 es un prototipo desarrollado en Java para gestionar servicios turisticos de la agencia Llanquihue Tour.

El sistema permite registrar, mostrar, buscar y filtrar distintos tipos de servicios turisticos. Tambien permite cargar informacion desde un archivo de texto y crear una reserva asociada a un servicio.

## Funcionalidades
Registro de servicios turisticos.
Visualizacion de todos los servicios.
Busqueda de servicios por nombre.
Filtro de servicios por precio maximo.
Identificacion de tipos mediante instanceof.
Carga de datos desde el archivo servicios.txt.
Validacion de precios mediante una excepcion personalizada.
Creacion de reservas.
Calculo del valor total de una reserva.
Estructura del proyecto

## app

Contiene la clase Main, encargada de ejecutar y demostrar las funcionalidades del sistema.

## data

Contiene GestorServicios, clase encargada de administrar la coleccion de servicios turisticos.

## exceptions

Contiene DatoInvalidoException, excepcion personalizada utilizada para validar datos incorrectos.

## interfaces

Contiene la interfaz Registrable, que define los metodos registrar() y mostrarDatos().

## model

Contiene las clases principales del sistema:

ServicioTuristico: clase base de los servicios.
RutaGastronomica: representa rutas con distintas paradas.
PaseoLacustre: representa paseos realizados en una embarcacion.
ExcursionCultural: representa excursiones con un guia responsable.
Reserva: contiene un servicio turistico y calcula el total segun la cantidad de personas.
utils

Contiene LectorArchivos, clase encargada de leer servicios desde un archivo de texto.

Principios de programacion orientada a objetos

El proyecto aplica los siguientes principios:

Encapsulamiento mediante atributos privados, getters y setters.
Herencia entre ServicioTuristico y sus clases hijas.
Polimorfismo mediante una coleccion de objetos ServicioTuristico.
Sobrescritura de metodos con @Override.
Sobrecarga del metodo mostrarServicios().
Composicion entre Reserva y ServicioTuristico.
Uso de la interfaz Registrable.
Validacion mediante excepciones personalizadas.

## Archivo de datos

El archivo servicios.txt contiene informacion separada por punto y coma.

Ejemplo:

RUTA;4;10;Ruta de volcanes;5;32000
PASEO;Lancha Patagon;11;Navegacion por Frutillar;3;42000
EXCURSION;Maria Soto;12;Museos de Puerto Varas;2;27000

## Ejecucion
Clonar o descargar el repositorio.
Abrir el proyecto en NetBeans.
Verificar que servicios.txt se encuentre en la raiz del proyecto.
Ejecutar la clase app.Main.
Revisar los resultados mostrados en la consola.

## Autor

Diego Martinez Herrera
