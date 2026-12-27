import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        StringTokenizer st=new StringTokenizer(br.readLine());

        int[] time=new int[n];
        int totalTime=0;
        int[] S=new int[n];
        for(int i=0;i<n;i++){
            time[i]=Integer.parseInt(st.nextToken());
        }
        Arrays.sort(time);

        S[0]=time[0];
        totalTime+=time[0];

        for(int i=1;i<n;i++){
            S[i]=S[i-1]+time[i];
            totalTime+=S[i];
        }

        System.out.println(totalTime);
    }
}