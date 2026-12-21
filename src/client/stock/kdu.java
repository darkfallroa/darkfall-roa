// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class kdu {
    public final kdv axtf;
    public final String axtg;
    public int toh;
    public final boolean cfuu;
    public final boolean cfuv;
    public final nkh cfuw;
    public boolean cwfq;
    public final String cfux;
    public final kdv cfuy;
    public final boolean cfuz;
    public final boolean cfva;
    public final ium cfvb;
    public final float cfvc;
    public final float cfvd;
    public final float cfve;
    public final SFColorRGBA cfvf;
    public SFColorRGBA cefj;
    private static final char chpn = 'V';
    private static final char chpo = '|';
    private static final int chpp = 1;
    private static final int chpq = 2;
    private static final int chpr = 4;
    private static final int chps = 8;
    private static final int chpt = 16;
    private static final int chpu = 100;
    private static final char chpv = ',';
    private static final int chpw = 0;
    private static final int chpx = 1;
    private static final int chpy = 2;

    public static kdu aaa(kdv kdv2) {
        kdu kdu2 = new kdu(kdv2, " ");
        kdu2.cwfq = true;
        return kdu2;
    }

    public kdu(kdv kdv2, String string) {
        this(kdv2, string, false);
    }

    public kdu(kdv kdv2, String string, SFColorRGBA sFColorRGBA) {
        this(kdv2, string, false);
        this.cefj = sFColorRGBA;
    }

    public kdu(kdv kdv2, String string, kdv kdv3, String string2) {
        this(kdv2, string, kdv3, string2, false, true);
    }

    public kdu(kdv kdv2, String string, kdv kdv3, String string2, boolean bl) {
        this(kdv2, string, kdv3, string2, bl, true);
    }

    public kdu(kdv kdv2, String string, kdv kdv3, String string2, nkh nkh2) {
        this.axtf = kdv2;
        this.axtg = string;
        this.cfuu = false;
        this.cfuv = false;
        this.cfuw = nkh2;
        this.cfux = string2;
        this.cfuy = kdv3;
        this.cfuz = true;
        this.cfva = false;
        this.cfvb = null;
        this.cfvc = 0.0f;
        this.cfvd = 0.0f;
        this.cfve = 0.0f;
        this.cfvf = null;
    }

    public kdu(kdv kdv2, String string, kdv kdv3, String string2, boolean bl, boolean bl2) {
        this.axtf = kdv2;
        this.axtg = string;
        this.cfuu = bl;
        this.cfuv = false;
        this.cfuw = null;
        this.cfux = string2;
        this.cfuy = kdv3;
        this.cfuz = bl2;
        this.cfva = false;
        this.cfvb = null;
        this.cfvc = 0.0f;
        this.cfvd = 0.0f;
        this.cfve = 0.0f;
        this.cfvf = null;
    }

    public kdu(kdv kdv2, String string, boolean bl) {
        this.axtf = kdv2;
        this.axtg = string;
        this.cfuu = bl;
        this.cfuv = false;
        this.cfuw = null;
        this.cfux = null;
        this.cfuy = null;
        this.cfuz = true;
        this.cfva = false;
        this.cfvb = null;
        this.cfvc = 0.0f;
        this.cfvd = 0.0f;
        this.cfve = 0.0f;
        this.cfvf = null;
    }

    public kdu(kdv kdv2, String string, nkh nkh2) {
        this(kdv2, string, nkh2, true);
    }

    public kdu(kdv kdv2, String string, nkh nkh2, boolean bl) {
        this.axtf = kdv2;
        this.axtg = string;
        this.cfuu = false;
        this.cfuv = bl;
        this.cfuw = nkh2;
        this.cfux = null;
        this.cfuy = null;
        this.cfuz = true;
        this.cfva = false;
        this.cfvb = null;
        this.cfvc = 0.0f;
        this.cfvd = 0.0f;
        this.cfve = 0.0f;
        this.cfvf = null;
    }

    public kdu(ium ium2, float f, float f2, float f3, kdv kdv2, String string) {
        this(ium2, f, f2, f3, kdv2, string, null);
    }

    public kdu(ium ium2, float f, float f2, float f3, kdv kdv2, String string, SFColorRGBA sFColorRGBA) {
        this.axtf = kdv2;
        this.axtg = string;
        this.cfuu = false;
        this.cfuv = false;
        this.cfuw = null;
        this.cfux = null;
        this.cfuy = null;
        this.cfuz = true;
        this.cfva = true;
        this.cfvb = ium2;
        this.cfvc = f;
        this.cfvd = f2;
        this.cfve = f3;
        this.cfvf = sFColorRGBA;
    }

    private static kdv aaa(int n, SFGuiDarkfall sFGuiDarkfall) {
        switch (n) {
            case 1: {
                return sFGuiDarkfall.axbu;
            }
            case 2: {
                return sFGuiDarkfall.axbq;
            }
            case 3: {
                return sFGuiDarkfall.axbn;
            }
            case 4: {
                return sFGuiDarkfall.axbo;
            }
            case 5: {
                return sFGuiDarkfall.axba;
            }
            case 6: {
                return sFGuiDarkfall.axay;
            }
            case 7: {
                return sFGuiDarkfall.axbl;
            }
            case 9: {
                return sFGuiDarkfall.cfuk;
            }
            case 10: {
                return sFGuiDarkfall.axbi;
            }
            case 11: {
                return sFGuiDarkfall.axbh;
            }
            case 12: {
                return sFGuiDarkfall.axbg;
            }
            case 13: {
                return sFGuiDarkfall.axbp;
            }
            case 14: {
                return sFGuiDarkfall.cfug;
            }
            case 15: {
                return sFGuiDarkfall.cfuj;
            }
            case 16: {
                return sFGuiDarkfall.axbr;
            }
            case 17: {
                return sFGuiDarkfall.cfuh;
            }
            case 18: {
                return sFGuiDarkfall.cfui;
            }
            case 19: {
                return sFGuiDarkfall.cfuo;
            }
            case 20: {
                return sFGuiDarkfall.cfup;
            }
            case 21: {
                return sFGuiDarkfall.cfun;
            }
        }
        return null;
    }

    private static int aaa(kdv kdv2, SFGuiDarkfall sFGuiDarkfall) {
        if (kdv2 == null) {
            return 0;
        }
        for (int i = 1; i <= 21; ++i) {
            kdv kdv3;
            if (i == 8 || (kdv3 = kdu.aaa(i, sFGuiDarkfall)) == null || !kdv2.equals(kdv3)) continue;
            return i;
        }
        return 100;
    }

    private static String aab(kdv kdv2, SFGuiDarkfall sFGuiDarkfall) {
        Object object;
        if (kdv2 == null || kdv2.axth == null || kdu.aaa(kdv2, sFGuiDarkfall) != 100) {
            return "";
        }
        SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X = SFComponentText$ALIGNMENT_X.LEFT;
        SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y = SFComponentText$ALIGNMENT_Y.TOP;
        int n = 0;
        if (kdv2.axth instanceof kxa) {
            object = (kxa)kdv2.axth;
            sFComponentText$ALIGNMENT_X = ((kxa)object).baqd;
            sFComponentText$ALIGNMENT_Y = ((kxa)object).baqe;
            if (object instanceof kwz) {
                n = ((kwz)object).baqc ? 2 : 1;
            }
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(kdu.adg(kdv2.axth.baqa)).append(',');
        ((StringBuilder)object).append(sFComponentText$ALIGNMENT_X.ordinal()).append(',');
        ((StringBuilder)object).append(sFComponentText$ALIGNMENT_Y.ordinal()).append(',');
        ((StringBuilder)object).append(n);
        return ((StringBuilder)object).toString();
    }

    private static kdv aab(String string, SFGuiDarkfall sFGuiDarkfall) {
        int n;
        int n2;
        int n3;
        int n4;
        String[] stringArray = string.split(String.valueOf(','));
        if (stringArray.length != 4) {
            return sFGuiDarkfall.axba;
        }
        try {
            n4 = Integer.parseInt(stringArray[0]);
            n3 = Integer.parseInt(stringArray[1]);
            n2 = Integer.parseInt(stringArray[2]);
            n = Integer.parseInt(stringArray[3]);
        }
        catch (NumberFormatException numberFormatException) {
            return sFGuiDarkfall.axba;
        }
        if (n3 < 0 || n3 >= SFComponentText$ALIGNMENT_X.values().length || n2 < 0 || n2 >= SFComponentText$ALIGNMENT_Y.values().length) {
            return sFGuiDarkfall.axba;
        }
        SFColorRGBA sFColorRGBA = kdu.ekk(n4);
        SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X = SFComponentText$ALIGNMENT_X.values()[n3];
        SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y = SFComponentText$ALIGNMENT_Y.values()[n2];
        if (n == 0) {
            return new kdv(new kxa(sFGuiDarkfall.awtk.awit, sFColorRGBA, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y));
        }
        return new kdv(new kwz(sFGuiDarkfall.awtk.awit, sFColorRGBA, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y, n == 2));
    }

    public static kdu aaa(String string, SFGuiDarkfall sFGuiDarkfall) {
        int n;
        kdv kdv2;
        if (string == null || string.isEmpty()) {
            return null;
        }
        if (string.charAt(0) == 'V') {
            return kdu.aac(string.substring(1), sFGuiDarkfall);
        }
        char c = string.charAt(0);
        if ((string = string.substring(1)).isEmpty()) {
            return null;
        }
        int n2 = string.indexOf(124);
        if (n2 < 0) {
            return null;
        }
        String string2 = string.substring(0, n2);
        string = string.length() > n2 + 1 ? string.substring(n2 + 1) : "";
        kdv kdv3 = kdv2 = c >= '1' && c <= '6' ? kdu.aaa(c - 48, sFGuiDarkfall) : null;
        if (kdv2 == null) {
            return null;
        }
        try {
            n = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (n < 0 || n > 100) {
            return null;
        }
        kdu kdu2 = new kdu(kdv2, string);
        kdu2.toh = n;
        return kdu2;
    }

    private static kdu aac(String string, SFGuiDarkfall sFGuiDarkfall) {
        kdu kdu2;
        kdv kdv2;
        int n;
        int n2;
        float f;
        float f2;
        float f3;
        int n3;
        int n4;
        int n5;
        int n6;
        String[] stringArray = new String[11];
        int n7 = 0;
        for (n6 = 0; n6 < 11; ++n6) {
            n5 = string.indexOf(124, n7);
            if (n5 < 0) {
                return null;
            }
            stringArray[n6] = string.substring(n7, n5);
            n7 = n5 + 1;
        }
        try {
            n6 = Integer.parseInt(stringArray[0]);
            n5 = Integer.parseInt(stringArray[1]);
            n4 = Integer.parseInt(stringArray[2]);
            n3 = Integer.parseInt(stringArray[3]);
            f3 = Float.parseFloat(stringArray[4]);
            f2 = Float.parseFloat(stringArray[5]);
            f = Float.parseFloat(stringArray[6]);
            n2 = Integer.parseInt(stringArray[7]);
            n = Integer.parseInt(stringArray[8]);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (n5 < 0 || n5 > 100 || n2 < 0 || n7 + n2 > string.length()) {
            return null;
        }
        kdv kdv3 = kdv2 = n6 == 100 ? kdu.aab(stringArray[9], sFGuiDarkfall) : kdu.aaa(n6, sFGuiDarkfall);
        if (kdv2 == null) {
            return null;
        }
        String string2 = string.substring(n7, n7 + n2);
        String string3 = string.substring(n7 + n2);
        if ((n4 & 4) != 0) {
            SFColorRGBA sFColorRGBA = kdu.ekl(n);
            kdu2 = new kdu(sFGuiDarkfall.anod, f3, f2, f, kdv2, string3, sFColorRGBA);
        } else if ((n4 & 0x10) != 0) {
            kdv kdv4;
            kdv kdv5 = kdv4 = n3 == 100 ? kdu.aab(stringArray[10], sFGuiDarkfall) : kdu.aaa(n3, sFGuiDarkfall);
            if (kdv4 == null) {
                kdv4 = kdv2;
            }
            kdu2 = new kdu(kdv2, string3, kdv4, string2, (n4 & 1) != 0, (n4 & 8) != 0);
        } else {
            kdu2 = (n4 & 2) != 0 ? new kdu(kdv2, string3, null, true) : new kdu(kdv2, string3, (n4 & 1) != 0);
        }
        kdu2.toh = n5;
        return kdu2;
    }

    private static SFColorRGBA ekk(int n) {
        return new SFColorRGBA((float)(n >> 16 & 0xFF) / 255.0f, (float)(n >> 8 & 0xFF) / 255.0f, (float)(n & 0xFF) / 255.0f, (float)(n >> 24 & 0xFF) / 255.0f);
    }

    private static int adg(SFColorRGBA sFColorRGBA) {
        return Math.round(sFColorRGBA.a * 255.0f) << 24 | Math.round(sFColorRGBA.r * 255.0f) << 16 | Math.round(sFColorRGBA.g * 255.0f) << 8 | Math.round(sFColorRGBA.b * 255.0f);
    }

    private static SFColorRGBA ekl(int n) {
        return n < 0 ? null : kdu.ekk(n);
    }

    private static int adh(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA == null ? -1 : kdu.adg(sFColorRGBA);
    }

    public String aai(SFGuiDarkfall sFGuiDarkfall) {
        if (this.axtf != null && this.axtf.equals(sFGuiDarkfall.axbu)) {
            return null;
        }
        int n = 0;
        if (this.cfuu) {
            n |= 1;
        }
        if (this.cfuv) {
            n |= 2;
        }
        if (this.cfva) {
            n |= 4;
        }
        if (this.cfuz) {
            n |= 8;
        }
        if (this.cfux != null) {
            n |= 0x10;
        }
        String string = this.cfux != null ? this.cfux : "";
        String string2 = this.axtg != null ? this.axtg : "";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('V');
        stringBuilder.append(kdu.aaa(this.axtf, sFGuiDarkfall)).append('|');
        stringBuilder.append(this.toh).append('|');
        stringBuilder.append(n).append('|');
        stringBuilder.append(kdu.aaa(this.cfuy, sFGuiDarkfall)).append('|');
        stringBuilder.append(this.cfvc).append('|');
        stringBuilder.append(this.cfvd).append('|');
        stringBuilder.append(this.cfve).append('|');
        stringBuilder.append(string.length()).append('|');
        stringBuilder.append(kdu.adh(this.cfvf)).append('|');
        stringBuilder.append(kdu.aab(this.axtf, sFGuiDarkfall)).append('|');
        stringBuilder.append(kdu.aab(this.cfuy, sFGuiDarkfall)).append('|');
        stringBuilder.append(string);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }
}

