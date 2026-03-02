package soal1;

import soal1.InterfaceMatematika;

public class MatematikaInplements implements InterfaceMatematika {
    
    @Override
    public void pertambahan(int a, int b) {
        System.out.println("Pertambahan : " + a + " + " + b + " = " + (a + b));
    }

    @Override
    public void pengurangan(int a, int b) {
        System.out.println("Pengurangan : " + a + " - " + b + " = " + (a - b));
    }

    @Override
    public void perkalian(int a, int b) {
        System.out.println("Perkalian   : " + a + " * " + b + " = " + (a * b));
    }

    @Override
    public void pembagian(int a, int b) {
        System.out.println("Pembagian   : " + a + " / " + b + " = " + (a / b));
    }
}
