// Contoh Method tanpa variabel/parameter
// Method dipanggil berulang kali dari dalam main

public class Fungsi2
{
    public static void kalimat()
    {
        System.out.println("Di dalam method kalimat");
    }

    public static void main(String args[])
    {
        kalimat();
        System.out.println("Di dalam main");
        kalimat();
    }
}

/*
Hasil Output:
Di dalam method kalimat
Di dalam main
Di dalam method kalimat
*/
