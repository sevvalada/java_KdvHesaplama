import java.util.Scanner;
public class kdvhesaplama {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int para;
        double kdvOran =0.18,kdvTutar,kdvliTutar;
        System.out.print("KDV'sini Hesaplamak istediğiniz Para Tutarını Giriniz:");
        para= scan.nextInt();
         kdvTutar=kdvOran*para;
         kdvliTutar=para+kdvTutar;

        System.out.println("KDV'siz Tutar:"+para +"\n"+ "KDV'li Tutar:"+kdvliTutar+ "\n"+"KDV tutarı:"+kdvOran);

    }
}
