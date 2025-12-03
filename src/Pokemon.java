public class Pokemon {
    String nombre;
    int vida;
    String tipo;
    int ataque;
    int nivel;

    public Pokemon(String nombre, int vida, String tipo, int ataque, int nivel) {

        //EL THIS SIRVE PARA ACCEDER A ALGO QUE TIENES EN LA CLASE (CLASS)
        this.nombre = nombre;
        this.vida = vida;
        this.tipo = tipo;
        this.ataque = ataque;
        this.nivel = nivel;
    }

    public String getNombre() {
        return this.nombre;
    }
    
    @Override
    public String toString() {
        return this.nombre + " TE ELIJO A TI " + this.vida + " " + this.tipo + " " + this.ataque + " " + this.nivel;
    }
}
