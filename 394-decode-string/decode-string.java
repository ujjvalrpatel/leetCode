class Solution {
    int i = 0;

    public String decodeString(String s) {
        StringBuffer a = new StringBuffer();
        while (i < s.length()) {
            a.append(ans(s));
        }
        return a.toString();
    }

    StringBuffer ans(String s) {
        int count = 0;
        StringBuffer sb = new StringBuffer();

        if (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            while (s.charAt(i) != '[') {
                count = count * 10 + (s.charAt(i) - '0');
                i++;
            }
            i++;
        } else {
            count = 1;
        }

    
        while (i < s.length() && s.charAt(i) != ']') {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                sb.append(s.charAt(i));
                i++;
            } else {
                sb.append(ans(s));
            }
        }

      
        if (i < s.length() && s.charAt(i) == ']') {
            i++;
        }

        String s1 = sb.toString();
        while (count > 1) {
            sb.append(s1);
            count--;
        }

        return sb;
    }
}
