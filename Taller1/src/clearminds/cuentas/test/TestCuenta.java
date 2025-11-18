package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Valores Iniciales");
		
		
		Cuenta cuenta1 = new Cuenta("03476");
		cuenta1.setSaldo(675);
		cuenta1.imprimirCuenta();
		
		Cuenta cuenta2 = new Cuenta("03476","C",98);
		cuenta2.imprimirCuenta();
		
		
		Cuenta cuenta3 = new Cuenta("03476");
		cuenta3.setTipo("C");
		cuenta3.imprimirCuenta();
		
		System.out.println("Valores Modificados");
		cuenta1.setSaldo(444);
		cuenta1.imprimirCuenta();
		
		cuenta3.setSaldo(567);
		cuenta3.imprimirCuenta();
		
		cuenta2.setTipo("D");
		cuenta2.imprimirCuenta();
		
		System.out.println("----------");
		
		
		Cuenta cuenta4 = new Cuenta("0987");
		cuenta4.setSaldo(10);
		cuenta4.imprimirConMiEstilo();
		
		
		Cuenta cuenta5 = new Cuenta("0557","C",10);
		cuenta5.imprimirConMiEstilo();
		
		
		Cuenta cuenta6 = new Cuenta("0666", "A", 0);
		cuenta6.imprimirConMiEstilo();
		
	}

}
