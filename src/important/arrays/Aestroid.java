package important.arrays;

import java.util.Stack;

public class Aestroid {

    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int n : asteroids) {
            boolean exploded = false;
            while (!stack.isEmpty() && stack.peek() > 0 && n < 0) {
                int top = stack.pop();
                if (top > -n) {
                    stack.push(top); // The asteroid on the stack wins
                    exploded = true;
                    break;
                } else if (top == -n) {
                    exploded = true; // Both asteroids explode
                    break;
                }
            }
            if (!exploded) {
                stack.push(n); // Add the current asteroid if it survives
            }
        }

        int[] result = new int[stack.size()];
        for (int i = stack.size() - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }

        return result;
    }

    public static void main(String[] args) {
        int []a=asteroidCollision(new int[]{-10,10,2,-5});
    }
}
