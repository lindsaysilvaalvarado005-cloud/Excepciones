package ec.edu.epn.biblioteca;

public class Cuenta {
    private double saldo=100;

    public void retirar(double monto)
            throws SaldoInsuficienteException{
        if(monto<=0){
            throw new MontoInvalidoException(("El monto debe ser mayor a cero"));
        }
        if(monto>saldo){
            throw new SaldoInsuficienteException("No tiene saldo suficiente");
        }
        saldo-=monto;
    }

    public double getSaldo(){
        return saldo;
    }
}
