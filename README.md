
Copiar

# Generador de Contraseñas en Java
 
## Descripción
Un programa simple en Java que genera contraseñas seguras combinando letras minúsculas, números, mayúsculas y caracteres especiales. El usuario especifica la longitud deseada y el programa genera una contraseña intercalando diferentes tipos de caracteres.
 
## Características
 
- **Generación automática de contraseñas**: Crea contraseñas de longitud personalizada
- **Múltiples tipos de caracteres**:
  - Letras minúsculas (a-z)
  - Números (0-9)
  - Letras mayúsculas (A-Z)
  - Caracteres especiales (!@#$%^&*())
- **Intercalado automático**: Alterna entre los diferentes tipos de caracteres
- **Repetición sin límite**: Genera cuantas contraseñas quieras en una sola sesión
- **Interfaz interactiva**: Menú simple y fácil de usar
 
## Tecnologías Utilizadas
 
- **Lenguaje**: Java
- **Librerías**: `java.util.Scanner`
- **Herramienta de versión**: Git
 
## Conceptos de Java Aplicados
 
### 1. **Scanner para entrada de datos**
```java
Scanner scanner = new Scanner(System.in);
int contraseña = scanner.nextInt();
```
Permite leer datos ingresados por el usuario desde la consola.
 
### 2. **Strings y manipulación de caracteres**
```java
String letras = "abcdefghijklmnopqrstuvwxyz";
contraseñaGenerada += letras.charAt(i);
```
- Creación de strings con caracteres disponibles
- Uso de `.charAt(i)` para acceder a caracteres por índice
- Concatenación con `+=`
 
### 3. **Bucle for**
```java
for (int i = 0; i < contraseña; i++) {
    // genera un carácter por iteración
}
```
Itera la cantidad de veces que el usuario solicita para construir la contraseña.
 
### 4. **Operador módulo (%)**
```java
if(i % 4 == 0){
    // letra minúscula
} else if(i % 4 == 1) {
    // número
} else if(i % 4 == 2) {
    // letra mayúscula
} else if(i % 4 == 3) {
    // carácter especial
}
```
El módulo `%` devuelve el residuo de una división, permitiendo:
- `i % 4 == 0` → posiciones 0, 4, 8... (letras minúsculas)
- `i % 4 == 1` → posiciones 1, 5, 9... (números)
- `i % 4 == 2` → posiciones 2, 6, 10... (mayúsculas)
- `i % 4 == 3` → posiciones 3, 7, 11... (especiales)
 
### 5. **Estructuras condicionales (if-else if)**
Toma decisiones basadas en el residuo del módulo para elegir el tipo de carácter.
 
### 6. **Bucle while**
```java
boolean repetir = true;
 
while(repetir) {
    // genera contraseña
    // pregunta si repetir
}
```
Permite que el usuario genere múltiples contraseñas sin reiniciar el programa.
 
### 7. **Conversión de tipos**
```java
char caracter = scanner.next().charAt(0);
String respuesta = String.valueOf(caracter).toUpperCase();
```
Convierte caracteres a strings y los convierte a mayúsculas para comparación.
 
## Flujo del Programa
 
```
1. Inicio del programa
   ↓
2. Pedir longitud de la contraseña
   ↓
3. Generar contraseña intercalando:
   - Posición 0, 4, 8... → letras minúsculas
   - Posición 1, 5, 9... → números
   - Posición 2, 6, 10... → mayúsculas
   - Posición 3, 7, 11... → caracteres especiales
   ↓
4. Mostrar la contraseña generada
   ↓
5. Preguntar si desea generar otra
   ↓
6. Si responde "S" → vuelve al paso 2
   Si responde "N" → Fin del programa
```
 
## Ejemplo de uso
 
```
Ingresa la cantidad de caracteres deseados para la contraseña: 
10
esta es tu contraseña generada: a1C$e5G*i9
Terminamos ¿te gustaria repetir? S/N
S
Ingresa la cantidad de caracteres deseados para la contraseña: 
8
esta es tu contraseña generada: m2X!p4Q
Terminamos ¿te gustaria repetir? S/N
N
¡Nos vemos!
```
 
## Cómo ejecutar
 
### Compilar:
```bash
javac src/GeneradorDeContraseñas.java -d bin
```
 
### Ejecutar:
```bash
java -cp bin GeneradorDeContraseñas
```
 
## Mejoras Futuras
 
- [ ] Agregar opción para que el usuario elija qué tipos de caracteres incluir
- [ ] Guardar contraseñas generadas en un archivo
- [ ] Agregar validaciones para longitudes mínimas
- [ ] Crear interfaz gráfica (GUI) con Swing
- [ ] Usar `Math.random()` para mayor aleatoriedad
- [ ] Calcular fortaleza de la contraseña
 
## Autor
 
Desarrollado como proyecto de aprendizaje en Java.
 
## Licencia
 
Este proyecto está disponible bajo licencia MIT.
