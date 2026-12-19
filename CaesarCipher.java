import java.util.Scanner;
class CaesarCipher
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("INPUT:");
        String str = sc.nextLine();
        int l = str.length();
        if(l <= 3 || l >= 100)
        {
            System.out.println("INVALID LENGTH");
        }
        else
        {
            String cipher = "";
            for(int i = 0; i < l; i++)
            {
                char ch = str.charAt(i);
                if(ch >= 'A' && ch <= 'Z')
                {
                    ch = (char)(ch + 13);
                    if(ch > 'Z')
                    {
                        ch = (char)(ch - 26);
                    }
                }
                else if(ch >= 'a' && ch <= 'z')
                {
                    ch = (char)(ch + 13);
                    if(ch > 'z')
                    {
                        ch = (char)(ch - 26);
                    }
                }
                cipher = cipher + ch;
            }
            System.out.println("OUTPUT:");
            System.out.println("The cipher text is:");
            System.out.println(cipher);
        }
        sc.close();
    }
}
