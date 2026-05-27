package utils;

public class Sample {

    public String encode(String s) {
        if(s.length() == 0) return "";

        StringBuilder res = new StringBuilder();

        int count  = 1;

        for(int i=1; i<s.length(); i++) {
            if(s.charAt(i) == s.charAt(i-1)) count++;
            else { res.append(s.charAt(i-1)).append(count);
            count =1;
            }
        }
        res.append(s.charAt(s.length()-1)).append(count);

        return res.toString();

    }

    public String decode(String s) {
        //a - 21 * 10 + 2 -  b2c2
        if(s.length()==0) return "";

        StringBuilder res = new StringBuilder();

        int i =0;
        while(i < s.length()) {
            int count = 0;
            char ch = s.charAt(i++);
            while(i < s.length() && Character.isDigit(s.charAt(i))) {
                count *= 10 + Character.getNumericValue(s.charAt(i));
                i++;
            }
            for(int j=0; j<count; j++) {
                res.append(ch);
            }
        }
        return res.toString();

    }
    public static void main(String[] args) {
            Sample sample = new Sample();
            System.out.println(sample.decode("a122"));
    }
}