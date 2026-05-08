package POO;

public class ProgamaConta {
    public static void main(String[]args) {
        conta conta1 = new conta();
        conta1.setNumero(50000);
        conta1.setTitular("Benicio");
        conta1.depositar(1000);
        conta1.sacar(00);

        System.out.println("numero: " + conta1.getNumero());
        System.out.println("Titular: " + conta1.getTitular());
        System.out.println("Saldo: " + conta1.getSaldo());
    }
    
}
