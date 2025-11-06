## Cambios
- Se creo la interfaz Operando, con dos clases que la implementan:
  - **OperandoPuntero** para punteros a la tabla de simbolos en el caso de tener un terceto (id, ts.ptr, ts.ptr)
  - **OperandoTerceto** en el caso de que se tenga como operando otro terceto que hace otra operacion.

A corregir:
  - Ver porque en la tabla de simbolos porque se agrega una sola var en la asignacion multiple.
  - La asignacion multiple asigna o declara y asigna a la vez?
    - Si solo se asigna, chequear que este declarada.

Generacion Intermedia:
  - IF                                  -- Done
  - FOR                                 -- Done
  - RETURN                              -- Done
  - PRINT                               -- Done
  - TRUNC                               -- 
  - Asignacion                          -- Done
  - declaracion de funcion              -- 

Chequeos
Variables no declaradas                                                               -- Done
Variables redeclaradas                                                                -- Done
Funciones no declaradas(invocacion)                                                   -- 
Funciones redeclaradas                                                                -- Done
Alcance de variables                                                                  -- Done
Se permiten variables con el mismo nombre en diferentes ámbitos.                      -- Done
Se permiten funciones con el mismo nombre en diferentes ámbitos.                      -- 
No se permiten variables y funciones con el mismo nombre dentro de un mismo ámbito.   -- Done
Tema IF                                                                               -- 
Tema 15: FOR                                                                          -- 
Tema 18: Asignaciones que pueden tener menor número de elementos del lado derecho     -- Done
Tema 23: Prefijado Opcional                                                           --
Tema 25: Copia-Resultado                                                              --
Tema 28: Lambda en Pasaje de Parámetros                                               -- 
Tema 29: Conversiones Explícitas de Punto Flotante a Entero                           -- 
