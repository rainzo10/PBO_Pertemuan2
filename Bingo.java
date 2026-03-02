package soal1;

public class Bingo {
    String name;
    
    public Bingo(String name){
        this.name = name;
    }
    public void nyanyi() {
        String n = this.name;
        cetakBait("B-I-N-G-O");
        cetakBait("(clap)-I-N-G-O");
        cetakBait("(clap)-(clap)-N-G-O");
        cetakBait("(clap)-(clap)-(clap)-G-O");
        cetakBait("(clap)-(clap)-(clap)-(clap)-O");
        cetakBait("(clap)-(clap)-(clap)-(clap)-(clap)");
    }
    private void cetakBait(String clap){
        System.out.println("There was a farmer who had a dog,");
        System.out.println("And " + name + " was his name-o.");
        System.out.println(clap);
        System.out.println(clap);
        System.out.println(clap);
        System.out.println("And " + name + " was his name-o.\n"); 
    }
}
