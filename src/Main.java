import builderBurger.builderBurger;
import burguerDecorator.BurgerBase;
import burguerDecorator.BurgerComponent;
import burguerDecorator.TocinoDecorator;
import burguerFactory.ClasicaFactory;
import burguerFactory.DobleQuesoFactory;
import burguerFactory.VeganaFactory;
import burguerObserve.CocinaObserver;
import burguerObserve.PedidoObservable;
import burguerStrategy.calculator;
import burguerStrategy.descuentoPromo;
import burguerStrategy.descuentosSpecial;
import burguerStrategy.precioNormal;
import model.Burguer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PedidoObservable pedidos = new PedidoObservable();
        pedidos.registrarObserver(new CocinaObserver());

        System.out.println("hamburguesa personalizada por el cliente");

        Burguer personalizada = new builderBurger()
                .setPan("pan casero")
                .setCarne("cerdo")
                .addIngrediente("Lechuga")
                .addIngrediente("Tomate")
                .addIngrediente("cebolla")
                .addIngrediente("Queso")
                .setSalsa("BBQ")
                .setPrecio(10.0)
                .build();
        System.out.println(personalizada.descripcion());
        pedidos.nuevoPedido("Personalizada - " + personalizada.descripcion());
        System.out.println("Hamburguesa personalizada terminada");
        System.out.println("---------------------------------------");

        System.out.println("Hamburguesa predefinida por el restaurante");
        System.out.println("Hamburguesa Clasica");

        Burguer clasica = new ClasicaFactory().crear();
        pedidos.nuevoPedido("Clasica - " + clasica.descripcion());

        System.out.println("Clasica: " +  clasica.descripcion());

        System.out.println("-------Extra Tocino----------");
        BurgerComponent clasicaConTocino = new TocinoDecorator(new BurgerBase(clasica));
        System.out.println("Decorada: " + clasicaConTocino.description());
        System.out.println("Precio decorado: " + clasicaConTocino.precio());
        imprimirPreciosEspeciales("Clasica", clasicaConTocino.precio());

        System.out.println("--------------------------------------");
        System.out.println("Hamburguesa Vegana");
        Burguer vegana = new VeganaFactory().crear();
        pedidos.nuevoPedido("Vegana - " + vegana.descripcion());
        System.out.println("Vegana: " + vegana.descripcion());

        imprimirPreciosEspeciales("Vegana", vegana.getPrecio());

        System.out.println("--------------------------------------");
        System.out.println("Hamburguesa Doble");
        Burguer doble = new DobleQuesoFactory().crear();
        pedidos.nuevoPedido("Doble Queso - " + doble.descripcion());
        System.out.println("Doble Queso: " + doble.descripcion());

        imprimirPreciosEspeciales("Doble", doble.getPrecio());
    }

    private static void imprimirPreciosEspeciales(String nombre, double precioBase) {
        System.out.println("Total de precios especiales: ");
        calculator calculadora = new calculator(new precioNormal());

        System.out.println(nombre + " normal: " + calculadora.calcular(precioBase));

        calculadora.setStrategy(new descuentoPromo());
        System.out.println(nombre + " promo: " + calculadora.calcular(precioBase));

        calculadora.setStrategy(new descuentosSpecial());
        System.out.println(nombre + " especial: " + calculadora.calcular(precioBase));
    }
}