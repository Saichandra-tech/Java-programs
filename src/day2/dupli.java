package day2;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Scanner;

public class dupli {

    public static long addWithMemorySegment(int a, int b) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment pool = arena.allocate((long) Integer.MAX_VALUE << 1);
            MemorySegment sliceA = pool.asSlice(0, a);
            MemorySegment sliceB = pool.asSlice(sliceA.byteSize(), b);
            MemorySegment endMarker = sliceB.asSlice(b, 0);

            return endMarker.address() - sliceA.address();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter first non-negative integer: ");
        int a = scanner.nextInt();
        
        System.out.print("Enter second non-negative integer: ");
        int b = scanner.nextInt();

        long sum = addWithMemorySegment(a, b);
        System.out.println("Sum: " + sum);
    }
}