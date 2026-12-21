// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ivk {
    public static String b(String string, char c2) {
        assert (c2 == '\'' || c2 == '\"');
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder(string.length() * 6 + 2);
        int n2 = string.length();
        block10: for (int i2 = 0; i2 < n2; ++i2) {
            char c3 = string.charAt(i2);
            if (c3 == c2) {
                stringBuilder.append('\\');
                stringBuilder.append(c2);
                continue;
            }
            if (c3 > '\u0fff') {
                stringBuilder.append("\\u" + Integer.toHexString(c3));
                continue;
            }
            if (c3 > '\u00ff') {
                stringBuilder.append("\\u0" + Integer.toHexString(c3));
                continue;
            }
            if (c3 > '\u007f') {
                stringBuilder.append("\\u00" + Integer.toHexString(c3));
                continue;
            }
            if (c3 < ' ') {
                switch (c3) {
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
                        if (c3 > '\u000f') {
                            stringBuilder.append("\\u00" + Integer.toHexString(c3));
                            break;
                        }
                        stringBuilder.append("\\u000" + Integer.toHexString(c3));
                        break;
                    }
                }
                continue;
            }
            switch (c3) {
                case '\\': {
                    stringBuilder.append('\\');
                    stringBuilder.append('\\');
                    continue block10;
                }
                default: {
                    stringBuilder.append(c3);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static String ow(String string) {
        assert (string != null);
        StringBuilder stringBuilder = new StringBuilder(string.length() * 7 + 2);
        int n2 = string.length();
        block7: for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = string.charAt(i2);
            if (c2 < ' ') {
                stringBuilder.append("&#");
                stringBuilder.append(Integer.toString(c2));
                stringBuilder.append(";");
                continue;
            }
            switch (c2) {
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
                    stringBuilder.append(c2);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static int a(String string, int n2, StringBuilder stringBuilder, char c2) {
        StringBuilder stringBuilder2 = null;
        boolean bl2 = false;
        boolean bl3 = false;
        block11: while (true) {
            if (n2 >= string.length()) {
                if (c2 == '\u0000') break;
                throw new Exception();
            }
            char c3 = string.charAt(n2++);
            if (bl3) {
                if (stringBuilder2 == null) {
                    stringBuilder2 = new StringBuilder(4);
                }
                stringBuilder2.append(c3);
                if (stringBuilder2.length() != 4) continue;
                int n3 = Integer.parseInt(stringBuilder2.toString(), 16);
                stringBuilder.append((char)n3);
                stringBuilder2.setLength(0);
                bl3 = false;
                bl2 = false;
                stringBuilder2.delete(0, 4);
                continue;
            }
            if (bl2) {
                bl2 = false;
                switch (c3) {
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
                        bl3 = true;
                        continue block11;
                    }
                }
                throw new Exception();
            }
            if (c2 != '\u0000' && c3 == c2) break;
            if (c3 == '\\') {
                bl2 = true;
                continue;
            }
            stringBuilder.append(c3);
        }
        if (bl2 || bl3) {
            throw new Exception();
        }
        return n2;
    }

    public static int a(String string, int n2, StringBuilder stringBuilder) {
        char c2;
        if ((c2 = string.charAt(n2++)) != '\'' && c2 != '\"') {
            throw new Exception();
        }
        return ivk.a(string, n2, stringBuilder, c2);
    }

    public static String ox(String string) {
        try {
            StringBuilder stringBuilder = new StringBuilder(string.length());
            ivk.a(string, 0, stringBuilder, '\u0000');
            return stringBuilder.toString();
        }
        catch (Exception exception) {
            return "";
        }
    }
}

