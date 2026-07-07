## Evaluacion 1:
Nombre: Bryam Collaguazo
Metodo 1
¿Que implementacion uso?
use un Set y un treeSet
¿Porque escogio esa implementación?
Escogi esta implementacion de un tree set ya que en el ejercicio dice que necesitamos tenerlo ordenado, 
en el metodo treeSet nos dice que mantiene ordenado y no llega a prmitir duplicados.
¿Como garantiza la unicidad en los datos?
Con el treeSet me priorice a que no vayan a ver duplicados y solo se quede con uno en el caso de que los halla
 y se llegue ordenar de forma en la que pide le ejercicio
¿Como se conserva o define el orden de los resultados?
Con un comparador que brevemente viene del treeset, para el cual podemos ir comprando y ordenando los datos de la forma en la que pide el ejercicio 
¿Como funciona la logica Implementada?
primero Creamos un treeSet el cual va a ir ordenando por la prioridad en esta se tiene que devolver 1,0 y -1 y si es cero sale del if y va a compara de los nombres, despues recorremos todo el arreglo y despues voy comparando si el recorrido tiene un prioridad mayor o igual a la prioridadMinima entonces añado al treeSet el la prioridad.

Metodo 2:
¿Que implementacion uso?
La implementacion que use fue un Map y treeMap ya que el mapa recibe claves y valores, tambien use Un tree set para mantener el orden y no permitir duplicados.
¿Porque escogio esa implementación?
Escogui esta implementacion porque en el ejercicio dice que agrupemos por codigos de prioridad y el unico que me puede brindar un codigo es el Map;
¿Como garantiza la unicidad en los datos?
La garantizo gracias al TreeSet ya que este directamente no permite duplicados y los ordena por orden alfabetico, un tip que habia investigado es que el TreeSet hace algo escondido osea que llega a usar un treeMap para llegar a ordenar alfabeticamente, entonces asi lo puedo ordenar entre Alta,Media y baja.
¿Como se conserva o define el orden de los resultados?
Defino el orden de los resultados con un treeSet que simplemente no permite duplicados y ordena alfabeticamente las claves para que asi se vaya a sus respectivas claves.
¿Como funciona la logica Implementada?
La logica que se utiliza aqui es que primero creo un tree map para ir añadiendo los datos,despues añado un valor de STRIng que va a ser Alata media y Baja y creo un treeSet para que me algo vacio, despues genero un for each para recorrer el arreglo y le guardo los codigos en una varible string que se va a llamar codigo, despues hago las comparaciones entre las prioridades y voy metiendo los datos en sus respectivas claves.





