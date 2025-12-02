public class Personaje { 
    private String nom; 
    private int dinero; 
    
    public Personaje(String nom, int dinero) { 
        this.nom = nom; 
        this.dinero = dinero; 
    }
    
    public String getNom() {
        return nom;
    }
        public void setNom(String nuevoNom) {
        this.nom = nuevoNom;
    }
    
    public void mostrarInfo() { 
        System.out.println(nom + " tiene " + dinero + "$."); 
    } 
    public static void main(String[] args) { 
        Personaje jugador = new Personaje("Trevor", 500); 
        jugador.mostrarInfo(); 

        cambiarNombre(jugador, "Mike");
        jugador.mostrarInfo();
    }

    public static String cambiarNombre(Personaje jugador, String nuevoNom) {
        jugador.setNom(nuevoNom);
        System.out.println("El personaje ahora se llama " + nuevoNom);
        return nuevoNom;
    }
}