package bsts301p;
import java.util.*;
public class PrimeSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        int N = sc.nextInt();

        List<Integer> primes = new ArrayList<>();

        // Always start from 2 so 'primes' builds all smaller prime factors
        for(int num=2;num<=N;num++){
            if(isPrime(num,primes)){
                primes.add(num);
                // Only print if the prime falls within [M, N]
                if(num >= M) {
                    System.out.println(num + " ");
                }
            }
        }
    }
    public static boolean isPrime(int num, List<Integer> primes){
        if(num<=1) return false;
        for(int p: primes){
            if(p*p > num){
                break;
            }
            if(num % p == 0){
                return false;
            }
        }
        return true;
    }
}
