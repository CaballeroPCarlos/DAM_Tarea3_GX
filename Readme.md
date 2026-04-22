
# **Aplicación de Registro de Servicio**

## **1. Presentación**

La aplicación desarrollada permite registrar información de un servicio de seguridad, incluyendo los datos del cliente, la selección de un tipo de servicio y el cálculo automático de costos asociados.

El usuario ingresa su nombre y número de DNI, selecciona uno de los servicios disponibles mediante botones de opción y, a partir de esta selección, la aplicación calcula el costo del servicio, el costo de instalación, el descuento aplicado y el total a pagar.

Posteriormente, esta información es enviada a una segunda actividad, donde se muestra un resumen estructurado del registro realizado.

El propósito de la aplicación es aplicar conceptos fundamentales del desarrollo en Android, especialmente el uso de controles básicos, la organización de interfaces mediante layouts y el manejo de múltiples actividades.

---

## **2. Funciones Principales**

### **Ingreso de datos**
La aplicación permite al usuario ingresar información personal mediante campos de texto (EditText), incluyendo el nombre del cliente y su número de DNI. Además, se valida que el DNI tenga el formato correcto (8 dígitos numéricos), asegurando la consistencia de los datos.

---

### **Selección de servicio**
El usuario puede elegir entre diferentes tipos de servicios utilizando un grupo de botones de opción (RadioGroup). Cada opción representa un servicio específico con valores definidos de costo, instalación y porcentaje de descuento.

---

### **Cálculo automático**
Al presionar el botón “Calcular”, la aplicación determina automáticamente:

* Costo del servicio
* Costo de instalación
* Descuento aplicado
* Total a pagar

Estos valores se calculan en función del servicio seleccionado y se muestran en pantalla con el formato monetario correspondiente.

---

### **Envío de datos**
Al presionar el botón “Imprimir”, los datos ingresados y calculados son enviados a una segunda actividad mediante un Intent explícito. Para ello, se utilizan métodos como `putExtra()` para adjuntar la información.

---

### **Visualización de resultados**
En la segunda actividad, se presenta un resumen del servicio utilizando componentes TextView. Se muestran de manera clara:

* Datos del cliente
* Tipo de servicio
* Costos calculados
* Total a pagar

---

### **Control de navegación**
La aplicación permite una navegación sencilla entre pantallas:

* Botón “Imprimir”: dirige a la pantalla de resumen
* Botón “Volver”: retorna a la actividad principal

Esto mejora la experiencia del usuario y facilita el flujo de uso.

---

## **3. Manejo de controles básicos y layouts**

La aplicación hace uso de diversos controles básicos de Android, tales como:

* EditText para el ingreso de datos
* TextView para la visualización de información
* RadioButton y RadioGroup para la selección de opciones
* Button para la ejecución de acciones

En cuanto a la organización de la interfaz, se emplean layouts como:

* LinearLayout para estructurar los elementos de forma vertical y horizontal
* ScrollView para permitir el desplazamiento en pantallas con contenido extenso

El uso adecuado de estos componentes permite construir una interfaz funcional, organizada y adaptable a diferentes tamaños de pantalla.

Asimismo, se refuerza el concepto de separación de responsabilidades, donde la actividad principal gestiona la entrada y procesamiento de datos, mientras que la segunda actividad se encarga exclusivamente de su presentación.
