package utils;

import java.util.Stack;

public class SignValidator {

    public boolean isValid(String signos) {

        Stack<Character> stack = new Stack<Character>();

        char[] caracteres = signos.toCharArray();
        for (Character character : caracteres) {
            // CHARACTER -> (
            // CHARACTER -> )
            // 1-> COMPROBAR SI ES APERTURA O CIERRE

            boolean isApertura = getIsAptertura(character);

            if (isApertura) {
                //INGRESARA A LA PILA
                    
                stack.push(character);
            } else{

                if (stack.isEmpty()) {
                    return false;
                }

                char ultimo = stack.pop();  //APERTURA
                //ULTIMO ES DEL MISMO TIPO QUE EL CHARACTER?
                boolean mismoTipo = isTipoIgual(character, ultimo);

                            //Ultimo (&& character )-> TRUE
                            //Ultimo (&& character )-> TRUE
                            //Ultimo (&& character )-> TRUE
                            //Ultimo (&& character )-> FALSE
                if (!mismoTipo) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private boolean getIsAptertura(char c) {
        return c == '(' || c == '{' || c == '[';
    }



    private boolean isCierre(char c) {
        return c == ')' || c == '}' || c == ']';
    }

    private boolean isTipoIgual(char cierre, char apertura) {
    return (apertura == '(' && cierre == ')') ||
           (apertura == '{' && cierre == '}') ||
           (apertura == '[' && cierre == ']');
}
}