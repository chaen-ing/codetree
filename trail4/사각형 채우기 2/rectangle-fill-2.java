import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        int ans = 1;
        for(int i = 2; i <= n; i++){
            if(i % 2 == 0){  // 짝수 : *2 +1
                ans = (ans * 2) + 1;
            }else{  // 홀수 : *2 -1
                ans = (ans * 2) - 1;
            }

            ans %= 10007;
        }

        System.out.println(ans);
    }
}

/**
* n = 1 -> 1
* n = 2 -> 1 + 1 + 1 = 3
* n = 3 -> 1 + 2 + 2 = 5
* n = 4 -> (0) 4 + (2) 6 + (4) 1 = 11
* n = 5 (21),6(43),7(85)
* n = 8 -> 171 -> 9 * 19
**/