.386
.model flat, stdcall
option casemap :none
include \masm32\include\windows.inc
include \masm32\include\kernel32.inc
include \masm32\include\user32.inc
includelib \masm32\lib\kernel32.lib
includelib \masm32\lib\user32.lib
include \masm32\include\msvcrt.inc
includelib \masm32\lib\msvcrt.lib

.DATA
_titulo_error DB "Error de Ejecucion (Grupo 4)", 0
_err_div_cero DB "Error: Division por cero", 0
_err_recursion DB "Error: Recursion detectada en funcion", 0
_err_conv_loss DB "Error: Perdida de informacion (Overflow) en conversion Float->Int", 0
_max_int_float REAL4 2147483647.0
_min_int_float REAL4 -2147483648.0
_titulo_ventana DB "Salida del Programa", 0
_buffer_conversion DB 64 DUP(0)
_formato_print_int DB "%d", 0
_formato_print_float DB "%f", 0
_formato_print_str DB "%s", 0

; --- Variables de Usuario ---
_B_GLOBAL DD ?
_2_5 DD 2.5
_A_GLOBAL DD ?
_30 DD 30
_C_GLOBAL DD ?
_10 DD 10

; --- Flags de Recursion ---

; --- Variables Auxiliares ---
@aux1 DD ?
@aux2 DD ?
@aux3 DD ?
@aux4 DD ?
@aux5 DD ?
@aux6 DD ?
@aux7 DD ?

.CODE
ErrorDivCero:
invoke MessageBox, NULL, addr _err_div_cero, addr _titulo_error, MB_OK
invoke ExitProcess, 1

ErrorRecursion:
invoke MessageBox, NULL, addr _err_recursion, addr _titulo_error, MB_OK
invoke ExitProcess, 1

ErrorConvLoss:
invoke MessageBox, NULL, addr _err_conv_loss, addr _titulo_error, MB_OK
invoke ExitProcess, 1

start:
Label1:
; Terceto 1: =
MOV EAX, _10
MOV _A_GLOBAL, EAX
MOV @aux1, EAX

Label2:
; Terceto 2: =
MOV EAX, _30
MOV _B_GLOBAL, EAX
MOV @aux2, EAX

Label3:
; Terceto 3: +
MOV EAX, _A_GLOBAL
ADD EAX, _B_GLOBAL
MOV @aux3, EAX

Label4:
; Terceto 4: trunc
FLD _2_5
FCOM _max_int_float
FSTSW AX
SAHF
JA ErrorConvLoss
FCOM _min_int_float
FSTSW AX
SAHF
JB ErrorConvLoss
FISTP @aux4

Label5:
; Terceto 5: -
MOV EAX, @aux3
SUB EAX, @aux4
MOV @aux5, EAX

Label6:
; Terceto 6: :=
MOV EAX, @aux5
MOV _C_GLOBAL, EAX
MOV @aux6, EAX

Label7:
; Terceto 7: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _C_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

invoke ExitProcess, 0
end start
