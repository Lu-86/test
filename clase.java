package class_26_august;


import java.util.List;

public class test {
	private String nombre;
	private int edad;
	
	public test(String nombre, int edad){
		this.edad = edad;
		this.nombre = nombre;
	}
	
	public void MostrarInfo(){
		System.out.println("nombre: " + nombre + " \nedad:" + edad);
	}
	
	public void Cumplir(){
		this.edad +=1;
	}
	
	
    public static void main(String[] args){
    	test p1 = new test("pepe",32);
    	p1.Cumplir();
    	p1.MostrarInfo();
    	
    }
}
