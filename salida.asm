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
_formato_print_int DB "%d", 13, 10, 0
_formato_print_str DB "%s", 13, 10, 0

; --- Variables de Usuario ---
_B_GLOBAL DD ?
_D_GLOBAL DD ?
_A_GLOBAL DD ?
_C_GLOBAL DD ?

; --- Variables Auxiliares ---
@aux1 DD ?
@aux2 DD ?
@aux3 DD ?
@aux4 DD ?
@aux5 DD ?
@aux6 DD ?
@aux7 DD ?
@aux8 DD ?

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
; Terceto 1: := (Int)
MOV EAX, 10
MOV _A, EAX
MOV @aux1, EAX

Label2:
; Terceto 2: * (Int)
MOV EAX, _C
IMUL EAX, 10
MOV @aux2, EAX

Label3:
; Terceto 3: - (Int)
MOV EAX, @aux2
SUB EAX, _D
MOV @aux3, EAX

Label4:
; Terceto 4: := (Int)
MOV EAX, @aux3
MOV _B, EAX
MOV @aux4, EAX

Label5:
; Terceto 5: + (Float)
FLD 10.3
FADD 5.2
FSTP @aux5

Label6:
; Terceto 6: - (Int)
MOV EAX, @aux5
SUB EAX, 10
MOV @aux6, EAX

Label7:
; Terceto 7: trunc (Int)
FLD @aux6
FCOM _max_int_float
FSTSW AX
SAHF
JA ErrorConvLoss
FCOM _min_int_float
FSTSW AX
SAHF
JB ErrorConvLoss
FISTP @aux7

Label8:
; Terceto 8: := (Int)
MOV EAX, @aux6
MOV _C, EAX
MOV @aux8, EAX

invoke ExitProcess, 0
end start
