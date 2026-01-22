Valeria Sánchez Roldán C5J699
¿Qué es una hilera de caracteres?
Una hilera de caracteres es una secuencia de caracteres, ya sean número, letras o símbolos, son representadas por la clase String, objeto fundamental el cual es utilizado para manejar texto, y se declara entre comillas dobles. Permite realizar operaciones como concatenación o conversión a mayúsculas/minúsculas, usando métodos como length(), concat(), o toUpperCase(). 
Las hileras de caracteres se utilizan para manejar cadenas de texto. 
Ejemplos 
String name = “Valeria Sanchez”;
String  phoneNumber = “1234579”;
System.out.println(“Name: ” + name +“,  Phone number: ” + phoneNumber);
Resultado: Name: Valeria Sanchez, Phone number: 1234579
Diferencia entre una hilera y un carácter: 
Un char un carácter representa solo un símbolo una letra un símbolo, además de que el char se escribe entre comillas simples, además un char es un dato primitivo, a diferencia de un String que es un objeto, un char solo contiene un símbolo mientras que un String normalmente es una secuencia de números.  
Ejemplo:
char letter = ‘A’;
char symbol = ‘#’;
Operadores que se pueden utilizar con una hilera: 
•	Se puede utilizar el símbolo + normalmente se utiliza para la concatenación, es decir une dos hileras en una sola 
Ejemplo
String greeting = "Hola";
String name = "Vale";
String menssage = greeting + " " + name;
Resultado: "Hola Vale"
•	Se utiliza el = para asignación, es decir le asigna una hilera a una variable
Ejemplo
String text = “Hello word”;
•	También se utilizan los operadores de comparación == ¡=
•	Operadores de concatenación con asignación *=

