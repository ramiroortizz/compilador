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
_5 DD 5
_T_GLOBAL_FUNCIONLAMBDA DD ?
_B_GLOBAL DD ?
_X_GLOBAL DD ?
_F_GLOBAL_FUNCIONLAMBDA DD ?
_60 DD 60
_40 DD 40
_A_GLOBAL DD ?
_J_GLOBAL_FUNCIONLAMBDA DD ?
_C_GLOBAL DD ?
_10 DD 10

; --- Flags de Recursion ---
_flag_rec__FUNCIONLAMBDA_GLOBAL DD 0

; --- Variables Auxiliares ---
@aux1 DD ?
@aux2 DD ?
@aux3 DD ?
@aux4 DD ?
@aux5 DD ?
@aux6 DD ?
@aux7 DD ?
@aux8 DD ?
@aux9 DD ?
@aux10 DD ?
@aux11 DD ?
@aux12 DD ?
@aux13 DD ?
@aux14 DD ?
@aux15 DD ?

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
; Terceto 1: FUNCIONLAMBDA
JMP SkipFunc1
_FUNCIONLAMBDA_GLOBAL PROC
CMP _flag_rec__FUNCIONLAMBDA_GLOBAL, 1
JE ErrorRecursion
MOV _flag_rec__FUNCIONLAMBDA_GLOBAL, 1

Label2:
; Terceto 2: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _T_GLOBAL_FUNCIONLAMBDA
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label3:
; Terceto 3: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _J_GLOBAL_FUNCIONLAMBDA
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label4:
; Terceto 4: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _F_GLOBAL_FUNCIONLAMBDA
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label5:
; Terceto 5: :=
MOV EAX, _5
MOV _J_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux5, EAX

Label6:
; Terceto 6: return
MOV _flag_rec__FUNCIONLAMBDA_GLOBAL, 0
MOV EAX, _J_GLOBAL_FUNCIONLAMBDA
RET

Label7:
; Terceto 7: FUNCIONLAMBDA_END
RET
_FUNCIONLAMBDA_GLOBAL ENDP
SkipFunc1:

Label8:
; Terceto 8: :=
MOV EAX, _60
MOV _X_GLOBAL, EAX
MOV @aux8, EAX

Label9:
; Terceto 9: :=
MOV EAX, _10
MOV _T_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux9, EAX

Label10:
; Terceto 10: :=
MOV EAX, 0
MOV _J_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux10, EAX

Label11:
; Terceto 11: :=
MOV EAX, _40
MOV _F_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux11, EAX

Label12:
; Terceto 12: CALL
CALL _FUNCIONLAMBDA_GLOBAL
MOV @aux12, EAX

Label13:
; Terceto 13: :=
MOV EAX, _J_GLOBAL_FUNCIONLAMBDA
MOV _X_GLOBAL, EAX
MOV @aux13, EAX

Label14:
; Terceto 14: :=
MOV EAX, @aux12
MOV _B_GLOBAL, EAX
MOV @aux14, EAX

Label15:
; Terceto 15: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _X_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label16:
invoke ExitProcess, 0
end start
