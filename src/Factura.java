import java.util.ArrayList;
import java.util.List;

public class Factura {

    private String numero;
    private List<Pagable> items = new ArrayList<Pagable>();

    public Factura(String numero) {
        this.numero = numero;
    }

    public  void  addItem(Pagable item){
       items.add(item);
   }

   public double calcularGranTotal(){
       return items.stream()
               .mapToDouble(Pagable::calcularTotal)
               .sum();
   }


   public void imprimir(){
       items.forEach(i-> System.out.println(i.resumen()));
       System.out.println("TOTAL: " + calcularGranTotal());

   }


}
