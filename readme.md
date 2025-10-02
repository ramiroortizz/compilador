Preguntas si la funcion si o si tiene que tener retorno             -- Ver
VER EL TEMA 18 si esta bien                                         -- Ver
Corregir si el -25I esta bien - Factor                              -- Ver
Tenemos error en llamada de funcion, expresiones lambda


error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;