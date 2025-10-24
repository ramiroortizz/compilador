## Cambios
- Se creo la interfaz Operando, con dos clases que la implementan:
  - **OperandoPuntero** para punteros a la tabla de simbolos en el caso de tener un terceto (id, ts.ptr, ts.ptr)
  - **OperandoTerceto** en el caso de que se tenga como operando otro terceto que hace otra operacion.

OperandoString creo que esta de mas, lo probe con $1.sval en vez de cadena y anda.

En print expresion tmb estaria de mas hacer el casteo. con pasar $1.obj anda.

En asignacion tmb, porque no $1.obj de una? si castearlo a Operando no hace nada

En prefijado hay que hacer que se guarde en la TS cuando lo detecta asi despues en asisnacion prefijada hacemos el terceto

PORQUE MIERDA SE LLAMA ENTRADATABLADESIMBOLOS si es como un token

Tengo la solucion de marca

Corregir condicion del FOR