Preguntas si la funcion si o si tiene que tener retorno             -- Ver
VER EL TEMA 18 si esta bien                                         -- Ver
Corregir si el -25I esta bien - Factor                              -- Ver
Tenemos error en llamada de funcion, expresiones lambda


Arreglar los de los numeros negativos, tenemos que cambiar el lexer por ahora segun nacho pernac




DE GINO: 
error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;