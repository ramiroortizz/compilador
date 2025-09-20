Hice cambio en CargadorMatrices->
    Hice un metodo CargarMatrizEstados y otro para CargarAccionesSemanticas y le va haciendo el new.
    Desde el Main y el analizadorLexico anda, ya le pase los nuevos .csv porque faltaba agregarle la , y el /t a las tablas.  
Despues hay que hacer las Acciones Semanticas, pasandole un Buffer por parametros tambien para ir agregando, 
y que el buffer este en el AnalizadorLexico.java
Hice el yylex() pero hay que probarlo con las AccionesSemanticas y saber donde van las palabrasReservadas y sus token.