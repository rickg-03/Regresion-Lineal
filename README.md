# Regresión Lineal Simple en Java

Implementación en Java del método de **Mínimos Cuadrados** para **Regresión Lineal Simple**, incluyendo el cálculo del **coeficiente de correlación de Pearson ($r$)**, el **coeficiente de determinación ($r^2$)** y la estimación/predicción de valores.

## Descripción General
El proyecto ajusta un modelo lineal de la forma $Y = \beta_0 + \beta_1 X$ a partir de un conjunto de pares ordenados $(x_i, y_i)$:
- **`RegresionLineal.java`**: Calcula las sumatorias ($\sum x_i$, $\sum y_i$, $\sum x_i^2$, $\sum y_i^2$, $\sum x_i y_i$), la pendiente ($\beta_1$), la ordenada al origen ($\beta_0$), el coeficiente de Pearson ($r$), el coeficiente de determinación ($r^2$) y evalúa predicciones (`predecir`).
- **`Main.java`**: Ejecuta un conjunto de datos de prueba, imprime los indicadores estadísticos y calcula una predicción para un valor dado de $X$.

## Requerimientos del Entorno
- **Java (JDK):** JDK 17 o superior.
- **IDE / Editor:** Visual Studio Code (con extensión para Java), IntelliJ IDEA o NetBeans.

## Clonar, Compilar y Ejecutar Localmente
1. Clonar el repositorio:
   ```bash
   git clone <URL-DE-TU-REPOSITORIO>
   ```
2. Entrar a la carpeta del proyecto y compilar:
   ```bash
   javac -encoding UTF-8 -d bin src/Ajuste_de_Funciones/*.java
   ```
3. Ejecutar la clase principal:
   ```bash
   java -cp bin Ajuste_de_Funciones.Main
   ```