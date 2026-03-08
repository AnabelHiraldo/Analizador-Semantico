grammar Lenguaje;

programa: (declaracion | asignacion)+ ;

declaracion: tipo ID ';' ;

asignacion: ID '=' valor ';' ;

tipo: 'int' | 'float' | 'string' ;

valor: NUM | ID | STRING ;

ID: [a-zA-Z]+ ;
NUM: [0-9]+ ;
STRING: '"' .*? '"' ;

WS: [ \t\r\n]+ -> skip ;