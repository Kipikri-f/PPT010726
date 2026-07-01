// Contoh Method dengan Variabel (Parameter)
// a  -> parameter formal (tertulis dalam definisi method)
// 5  -> parameter aktual (nilai saat method dipanggil)

public class FungsiParameter
{
    public static int jumlah(int a)
    {
        return a;
    }

    public static void main(String args[])
    {
        System.out.println("Hasil pemanggilan method jumlah ");
        System.out.println(jumlah(5));
    }
}

/*
Hasil Output:
Hasil pemanggilan method jumlah
5
*/
