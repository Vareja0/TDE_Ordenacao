public class Lista {
    Node primeiro;

    public Lista(){
        primeiro = null;
    }

    public void inserir(int data){
        Node novoNode = new Node(data);
        if (!isVazio()){
            Node atual = primeiro;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNode;
        }
        else {
            primeiro = novoNode;
        }
    }

    public boolean isVazio(){
        if (primeiro == null) return true;
        return false;
    }
}
