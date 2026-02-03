package math.imprvr.math_improver.expressions;

import math.imprvr.math_improver.generator.simpleExpl;

import java.util.Random;

public class Expression extends simpleExpl {

    public Expression(){
        getOperator();
        getOperands();
    }

    @Override
    protected void getOperands(){
        switch (this.operator) {
            case "+" -> {
                a1 = random.nextInt(1001);
                a2 = random.nextInt(1001);
                rezult = a1 + a2;
                example = "x + " + a2 + " = "+rezult;
                rezult=a1;
            }
            case "-" -> {
                a1 = random.nextInt(999);
                a2 = random.nextInt(990);
                rezult = Math.max(a1,a2) - Math.min(a1,a2);
                example = "x - " + Math.min(a1,a2) + " = " + rezult;
                rezult=Math.max(a1,a2);
            }
            case "*" -> {
                a1 = random.nextInt(11)+1;
                a2 = random.nextInt(9)+1;
                rezult = a1 * a2;
                example = "x * " + a2 + " = "+rezult;
                rezult=a1;
            }
        }
    }
}
