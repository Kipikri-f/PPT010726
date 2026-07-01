// Contoh penggunaan kelas String dan konstruktornya
// String s1 = "..."  identik dengan  String s1 = new String("...")

public class ContohString
{
    public static void main(String args[])
    {
        byte data[] = new byte[6];
        data[0] = 64; // '@'
        data[1] = 65; // 'A'
        data[2] = 66; // 'B'
        data[3] = 67; // 'C'
        data[4] = 68; // 'D'
        data[5] = 69; // 'E'

        String s1 = "Selamat Pagi";
        String s2 = new String("Good Morning");
        String s3 = new String(data);          // seluruh array data -> "@ABCDE"
        String s4 = new String(data, 2, 3);     // mulai indeks ke-2, sebanyak 3 karakter -> "BCD"

        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("s3 = " + s3);
        System.out.println("s4 = " + s4);
    }
}

/*
Hasil Output:
s1 = Selamat Pagi
s2 = Good Morning
s3 = @ABCDE
s4 = BCD
*/
