package math.imprvr.math_improver.generator;

import java.util.Random;

public class simpleExpl {
    public int a1,a2,rezult;
    public boolean isCorrect=false;
    public String operator, example;
    protected Random random=new Random();
    public simpleExpl(){
        getOperator();
        getOperands();
    }
    public simpleExpl(String op){
        operator="*";
        getOperands();
    }
    protected void getOperator(){
        int c=random.nextInt(3);
        switch (c) {
            case 0 -> operator = "-";
            case 1 -> operator = "+";
            case 2 -> operator = "*";
        }
    }

    protected void getOperands(){
        switch (this.operator) {
            case "+" -> {
                a1 = random.nextInt(501);
                a2 = random.nextInt(501);
                rezult = a1 + a2;
                example = a1 + " + " + a2;
            }
            case "-" -> {
                a1 = random.nextInt(999);
                a2 = random.nextInt(990);
                rezult = Math.max(a1,a2) - Math.min(a1,a2);
                example = Math.max(a1,a2) + " - " + Math.min(a1,a2);
            }
            case "*" -> {
                a1 = random.nextInt(9)+1;
                a2 = random.nextInt(8)+3;
                rezult = a1 * a2;
                example = a1 + " * " + a2;
            }
        }
    }
}