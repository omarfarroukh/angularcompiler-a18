parser grammar AngParser;

options { tokenVocab=AngLexer; }

app : (importR | variable | function | exports  | interfaceCode)* ;
importR: IMPORT OPEN_BRACE ((COMPONENT | (ID COMMA?)*) SIGNAL? COMMA? ((ID) COMMA?)*) CLOSE_BRACE FROM SingleLineString SIME;
//importR: IMPORT OPEN_BRACE (((ID | COMPONENT) COMMA?)* SIGNAL? COMMA? ((ID) COMMA?)*) CLOSE_BRACE FROM SingleLineString SIME;

exports : decorater* EXPORT CLASS ID ((IMPLEMENT | EXTEND) ID)? OPEN_BRACE classBody CLOSE_BRACE;

classBody: (constructor | variable | function )* ;

decorater: AT COMPONENT OPEN_PAREN componentConfig CLOSE_PAREN;
componentConfig: OPEN_BRACE selector COMMA (imports COMMA)? (templateUrl | template) (COMMA styleUrls)? CLOSE_BRACE ;

selector: SELECTOR COLON SingleLineString ;
imports : IMPORTS COLON OPEN_SQUARE (COMMA? ID )* CLOSE_SQUARE;
templateUrl: TEMPLATEURL COLON SingleLineString ;
template: TEMPLATE COLON html_body ;
styleUrls: (STYLES | STYLE) COLON array ;

map: OPEN_BRACE (((ID) COLON value) COMMA?)* CLOSE_BRACE ;

value: subValue | array;
array: OPEN_SQUARE (subValue COMMA?)* CLOSE_SQUARE ;

subValue: SingleLineString | ID | DECIMEL | B_C cssCode+ B_C | objectInArray+;
///
objectInArray  : OPEN_BRACE property (COMMA property)* CLOSE_BRACE ;

property : ID COLON valueOfProperty;

valueOfProperty : SingleLineString | NUMBER ;
//
variable: (LET | VAR | CONST)? (PRIVATE | PUBLIC)? ID (COLON ( vv | OPEN_SQUARE (DATATYPE_ COMMA?)? CLOSE_SQUARE) (OPEN_SQUARE CLOSE_SQUARE)?)? EQUAL variableValue SIME;




//variableValue: NEW? (SingleLineString | DECIMEL | ID | array | map | thisCall | function2 | NEW? callFun | function) (OPEN_PAREN vv* CLOSE_PAREN)? ;
variableValue: NEW? (SingleLineString | DECIMEL | ID | array | map | ID (OPEN_PAREN thisCall CLOSE_PAREN)  | function) (OPEN_PAREN vv* CLOSE_PAREN)? ;

constructor : CONSTRUCTOR OPEN_PAREN ((PRIVATE | PUBLIC)? functionParams)* CLOSE_PAREN OPEN_BRACE functionBody CLOSE_BRACE;

vv: ID ;

function: FUNCTION? ID? OPEN_PAREN functionParams* CLOSE_PAREN (COLON (DATATYPE_ | vv | OPEN_SQUARE (DATATYPE_ COMMA?)* CLOSE_SQUARE) (OPEN_SQUARE CLOSE_SQUARE)?)? OPEN_BRACE functionBody   CLOSE_BRACE;
/**

 ngOnInit() {

   return products.find(product => product.id === id);

  }

*/
functionParams: vv (COLON (DATATYPE_ | ID))? COMMA?;

functionBody: (function)* | (thisCall EQUAL litechain | variable (EQUAL ID SIME)? | print | thisCall  )* returnStatement? ;

thisCall: (THIS | ID) ((DOT ID DOT?)* | functioncall) (variableValue | dotdot* | PLPL) SIME?;


dotdot: ((DOT ID)? (OPEN_PAREN ((vv | SingleLineString ) COMMA?)* CLOSE_PAREN)) ;

print: CONSOLE_ DOT LOG_ OPEN_PAREN (SingleLineString | thisCall) CLOSE_PAREN SIME ;

    returnStatement: RETURN? (litechain | SingleLineString | DECIMEL | ID | array) SIME?;

// -------------------------------------------------------------------------------------
//**
/************************************* this is html and any new **************************************/





html:(html_open ((html)* |  ((SingleLineString COLON? | ID COLON?)* OPEN_BRACE OPEN_BRACE (thisCall)?  CLOSE_BRACE CLOSE_BRACE) DOLLAR?)  html_close) | (html_single_line)    ;
html_open: JSX_OPEN SYNTAX (htmlClass | ngFor | ngIf | click | router_link)*  JSX_CLOSE;
html_close: JSX_OPEN JSX_SLASH SYNTAX  JSX_CLOSE;
html_single_line:JSX_OPEN SYNTAX ((htmlClass | src)* ) alt? JSX_SLASH JSX_CLOSE;
ngIf:MULTI NGIF EQUAL SingleLineString ;
ngFor:MULTI NGFOR EQUAL S_C LET ID OF ID S_C   ;
src:OPEN_SQUARE SRC CLOSE_SQUARE EQUAL  SingleLineString;
htmlClass : ((SingleLineString | CLASS) EQUAL OPEN_BRACE? value2 CLOSE_BRACE?) ; // here class => STRING
click:OPEN_PAREN CLICKK CLOSE_PAREN EQUAL (SingleLineString | function);
html_body: B_C html B_C;
/************************************* this is html and any new **************************************/


functioncall:ID OPEN_PAREN ((ID* COMMA?) | arrowfunction) CLOSE_PAREN SIME;
arrowfunction:ID ARROW thisCall (STRONGEQUAL |NEQUAL) ID;
litechain: (ID DOT ID)| ID | ((ID | THIS) DOT functioncall);
alt:OPEN_SQUARE ALT CLOSE_SQUARE EQUAL  SingleLineString;
router_link: OPEN_SQUARE ROUTERLINK CLOSE_SQUARE EQUAL  SingleLineString;

name: ID  ;

value2 : (attributeValue | ID DOT ID ) ;

//onClick: OPEN_BRACE (function2) CLOSE_BRACE | OPEN_BRACE (ID) CLOSE_BRACE ;

attributeValue: SingleLineString
              | NUMBER
              | ID;



//callFun: AWAIT? (ID | ID DOT ID) OPEN_PAREN ((ID | SingleLineString | map | callFun) COMMA?)* CLOSE_PAREN SIME ;

// -----------------------------------------------------------------------------------------------

cssCode : ((DOT | SQ)? cssKey)* OPEN_BRACE cssInner* CLOSE_BRACE ;

cssKey :  (name (MINUS name)+) | ID | WIDTH | SYNTAX;

cssInner: cssKey COLON (ID | (NUMBER PX?)+ | (NUMBER HUN) ) SIME? ;

// -----------------------------------------------------------------------------------------------

//enum: ENUM sy OPEN_BRACE (ID COMMA?)* CLOSE_BRACE ;
interfaceCode: INTERFACE name OPEN_BRACE (ID COLON (DATATYPE_ | vv) SIME)* CLOSE_BRACE ;


test: ID| SingleLineString | D_C ID* D_C | D_C LET ID OF ID D_C;