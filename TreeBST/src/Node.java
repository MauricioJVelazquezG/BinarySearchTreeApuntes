public class Node {
    int value; //Valor que tenra el nodo
    Node left; //Nodo a la izquierda
    Node right; //Nodo a la derecha

    //Esta es la fabrica de Hojitas para nuestro arbol (BST)
    public Node (int value){
        this.value = value; //Coloca el valor al atributo value del nodo
        this.left = null; //Como es un nuevo nodo no tiene nada a la izquierda
        this.right = null; //Lo mismo al de arriba pero a la derecha
    }
}
