
package calculototal;

public class CalculoTotal {
//Recibe dos parametros y retorna un resultado
    public static double CalculoTotal (double precio,int cantidad){
        double total = precio * cantidad;
        return total;
        }
   
    public static void main(String[] args) {
        // Ingreso valores
        double precioProducto = 10.0;
        int cantidad = 3;
        double resultado = CalculoTotal(precioProducto,cantidad);
        
        System.out.println("EL TOTAL DE LA COMPRA ES : $"+ resultado);
    }
    
}
