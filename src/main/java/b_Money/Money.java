package b_Money;

public class Money implements Comparable<Money> {
    private Integer amount;
    private Currency currency;
    
    // Creates a new Money instance
    public Money(Integer amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }
    
    public Integer getAmount() {
        return amount;
    }
    
    public Currency getCurrency() {
        return currency;
    }
    
    @Override
    public String toString() {
        return currency.formatAmount(amount);
    }
    
   // Returns the universal value of this Money
    public Integer universalValue() {
        return currency.universalValue(amount);
    }
    
    // Checks if this Money equals another based on universal value
    public Boolean equals(Money other) {
        return this.universalValue().equals(other.universalValue());
    }
    
    // Adds another Money object to this one
    public Money add(Money other) {
        Integer otherInThisCurrency = other.universalValue() / this.currency.getRate().intValue();
        return new Money(this.amount + otherInThisCurrency, this.currency);
    }
    
    // Subtracts another Money object from this one
    public Money sub(Money other) {
        Integer otherInThisCurrency = other.universalValue() / this.currency.getRate().intValue();
        return new Money(this.amount - otherInThisCurrency, this.currency);
    }
    
    // Checks if this Money is zero
    public Boolean isZero() {
        return amount == 0;
    }
    
    // Returns a new Money with negated amount
    public Money negate() {
        return new Money(-amount, currency);
    }
    
    // Compares this Money to another using universal values
    @Override
    public int compareTo(Money other) {
        return this.universalValue().compareTo(other.universalValue());
    }
}
