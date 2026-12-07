public class Exercicio10 {
    public static void main(String[] args) throws Exception {
        int[] numeros = {42,7,19,3,25};
    
    System.out.println("Antes: ");
    for(int i=0; i<numeros.length; i++){
    System.out.print(numeros[i]+" ");
    }

    for(int i=0; i<numeros.length -1; i++){
        for(int j=0; j<numeros.length -1 - i; j++){
            if(numeros[j] > numeros[j + 1]){
                int aux = numeros[j];
                numeros[j] = numeros[j + 1];
                numeros[j + 1] = aux;
            }
        }
    }
    System.out.println();

    System.out.println("Depois: ");
    for (int i = 0; i < numeros.length; i++){
    System.out.print(numeros[i]+" ");
    }
}
}