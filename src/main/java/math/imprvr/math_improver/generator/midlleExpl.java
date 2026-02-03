package math.imprvr.math_improver.generator;

public class midlleExpl extends simpleExpl{
    @Override
    protected void getOperator(){
        int c=random.nextInt(2);
        switch (c) {
            case 0 -> operator = "-";
            case 1 -> operator = "+";
        }
    }
    public midlleExpl() {
        simpleExpl simpleExpl=new simpleExpl();
        getOperator();
        switch (this.operator){
            case "+" -> {
                a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                rezult = simpleExpl.rezult + a1;
                example ="("+ simpleExpl.example+")" + " + " + a1;
            }
            case "-" -> {
                if (simpleExpl.rezult<400){
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult + a1;
                    example = "("+simpleExpl.example +")"+ " + " + a1;
                }
                else {
                    a1= random.nextInt(1000-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult - a1;
                    example = "("+simpleExpl.example +")"+ " - " + a1;
                }
            }
        }
    }
    public midlleExpl(String op) {
        simpleExpl simpleExpl=new simpleExpl("*");
       getOperator();
        switch (this.operator){
            case "+" -> {
                a1= random.nextInt(100-Math.abs(simpleExpl.rezult));
                rezult = simpleExpl.rezult + a1;
                example ="("+ simpleExpl.example+")" + " + " + a1;
            }
            case "-" -> {
                if (simpleExpl.rezult<40){
                    a1= random.nextInt(100-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult + a1;
                    example = "("+simpleExpl.example +")"+ " + " + a1;
                }
                else {
                    a1= random.nextInt(100-Math.abs(simpleExpl.rezult));
                    rezult = simpleExpl.rezult - a1;
                    example = "("+simpleExpl.example +")"+ " - " + a1;
                }
            }
        }
    }
}
