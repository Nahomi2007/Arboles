import java.util.LinkedList;
import java.util.Queue;

public class Arbol {
    Nodo raiz;

    public Arbol() {
        raiz = null;

    }

    public void agregar(Jugador dato) {
        if (raiz == null) {
            raiz = new Nodo(dato);

        } else {
            agregar(raiz, dato);
        }
    }

    private void agregar(Nodo actual, Jugador dato) {
        if (dato.getCodigo() < actual.getDato().getCodigo()) {
            ; //izquierdo
            if (actual.getIzquierdo() == null) {//esta vacio
                actual.setIzquierdo(new Nodo(dato));//enlazamos la rama izqierda
            } else {
                agregar(actual.getIzquierdo(), dato);//recursivo
            }
        } else {
            if (actual.getDerecho() == null) {
                actual.setDerecho(new Nodo(dato));
            } else {
                agregar(actual.getDerecho(), dato);
            }

        }
    }
    public void predefinir(){
        agregar(new Jugador(80,"Pepa",200f,"Delantero"));
        agregar(new Jugador(40,"Jorge",500f,"Delantero"));
        agregar(new Jugador(60,"Messi",300f,"Delantero"));
        agregar(new Jugador(70,"Cuy",255f,"Delantero"));
        agregar(new Jugador(20,"Juan",210f,"Delantero"));
        agregar(new Jugador(30,"Ronal",205f,"Delantero"));
        agregar(new Jugador(10,"Pepe",223f,"Delantero"));

    }
    public Queue<Nodo> niveles() throws Exception{
        if (raiz==null){
            throw new Exception("No hay elementos");
        }
        Queue<Nodo> c1 =new LinkedList<>();
        Queue<Nodo> c2=new LinkedList<>();
        Nodo aux;
        c1.add(raiz);
        while (!c1.isEmpty()){
            aux=c1.poll();
            if (aux.getIzquierdo()!=null){
                c1.add(aux.getIzquierdo());
            }
            if(aux.getDerecho()!=null){
                c1.add(aux.getDerecho());
            }
            c2.add(aux);
        }
        return c2;
    }

    public String inOrden(){
        if (raiz==null)
            return "No hay elementos";
        else {
            return inOrden(raiz);//recursivo
        }
    }
    public String inOrden(Nodo actual){
        if (actual!=null){
             return inOrden(actual.getIzquierdo())+actual.getDato().toString()+inOrden(actual.getDerecho());
        }
        return " ";

    }
}