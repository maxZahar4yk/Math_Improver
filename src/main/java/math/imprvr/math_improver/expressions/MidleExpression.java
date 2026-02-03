package math.imprvr.math_improver.expressions;

import math.imprvr.math_improver.generator.simpleExpl;

public class MidleExpression extends Expression{
    @Override
    protected void getOperator(){
        int c=random.nextInt(2);
        switch (c) {
            case 0 -> operator = "-";
            case 1 -> operator = "+";
        }
    }

    public MidleExpression() {
        simpleExpl simpleExpl=new simpleExpl();
        getOperator();
        switch (this.operator){
            case "+" -> {
                a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                rezult = simpleExpl.rezult + a1;
                example ="("+ simpleExpl.example+")" + " + x = " + rezult;
                rezult=a1;
            }
            case "-" -> {
                if (simpleExpl.rezult<400){
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult + a1;
                    example = "("+simpleExpl.example +")"+ " + x = " +rezult;
                    rezult=a1;
                }
                else {
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult - a1;
                    example = "("+simpleExpl.example +")"+ " - x = " + rezult;
                    rezult=a1;
                }
            }
        }
    }
}
