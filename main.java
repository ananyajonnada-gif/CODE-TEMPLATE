import java.util.*;
import java.io.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static final int MOD = 1000000007;

    // Input Array
    static int[] inputArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    // Print Array
    static void printArray(int[] arr) {
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
    }

    // GCD
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // LCM
    static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    // Prefix Sum
    static int[] prefixSum(int[] arr) {
        int[] pre = new int[arr.length];
        pre[0] = arr[0];
        for (int i = 1; i < arr.length; i++)
            pre[i] = pre[i - 1] + arr[i];
        return pre;
    }

    // Frequency Map
    static HashMap<Integer, Integer> frequencyMap(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int x : arr)
            map.put(x, map.getOrDefault(x, 0) + 1);
        return map;
    }

    // Addition Modulo
    static long modAdd(long a, long b) {
        return (a % MOD + b % MOD) % MOD;
    }

    // Subtraction Modulo
    static long modSub(long a, long b) {
        return (a % MOD - b % MOD + MOD) % MOD;
    }

    // Multiplication Modulo
    static long modMul(long a, long b) {
        return ((a % MOD) * (b % MOD)) % MOD;
    }

    // Swap
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Reverse Array
    static void reverse(int[] arr) {
        int l = 0, r = arr.length - 1;
        while (l < r) {
            swap(arr, l, r);
            l++;
            r--;
        }
    }

    // Prime Check
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    // Binary Search
    static int binarySearch(int[] arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target)
                l = mid + 1;
            else
                r = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

    }
}
// ---------------- BIT MANIPULATION ----------------

// Check if ith bit is set (0-based indexing)
static boolean isBitSet(int n, int i) {
    return (n & (1 << i)) != 0;
}

// Set ith bit
static int setBit(int n, int i) {
    return n | (1 << i);
}

// Clear ith bit
static int clearBit(int n, int i) {
    return n & ~(1 << i);
}

// Toggle ith bit
static int toggleBit(int n, int i) {
    return n ^ (1 << i);
}

// Count set bits
static int countSetBits(int n) {
    return Integer.bitCount(n);
}

// Check if number is power of 2
static boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}

// Find the only non-repeating element (all others appear twice)
static int singleNumber(int[] nums) {
    int ans = 0;
    for (int x : nums)
        ans ^= x;
    return ans;
}

// Turn off the rightmost set bit
static int removeRightmostSetBit(int n) {
    return n & (n - 1);
}

// Get the rightmost set bit
static int rightmostSetBit(int n) {
    return n & -n;
}

// Number of leading zeros
static int leadingZeros(int n) {
    return Integer.numberOfLeadingZeros(n);
}

// Number of trailing zeros
static int trailingZeros(int n) {
    return Integer.numberOfTrailingZeros(n);
}

// Reverse bits
static int reverseBits(int n) {
    return Integer.reverse(n);
}

// Highest one bit
static int highestOneBit(int n) {
    return Integer.highestOneBit(n);
}

// Lowest one bit
static int lowestOneBit(int n) {
    return Integer.lowestOneBit(n);
}

// Check if odd
static boolean isOdd(int n) {
    return (n & 1) == 1;
}

// Check if even
static boolean isEven(int n) {
    return (n & 1) == 0;
