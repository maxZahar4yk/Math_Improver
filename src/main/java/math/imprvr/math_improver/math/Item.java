package math.imprvr.math_improver.math;

public class Item {
        private String key;
        private Integer value;
        private Integer corectValue;

        public Item(String key, Integer value) {
            this.key = key;
            this.value = value;
        }
    public String getKey() {
        return key;
    }

    public Integer getValue() {
        return value;
    }

    public void setCorectValue(Integer corectValue) {
        this.corectValue = corectValue;
    }

    public Integer getCorectValue() {
        return corectValue;
    }
}
