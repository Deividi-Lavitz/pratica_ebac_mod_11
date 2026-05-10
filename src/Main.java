public class Main {

    public static void  main(String[] args){

        //Criando matriz de 3x3
        int [][] matriz = new int [3][3];

        //Preenchendo manualmente
        matriz[0][0] = 5;
        matriz[0][1] = 7;
        matriz[0][2] = 48;
        matriz[1][0] = 23;
        matriz[1][1] = 11;
        matriz[1][2] = 27;
        matriz[2][0] = 9;
        matriz[2][1] = 2;
        matriz[2][2] = 33;

        //Imprimindo a matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        //Enhanced for loop
        //Usar quando nao precisar controlar quantas vezes interagir no loop

        for (int[] mat : matriz) {
            for (int j = 0; j < mat.length; j++) {
                System.out.print(mat[j] + " ");
            }
            System.out.println();
        }




    }
}
