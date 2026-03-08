import java.util.HashMap;

public class AnalizadorSemantico extends LenguajeBaseVisitor<Void> {

    HashMap<String, String> tabla = new HashMap<>();

    @Override
    public Void visitDeclaracion(LenguajeParser.DeclaracionContext ctx) {

        String tipo = ctx.tipo().getText();
        String variable = ctx.ID().getText();

        if(tabla.containsKey(variable)){
            System.out.println("Error: variable duplicada -> " + variable);
        }else{
            tabla.put(variable, tipo);
        }

        return null;
    }

    @Override
    public Void visitAsignacion(LenguajeParser.AsignacionContext ctx){

        String variable = ctx.ID().getText();

        if(!tabla.containsKey(variable)){
            System.out.println("Error: variable no declarada -> " + variable);
        }

        return null;
    }
}