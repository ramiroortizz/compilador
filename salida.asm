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
_max_int_float REAL4 32767.0
_min_int_float REAL4 -32768.0
_titulo_ventana DB "Salida del Programa", 0
_buffer_conversion DB 64 DUP(0)
_formato_print_int DB "%d", 0
_formato_print_float DB "%f", 0
_formato_print_str DB "%s", 0

; --- Variables de Usuario ---
_H_GLOBAL_lambda_1 DD ?
_B_GLOBAL DD ?
_D_GLOBAL DD ?
__10 DD -10
_Y_GLOBAL_FUNCION DD ?
_A_GLOBAL DD ?
_C_GLOBAL DD ?
_W_GLOBAL_FUNCION DD ?
_3 DD 3
_10_3 REAL4 10.3
_5_1 REAL4 5.1
_20 DD 20
_X_GLOBAL_FUNCION DD ?
_10 DD 10

; --- Flags de Recursion ---
_flag_rec__FUNCION_GLOBAL DD 0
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
@aux34 DD ?
@aux35 DD ?
@aux36 DD ?
@aux37 DD ?
@aux38 DD ?
@aux39 DD ?
@aux40 DD ?
@aux41 DD ?
@aux42 DD ?
@aux43 DD ?
@aux44 DD ?
@aux45 DD ?
@aux46 DD ?
@aux47 DD ?
@aux48 DD ?
@aux49 DD ?
@aux50 DD ?
@aux51 DD ?
@aux52 DD ?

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
MOV _B_GLOBAL, EAX
MOV @aux1, EAX

Label2:
; Terceto 2: =
MOV EAX, __10
MOV _C_GLOBAL, EAX
MOV @aux2, EAX

Label3:
; Terceto 3: =
MOV EAX, 0
MOV _D_GLOBAL, EAX
MOV @aux3, EAX

Label4:
; Terceto 4: :=
MOV EAX, _10
MOV _A_GLOBAL, EAX
MOV @aux4, EAX

Label5:
; Terceto 5: :=
MOV EAX, _3
MOV _D_GLOBAL, EAX
MOV @aux5, EAX

Label6:
; Terceto 6: +
FLD _10_3
FLD _5_1
FADD
FSTP @aux6

Label7:
; Terceto 7: -
FLD @aux6
FILD _10
FSUB
FSTP @aux7

Label8:
; Terceto 8: trunc
FLD @aux7
FCOM _max_int_float
FSTSW AX
SAHF
JA ErrorConvLoss
FCOM _min_int_float
FSTSW AX
SAHF
JB ErrorConvLoss
FISTP @aux8

Label9:
; Terceto 9: +
MOV EAX, @aux8
ADD EAX, _10
MOV @aux9, EAX

Label10:
; Terceto 10: :=
MOV EAX, @aux9
MOV _C_GLOBAL, EAX
MOV @aux10, EAX

Label11:
; Terceto 11: *
MOV EAX, _C_GLOBAL
IMUL EAX, _10
MOV @aux11, EAX

Label12:
; Terceto 12: -
MOV EAX, @aux11
SUB EAX, _D_GLOBAL
MOV @aux12, EAX

Label13:
; Terceto 13: :=
MOV EAX, @aux12
MOV _B_GLOBAL, EAX
MOV @aux13, EAX

Label14:
; Terceto 14: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _B_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label15:
; Terceto 15: +
MOV EAX, _D_GLOBAL
ADD EAX, _A_GLOBAL
MOV @aux15, EAX

Label16:
; Terceto 16: :=
MOV EAX, @aux15
MOV _D_GLOBAL, EAX
MOV @aux16, EAX

Label17:
; Terceto 17: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _D_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label18:
; Terceto 18: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _C_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label19:
; Terceto 19: >=
MOV EAX, _A_GLOBAL
CMP EAX, _B_GLOBAL
JGE True19
MOV EAX, 0
JMP EndComp19
True19:
MOV EAX, 1
EndComp19:
MOV @aux19, EAX

Label20:
; Terceto 20: BF
MOV EAX, @aux19
CMP EAX, 0
JE Label23

Label21:
; Terceto 21: :=
MOV EAX, _A_GLOBAL
MOV _B_GLOBAL, EAX
MOV @aux21, EAX

Label22:
; Terceto 22: BI
JMP Label24

Label23:
; Terceto 23: :=
MOV EAX, _B_GLOBAL
MOV _A_GLOBAL, EAX
MOV @aux23, EAX

Label24:
; Terceto 24: :=
MOV EAX, _10
MOV _C_GLOBAL, EAX
MOV @aux24, EAX

Label25:
; Terceto 25: <
MOV EAX, _C_GLOBAL
CMP EAX, _20
JL True25
MOV EAX, 0
JMP EndComp25
True25:
MOV EAX, 1
EndComp25:
MOV @aux25, EAX

Label26:
; Terceto 26: BF
MOV EAX, @aux25
CMP EAX, 0
JE Label31

Label27:
; Terceto 27: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _C_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label28:
; Terceto 28: +
MOV EAX, _C_GLOBAL
ADD EAX, 1
MOV @aux28, EAX

Label29:
; Terceto 29: :=
MOV EAX, @aux28
MOV _C_GLOBAL, EAX
MOV @aux29, EAX

Label30:
; Terceto 30: BI
JMP Label25

Label31:
; Terceto 31: FUNCION
JMP SkipFunc31
_FUNCION_GLOBAL PROC
CMP _flag_rec__FUNCION_GLOBAL, 1
JE ErrorRecursion
MOV _flag_rec__FUNCION_GLOBAL, 1

Label32:
; Terceto 32: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _A_GLOBAL
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label33:
; Terceto 33: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _X_GLOBAL_FUNCION
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label34:
; Terceto 34: CALL_lambda
MOV EAX, _X_GLOBAL_FUNCION
CALL _W_GLOBAL_FUNCION
MOV @aux34, EAX

Label35:
; Terceto 35: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, @aux34
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label36:
; Terceto 36: CALL_lambda
MOV EAX, _X_GLOBAL_FUNCION
CALL _W_GLOBAL_FUNCION
MOV @aux36, EAX

Label37:
; Terceto 37: return
MOV _flag_rec__FUNCION_GLOBAL, 0
MOV EAX, @aux36
RET

Label38:
; Terceto 38: FUNCION_END
RET
_FUNCION_GLOBAL ENDP
SkipFunc31:

Label39:
; Terceto 39: lambda-1
JMP SkipFunc39
_lambda_1 PROC
CMP _flag_rec__lambda_1, 1
JE ErrorRecursion
MOV _flag_rec__lambda_1, 1

Label40:
; Terceto 40: req_param
MOV _H_GLOBAL_lambda_1, EAX

Label41:
; Terceto 41: >=
MOV EAX, _A_GLOBAL
CMP EAX, _B_GLOBAL
JGE True41
MOV EAX, 0
JMP EndComp41
True41:
MOV EAX, 1
EndComp41:
MOV @aux41, EAX

Label42:
; Terceto 42: BF
MOV EAX, @aux41
CMP EAX, 0
JE Label45

Label43:
; Terceto 43: print
invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, _H_GLOBAL_lambda_1
invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK

Label44:
; Terceto 44: return
MOV _flag_rec__lambda_1, 0
MOV EAX, _A_GLOBAL
RET

Label45:
; Terceto 45: return
MOV _flag_rec__lambda_1, 0
MOV EAX, _H_GLOBAL_lambda_1
RET

Label46:
; Terceto 46: lambda-1_END
RET
_lambda_1 ENDP
SkipFunc39:

Label47:
; Terceto 47: :=
MOV EAX, _A_GLOBAL
MOV _X_GLOBAL_FUNCION, EAX
MOV @aux47, EAX

Label48:
; Terceto 48: :=
MOV EAX, 0
MOV _Y_GLOBAL_FUNCION, EAX
MOV @aux48, EAX

Label49:
; Terceto 49: :=
MOV EAX, OFFSET _lambda_1
MOV _W_GLOBAL_FUNCION, EAX
MOV @aux49, EAX

Label50:
; Terceto 50: CALL
CALL _FUNCION_GLOBAL
MOV @aux50, EAX

Label51:
; Terceto 51: :=
MOV EAX, _Y_GLOBAL_FUNCION
MOV _B_GLOBAL, EAX
MOV @aux51, EAX

Label52:
; Terceto 52: :=
MOV EAX, @aux50
MOV _D_GLOBAL, EAX
MOV @aux52, EAX

Label53:
invoke ExitProcess, 0
end start
