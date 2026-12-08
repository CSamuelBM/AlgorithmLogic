package Seccion_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Tiempo_de_Juego_con_Minutos {
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        ArrayList<int[]> list= new ArrayList<>();
        
        StringTokenizer st= new StringTokenizer(br.readLine());
            
        int x= Integer.parseInt(st.nextToken());
        int y= Integer.parseInt(st.nextToken());
        int X= Integer.parseInt(st.nextToken());
        int Y= Integer.parseInt(st.nextToken());
        
        list.add(new int[]{x, y, X, Y});

        Array(list);
        
    }

    private static void Array(ArrayList<int[]> list) {
        int arr[]= list.get(0);
        
        int minuto= Format(arr, 3, 1, 60, 2);
        int hora= Format(arr, 2, 0, 24, 0);
        
        if(hora== 0 && minuto== 0)
            hora= 24;
        
        System.out.printf("O JOGO DUROU %d HORA(S) E %d MINUTO(S)%n", hora, minuto);
        
    }
    
    public static int Format(int arr[], int i, int j, int tim, int k){
        
        int resta= arr[i]- arr[j];
        
        if(resta< 0){
            resta+= tim;
            arr[k]-= 1;
            return resta;
        }
        
        return resta;
    }
    
}
