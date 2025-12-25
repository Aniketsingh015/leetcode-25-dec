public class fourfourthree {

        static class Solution {
            public int compress(char[] chars) {
                int i = 0;
                StringBuilder sb = new StringBuilder();
    
                while (i < chars.length) {
                    int count = 0;
                    char current = chars[i];
    
                    while (i < chars.length && chars[i] == current) {
                        count++;
                        i++;
                    }
    
                    sb.append(current);
                    if (count > 1) {
                        sb.append(count);
                    }
                }
    
                // Copy compressed result back to chars array
                for (i = 0; i < sb.length(); i++) {
                    chars[i] = sb.charAt(i);
                }
    
                return sb.length();
            }
        }
    
        public static void main(String[] args) {
            Solution sol = new Solution();
    
            char[] chars = {'a','a','b','b','c','c','c'};
            int length = sol.compress(chars);
    
            System.out.println("Compressed Length: " + length);
            System.out.print("Compressed Array: ");
            for (int i = 0; i < length; i++) {
                System.out.print(chars[i] + " ");
            }
        }
    }

