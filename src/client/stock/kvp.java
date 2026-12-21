// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvp
extends kvo {
    private SFGuiDarkfall pxr = null;
    private kdv bakk = null;
    private kdv ascn = null;
    private nkh ozw = null;
    private kdu bakl = null;
    private List abvb = null;

    public String ppm() {
        return this.bakl == null ? null : this.bakl.axtg;
    }

    public void bdp(String string) {
        if (string == null) {
            this.bakl = null;
            return;
        }
        if (this.bakl == null) {
            return;
        }
        this.bakl = new kdu(this.bakk, string);
    }

    public void aaa(String string, kdv kdv2) {
        if (string == null || kdv2 == null) {
            this.bakl = null;
            return;
        }
        this.bakk = kdv2;
        this.bakl = new kdu(this.bakk, string);
    }

    public nkh ppn() {
        return this.ozw;
    }

    public void aah(nkh nkh2) {
        this.ozw = nkh2;
    }

    public String[] ppo() {
        String[] stringArray = new String[this.abvb.size()];
        int n = 0;
        for (kdu kdu2 : this.abvb) {
            stringArray[n++] = kdu2.axtg;
        }
        return stringArray;
    }

    public void bdq(String string) {
        this.abvb.clear();
        if (string == null) {
            return;
        }
        this.abvb.add(new kdu(this.ascn, string));
    }

    public void aab(String string, kdv kdv2) {
        if (kdv2 == null) {
            return;
        }
        this.ascn = kdv2;
        this.bdq(string);
    }

    public void abq(String[] stringArray) {
        this.abvb.clear();
        if (stringArray == null) {
            return;
        }
        for (String string : stringArray) {
            this.abvb.add(new kdu(this.ascn, string));
        }
    }

    public void aaa(String[] stringArray, kdv kdv2) {
        if (kdv2 == null) {
            return;
        }
        this.ascn = kdv2;
        this.abq(stringArray);
    }

    public void bdr(String string) {
        this.abvb.add(new kdu(this.ascn, string));
    }

    public void abr(String[] stringArray) {
        for (String string : stringArray) {
            this.abvb.add(new kdu(this.ascn, string));
        }
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, null, null, string2, null, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, null, null, string2, null, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, nkh nkh3, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, null, null, string2, nkh3, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, nkh nkh3, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, null, null, string2, nkh3, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, kdv kdv2, String string3, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, string2, kdv2, string3, null, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, kdv kdv2, String string3, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, string2, kdv2, string3, null, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, kdv kdv2, String string3, nkh nkh3, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, string2, kdv2, new String[]{string3}, nkh3, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, kdv kdv2, String string3, nkh nkh3, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, string2, kdv2, new String[]{string3}, nkh3, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String[] stringArray, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, null, null, stringArray, null, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String[] stringArray, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, null, null, stringArray, null, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String[] stringArray, nkh nkh3, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, null, null, stringArray, nkh3, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String[] stringArray, nkh nkh3, kdv kdv2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, null, null, stringArray, nkh3, kdv2);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, kdv kdv2, String[] stringArray, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, string2, kdv2, stringArray, null, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, kdv kdv2, String[] stringArray, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2, string2, kdv2, stringArray, null, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2, kdv kdv2, String[] stringArray, nkh nkh3, kdv kdv3) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, null, string2, kdv2, stringArray, null, kdv3);
    }

    public kvp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2, String string2, kdv kdv2, String[] stringArray, nkh nkh3, kdv kdv3) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, nkh2, ndd2);
        this.pxr = sFGuiDarkfall;
        this.bakk = kdv2;
        this.ascn = kdv3;
        this.ozw = nkh3;
        if (string2 != null) {
            this.bakl = new kdu(this.bakk, string2);
        }
        this.abvb = ner.rzo();
        for (String string3 : stringArray) {
            this.abvb.add(new kdu(this.ascn, string3));
        }
    }

    @Override
    public void lzu() {
        hpj cfr_ignored_0 = this.pxr.annr;
        this.axfv.aaa(this.ozw, this.abvb, this.bakl);
    }
}

