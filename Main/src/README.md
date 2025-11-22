## Cambios
- Se creo la interfaz Operando, con dos clases que la implementan:
  - **OperandoPuntero** para punteros a la tabla de simbolos en el caso de tener un terceto (id, ts.ptr, ts.ptr)
  - **OperandoTerceto** en el caso de que se tenga como operando otro terceto que hace otra operacion.

A corregir:
- NADA
Generacion Intermedia:
- IF                                  -- Done
- FOR                                 -- Done
- RETURN                              -- Done
- PRINT                               -- Done
- TRUNC                               -- Done
- Asignacion                          -- Done
- declaracion de funcion              -- Done
- Lambda                              -- Done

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
Tema 28: Lambda en Pasaje de Parámetros                                               -- Done (preguntar si la lambda tiene que tener return)
Tema 29: Conversiones Explícitas de Punto Flotante a Entero  (ver la T de comp)       -- Done
Chequeo de parametros formal con real   (el cabe tiene el resumen)                    -- Done
Chequeo de tipos en asignacion                                                        -- Done
Chequeo de tipos en asignacion multiple                                               -- Done
Chequeo de tipos en suma/resta                                                        -- Done
Chequeo de tipos en mult/divis                                                        -- Done

Hacer:
  - en parametro : | LAMBDA IDENTIFICADOR hay que poner setTipo("lambda);
  - Fijarse que en llamada_funcion es asi: EntradaTablaSimbolos entradaReal = tablaSimbolo.get(ManejadorAmbitos.getInstance().ambitoMasCercano(opReal.toString())); 
    - luego: 
      if (entradaReal != null && entradaFormal != null){
        if (!Objects.equals(entradaFormal.getTipo(), entradaReal.getTipo())) {
          System.err.println("Error: Los tipos de parametros no coinciden " + entradaReal.getTipo() + " con " + entradaFormal.getTipo()  +"  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
          yynerrs++;
        }else if (opReal != null && opFormal != null && entradaFormal != null && Objects.equals(entradaFormal.getUso(), "parametro")){
                cantParametrosPasados++;
                if (Objects.equals(entradaFormal.getTipoParametro(), "copia")) {
                  ManejadorTerceto.getInstance().nuevo(":=",opFormal,opReal);
                }
              } else {
                System.err.println("Error: El parametro formal que estas buscando no esta definido en la funcion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                yynerrs++;
              }
        }
      }
  - Ahi anda el copia valor y copia resultado. Pero el lambda, hay que hacer ver que se le pasa una variable en vez de la expresion entera.
