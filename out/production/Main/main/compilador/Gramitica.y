%{
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
    import main.utilidades.*;
	import main.compilador.ManejadorAmbitos;
	import java.util.*;




%}
/* ---- Declaración de tokens ---- */
%token IDENTIFICADOR 256
%token ENTERO_I 257
%token FLOAT_F 258
%token CADENA 259
%token FOR 260
%token FROM 261
%token TO 262
%token LAMBDA 263
%token TRUNC 264
%token CR 265
%token ASIGN_DOBLE 270
%token IGUAL 271
%token DISTINTO 272
%token MAYOR_IGUAL 273
%token MENOR_IGUAL 274
%token FLECHA 275
%token IF 280
%token ELSE 281
%token ENDIF 282
%token PRINT 283
%token RETURN 284
%token INT 285
%token FLOAT 286
%token VAR 287
%token MAS '+'
%token MENOS '-'
%token POR '*'
%token DIV '/'
%token ASIGN 61
%token MAYOR '>'
%token MENOR '<'


/* ---- Precedencia y asociatividad ---- */
%left '+' '-'          /* + y - asociativos a la izquierda */
%left '*' '/'            /* * y / asociativos a la izquierda */
%nonassoc MAYOR MENOR MAYOR_IGUAL MENOR_IGUAL IGUAL DISTINTO   /* comparadores, no asociativos */
%right UMINUS
%%

/* Reglas de la gramática comienzan aquí */
/* ----------- PROGRAMA ----------- */
programa
    : IDENTIFICADOR '{' lista_sentencias '}'
    | IDENTIFICADOR '{' '}'
    | error_programa
    ;
error_programa
    : '{' lista_sentencias '}'                                                                                          { System.err.println("Error sintactico : Falta el nombre del programa ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | IDENTIFICADOR lista_sentencias '}'                                                                                { System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | IDENTIFICADOR '{' lista_sentencias                                                                                { System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | IDENTIFICADOR lista_sentencias                                                                                    { System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    ;
lista_sentencias
    : lista_sentencias sentencia
                                                                                                                        {
                                                                                                                            // Propagamos si se garantiza retorno: (Anterior || Actual)
                                                                                                                            boolean anterior = ($1.obj instanceof Boolean) ? (Boolean)$1.obj : false;
                                                                                                                            boolean actual = ($2.obj instanceof Boolean) ? (Boolean)$2.obj : false;
                                                                                                                            $$.obj = anterior || actual;
                                                                                                                        }
    | sentencia
                                                                                                                        {
                                                                                                                            $$.obj = ($1.obj instanceof Boolean) ? (Boolean)$1.obj : false;
                                                                                                                        }
    ;
sentencia
    : declarativa                                                                                                       { $$.obj = false; } // Declarar variables no retorna
    | ejecutable ';'                                                                                                    { $$.obj = ($1.obj instanceof Boolean) ? $1.obj : false; }
    | ejecutable error                                                                                                  { System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; $$.obj = false; }
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables ';'
    | tipo lista_variables error                                                                                        { System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | funcion ';'
    | funcion error                                                                                                     { System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;

tipo
    : INT
    ;

lista_variables
    : var
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $1.obj;
                                                                                                                             if (entrada != null){
                                                                                                                                // Creamos la clave con el lexama y el ambiente actual
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                // Primero se fija si existe en la tabla de simbolos
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    //Si existe se fija si el ambito es el mismo
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{  // Si no es el mismo se agrega a la tabla de simbolos
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("variable");
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{  // Si no existia esa entrada se agrega
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("variable");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                }
                                                                                                                             }
                                                                                                                             OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                                                                             Operando[] resultado = {op_puntero};
                                                                                                                             $$.obj = resultado;
                                                                                                                        }
    | lista_variables ',' var
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $3.obj;
                                                                                                                             OperandoPuntero op1= new OperandoPuntero(entrada);
                                                                                                                             Operando[] arr_var = {op1};
                                                                                                                             Operando[] acumulada = (Operando[]) $1.obj;
                                                                                                                             entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                             Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                             if (entrada != null){
                                                                                                                                // Creamos la clave con el lexama y el ambiente actual
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                // Primero se fija si existe en la tabla de simbolos
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    //Si existe se fija si el ambito es el mismo
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                        $$.obj = acumulada;
                                                                                                                                    }else{  // Si no es el mismo se agrega a la tabla de simbolos
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("variable");
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                        System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                        resultado[acumulada.length] = op1;
                                                                                                                                        $$.obj = resultado;
                                                                                                                                    }
                                                                                                                                }else{  // Si no existia esa entrada se agrega
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("variable");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                    resultado[acumulada.length] = op1;
                                                                                                                                    $$.obj = resultado;
                                                                                                                                }
                                                                                                                             }
                                                                                                                        }
    | lista_variables var error                                                                                         { System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
var
    : IDENTIFICADOR                                                                                                     { System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); }
    | prefijado                                                                                                         { System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada"); }
    ;
prefijado
    : IDENTIFICADOR '.' IDENTIFICADOR                                                                                   {
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $3.obj;
                                                                                                                            EntradaTablaSimbolos prefijo = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            String ambito = manejadorAmbitos.ambitoMasCercanoPrefijado(prefijo.getLexema().toString());
                                                                                                                            if (ambito != null){
                                                                                                                                EntradaTablaSimbolos entradaBuscada = tablaSimbolo.get(identificador.getLexema().toString() + ":" + ambito);
                                                                                                                                if (entradaBuscada != null){
                                                                                                                                    $$.obj = entradaBuscada;
                                                                                                                                } else{
                                                                                                                                    $$.obj = null;
                                                                                                                                    System.err.println("Error semantico: No se encuentra la variable " + identificador.getLexema().toString() + " en el ambito "+prefijo.getLexema().toString()+" ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                $$.obj = null;
                                                                                                                                System.err.println("Error semantico: No se encuentra el ambito "  + prefijo.getLexema().toString() +  " ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                        }
    ;
/* ----------- FUNCIONES ----------- */

funcion
    : inicio_funcion fin_funcion                                                                                        {
                                                                                                                            String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                            EntradaTablaSimbolos entrada = TablaSimbolo.getInstance().get($1.sval + ":" + ambitoActual);
                                                                                                                            if (entrada != null){
                                                                                                                                entrada.setCantParametros($2.ival);
                                                                                                                            }
                                                                                                                            ManejadorTerceto.getInstance().nuevo($1.sval + "_END", null, null);
                                                                                                                        }
    ;
inicio_funcion
    : tipo IDENTIFICADOR '('
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $2.obj;
                                                                                                                             if (entrada != null){
                                                                                                                                // Aca creamos la clave con el lexama y el ambito
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                // Primero se fija si existe en la tabla de simbolos
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    // Si existe se fija si el ambito es el mismo
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una funcion que ya esta declarada en ese ambito" + " ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{  // Si no es el mismo ambito y existe en la tabla se agrega a la tabla de simbolos
                                                                                                                                        String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("funcion");
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                        ManejadorAmbitos.getInstance().nuevoAmbito(ambitoActual + ":" + (String) entrada.getLexema());
                                                                                                                                        ManejadorTerceto.getInstance().nuevo(entrada.getLexema().toString(), null, null);
                                                                                                                                        zona_funcion++;
                                                                                                                                        $$.sval = entrada.getLexema().toString();
                                                                                                                                    }
                                                                                                                                }else{ // Si no existia esa entrada se agrega
                                                                                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("funcion");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    ManejadorAmbitos.getInstance().nuevoAmbito(ambitoActual + ":" + (String) entrada.getLexema());
                                                                                                                                    ManejadorTerceto.getInstance().nuevo(entrada.getLexema().toString(), null, null);
                                                                                                                                    zona_funcion++;
                                                                                                                                    $$.sval = entrada.getLexema().toString();
                                                                                                                                }
                                                                                                                             }
                                                                                                                        }
    | tipo '(' lista_parametros ')' '{'                                                                                 { System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | IDENTIFICADOR '(' lista_parametros ')' '{'                                                                        { System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
fin_funcion
    : lista_parametros ')' '{' lista_sentencias '}'
                                                                                                                        {
                                                                                                                            String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                            $$.ival = TablaSimbolo.getInstance().getCantidadParametros(ambitoActual);

                                                                                                                            // Se chequea que haya al menos un retorno
                                                                                                                            boolean retornoGarantizado = ($4.obj instanceof Boolean) ? (Boolean)$4.obj : false;
                                                                                                                            if (!retornoGarantizado) {
                                                                                                                                 System.err.println("Error semantico: La función '" + ambitoActual + "' tiene caminos que no retornan valor (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                 yynerrs++;
                                                                                                                            }
                                                                                                                            zona_funcion--;
                                                                                                                            ManejadorAmbitos.getInstance().cerrarAmbito();
                                                                                                                        }
    | lista_parametros error '{'                                                                                        { System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | lista_parametros ')' error                                                                                        { System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | lista_parametros ')' '{' lista_sentencias error                                                                   { System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
lista_parametros
    : parametro
    | lista_parametros ',' parametro
    ;
parametro
    : tipo IDENTIFICADOR
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $2.obj;
                                                                                                                             if (entrada != null){
                                                                                                                                entrada.setUso("parametro");
                                                                                                                                entrada.setTipo("int");
                                                                                                                                entrada.setTipoParametro("copia");
                                                                                                                                // Creamos la clave con el lexema y el ambito actual
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                // Primero se fija si existe en la tabla de simbolos
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    // Si existe se fija si el ambito es el mismo
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{ // Si no es el mismo se agrega a la tabla de simbolos
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{ // Si no existia esa entrada se agrega
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);

                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
    | CR tipo IDENTIFICADOR
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $3.obj;
                                                                                                                             if (entrada != null){
                                                                                                                                entrada.setUso("parametro");
                                                                                                                                entrada.setTipo("int");
                                                                                                                                entrada.setTipoParametro("copia-resultado");
                                                                                                                                // Creamos la clave con el lexema y el ambito actual
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                // Primero se fija si existe en la tabla de simbolos
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    // Si existe se fija si el ambito es el mismo
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito ( Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{ // Si no es el mismo se agrega a la tabla de simbolos
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{ // Si no existia esa entrada se agrega
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
    | LAMBDA IDENTIFICADOR
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $2.obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            identificador.setUso("parametro");
                                                                                                                            identificador.setTipoParametro("lambda");
                                                                                                                            identificador.setTipo("lambda");
                                                                                                                            String clave = (String) identificador.getLexema() + ":" + manejadorAmbitos.getAmbitoActual();
                                                                                                                            if (tablaSimbolo.contiene(clave)){
                                                                                                                                if (Objects.equals(tablaSimbolo.get(clave).getAmbito(), manejadorAmbitos.getAmbitoActual())){
                                                                                                                                    System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito ( Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                } else{
                                                                                                                                    identificador.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                                    tablaSimbolo.agregarSimbolo(clave, identificador);
                                                                                                                                }
                                                                                                                            } else{
                                                                                                                                identificador.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                                tablaSimbolo.agregarSimbolo(clave, identificador);
                                                                                                                                }
                                                                                                                        }
    | parametro_error
    | parametro_sin_tipo
    ;
parametro_error
    : tipo                                                                                                              { System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | CR tipo                                                                                                           { System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | LAMBDA                                                                                                            { System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
parametro_sin_tipo
    : IDENTIFICADOR                                                                                                     { System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | IDENTIFICADOR '('                                                                                                 { System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
/* ----------- EJECUTABLES ----------- */
ejecutable
    : asignacion                                                                                                        { $$.obj = false; }
    | seleccion                                                                                                         { $$.obj = $1.obj; } // Aca viene la logica del if /else para el chequeo de los returns
    | iteracion                                                                                                         { $$.obj = false; }
    | impresion                                                                                                         { $$.obj = false; }
    | retorno                                                                                                           { $$.obj = true; }
    ;
asignacion
    : IDENTIFICADOR ASIGN_DOBLE expresion
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            if (identificador != null){
                                                                                                                                identificador.setTipo("int");
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                // Busco si existe la entrada
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex) != null){
                                                                                                                                    // Si no existe el ID en el ambito actual
                                                                                                                                    //Y aca la meto en el operador 1 del terceto
                                                                                                                                    Operando op1 = new OperandoPuntero(identificador);
                                                                                                                                    //Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando
                                                                                                                                    Operando op2 = (Operando) $3.obj;
                                                                                                                                    //Por ultimo creo el terceto nuevo
                                                                                                                                    ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                    int int_terceto = manejadorTerceto.nuevo(":=",op1,op2);
                                                                                                                                    Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                    Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                    if (terceto != null){
                                                                                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
                                                                                                                                    }
                                                                                                                                    else {
                                                                                                                                        System.err.println( "Error semantico: Los tipos no son compatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                        yynerrs++;
                                                                                                                                    }
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                }
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | prefijado ASIGN_DOBLE expresion
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos entrada_existente = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            if (entrada_existente != null){
                                                                                                                                //Y aca la meto en el operador 1 del terceto
                                                                                                                                Operando op1 = new OperandoPuntero(entrada_existente);
                                                                                                                                //Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando
                                                                                                                                Operando op2 = (Operando) $3.obj;
                                                                                                                                //Por ultimo creo el terceto nuevo
                                                                                                                                ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                int int_terceto = manejadorTerceto.nuevo(":=",op1,op2);
                                                                                                                                Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                if (terceto != null){
                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
                                                                                                                                }
                                                                                                                                else {
                                                                                                                                    System.err.println( "Error semantico: Los tipos no son compatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println( "Error sintactico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | lista_multiples '=' lista_constantes
                                                                                                                        {
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
                                                                                                                            //Esto a chequear completamente.
                                                                                                                            Operando[] arr_identificadores = (Operando[]) $1.obj;
                                                                                                                            Operando[] arr_constantes = (Operando[]) $3.obj;
                                                                                                                            ManejadorTerceto manejador = ManejadorTerceto.getInstance();
                                                                                                                            if (arr_identificadores.length >= arr_constantes.length){
                                                                                                                                for (int i = 0; i<arr_identificadores.length; i++){
                                                                                                                                    if (arr_constantes.length > i){
                                                                                                                                        if (arr_identificadores[i].toString() != "null"){
                                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                            int int_terceto = manejadorTerceto.nuevo("=",arr_identificadores[i],arr_constantes[i]);
                                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                            //Si el terceto que le pediste al manejador no existe, es que no se agrego porque los tipos eran imcompatibles
                                                                                                                                            if (terceto != null){
                                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación multiple detectada: ");
                                                                                                                                            }
                                                                                                                                                else {
                                                                                                                                                    System.err.println( "Error semantico: Los tipos no son compatibles en la asignacion multiple ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                                    yynerrs++;
                                                                                                                                                }
                                                                                                                                        }
                                                                                                                                    }else{
                                                                                                                                        manejador.nuevo("=",arr_identificadores[i],new OperandoString("0"));
                                                                                                                                        System.out.println("WARNING: hay menos elementos del lado derecha en la asignacion multiple");
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }else{
                                                                                                                                System.err.println("Error sintanctico: Hay mas constantes que variables ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | IDENTIFICADOR ASIGN_DOBLE  ';'                                                                                    { System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | ASIGN_DOBLE expresion                                                                                             { System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | tipo IDENTIFICADOR ASIGN_DOBLE expresion                                                                          { System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    ;
lista_constantes
    : constantes
                                                                                                                        {
                                                                                                                            Operando op_puntero= (Operando) $1.obj;
                                                                                                                            Operando[] resultado = {op_puntero};
                                                                                                                            $$.obj = resultado;
                                                                                                                        }
    | lista_constantes ',' constantes
                                                                                                                        {
                                                                                                                            Operando[] acumulada = (Operando[]) $1.obj;
                                                                                                                            Operando entrada = (Operando) $3.obj;
                                                                                                                            Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                            System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                            resultado[acumulada.length] = entrada;
                                                                                                                            $$.obj = resultado;
                                                                                                                        }
    | lista_constantes constantes                                                                                       { System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
lista_multiples
    : var
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $1.obj;
                                                                                                                             if (identificador != null){
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    //Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista

                                                                                                                                    //Aca sabemos que todos los identificadores que reconozcamos van a ser de tipo entero
                                                                                                                                    identificador.setTipo("int");
                                                                                                                                    OperandoPuntero op_puntero= new OperandoPuntero(identificador);
                                                                                                                                    Operando[] resultado = {op_puntero};
                                                                                                                                    $$.obj = resultado;
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    OperandoString res = new OperandoString("null");
                                                                                                                                    Operando[] resultado = {res};
                                                                                                                                    $$.obj = resultado;
                                                                                                                                    yynerrs++;
                                                                                                                                    }
                                                                                                                             }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                OperandoString res = new OperandoString("null");
                                                                                                                                Operando[] resultado = {res};
                                                                                                                                $$.obj = resultado;
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
    | lista_multiples ',' var
                                                                                                                        {
                                                                                                                             Operando[] acumulada = (Operando[]) $1.obj;
                                                                                                                             EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $3.obj;
                                                                                                                             if (identificador != null){
                                                                                                                                identificador.setTipo("int");
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    //Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista
                                                                                                                                    OperandoPuntero op_puntero = new OperandoPuntero(identificador);
                                                                                                                                    Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                                    System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                    resultado[acumulada.length] = op_puntero;
                                                                                                                                    $$.obj = resultado;
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    OperandoString res = new OperandoString("null");
                                                                                                                                    Operando[] resultado = {res};
                                                                                                                                    $$.obj = resultado;
                                                                                                                                    yynerrs++;
                                                                                                                             }
                                                                                                                             }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                OperandoString res = new OperandoString("null");
                                                                                                                                Operando[] resultado = {res};
                                                                                                                                $$.obj = resultado;
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
    ;
seleccion
    : IF bloque_condicion_if bloque marca bloque ENDIF
                                                                                                                        {
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(true,$2.ival,$4.ival + 1);
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(false,$4.ival,ManejadorTerceto.getInstance().getProx());

                                                                                                                            // --- VALIDACIÓN DE FLUJO ---
                                                                                                                            // Chequeamos si las ramas garantizan retorno
                                                                                                                            boolean ramaIf = ($3.obj instanceof Boolean) ? (Boolean)$3.obj : false;
                                                                                                                            boolean ramaElse = ($5.obj instanceof Boolean) ? (Boolean)$5.obj : false;

                                                                                                                            // La estructura completa garantiza retorno SOLO SI ambas ramas lo hacen
                                                                                                                            $$.obj = ramaIf && ramaElse;
                                                                                                                        }
    | IF bloque_condicion_if bloque marca
                                                                                                                        {
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(true,$2.ival,ManejadorTerceto.getInstance().getProx());

                                                                                                                            // Un IF solo NUNCA garantiza retorno completo (porque puede no entrar)
                                                                                                                            $$.obj = false;
                                                                                                                        }
    | seleccion_error                                                                                                   { $$.obj = false; }
    ;
marca
    : ELSE                                                                                                              { $$.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null); }
    | ENDIF
    ;
bloque_condicion_if
    : '(' condicion ')'
                                                                                                                        {
                                                                                                                            //Si se llamo esta regla es porque hay un if
                                                                                                                            Operando op1 = (Operando) $2.obj;
                                                                                                                            $$.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
                                                                                                                        }
    | condicion ')'                                                                                                     { System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '(' condicion                                                                                                     { System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | condicion                                                                                                         { System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
seleccion_error
    : IF bloque_condicion_if bloque marca bloque error                                                                  { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | IF bloque_condicion_if bloque error                                                                               { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
iteracion
    : FOR encabezado_for bloque
                                                                                                                        {
                                                                                                                          ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                          Operando op1 = (Operando) $2.obj;
                                                                                                                          OperandoPuntero identificador_op = new OperandoPuntero(TablaSimbolo.getInstance().get($2.sval));
                                                                                                                          int id_suma = manejadorTerceto.nuevo("+",identificador_op, new OperandoString("1"));
                                                                                                                          manejadorTerceto.nuevo(":=", identificador_op, new OperandoTerceto(id_suma));
                                                                                                                          ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                                                                          ManejadorTerceto.getInstance().completarSalto(true, $2.ival, ManejadorTerceto.getInstance().getProx());
                                                                                                                        }
    ;
encabezado_for
    : '(' IDENTIFICADOR FROM ENTERO_I TO ENTERO_I ')'
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) $4.obj;
                                                                                                                            EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) $6.obj;
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $2.obj;

                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            String lexema = identificador.getLexema().toString();
                                                                                                                            String ambito = manejadorAmbitos.ambitoMasCercano(lexema);

                                                                                                                            if (ambito != null) {
                                                                                                                                OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                                                                                OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                                                                                OperandoPuntero identificador_op = new OperandoPuntero(tablaSimbolo.get(lexema + ":" + ambito));

                                                                                                                                $$.sval = lexema + ":" + ambito;
                                                                                                                                manejadorTerceto.nuevo(":=", identificador_op, op1);
                                                                                                                                if (Integer.parseInt(entrada1.getLexema().toString()) > Integer.parseInt(entrada2.getLexema().toString())){
                                                                                                                                    $$.obj = new OperandoTerceto(manejadorTerceto.nuevo(">",identificador_op,op2)); //A este valor es donde se tiene que volver cada vez que termine el ciclo
                                                                                                                                } else if(Integer.parseInt(entrada1.getLexema().toString()) < Integer.parseInt(entrada2.getLexema().toString())){
                                                                                                                                    $$.obj = new OperandoTerceto(manejadorTerceto.nuevo("<",identificador_op,op2)); //A este valor es donde se tiene que volver cada vez que termine el ciclo
                                                                                                                                } else {
                                                                                                                                    System.out.println("Warning: Las constantes en el ciclo son iguales, nunca se va a ejecutar ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    $$.obj = new OperandoTerceto(manejadorTerceto.nuevo("==",identificador_op,op2)); //A este valor es donde se tiene que volver cada vez que termine el ciclo
                                                                                                                                }
                                                                                                                                Operando ope1 = (Operando) $$.obj;
                                                                                                                                $$.ival = manejadorTerceto.nuevo("BF", ope1, null);

                                                                                                                            } else {
                                                                                                                                System.err.println("Error semantico : El identificador pasado al for no existe en ese ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | IDENTIFICADOR FROM ENTERO_I TO ENTERO_I                                                                           { System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '(' IDENTIFICADOR FROM ENTERO_I TO ENTERO_I                                                                       { System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
    | IDENTIFICADOR FROM ENTERO_I TO ENTERO_I ')'                                                                       { System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | error_encabezado_for
    ;
error_encabezado_for
    : '('  FROM ENTERO_I TO ENTERO_I ')'                                                                                { System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
    | '(' IDENTIFICADOR  ENTERO_I TO ENTERO_I ')'                                                                       { System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '(' IDENTIFICADOR FROM  TO ENTERO_I ')'                                                                           { System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
    | '(' IDENTIFICADOR FROM ENTERO_I  ENTERO_I ')'                                                                     { System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
    | '(' IDENTIFICADOR FROM ENTERO_I TO ')'                                                                            { System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '(' error ')'                                                                                                     { System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
impresion
    : PRINT '(' CADENA ')'
                                                                                                                        {
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
                                                                                                                            OperandoString cadena = new OperandoString($3.sval);
                                                                                                                            ManejadorTerceto.getInstance().nuevo("print",cadena,null);
                                                                                                                        }
    | PRINT '(' expresion ')'
                                                                                                                        {
                                                                                                                            if ($3.obj != null){
                                                                                                                                Operando op1 = (Operando) $3.obj;
                                                                                                                                ManejadorTerceto.getInstance().nuevo("print",op1,null);
                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico: Estas queriendo imprimir una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | error_impresion
    ;
error_impresion
    : PRINT '(' ')'                                                                                                     { System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
retorno
    : RETURN '(' expresion ')'
                                                                                                                        {
                                                                                                                            if (zona_funcion > 0) {
                                                                                                                                if ($3.obj != null){
                                                                                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                     mapaRetornos.put(ambitoActual, true);
                                                                                                                                    Operando op1 = (Operando) $3.obj;
                                                                                                                                    ManejadorTerceto.getInstance().nuevo("return",op1,null);
                                                                                                                                    $$.ival = 1;            // Esto indica que el bloque de codigo tiene un return, lo usamos en el caso de que haya un if dentro de una funcion con un return y tengamos que chequear que en el else tambien tiene que haber un return

                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: Estas queriendo retornar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                            }
                                                                                                                            } else {
                                                                                                                                System.err.println("Error semantico : Estas haciendo un retorno fuera de una funcion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | RETURN '(' ')'                                                                                                    { System.err.println("Error sintactico : Falta el argumento en el retorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
/* ----------- EXPRESIONES ----------- */
expresion
    : expresion '+' termino
                                                                                                                        {
                                                                                                                            Operando op1 = (Operando) $1.obj;
                                                                                                                            Operando op2 = (Operando) $3.obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("+",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                $$ = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                $$ = null;
                                                                                                                            }
                                                                                                                        }
    | expresion '-' termino
                                                                                                                        {
                                                                                                                            Operando op1 = (Operando) $1.obj;
                                                                                                                            Operando op2 = (Operando) $3.obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("-",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                $$ = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                $$ = null;
                                                                                                                            }
                                                                                                                        }
    | termino                                                                                                           { $$ = $1;}
    | expresion '+' fin_expr                                                                                            { System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | expresion '-' fin_expr                                                                                            { System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '+' termino                                                                                                       { System.err.println("Error sintactico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
fin_expr
    : ';'
    | ')'
    | ','
    ;
termino
    :termino '*' factor
                                                                                                                        {
                                                                                                                            Operando op1 = (Operando) $1.obj;
                                                                                                                            Operando op2 = (Operando) $3.obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("*",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                $$ = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                $$ = null;
                                                                                                                            }
                                                                                                                        }
    | termino '/' factor
                                                                                                                        {
                                                                                                                            Operando op1 = (Operando) $1.obj;
                                                                                                                            Operando op2 = (Operando) $3.obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("/",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                $$ = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                $$ = null;
                                                                                                                            }
                                                                                                                        }
    | factor                                                                                                            { $$ = $1;}
    | termino '*' fin_expr                                                                                              { System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | termino '/'  fin_expr                                                                                             { System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | error '*' factor                                                                                                  { System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | error '/' factor                                                                                                  { System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '*'                                                                                                               { System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | '/'                                                                                                               { System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;

factor
    : IDENTIFICADOR
                                                                                                                        {
                                                                                                                            //Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en
                                                                                                                            //un nuevo objeto para construir con ese un operador para pasarlo arriba con $$
                                                                                                                            //ANTES IGUAL VAMOS A CHEQUAR QUE EXISTA EN EL AMBITO Y EN LA TABLA DE SIMBOLOS

                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) $1.obj;

                                                                                                                            if (identificador != null){
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(lex +":"+ManejadorAmbitos.getInstance().ambitoMasCercano(lex));
                                                                                                                                //Si esta en la tabla de simbolos (Con el mismo ambito) o esta en otro ambito del padre o abuelo...
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    OperandoPuntero resultado = new OperandoPuntero(entrada_existente);
                                                                                                                                    $$ = new ParserVal(resultado);
                                                                                                                                }else{
                                                                                                                                    $$.obj = new OperandoString("Error");
                                                                                                                                    System.err.println("Error semantico : No se encuentra la variable "+lex+" en el ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                $$.obj = new OperandoString("Error");
                                                                                                                                System.err.println("Error semantico : No se encuentra la variable en el ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | constantes
    | llamada_funcion
    | prefijado
    | lambda_expr
    | trunc
    ;
llamada_funcion
    : IDENTIFICADOR '(' lista_argumentos ')'
                                                                                                                        {
                                                                                                                            //Traemos todas las cosas que necesitamos
                                                                                                                            EntradaTablaSimbolos nombreFuncion = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            List<Operando[]> lista_args = (List<Operando[]>) $3.obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            String ambitoActual = manejadorAmbitos.getAmbitoActual();

                                                                                                                            if (nombreFuncion != null){
                                                                                                                                String lexemaFuncion = (String) nombreFuncion.getLexema();

                                                                                                                                // Buscamos en qué ámbito vive la función realmente
                                                                                                                                String ambitoDefinicion = manejadorAmbitos.ambitoMasCercano(lexemaFuncion);

                                                                                                                                if (ambitoDefinicion == null) {
                                                                                                                                     System.err.println("Error semantico : La funcion " + lexemaFuncion + " no existe ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                     yynerrs++;
                                                                                                                                     $$.obj = new OperandoString("Error");
                                                                                                                                }

                                                                                                                                EntradaTablaSimbolos entradaFuncion = tablaSimbolo.get(lexemaFuncion + ":" + ambitoDefinicion);

                                                                                                                                // Caso de funcion
                                                                                                                                if (entradaFuncion != null && Objects.equals(entradaFuncion.getUso(), "funcion")){

                                                                                                                                    Operando op1 = new OperandoPuntero(entradaFuncion);
                                                                                                                                    String ambitoFuncion = ambitoDefinicion + ":" + lexemaFuncion;
                                                                                                                                    int cantParametrosPasados = 0;

                                                                                                                                    for (Operando[] par : lista_args){
                                                                                                                                        Operando opReal = par[0];
                                                                                                                                        Operando opFormal = par[1];

                                                                                                                                        // Validacion de si se uso flecha
                                                                                                                                        if (opFormal == null) {
                                                                                                                                             System.err.println("Error sintactico : Las funciones requieren invocación con nombre (->) ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                             yynerrs++;
                                                                                                                                             continue;
                                                                                                                                        }

                                                                                                                                        // Buscamos el parametro formal en el ambito de la funcion
                                                                                                                                        EntradaTablaSimbolos entradaFormal = tablaSimbolo.get(opFormal.toString() + ":" + ambitoFuncion);

                                                                                                                                        if (entradaFormal != null) {
                                                                                                                                            cantParametrosPasados++;
                                                                                                                                            opFormal = new OperandoPuntero(entradaFormal);

                                                                                                                                            // Chequeo de Tipos
                                                                                                                                            // Nota: opReal.getTipo() a veces devuelve null si es compleja, asegurate de tener el tipo
                                                                                                                                            if (!Objects.equals(entradaFormal.getTipo(), opReal.getTipo())){
                                                                                                                                                 System.err.println("Error semantico : Tipo incompatible en parametro " + entradaFormal.getLexema() + " ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                                 yynerrs++;
                                                                                                                                            }

                                                                                                                                            // Generacion de Copia de Entrada
                                                                                                                                            if (Objects.equals(entradaFormal.getTipoParametro(), "copia") || Objects.equals(entradaFormal.getTipoParametro(), "lambda") ) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opFormal, opReal);
                                                                                                                                            }

                                                                                                                                            // Inicializamos el copia-resultado en 0
                                                                                                                                            if (Objects.equals(entradaFormal.getTipoParametro(), "copia-resultado")) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opFormal, new OperandoString("0"));
                                                                                                                                            }

                                                                                                                                        } else {
                                                                                                                                            System.err.println("Error semantico : El parametro " + par[1].toString() + " no existe en la funcion " + lexemaFuncion + "  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                            yynerrs++;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    // Verificamos cantidad
                                                                                                                                    if(entradaFuncion.getCantParametros() != cantParametrosPasados){
                                                                                                                                         System.err.println("Error semantico : Cantidad de parametros incorrecta  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                         yynerrs++;
                                                                                                                                    }

                                                                                                                                    // Generar el CALL
                                                                                                                                    StringJoiner sj = new StringJoiner("-");
                                                                                                                                    for (Operando[] par : lista_args) {
                                                                                                                                        if (par[1] != null) sj.add(par[1].toString());
                                                                                                                                    }

                                                                                                                                    OperandoTerceto id_llamada = new OperandoTerceto(manejadorTerceto.nuevo("CALL", op1, new OperandoString(sj.toString())));
                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Llamada a funcion detectada.");
                                                                                                                                    $$.obj = id_llamada;

                                                                                                                                    // Copia de Salida (copia-resultado)
                                                                                                                                    for (Operando[] par: lista_args){
                                                                                                                                        if (par[1] == null) continue;
                                                                                                                                        Operando opReal = par[0];
                                                                                                                                        Operando opFormal = new OperandoPuntero(tablaSimbolo.get(par[1].toString() + ":" + ambitoFuncion));
                                                                                                                                        EntradaTablaSimbolos entradaF = tablaSimbolo.get(par[1].toString() + ":" + ambitoFuncion);

                                                                                                                                        if (entradaF != null && Objects.equals(entradaF.getTipoParametro(), "copia-resultado")) {
                                                                                                                                            String amb = manejadorAmbitos.ambitoMasCercano(opReal.toString());
                                                                                                                                            EntradaTablaSimbolos entradaR = tablaSimbolo.get(opReal.toString() + ":" + amb);
                                                                                                                                            if (entradaR != null && Objects.equals(entradaR.getUso(), "variable")) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opReal, opFormal);
                                                                                                                                            }else{
                                                                                                                                                System.err.println("Error sintactico : El parametro real debe ser una variable no una constante ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                            }

                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                // llamada a lambda
                                                                                                                                // Verificamos que sea un parametro de tipo "lambda"
                                                                                                                                else if (entradaFuncion != null && Objects.equals(entradaFuncion.getTipoParametro(), "lambda")){

                                                                                                                                    // Nos fijamos que no tenga la flecha
                                                                                                                                    Operando[] primerArgumento = lista_args.get(0);
                                                                                                                                    if (primerArgumento[1] != null) {
                                                                                                                                        System.err.println("Error sintactico : Las lambdas se invocan posicionalmente, sin flecha (->)  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    } else {
                                                                                                                                        Operando op1 = new OperandoPuntero(entradaFuncion);
                                                                                                                                        Operando argumentoReal = primerArgumento[0];

                                                                                                                                        // CALL especial para lambda
                                                                                                                                        OperandoTerceto id_llamada = new OperandoTerceto(manejadorTerceto.nuevo("CALL_lambda", op1, argumentoReal));
                                                                                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Invocacion de variable lambda detectada.");
                                                                                                                                        $$.obj = id_llamada;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    System.err.println("Error semantico : " + lexemaFuncion + " no es una funcion ni una variable lambda invocable  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
    ;
lista_argumentos
    : argumento                                                                                                         {
                                                                                                                          // $1.obj ahora es Operando[] {real, formal} se agrega a una lista de arreglos
                                                                                                                          Operando[] par = (Operando[]) $1.obj;
                                                                                                                          List<Operando[]> lista = new ArrayList<>();
                                                                                                                          lista.add(par);
                                                                                                                          $$.obj = lista;
                                                                                                                        }
    | lista_argumentos ',' argumento
                                                                                                                        {
                                                                                                                            // Se lee la lista que se trae de lista_argumentos y se agrega el par que viene de argumento
                                                                                                                            List<Operando[]> lista = (List<Operando[]>) $1.obj;
                                                                                                                            Operando[] par = (Operando[]) $3.obj;
                                                                                                                            lista.add(par);
                                                                                                                            $$.obj = lista;
                                                                                                                        }
    ;
argumento
    : expresion FLECHA IDENTIFICADOR
                                                                                                                        {
                                                                                                                            //Aca hay que chequear que el identificador pertenezca al ambito de la funcion y este en la tabla de simbolos
                                                                                                                            //Ademas de chequear que si la expresion contiene variables, que estas esten en el rango de la llamada de la funcion
                                                                                                                            //Como no le puedo hacer llegar el ambito de la funcion que se esta llamando, se lo paso a la llamada y que lo verifique ella
                                                                                                                            //Del chequeo de lo que ponga del lado izquierdo de la flecha se encarga la regla de expresion

                                                                                                                            EntradaTablaSimbolos paramFormal = (EntradaTablaSimbolos) $3.obj;
                                                                                                                            OperandoPuntero operandoFormal = new OperandoPuntero(paramFormal);

                                                                                                                            //Chequeamos que la expresion no sea un float
                                                                                                                            Operando operandoReal = (Operando) $1.obj;
                                                                                                                            if (operandoReal != null && operandoReal.getTipo().equals("float")){
                                                                                                                                System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                            $$.obj = new Operando[]{operandoReal,operandoFormal};
                                                                                                                        }
    | expresion
                                                                                                                        {
                                                                                                                            //Aca, por si estas llamando una lambda, todavia no lo tomamos como error, lo pasamos a la regla de arriba y que ella (teniendo el identificador) se fije si era una lambda o no.
                                                                                                                            //Chequeamos que la expresion no sea un float
                                                                                                                            Operando expresion = (Operando) $1.obj;

                                                                                                                            if (expresion != null && Objects.equals(expresion.getTipo(), "float")){
                                                                                                                                System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }else{
                                                                                                                                $$.obj = new Operando[] {expresion,null};
                                                                                                                            }
                                                                                                                        }
    | error_argumento
    ;
error_argumento
    : expresion FLECHA                                                                                                  { System.err.println("Error sintactico : Falta el parametro formal ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    ;
trunc
    : TRUNC '(' expresion ')'
                                                                                                                        {
                                                                                                                            if ($3.obj != null){
                                                                                                                                Operando op1 = (Operando) $3.obj;
                                                                                                                                op1.setTipo("int");

                                                                                                                                OperandoTerceto op_truncado = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("trunc",op1,null));
                                                                                                                                $$.obj = op_truncado;
                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC de expresión detectada");
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico : Estas queriendo truncar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
    | TRUNC '(' expresion error                                                                                         { System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | TRUNC '(' ')'                                                                                                     { System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | TRUNC expresion ')'                                                                                               { System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
    | TRUNC '(' error ')'                                                                                               { System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | error_trunc
    ;
error_trunc
    : TRUNC ';'                                                                                                         { System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
/* ----------- LAMBDA ----------- */
lambda_expr
    : inicio_lambda fin_lambda
                                                                                                                        {
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();

                                                                                                                            // Generar el salto para que el flujo principal no entre a la lambda
                                                                                                                            ManejadorTerceto.getInstance().nuevo("lambda-"+manejadorAmbitos.getCant_lambdas()+"_END", null, null);

                                                                                                                            // Propagar la dirección de la lambda hacia arriba
                                                                                                                            // $1 es lo que devolvió inicio_lambda
                                                                                                                            $$ = $1;
                                                                                                                        }
    ;
inicio_lambda
    : '(' tipo IDENTIFICADOR ')' '{'
                                                                                                                        {
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) $3.obj;
                                                                                                                             ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                             zona_funcion++;
                                                                                                                             // 1. Gestión de Ámbitos
                                                                                                                             manejadorAmbitos.aumentarLambdas();
                                                                                                                             String nombreLambda = "lambda-" + manejadorAmbitos.getCant_lambdas();
                                                                                                                             String ambitoActual = manejadorAmbitos.getAmbitoActual();
                                                                                                                             manejadorAmbitos.nuevoAmbito(ambitoActual + ":" + nombreLambda);

                                                                                                                             // 2. Gestión del Parámetro
                                                                                                                             entrada.setTipo("int");
                                                                                                                             entrada.setUso("parametro");
                                                                                                                             entrada.setTipoParametro("lambda");
                                                                                                                             entrada.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                             TablaSimbolo.getInstance().agregarSimbolo(entrada.getLexema() + ":" + manejadorAmbitos.getAmbitoActual(), entrada);

                                                                                                                             // 3. Generación del Terceto de Inicio
                                                                                                                             // Creamos el terceto que marca el inicio de la función
                                                                                                                             int indiceInicio = ManejadorTerceto.getInstance().nuevo(nombreLambda, null, null);
                                                                                                                             Operando opParametro = new OperandoPuntero(entrada);
                                                                                                                             ManejadorTerceto.getInstance().nuevo("req_param", opParametro, null);
                                                                                                                             // CRÍTICO: Devolvemos una referencia a ESTE terceto, no al parámetro.
                                                                                                                             // Esto es lo que se guardará en la variable 'A' o se pasará como argumento.
                                                                                                                             $$.obj = new OperandoTerceto(indiceInicio);
                                                                                                                        }
    ;
fin_lambda
    : lista_sentencias '}'
                                                                                                                        {
                                                                                                                             ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                             String ambitoActual = manejadorAmbitos.getAmbitoActual();
                                                                                                                             manejadorAmbitos.cerrarAmbito();
                                                                                                                             zona_funcion--;
                                                                                                                             // --- VALIDACIÓN FINAL ---
                                                                                                                             boolean retornoGarantizado = ($1.obj instanceof Boolean) ? (Boolean)$1.obj : false;

                                                                                                                             if (!retornoGarantizado) {
                                                                                                                                System.err.println("Error semantico: La función lambda '" + ambitoActual + "' tiene caminos que no retornan valor (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
    ;
/* ----------- CONDICIONES ----------- */
condicion
    : expresion operador expresion
                                                                                                                        {
                                                                                                                            Operando op1 = (Operando) $1.obj;
                                                                                                                            Operando op2 = (Operando) $3.obj;
                                                                                                                            $$.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo($2.sval, op1, op2));
                                                                                                                        }
    | error_condicion
    ;
error_condicion
    : operador expresion                                                                                                { System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | expresion error expresion                                                                                         { System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | error operador error                                                                                              { System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
operador
    : '>'
    | '<'
    | IGUAL
    | DISTINTO
    | MAYOR_IGUAL
    | MENOR_IGUAL
    ;
/* ----------- BLOQUES ----------- */
bloque
    : ejecutable ';'                                                                                                    { $$.obj = ($1.obj instanceof Boolean) ? $1.obj : false; }
    | '{' lista_sentencias_ejecutables '}'                                                                              { $$.obj = ($2.obj instanceof Boolean) ? $2.obj : false; }
    | error_bloque                                                                                                      { $$.obj = false; }
    ;
lista_sentencias_ejecutables
    : lista_sentencias_ejecutables ejecutable ';'
                                                                                                                        {
                                                                                                                            boolean ant = ($1.obj instanceof Boolean) ? (Boolean)$1.obj : false;
                                                                                                                            boolean act = ($2.obj instanceof Boolean) ? (Boolean)$2.obj : false;
                                                                                                                            $$.obj = ant || act;
                                                                                                                        }
    | ejecutable ';'                                                                                                    { $$.obj = ($1.obj instanceof Boolean) ? $1.obj : false;}
    | lista_sentencias_ejecutables ejecutable error                                                                     {
                                                                                                                            $$.obj = false;
                                                                                                                            System.err.println("Error sintactico : Falta el ; ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                            yynerrs++;
                                                                                                                        }
    ;
error_bloque
    : '{' '}'                                                                                                           { System.err.println("Error sintactico : Falta el contenido del bloque ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    | '{' declarativa '}'                                                                                               { System.err.println("Error sintactico : Hay una declaracion en el contenido del bloque ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
    ;
/* ----------- CONSTANTES ----------- */
constantes
    : constante
                                                                                                                        {
                                                                                                                            TablaSimbolo ts = TablaSimbolo.getInstance();

                                                                                                                            // Obtenemos la constante positiva (la reconoció el analizador léxico)
                                                                                                                            EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            String lexemaPos = entradaPos.getLexema().toString();

                                                                                                                            if (!UtilidadesConstantes.validarPositivo(lexemaPos)){
                                                                                                                                System.err.println("Error semantico: constante positiva " + lexemaPos + " fuera de rango (linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                entradaPos.setLexema(32767);
                                                                                                                                Operando resultado_error = new OperandoPuntero(entradaPos);
                                                                                                                                $$ = new ParserVal(resultado_error);
                                                                                                                            }else{
                                                                                                                                Operando resultado = new OperandoPuntero(entradaPos);
                                                                                                                                $$ = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                        }
    | '-' constante
                                                                                                                        {
                                                                                                                            TablaSimbolo ts = TablaSimbolo.getInstance();

                                                                                                                            // Obtenemos la constante positiva (la reconoció el analizador léxico)
                                                                                                                            EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) $2.obj;
                                                                                                                            String lexemaPos = entradaPos.getLexema().toString();
                                                                                                                            String tipo = entradaPos.getTipo();

                                                                                                                            // Validamos rango solo para negativos
                                                                                                                            if (!UtilidadesConstantes.validarNegativo(lexemaPos)) {
                                                                                                                                System.err.println(
                                                                                                                                "Error semántico: constante negativa -" + lexemaPos +
                                                                                                                                " fuera de rango (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"
                                                                                                                                );
                                                                                                                                yynerrs++;
                                                                                                                            }else{
                                                                                                                                String lexemaNeg = "-" + lexemaPos;

                                                                                                                                // Evitamos duplicados en la tabla
                                                                                                                                if (!ts.contiene(lexemaNeg)){
                                                                                                                                    EntradaTablaSimbolos entradaNeg = new EntradaTablaSimbolos(
                                                                                                                                        tipo,                      // mismo tipo (int o float)
                                                                                                                                        lexemaNeg,                 // valor con el signo
                                                                                                                                        "constante",               // uso
                                                                                                                                        AnalizadorLexico.getcontador_lineas().get(), // línea actual
                                                                                                                                        null
                                                                                                                                    );
                                                                                                                                    ts.agregarSimbolo(lexemaNeg, entradaNeg);
                                                                                                                                }
                                                                                                                                OperandoPuntero resultado = new OperandoPuntero(ts.get(lexemaNeg));
                                                                                                                                $$.obj = resultado;
                                                                                                                            }
                                                                                                                        }
    ;
constante
    : ENTERO_I
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos s = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            s.setTipo("int");
                                                                                                                        }
    | FLOAT_F
                                                                                                                        {
                                                                                                                            EntradaTablaSimbolos s = (EntradaTablaSimbolos) $1.obj;
                                                                                                                            s.setTipo("float");
                                                                                                                        }
    ;
%%
	private AnalizadorLexico a_lexico;
	private int zona_funcion = 0;
	private Map<String, Boolean> mapaRetornos = new HashMap<>();
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


