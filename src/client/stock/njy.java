// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class njy {
    public static String aab(String string, char c) {
        assert (c == '\'' || c == '\"');
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder(string.length() * 6 + 2);
        int n = string.length();
        block10: for (int i = 0; i < n; ++i) {
            char c2 = string.charAt(i);
            if (c2 == c) {
                stringBuilder.append('\\');
                stringBuilder.append(c);
                continue;
            }
            if (c2 > '\u0fff') {
                stringBuilder.append("\\u" + Integer.toHexString(c2));
                continue;
            }
            if (c2 > '\u00ff') {
                stringBuilder.append("\\u0" + Integer.toHexString(c2));
                continue;
            }
            if (c2 > '\u007f') {
                stringBuilder.append("\\u00" + Integer.toHexString(c2));
                continue;
            }
            if (c2 < ' ') {
                switch (c2) {
                    case '\b': {
                        stringBuilder.append('\\');
                        stringBuilder.append('b');
                        break;
                    }
                    case '\n': {
                        stringBuilder.append('\\');
                        stringBuilder.append('n');
                        break;
                    }
                    case '\t': {
                        stringBuilder.append('\\');
                        stringBuilder.append('t');
                        break;
                    }
                    case '\f': {
                        stringBuilder.append('\\');
                        stringBuilder.append('f');
                        break;
                    }
                    case '\r': {
                        stringBuilder.append('\\');
                        stringBuilder.append('r');
                        break;
                    }
                    default: {
                        if (c2 > '\u000f') {
                            stringBuilder.append("\\u00" + Integer.toHexString(c2));
                            break;
                        }
                        stringBuilder.append("\\u000" + Integer.toHexString(c2));
                        break;
                    }
                }
                continue;
            }
            switch (c2) {
                case '\\': {
                    stringBuilder.append('\\');
                    stringBuilder.append('\\');
                    continue block10;
                }
                default: {
                    stringBuilder.append(c2);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static String bsz(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder(string.length() * 7 + 2);
        int n = string.length();
        block7: for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            if (c < ' ') {
                stringBuilder.append("&#");
                stringBuilder.append(Integer.toString(c));
                stringBuilder.append(";");
                continue;
            }
            switch (c) {
                case '\'': {
                    stringBuilder.append("&apos;");
                    continue block7;
                }
                case '\"': {
                    stringBuilder.append("&quot;");
                    continue block7;
                }
                case '<': {
                    stringBuilder.append("&lt;");
                    continue block7;
                }
                case '>': {
                    stringBuilder.append("&gt;");
                    continue block7;
                }
                case '&': {
                    stringBuilder.append("&amp;");
                    continue block7;
                }
                default: {
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static int aaa(String string, int n, StringBuilder stringBuilder, char c) {
        StringBuilder stringBuilder2 = null;
        boolean bl = false;
        boolean bl2 = false;
        block11: while (true) {
            if (n >= string.length()) {
                if (c == '\u0000') break;
                throw new Exception();
            }
            char c2 = string.charAt(n++);
            if (bl2) {
                if (stringBuilder2 == null) {
                    stringBuilder2 = new StringBuilder(4);
                }
                stringBuilder2.append(c2);
                if (stringBuilder2.length() != 4) continue;
                int n2 = Integer.parseInt(stringBuilder2.toString(), 16);
                stringBuilder.append((char)n2);
                stringBuilder2.setLength(0);
                bl2 = false;
                bl = false;
                stringBuilder2.delete(0, 4);
                continue;
            }
            if (bl) {
                bl = false;
                switch (c2) {
                    case '\\': {
                        stringBuilder.append('\\');
                        continue block11;
                    }
                    case '\'': {
                        stringBuilder.append('\'');
                        continue block11;
                    }
                    case '\"': {
                        stringBuilder.append('\"');
                        continue block11;
                    }
                    case 'r': {
                        stringBuilder.append('\r');
                        continue block11;
                    }
                    case 'f': {
                        stringBuilder.append('\f');
                        continue block11;
                    }
                    case 't': {
                        stringBuilder.append('\t');
                        continue block11;
                    }
                    case 'n': {
                        stringBuilder.append('\n');
                        continue block11;
                    }
                    case 'b': {
                        stringBuilder.append('\b');
                        continue block11;
                    }
                    case 'u': {
                        bl2 = true;
                        continue block11;
                    }
                }
                throw new Exception();
            }
            if (c != '\u0000' && c2 == c) break;
            if (c2 == '\\') {
                bl = true;
                continue;
            }
            stringBuilder.append(c2);
        }
        if (bl || bl2) {
            throw new Exception();
        }
        return n;
    }

    public static int aaa(String string, int n, StringBuilder stringBuilder) {
        char c;
        if ((c = string.charAt(n++)) != '\'' && c != '\"') {
            throw new Exception();
        }
        return njy.aaa(string, n, stringBuilder, c);
    }

    public static String bta(String string) {
        try {
            StringBuilder stringBuilder = new StringBuilder(string.length());
            njy.aaa(string, 0, stringBuilder, '\u0000');
            return stringBuilder.toString();
        }
        catch (Exception exception) {
            return "";
        }
    }
}

