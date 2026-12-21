// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.colors;

import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;

public class SFColorFactory {
    private static volatile List axvu = new ArrayList(64);

    public static SFColorRGBA aaa(SFColorFactory$Color sFColorFactory$Color) {
        return sFColorFactory$Color.getColor();
    }

    public static SFColorRGBA aau(int n, int n2, int n3) {
        return SFColorFactory.aam(n, n2, n3, 255);
    }

    public static String abp(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA.r + "," + sFColorRGBA.g + "," + sFColorRGBA.b;
    }

    public static SFColor bcw(String string) {
        SFColor sFColor = null;
        String[] stringArray = string.split(",");
        if (stringArray.length >= 3) {
            try {
                float f = Float.parseFloat(stringArray[0].trim());
                float f2 = Float.parseFloat(stringArray[1].trim());
                float f3 = Float.parseFloat(stringArray[2].trim());
                sFColor = new SFColor(f, f2, f3);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFColorFactory", "colorFromString() number format exception " + String.valueOf(numberFormatException));
            }
        }
        return sFColor;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static SFColorRGBA aam(int n, int n2, int n3, int n4) {
        int n5 = SFColorFactory.aan(n, n2, n3, n4);
        if (n5 > 0) {
            return (SFColorRGBA)axvu.get(n5 - 1);
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(n, n2, n3, n4);
        List list = axvu;
        synchronized (list) {
            axvu.add(-n5, sFColorRGBA);
        }
        return sFColorRGBA;
    }

    public static SFColorRGBA aap(float f, float f2, float f3) {
        return SFColorFactory.aab(f, f2, f3, 1.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static SFColorRGBA aab(float f, float f2, float f3, float f4) {
        int n = SFColorFactory.aad(f, f2, f3, f4);
        if (n > 0) {
            return (SFColorRGBA)axvu.get(n - 1);
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(f, f2, f3, f4);
        List list = axvu;
        synchronized (list) {
            axvu.add(-n, sFColorRGBA);
        }
        return sFColorRGBA;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static SFColorRGBA abq(SFColorRGBA sFColorRGBA) {
        int n = SFColorFactory.abs(sFColorRGBA);
        if (n > 0) {
            return (SFColorRGBA)axvu.get(n - 1);
        }
        List list = axvu;
        synchronized (list) {
            axvu.add(-n, sFColorRGBA);
        }
        return sFColorRGBA;
    }

    public static SFColorRGBA bcx(String object) {
        if (((String)object).length() == 6) {
            object = (String)object + "FF";
        }
        try {
            return SFColorFactory.abr(Long.parseLong((String)object, 16));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static SFColorRGBA abr(long l) {
        int n = SFColorFactory.abt(l);
        if (n > 0) {
            return (SFColorRGBA)axvu.get(n - 1);
        }
        long l2 = l >> 24 & 0xFFL;
        long l3 = l >> 16 & 0xFFL;
        long l4 = l >> 8 & 0xFFL;
        long l5 = l & 0xFFL;
        SFColorRGBA sFColorRGBA = new SFColorRGBA((int)l2, (int)l3, (int)l4, (int)l5);
        List list = axvu;
        synchronized (list) {
            axvu.add(-n, sFColorRGBA);
        }
        return sFColorRGBA;
    }

    public static SFColorRGBA aac(float f, float f2, float f3, float f4) {
        int n = SFColorFactory.aad(f, f2, f3, f4);
        if (n >= 0) {
            return (SFColorRGBA)axvu.get(n);
        }
        return new SFColorRGBA(f, f2, f3, f4);
    }

    public static SFColorRGBA abr(SFColorRGBA sFColorRGBA) {
        int n = SFColorFactory.abs(sFColorRGBA);
        if (n >= 0) {
            return (SFColorRGBA)axvu.get(n);
        }
        return sFColorRGBA;
    }

    public static SFColorRGBA bcy(String object) {
        if (((String)object).length() == 6) {
            object = (String)object + "FF";
        }
        try {
            return SFColorFactory.abs(Long.parseLong((String)object, 16));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static SFColorRGBA abs(long l) {
        float f = (float)(l >> 24 & 0xFFL) / 255.0f;
        float f2 = (float)(l >> 16 & 0xFFL) / 255.0f;
        float f3 = (float)(l >> 8 & 0xFFL) / 255.0f;
        float f4 = (float)(l & 0xFFL) / 255.0f;
        return new SFColorRGBA(f, f2, f3, f4);
    }

    public static SFColorRGBA bcz(String string) {
        for (hyi hyi2 : SFGamelogicInfo.btdi) {
            if (!hyi2.apcl.equals(string)) continue;
            return hyi2.apcm;
        }
        return SFColorFactory$Color.CHAT_TEXT.getColor();
    }

    public static SFColorRGBA bda(String string) {
        return SFColorFactory$Color.valueOf(string).getColor();
    }

    private static int aad(float f, float f2, float f3, float f4) {
        return SFColorFactory.abt(SFColorRGBA.getIntegerCode(f, f2, f3, f4));
    }

    private static int aan(int n, int n2, int n3, int n4) {
        return SFColorFactory.abt(SFColorRGBA.getIntegerCode(n, n2, n3, n4));
    }

    private static int abs(SFColorRGBA sFColorRGBA) {
        return SFColorFactory.abt(sFColorRGBA.getIntegerCode());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static int abt(long l) {
        int n = 0;
        List list = axvu;
        synchronized (list) {
            int n2 = 0;
            int n3 = axvu.size();
            while (n2 < n3) {
                n = (n3 - n2 >>> 1) + n2;
                SFColorRGBA sFColorRGBA = (SFColorRGBA)axvu.get(n);
                int n4 = sFColorRGBA.compareTo(l);
                if (n4 == 0) {
                    return n + 1;
                }
                if (n4 > 0) {
                    if (n3 == n) {
                        return -n;
                    }
                    n3 = n;
                    continue;
                }
                if (n4 >= 0) continue;
                if (n2 == n) {
                    return -n - 1;
                }
                n2 = n;
            }
        }
        return n;
    }
}

