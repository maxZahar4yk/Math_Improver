package math.imprvr.math_improver.generator;

public class hardExmpl extends simpleExpl{

    @Override
    protected void getOperator(){
        int c=random.nextInt(2);
        switch (c) {
            case 0 -> operator = "-";
            case 1 -> operator = "+";
        }
    }
    public hardExmpl() {
        simpleExpl simpleExpl1=new simpleExpl();
        simpleExpl simpleExpl2=new simpleExpl();
        getOperator();
        switch (this.operator){
            case "+" -> {
                if (simpleExpl1.rezult+simpleExpl2.rezult>2000){
                    rezult = Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult);
                    if (simpleExpl1.rezult>=simpleExpl2.rezult){
                        example = "("+simpleExpl1.example+")" + " - " +"("+ simpleExpl2.example+")";
                    }
                    else  example = "("+simpleExpl2.example+")" + " - " + "("+simpleExpl1.example+")";

                }
                else {
                    rezult = simpleExpl1.rezult + simpleExpl2.rezult;
                    example ="("+ simpleExpl1.example+")" + " + " + "("+simpleExpl2.example+")";
                }
            }
            case "-" -> {
                if (Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult)<0){
                    rezult=simpleExpl1.rezult+simpleExpl2.rezult;
                    example="("+simpleExpl1.example+")"+" + "+ "("+simpleExpl2.example+")";
                }
                else {
                    rezult=Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult);
                    if (simpleExpl1.rezult>=simpleExpl2.rezult){
                        example = "("+simpleExpl1.example+")" + " - " + "("+simpleExpl2.example+")";
                    }
                    else  example = "("+simpleExpl2.example+")" + " - " + "("+simpleExpl1.example+")";
                }
            }
        }
    }
    public hardExmpl(String op) {
        simpleExpl simpleExpl1=new simpleExpl("*");
        simpleExpl simpleExpl2=new simpleExpl("*");
        getOperator();
        switch (this.operator){
            case "+" -> {
                if (simpleExpl1.rezult+simpleExpl2.rezult>100){
                    rezult = Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult);
                    if (simpleExpl1.rezult>=simpleExpl2.rezult){
                        example = "("+simpleExpl1.example+")" + " - " +"("+ simpleExpl2.example+")";
                    }
                    else  example = "("+simpleExpl2.example+")" + " - " + "("+simpleExpl1.example+")";

                }
                else {
                    rezult = simpleExpl1.rezult + simpleExpl2.rezult;
                    example ="("+ simpleExpl1.example+")" + " + " + "("+simpleExpl2.example+")";
                }
            }
            case "-" -> {
                if (Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult)<0){
                    rezult=simpleExpl1.rezult+simpleExpl2.rezult;
                    example="("+simpleExpl1.example+")"+" + "+ "("+simpleExpl2.example+")";
                }
                else {
                    rezult=Math.max(simpleExpl1.rezult, simpleExpl2.rezult)-Math.min(simpleExpl1.rezult, simpleExpl2.rezult);
                    if (simpleExpl1.rezult>=simpleExpl2.rezult){
                        example = "("+simpleExpl1.example+")" + " - " + "("+simpleExpl2.example+")";
                    }
                    else  example = "("+simpleExpl2.example+")" + " - " + "("+simpleExpl1.example+")";
                }
            }
        }
    }
}
