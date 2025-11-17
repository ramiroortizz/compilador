## Cambios
- Se creo la interfaz Operando, con dos clases que la implementan:
  - **OperandoPuntero** para punteros a la tabla de simbolos en el caso de tener un terceto (id, ts.ptr, ts.ptr)
  - **OperandoTerceto** en el caso de que se tenga como operando otro terceto que hace otra operacion.

A corregir:
- En asignacion multiple si pongo A,B = 10I, -10I; me tira error en el -.
- Poner bien los System.err de llamada a funcion
- Creo que el TRUNC anda, fijarse el terceto que dice que es tipo int.

Generacion Intermedia:
- IF                                  -- Done
- FOR                                 -- Done
- RETURN                              -- Done
- PRINT                               -- Done
- TRUNC                               -- Done
- Asignacion                          -- Done
- declaracion de funcion              -- Done
- Lambda                              -- 

Chequeos
Variables no declaradas                                                               -- Done
Variables redeclaradas                                                                -- Done
Funciones no declaradas(invocacion)                                                   -- Done
Funciones redeclaradas                                                                -- Done
Alcance de variables                                                                  -- Done
Se permiten variables con el mismo nombre en diferentes ámbitos.                      -- Done
Se permiten funciones con el mismo nombre en diferentes ámbitos.                      -- Done
No se permiten variables y funciones con el mismo nombre dentro de un mismo ámbito.   -- Done
Tema IF                                                                               -- Done
Tema 15: FOR   (Ver lo de las constante mayor a otro para el terceto de cond)         -- Done
Tema 18: Asignaciones que pueden tener menor número de elementos del lado derecho     -- Done
Tema 23: Prefijado Opcional        (ya lo vimos, gino burro)                          -- Done
Tema 25: Copia-Resultado    (poner en la TS el tipo de par que es CR, sino copia)     -- Done
Tema 28: Lambda en Pasaje de Parámetros                                               -- 
Tema 29: Conversiones Explícitas de Punto Flotante a Entero  (ver la T de comp)       -- Done
Chequeo de parametros formal con real   (el cabe tiene el resumen)                    -- Done
Chequeo de tipos en asignacion                                                        -- Done
Chequeo de tipos en asignacion multiple                                               -- Done
Chequeo de tipos en suma/resta                                                        -- Done
Chequeo de tipos en mult/divis                                                        -- Done
