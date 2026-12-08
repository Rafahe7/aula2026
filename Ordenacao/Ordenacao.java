public class Ordenacao {

    public static void main(String[] args) {

    double [] notas = {7.5,9.0,4.5,8.0,6.0};
    
    for(int i=0; i<notas.length; i++){
    System.out.print(notas[i]+"  ");        
    }
    System.out.println();

    int contadorTrocas = 0;
    for (int i = 0; i < notas.length - 1; i++) {
    for (int j = 0; j < notas.length - 1 - i; j++) {
    if (notas[j] > notas[j + 1]) {
    double aux = notas[j];
    notas[j] = notas[j + 1];
    notas[j + 1] = aux;   
    contadorTrocas++;
    }
    }
    }
    for(int i = 0; i< notas.length; i++){
    System.out.print(notas[i]+ " ");
    }
    System.out.println();

    for (int i = 0; i < notas.length - 1; i++) {
    for (int j = 0; j < notas.length - 1 - i; j++) {
    if (notas[j] < notas[j + 1]) {
    double aux = notas[j];
    notas[j] = notas[j + 1];
    notas[j + 1] = aux;
    }
    }
    }
    for(int j = 0; j< notas.length; j++){
    System.out.print(notas[j]+ " ");
    }
    System.out.println();
    System.out.print("Total de trocas: "+ contadorTrocas);
    }
    }
