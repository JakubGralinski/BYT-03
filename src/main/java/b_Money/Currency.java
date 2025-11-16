package b_Money;

public class Currency {
    private String name;
    private Double rate;
    
    // Creates a new Currency instance
    public Currency(String name, Double rate) {
        this.name = name;
        this.rate = rate;
    }
    
    // Converts an amount to universal currency value
    public Integer universalValue(Integer amount) {
        return (int) (amount * rate);
    }
    
    public String getName() {
        return name;
    }
    
    public Double getRate() {
        return rate;
    }
    
    public void setRate(Double rate) {
        this.rate = rate;
    }
    
    // Formats amount with currency name "100.50 SEK"
    public String formatAmount(Integer amount) {
        return String.format("%.2f %s", amount / 100.0, name);
    }
    
    // Compares this Currency to another (case insensitive)
    public Boolean equals(Currency other) {
        return this.name.equalsIgnoreCase(other.name);
    }
}
