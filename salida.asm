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
_print_msg_21 DB "&ESTOY ADENTRO DE LA LAMBDA PAPURRO&", 0

; --- Variables de Usuario ---
_21473848362007_4 DD 2.1473849E13
_CLAUDIA_GLOBAL_CARLOS DD ?
_P_GLOBAL_lambda_1 DD ?
_B_GLOBAL DD ?
_X_GLOBAL DD ?
_2_78 DD 2.78
_A_GLOBAL DD ?
_J_GLOBAL_FUNCIONLAMBDA DD ?
_C_GLOBAL DD ?
_5 DD 5
_T_GLOBAL_FUNCIONLAMBDA DD ?
_F_GLOBAL_FUNCIONLAMBDA DD ?
_60 DD 60
_40 DD 40
_10 DD 10

; --- Flags de Recursion ---
_flag_rec__CARLOS_GLOBAL DD 0
_flag_rec__FUNCIONLAMBDA_GLOBAL DD 0
_flag_rec__lambda_1 DD 0
_flag_rec__req_param DD 0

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
@aux16 DD ?
@aux17 DD ?
@aux18 DD ?
@aux19 DD ?
@aux20 DD ?
@aux21 DD ?
@aux22 DD ?
@aux23 DD ?
@aux24 DD ?
@aux25 DD ?
@aux26 DD ?
@aux27 DD ?
@aux28 DD ?
@aux29 DD ?
@aux30 DD ?
@aux31 DD ?
@aux32 DD ?
@aux33 DD ?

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
; Terceto 1: :=
MOV EAX, _10
MOV _B_GLOBAL, EAX
MOV @aux1, EAX

Label2:
; Terceto 2: trunc
FLD _21473848362007_4
FCOM _max_int_float
FSTSW AX
SAHF
JA ErrorConvLoss
FCOM _min_int_float
FSTSW AX
SAHF
JB ErrorConvLoss
FISTP @aux2

Label3:
; Terceto 3: :=
MOV EAX, @aux2
MOV _C_GLOBAL, EAX
MOV @aux3, EAX

Label4:
; Terceto 4: CARLOS
JMP SkipFunc4
_CARLOS_GLOBAL PROC
CMP _flag_rec__CARLOS_GLOBAL, 1
JE ErrorRecursion
MOV _flag_rec__CARLOS_GLOBAL, 1

Label5:
; Terceto 5: return
MOV _flag_rec__CARLOS_GLOBAL, 0
MOV EAX, _CLAUDIA_GLOBAL_CARLOS
RET

Label6:
; Terceto 6: CARLOS_END
RET
_CARLOS_GLOBAL ENDP
SkipFunc4:

Label7:
; Terceto 7: :=
MOV EAX, _B_GLOBAL
MOV _CLAUDIA_GLOBAL_CARLOS, EAX
MOV @aux7, EAX

Label8:
; Terceto 8: CALL
CALL _CARLOS_GLOBAL
MOV @aux8, EAX

Label9:
; Terceto 9: :=
MOV EAX, @aux8
MOV _A_GLOBAL, EAX
MOV @aux9, EAX

Label10:
; Terceto 10: FUNCIONLAMBDA
JMP SkipFunc10
_FUNCIONLAMBDA_GLOBAL PROC
CMP _flag_rec__FUNCIONLAMBDA_GLOBAL, 1
JE ErrorRecursion
MOV _flag_rec__FUNCIONLAMBDA_GLOBAL, 1

Label11:
; Terceto 11: :=
MOV EAX, _5
MOV _J_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux11, EAX

Label12:
; Terceto 12: CALL_lambda
MOV EAX, _J_GLOBAL_FUNCIONLAMBDA
CALL _T_GLOBAL_FUNCIONLAMBDA
MOV @aux12, EAX

Label13:
; Terceto 13: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, @aux12
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label14:
; Terceto 14: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _J_GLOBAL_FUNCIONLAMBDA
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label15:
; Terceto 15: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _F_GLOBAL_FUNCIONLAMBDA
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label16:
; Terceto 16: return
MOV _flag_rec__FUNCIONLAMBDA_GLOBAL, 0
MOV EAX, _J_GLOBAL_FUNCIONLAMBDA
RET

Label17:
; Terceto 17: FUNCIONLAMBDA_END
RET
_FUNCIONLAMBDA_GLOBAL ENDP
SkipFunc10:

Label18:
; Terceto 18: :=
MOV EAX, _60
MOV _X_GLOBAL, EAX
MOV @aux18, EAX

Label19:
; Terceto 19: lambda-1
JMP SkipFunc19
_lambda_1 PROC
CMP _flag_rec__lambda_1, 1
JE ErrorRecursion
MOV _flag_rec__lambda_1, 1

Label20:
; Terceto 20: req_param
MOV _P_GLOBAL_lambda_1, EAX

Label21:
; Terceto 21: print
invoke MessageBox, NULL, addr _print_msg_21, addr _titulo_ventana, MB_OK

Label22:
; Terceto 22: trunc
FLD _2_78
FCOM _max_int_float
FSTSW AX
SAHF
JA ErrorConvLoss
FCOM _min_int_float
FSTSW AX
SAHF
JB ErrorConvLoss
FISTP @aux22

Label23:
; Terceto 23: +
MOV EAX, _P_GLOBAL_lambda_1
ADD EAX, @aux22
MOV @aux23, EAX

Label24:
; Terceto 24: return
MOV _flag_rec__lambda_1, 0
MOV EAX, @aux23
RET

Label25:
; Terceto 25: lambda-1_END
RET
_lambda_1 ENDP
SkipFunc19:

Label26:
; Terceto 26: :=
MOV EAX, OFFSET _lambda_1
MOV _T_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux26, EAX

Label27:
; Terceto 27: :=
MOV EAX, 0
MOV _J_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux27, EAX

Label28:
; Terceto 28: :=
MOV EAX, _40
MOV _F_GLOBAL_FUNCIONLAMBDA, EAX
MOV @aux28, EAX

Label29:
; Terceto 29: CALL
CALL _FUNCIONLAMBDA_GLOBAL
MOV @aux29, EAX

Label30:
; Terceto 30: :=
MOV EAX, _J_GLOBAL_FUNCIONLAMBDA
MOV _X_GLOBAL, EAX
MOV @aux30, EAX

Label31:
; Terceto 31: :=
MOV EAX, @aux29
MOV _B_GLOBAL, EAX
MOV @aux31, EAX

Label32:
; Terceto 32: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _X_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label33:
; Terceto 33: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _B_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label34:
invoke ExitProcess, 0
end start
