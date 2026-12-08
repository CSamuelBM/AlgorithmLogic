package Seccion_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Tiempo_Del_Evento {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        ArrayList<int[]> list= new ArrayList<>();
        int cont= 0;
        
        while(true){
            
            StringTokenizer st= new StringTokenizer(br.readLine());
        
            String dia= st.nextToken();
            int w= Integer.parseInt(st.nextToken());
            
            st= new StringTokenizer(br.readLine());
            
            int x= Integer.parseInt(st.nextToken());
            String pun1= st.nextToken();
            
            int y= Integer.parseInt(st.nextToken());
            String pun2= st.nextToken();
            
            int z= Integer.parseInt(st.nextToken());
            
            list.add(new int[]{w, x, y, z});
            
            if(cont== 1)
                break;
            
            cont++;
        }
        
        Tiempo(list);
        
    }

    public static void Tiempo(ArrayList<int[]> list) {
        int tim1[]= list.get(0);
        int tim2[]= list.get(1);
        
        int segundo= Restas(tim1, tim2, 3, 60, 2);
        int minuto= Restas(tim1, tim2, 2, 60, 1);
        int hora= Restas(tim1, tim2, 1, 24, 0);
        int dia= Restas(tim1, tim2, 0, 0, 0);
        
        System.out.printf("%d dia(s)%n", dia);
        System.out.printf("%d hora(s)%n", hora);
        System.out.printf("%d minuto(s)%n", minuto);
        System.out.printf("%d segundo(s)%n", segundo);
        
    }
    
    public static int Restas(int t1[], int t2[], int i, int tiempo, int j){
        
        int resta= t2[i]- t1[i];
        
        if(resta< 0){
            resta+= tiempo;
            t2[j]-= 1;
            return resta;
        }
        
        return resta;
    }
    
}
