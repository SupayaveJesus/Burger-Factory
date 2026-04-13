package burguerStrategy;

public class calculator {

   private Strategy strategy;

   public calculator (Strategy strategy){
       this.strategy = strategy;
   }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    public double calcular(double precioBase){
       return strategy.total(precioBase);
    }
}
