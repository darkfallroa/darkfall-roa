package dfhost.webgate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;










public final class Lzw {

    private Lzw() {
    }


    public static String encode(String string) {
        int n2 = 0;
        Map<String, String> map2 = new HashMap<String, String>();
        String string2 = "";
        StringBuffer stringBuffer = new StringBuffer();
        for (char c2 : string.toCharArray()) {
            String string3 = string2 + c2;
            if (!map2.containsKey(String.valueOf(c2))) {
                map2.put("" + c2, String.valueOf((int) c2));
            }
            if (map2.containsKey(string3)) {
                string2 = string3;
                continue;
            }
            stringBuffer.append(map2.get(string2) + ",");
            map2.put(string3, "_" + n2++);
            string2 = "" + c2;
        }
        if (!string2.equals("")) {
            stringBuffer.append(map2.get(string2));
        }
        return stringBuffer.toString();
    }






    public static String decode(String enc) {
        List<String> dict = new ArrayList<String>();
        StringBuilder out = new StringBuilder();
        String prev = null;
        int i = 0, n = enc.length();
        while (i < n) {
            int j = enc.indexOf(',', i);
            if (j < 0) {
                j = n;
            }
            String tok = enc.substring(i, j);
            i = j + 1;
            if (tok.length() == 0) {
                continue;
            }
            String cur;
            if (tok.charAt(0) == '_') {
                int idx = Integer.parseInt(tok.substring(1));
                if (idx < dict.size()) {
                    cur = dict.get(idx);
                } else if (idx == dict.size() && prev != null) {
                    cur = prev + prev.charAt(0);
                } else {
                    throw new IllegalArgumentException("bad LZW reference " + tok + " at " + i);
                }
            } else {
                cur = String.valueOf((char) Integer.parseInt(tok));
            }
            if (prev != null) {
                dict.add(prev + cur.charAt(0));
            }
            out.append(cur);
            prev = cur;
        }
        return out.toString();
    }


    public static void main(String[] args) {
        String[] samples = {
            "<RootNode><RequestID Value=\"12\"/><ObjectData><Players><Player><FullName>Aldric Venholm</FullName></Player></Players></ObjectData></RootNode>",
            "aaaaaaaaaaaaaaaaaaaaaaaa", "a,b,,c_1_2,_,", "TOBEORNOTTOBEORTOBEORNOT", "", "x", ",", "_", "_9",
            "<Motto>Death to all, always_1!</Motto><Motto>Death to all, always_1!</Motto>",
        };
        int fails = 0;
        for (String s : samples) {
            String enc = encode(s);
            String dec;
            try {
                dec = decode(enc);
            } catch (RuntimeException e) {
                dec = "EXCEPTION " + e;
            }
            boolean ok = s.equals(dec);
            System.out.println((ok ? "ok   " : "FAIL ") + s.length() + " chars -> " + enc.length() + " enc" + (ok ? "" : "  got: " + dec + "  enc: " + enc));
            if (!ok) {
                fails++;
            }
        }
        System.out.println(fails == 0 ? "ALL OK" : fails + " FAILURE(S)");
        System.exit(fails);
    }
}
