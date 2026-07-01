// Contoh Array (Larik) satu dimensi
// Program menerima 5 input nilai dari user lalu menampilkannya kembali

import java.util.Scanner;

public class Larik1
{
    public static void main (String args[])
    {
        Scanner masuk = new Scanner(System.in);
        float nilai[] = new float[5];

        System.out.println("masukkan 5 buah data nilai");
        for (int i = 0; i < 5; i++)
        {
            System.out.print("Data ke" + (i + 1) + ": ");
            nilai[i] = masuk.nextFloat();
        }

        System.out.println("data nilai yang dimasukkan");
        for (int i = 0; i < 5; i++)
            System.out.println(nilai[i]);
    }
}

/*
Hasil Output:
masukkan 5 buah data nilai
Data ke1: 2
Data ke2: 4
Data ke3: 5
Data ke4: 7
Data ke5: 9
data nilai yang dimasukkan
2.0
4.0
5.0
7.0
9.0
*/
