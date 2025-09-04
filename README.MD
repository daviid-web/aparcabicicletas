Aparcabicis Sevilla 🚲

Este proyecto es uno de mis primeros desarrollos siguiendo el patrón Modelo-Vista-Controlador (MVC). El objetivo es aprender a trabajar con datos externos, modelarlos en Java y mostrarlos a través de una interfaz gráfica con JavaFX.

📌 Descripción

El programa parte de un archivo CSV que contiene información de numerosos aparcabicicletas de diferentes barrios de Sevilla.

El DAO se encarga de leer y parsear el CSV, construyendo objetos Aparcabicicletas y Barrios (definidos en la carpeta model).

Estos objetos se utilizan para ordenar y clasificar la información.

La interfaz gráfica (JavaFX) muestra un listado de barrios:

Seleccionando un barrio, se muestran todos los aparcabicis de esa zona.

La lista está ordenada usando los métodos compareTo y equals.

Este proyecto no busca ser una aplicación completa, sino un ejercicio práctico de aprendizaje para afianzar conceptos de programación orientada a objetos, MVC y manejo de datos.

🛠️ Tecnologías utilizadas

Java

JavaFX (para la interfaz gráfica)

▶️ Ejecución

Para ejecutar el proyecto necesitas:

Tener Java instalado.

Tener JavaFX configurado en tu entorno de desarrollo.

Ejecutar la clase principal (main).

El archivo CSV ya está incluido en el repositorio en la ruta:

aparcabicicletas/aparcabicicletas.csv

📂 Estructura del proyecto

model/ → Clases Aparcabicicletas y Barrios.

dao/ → Clase encargada de leer el CSV y generar los objetos.

view/ → Interfaz gráfica en JavaFX.

controller/ → Gestión del flujo de datos entre la vista y el modelo.

📖 Estado del proyecto

Este es un proyecto de aprendizaje, no está pensado para uso en producción.