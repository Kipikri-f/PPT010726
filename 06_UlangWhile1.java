// Contoh Pengulangan dengan while
// Kondisi dicek DI DEPAN sebelum pernyataan dijalankan

import java.util.Scanner;

public class UlangWhile1
{
    public static void main(String args[])
    {
        Scanner masuk = new Scanner(System.in);
        int bil;
        bil = 1;

        while (bil <= 5)
        {
            System.out.println(bil);
            bil++;
        }
    }
}

/*
Hasil Output:
1
2
3
4
5
*/
