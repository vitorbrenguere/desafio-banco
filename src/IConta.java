public interface IConta {
    void depositar (double valor);
    boolean sacar (double valor);
    double getSaldo();
    void mostrarExtrato();
}
