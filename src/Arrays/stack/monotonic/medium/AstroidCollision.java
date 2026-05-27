package Arrays.stack.monotonic.medium;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class AstroidCollision {
    public static List<Integer> getNeverCollide(int[] asteroids) {
        //brute force
        List<Integer> asteroidList = new ArrayList<>();
        for(int asteroid : asteroids) asteroidList.add(asteroid);

        int i=0;

        while(i < asteroidList.size()-1) {
            int a = asteroidList.get(i);
            int b = asteroidList.get(i+1);

            if(a > 0 && b < 0){
                if(Math.abs(a) > Math.abs(b)) {
                    asteroidList.remove(i+1);
                } else if (Math.abs(a) < Math.abs(b)) {
                    asteroidList.remove(i);
                    if(i > 0) i--;
                } else {
                    asteroidList.remove(i);
                    asteroidList.remove(i+1);
                }
            } else {
                i++;
            }
        }

        return asteroidList;
    }

    public static void main(String[] args) {
        List<Integer> neverCollides = AstroidCollision.getNeverCollide(new int[] {3,5,-6,2,-1,4});
    }
}
