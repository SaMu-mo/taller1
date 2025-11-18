package clearminds.cuentas;

public class Cuenta {
	private String id;
	private String tipo ;
	private double saldo;
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public String getId() {
		return id;
	}
	
	public Cuenta(String id) {
		this.id = id;
		this.tipo = "A";
	}
	
	public Cuenta(String id, String tipo, double saldo) {
		this.id = id;
		this.saldo = saldo;
		this.tipo = tipo;
	}
	
	public void imprimirCuenta() {
		System.out.println("**************");
		System.out.println("CUENTA");
		System.out.println("**************");
		System.out.println("Numero de cuenta: " + id);
		System.out.println("Tipo de cuenta: " + tipo);
		System.out.println("Saldo de cuenta: " + saldo);
		System.out.println("**************");
	}

	
	public void imprimirConMiEstilo() {
		System.out.println("----------");
		System.out.println("YA DEBERIAS SABER");
		System.out.println("----------------");
		System.out.println("Numero de cuenta: " + id);
		System.out.println("Tipo de cuenta: " + tipo);
		System.out.println("Saldo de cuenta: " + saldo);
		System.out.println("PARA QUE APRENDA");
		
	}

		

		
	}
	

