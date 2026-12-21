// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qgs
extends kgd
implements qgd {
    private final SFGuiDarkfall ceqo;
    private final lev ceqp;
    private final laz ceqq;
    private qgl ceqr;
    private final List ceqs = new ArrayList();
    private int cecx = 0;
    private int[] ceqt = new int[0];
    private int[] cequ = new int[0];
    private boolean ceqv = false;
    private boolean ceqw = false;
    private String[] cwoo = null;
    private float[] cwop = null;
    private float[] cwoq = null;
    private static final int ceqx = 16;
    private static final int ceqy = 8;

    public qgs(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.ceqo = sFGuiDarkfall;
        int n = 30;
        int n2 = Math.max(0, this.ovu() - n);
        SFSize sFSize2 = new SFSize(this.ovt(), n2);
        this.ceqp = new lev(sFGuiDarkfall, null, new SFPoint(0, n), sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.ceqp.aaa(sFGuiDarkfall.awyn);
        this.aal(this.ceqp);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.ceqq = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.ceqp.pvk().ouf().aaa(this.ceqq);
    }

    public void aar(float[] fArray) {
        this.cwoq = fArray;
    }

    @Override
    public void aac(qdy qdy2) {
        if (qdy2 == null) {
            return;
        }
        this.acg(qdy2.ceas);
        int n = 6;
        if (qdy2.ceat.length == 0) {
            this.ppq();
            n += 28;
        } else {
            this.eie(qdy2.ceat.length);
            int n2 = 0;
            for (int i = 0; i < this.ceqs.size(); ++i) {
                qgl qgl2 = (qgl)this.ceqs.get(i);
                if (i < qdy2.ceat.length) {
                    String[] stringArray = qdy2.ceat[i];
                    if (this.ceqv) {
                        qgl2.acf(qgs.ach(stringArray));
                        qgl2.aan(this.ccf(stringArray != null && stringArray.length > 0 ? stringArray[0] : null));
                    } else {
                        qgl2.acf(stringArray);
                    }
                    qgl2.bew(false);
                    qgl2.ddv(n2);
                    n2 += 28;
                    continue;
                }
                qgl2.clear();
                qgl2.bew(true);
            }
            n = n2 + 6;
        }
        this.ehs(n);
    }

    private void acg(String[] stringArray) {
        int n;
        int n2;
        String[] stringArray2;
        boolean bl;
        boolean bl2 = stringArray != null && stringArray.length > 0 && "@ICON@".equals(stringArray[0]);
        boolean bl3 = stringArray != null && stringArray.length > 0 && "@RACEICON@".equals(stringArray[0]);
        boolean bl4 = bl = bl2 || bl3;
        if (bl) {
            stringArray2 = qgs.ach(stringArray);
        } else if (stringArray != null && stringArray.length > 0) {
            stringArray2 = stringArray;
        } else {
            String[] stringArray3 = new String[1];
            stringArray2 = stringArray3;
            stringArray3[0] = "";
        }
        String[] stringArray4 = stringArray2;
        int n3 = Math.max(1, stringArray4.length);
        int n4 = bl ? 32 : 0;
        int n5 = Math.max(0, this.ceqq.ovt() - 32);
        int n6 = Math.max(0, n5 - n4);
        String[] stringArray5 = new String[n3];
        for (int i = 0; i < n3; ++i) {
            stringArray5[i] = i < stringArray4.length && stringArray4[i] != null ? stringArray4[i] : "";
        }
        float[] fArray = sku.aaa(stringArray5, this.cwoq);
        float f = 0.0f;
        for (n2 = 0; n2 < n3; ++n2) {
            f += fArray[n2];
        }
        if (f <= 0.0f) {
            f = n3;
        }
        n2 = n3 != this.cecx || bl != this.ceqv || bl3 != this.ceqw || !sku.aaa(stringArray5, fArray, this.cwoo, this.cwop) ? 1 : 0;
        this.cwoo = stringArray5;
        this.cwop = fArray;
        this.cecx = n3;
        this.ceqv = bl;
        this.ceqw = bl3;
        this.ceqt = new int[n3];
        this.cequ = new int[n3];
        int n7 = n4;
        for (n = 0; n < n3; ++n) {
            int n8 = (int)((float)n6 * (fArray[n] / f));
            this.ceqt[n] = n7;
            this.cequ[n] = n8;
            n7 += n8;
        }
        if (n2 != 0) {
            if (this.ceqr != null) {
                this.ceqr.ous();
                this.ceqr = null;
            }
            for (n = 0; n < this.ceqs.size(); ++n) {
                ((qgl)this.ceqs.get(n)).ous();
            }
            this.ceqs.clear();
        }
        if (this.ceqr == null) {
            this.ceqr = new qgl(this.ceqo, new SFPoint(16, 0), new SFSize(n5, 28), this.ceqt, this.cequ, true, false);
            this.aal(this.ceqr);
        }
        this.ceqr.acf(bl ? qgs.ach(stringArray) : stringArray);
        this.ceqr.bew(false);
    }

    private void eie(int n) {
        while (this.ceqs.size() < n) {
            qgl qgl2 = new qgl(this.ceqo, new SFPoint(16, 0), new SFSize(Math.max(0, this.ceqq.ovt() - 32), 28), this.ceqt, this.cequ, false, this.ceqv);
            this.ceqq.aal(qgl2);
            this.ceqs.add(qgl2);
        }
    }

    private void ppq() {
        for (int i = 0; i < this.ceqs.size(); ++i) {
            ((qgl)this.ceqs.get(i)).clear();
            ((qgl)this.ceqs.get(i)).bew(true);
        }
    }

    private void ehs(int n) {
        if (this.ceqp == null || this.ceqq == null) {
            return;
        }
        int n2 = Math.max(this.ceqp.ovu() - 25, n);
        this.ceqq.aak(new SFSize(this.ceqq.ovt(), n2));
    }

    private static String[] ach(String[] stringArray) {
        if (stringArray == null || stringArray.length <= 1) {
            return new String[0];
        }
        String[] stringArray2 = new String[stringArray.length - 1];
        System.arraycopy(stringArray, 1, stringArray2, 0, stringArray2.length);
        return stringArray2;
    }

    private nkh ccf(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        return this.ceqw ? this.cch(string) : this.ccg(string);
    }

    private nkh ccg(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n < 0) {
            return null;
        }
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        nkh nkh2 = ((njb)ngx2).fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private nkh cch(String string) {
        int n = string.indexOf(124);
        if (n <= 0) {
            return null;
        }
        String string2 = qgs.ahv(qgs.ccj(string.substring(0, n)), qgs.ccj(string.substring(n + 1)));
        if (string2 == null) {
            return null;
        }
        return new nkh(32, 32, string2, true, true);
    }

    private static String ahv(int n, int n2) {
        String string;
        String string2;
        switch (n) {
            case 1: {
                string2 = "alfar";
                break;
            }
            case 2: {
                string2 = "dwarf";
                break;
            }
            case 3: {
                string2 = "human";
                break;
            }
            case 4: {
                string2 = "mahirim";
                break;
            }
            case 5: {
                string2 = "mirdain";
                break;
            }
            case 6: {
                string2 = "ork";
                break;
            }
            default: {
                return null;
            }
        }
        switch (n2) {
            case 1: {
                string = "male";
                break;
            }
            case 2: {
                string = "female";
                break;
            }
            default: {
                return null;
            }
        }
        return "gui/resources/race_" + string2 + "_" + string + ".dds";
    }

    private static int ccj(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }
}

