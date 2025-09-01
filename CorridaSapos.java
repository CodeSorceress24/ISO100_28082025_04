import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class CorridaSapos {
    static AtomicInteger colocacao = new AtomicInteger(1);
    static final int META = 50;
    static final int MAX_SALTO = 8;
    
    public static void main(String[] args) {
        System.out.println("CORRIDA DE SAPOS - 50 METROS\n");
        
        for (int i = 1; i <= 5; i++) {
            new Thread(new Sapo(i)).start();
            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }
    
    static class Sapo implements Runnable {
        int numero;
        int distancia = 0;
        Random rand = new Random();
        
        Sapo(int numero) { this.numero = numero; }
        
        public void run() {
            System.out.println("Sapo " + numero + " começou!");
            
            while (distancia < META) {
                int salto = rand.nextInt(MAX_SALTO + 1);
                distancia += salto;
                if (distancia > META) distancia = META;
                
                System.out.println("Sapo " + numero + " percorreu " + salto + "m. Total percorrido: " + distancia + "m");
                
                try { Thread.sleep(200); } catch (InterruptedException e) {}
                
                if (distancia >= META) {
                    int pos = colocacao.getAndIncrement();
                    System.out.println("Sapo " + numero + " - " + pos + "º lugar!");
                    break;
                }
            }
        }
    }
}