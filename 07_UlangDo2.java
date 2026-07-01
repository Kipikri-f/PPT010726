// Contoh Pengulangan dengan do...while
// Kondisi dicek DI BELAKANG, sehingga blok pernyataan minimal dijalankan sekali
// Studi kasus: konversi suhu celcius ke fahrenheit dari 1 sampai 10

public class UlangDo2
{
    public static void main(String args[])
    {
        int c;
        double f;

        System.out.println("------------------------");
        System.out.println("CELCIUS     FAHREINHEIT");
        System.out.println("------------------------");

        c = 1;
        do
        {
            f = 1.8 * c + 32;
            System.out.println("Celcius:" + c + " Fahreinhet:" + f);
            c++;
        } while (c <= 10);

        System.out.println("------------------------");
    }
}

/*
Hasil Output:
------------------------
CELCIUS     FAHREINHEIT
------------------------
Celcius:1 Fahreinhet:33.8
Celcius:2 Fahreinhet:35.6
Celcius:3 Fahreinhet:37.4
Celcius:4 Fahreinhet:39.2
Celcius:5 Fahreinhet:41.0
Celcius:6 Fahreinhet:42.8
Celcius:7 Fahreinhet:44.6
Celcius:8 Fahreinhet:46.4
Celcius:9 Fahreinhet:48.2
Celcius:10 Fahreinhet:50.0
------------------------
*/
