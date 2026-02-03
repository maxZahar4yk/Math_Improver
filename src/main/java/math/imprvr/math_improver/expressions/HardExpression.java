package math.imprvr.math_improver.expressions;

import math.imprvr.math_improver.generator.simpleExpl;

public class HardExpression extends Expression{
    @Override
    protected void getOperator(){
        int c=random.nextInt(2);
        switch (c) {
            case 0 -> operator = "-";
            case 1 -> operator = "+";
        }
    }

    public HardExpression() {
        simpleExpl simpleExpl=new simpleExpl();
        getOperator();
        switch (this.operator){
            case "+" -> {
                a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                a2=random.nextInt(a1);
                rezult = simpleExpl.rezult + a1;
                example ="("+ simpleExpl.example+")" + " + x = " + rezult + " + " + a2;
                rezult=a1+a2;
            }
            case "-" -> {
                if (simpleExpl.rezult<400){
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    a2=random.nextInt(a1);
                    rezult = simpleExpl.rezult + a1;
                    example ="("+ simpleExpl.example+")" + " + x = " + rezult + " + " + a2;
                    rezult=a1+a2;
                }
                else {
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    a2=random.nextInt(a1);
                    rezult = simpleExpl.rezult - a1;
                    example ="("+ simpleExpl.example+")" + " + x = " + rezult + " - " + a2;
                    rezult=a1-a2;
                }
            }
        }
    }
}
