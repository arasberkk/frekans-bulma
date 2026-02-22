import java.util.Arrays;

public class frequencyElements {
    public static void main(String[] args) {
        int[] dizi = {10, 20,20 , 10, 10, 20, 5, 20};

        System.out.println("Dizi : " + Arrays.toString(dizi));
        System.out.println("Tekrar sayıları");


        boolean[] sayildi  = new boolean[dizi.length];

        for(int i = 0;i < dizi.length; i++){
            if(sayildi[i]){
                continue;
            }
            int sayac = 1;
            for(int j = i + 1; j <dizi.length; j++){
                if(dizi[j] == dizi[i]){
                    sayac++;
                        sayildi[j] = true;
                }
            }
            System.out.println(dizi[i] + " " + "sayısı" + " " + sayac + " " +  "kere tekrar edildi");
        }
    }
}
