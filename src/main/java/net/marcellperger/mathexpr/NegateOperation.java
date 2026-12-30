package net.marcellperger.mathexpr;

public record NegateOperation(MathSymbol operand) implements MathSymbol {
    @Override
    public double calculateValue() {
        return -operand.calculateValue();
    }

    @Override
    public String fmt() {
        return "-" + operand.fmtWithParensIfRequired(SymbolInfo.POW.precedence, false);
    }

    @Override
    public Integer instPrecedenceInt() {
        // Like a power, a negation needs parentheses as a base but not as an exponent.
        return SymbolInfo.POW.precedence;
    }
}
