// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kim
extends kgd {
    public static final int aynn = 32;
    public static final int ayno = 28;
    private static final int aynp = 90;
    private static final int aynq = 110;
    private static final int aynr = 80;
    private static final int ayns = 8;
    private static final int aynt = 6;
    private final SFGuiDarkfall aynu;
    private kvo aynv;
    private nkh aynw = null;
    private final kau aynx = new kau(null);
    private boolean ayny = false;
    private final SFComponentText aynz;
    private final SFComponentText ayoa;
    private final SFComponentText ayob;
    private final lfp ayoc;
    int ayod = -1;
    boolean ayoe = false;
    boolean ayof = false;
    private boolean ayog = false;
    private String ayoh = "";
    private float ayoi = 0.0f;
    private long ayoj = 0L;
    private String ayok = "";
    final kio ayol;
    private boolean aycg = false;
    private final kwy ayom = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private static final SFColorRGBA ayon = new SFColorRGBA(0.45f, 0.95f, 0.45f, 1.0f);
    private static final SFColorRGBA ayoo = sjj.cwce;
    private static final SFColorRGBA ayop = new SFColorRGBA(0.67058825f, 0.03137255f, 0.0f, 1.0f);
    private final kwy ayoq = new kwz(new kbp("Arial", 10, 600, false), ayon, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayor = new kwz(new kbp("Arial", 10, 400, false), ayoo, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ayos = new kwz(new kbp("Arial", 9, 600, false), ayop, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk ayot = new kin(this);

    public kim(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kio kio2) {
        super(sFGuiDarkfall, "Meditation skill item", sFPoint, sFSize);
        this.aynu = sFGuiDarkfall;
        this.ayol = kio2;
        int n = sFSize.W;
        int n2 = 36;
        int n3 = 6 + n2;
        int n4 = Math.max(0, n - n3 - 90 - 110 - 80 - 24);
        this.aynz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, 0), new SFSize(n4, 32), this.ayom, "");
        this.aal(this.aynz);
        int n5 = n3 + n4 + 8;
        this.ayoa = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, 0), new SFSize(90, 32), this.ayor, "");
        this.aal(this.ayoa);
        int n6 = n5 + 90 + 8;
        this.ayob = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, 0), new SFSize(110, 32), this.ayor, "");
        this.aal(this.ayob);
        int n7 = n6 + 110 + 8;
        this.ayoc = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n7, 2), new SFSize(80, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "");
        this.aal(this.ayoc);
        if (this.ayol != null) {
            this.ayoc.pti().aaa(true, this.ayot);
            this.aycg = true;
        }
        this.pex();
    }

    public void aaa(int n, String string, nkh nkh2, float f, boolean bl, boolean bl2, long l, String string2) {
        boolean bl3;
        this.ayod = n;
        this.ayoe = bl;
        this.ayof = f < 0.0f;
        this.ayog = bl2;
        this.ayoh = string == null ? "" : string;
        this.ayoi = f;
        this.ayoj = l;
        this.ayok = string2 == null ? "" : string2;
        this.aaf(nkh2);
        if (this.aynz != null) {
            this.aynz.bdx(string == null ? "" : string);
        }
        boolean bl4 = bl3 = this.ayof && this.ayok.length() > 0;
        if (this.ayoa != null) {
            if (bl3) {
                this.ayoa.ahm(208, 32);
                this.ayoa.aab(this.ayos);
                this.ayoa.bdx(this.ayok);
            } else {
                this.ayoa.ahm(90, 32);
                this.ayoa.aab(bl ? this.ayoq : this.ayor);
                this.ayoa.bdx(this.ayof ? nfb.bsvi.fjh() : kim.atr(f));
            }
        }
        if (this.ayob != null) {
            boolean bl5 = !this.ayof && l > 0L;
            this.ayob.bew(!bl5);
            if (bl5) {
                this.ayob.aab(bl ? this.ayoq : this.ayor);
                this.ayob.bdx(l + " to max");
            } else {
                this.ayob.bdx("");
            }
        }
        if (this.ayoc != null) {
            this.ayoc.setText(bl ? nfb.bsvh.fjh() : nfb.bsvg.fjh());
            this.ayoc.bga(this.ayof);
            this.ayoc.bew(false);
        }
        this.bew(false);
    }

    public void pex() {
        this.ayod = -1;
        this.ayoe = false;
        this.ayof = false;
        this.ayog = false;
        this.ayoj = 0L;
        this.ayok = "";
        if (this.aynz != null) {
            this.aynz.bdx("");
        }
        if (this.ayoa != null) {
            this.ayoa.ahm(90, 32);
            this.ayoa.bdx("");
        }
        if (this.ayob != null) {
            this.ayob.bdx("");
            this.ayob.bew(true);
        }
        if (this.ayoc != null) {
            this.ayoc.bew(true);
        }
        if (this.aynv != null) {
            this.aynv.bew(true);
        }
        this.bew(true);
    }

    private void aaf(nkh nkh2) {
        if (nkh2 == null) {
            this.aynw = null;
            if (this.aynv != null) {
                this.aynv.bew(true);
            }
            return;
        }
        if (this.aynv == null) {
            int n = 2;
            this.aynv = new kvo((kbr)this.aynu, "Meditation row icon", new SFPoint(6, n), new SFSize(28, 28), nkh2);
            this.aal(this.aynv);
            this.aynw = nkh2;
            if (!this.ayny) {
                this.aynx.aaa(true, this.aynv);
                this.ayny = true;
            }
        } else if (nkh2 != this.aynw) {
            this.aynv.aag(nkh2);
            this.aynw = nkh2;
        }
        this.aynv.bew(false);
    }

    @Override
    public void mug() {
        super.mug();
        this.pfz();
    }

    @Override
    public void muh() {
        super.muh();
        this.pfz();
    }

    @Override
    public void lzu() {
        if (this.ayod < 0) {
            return;
        }
        if (this.ayog) {
            return;
        }
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.aynu.axbn, this.ayoh == null ? "" : this.ayoh));
        String string = this.dff(this.ayod);
        if (string != null && string.length() > 0) {
            arrayList.add(new kdu(this.aynu.axbq, string));
        }
        if (this.ayof) {
            arrayList.add(new kdu(this.aynu.axba, nfb.bsvi.fjh()));
        } else {
            arrayList.add(new kdu(this.aynu.axba, "Level: " + kim.atr(this.ayoi)));
            if (this.ayoe) {
                arrayList.add(new kdu(this.aynu.axay, "Currently training"));
            }
        }
        this.aynu.aaa(this.aynw, arrayList);
    }

    private String dff(int n) {
        ngx ngx2 = SFGamelogicInfo.sbz().dxj(n);
        if (ngx2 == null) {
            return null;
        }
        return ngx2.getDescription();
    }

    private void pfz() {
        if (!this.ayny) {
            return;
        }
        SFColorRGBA sFColorRGBA = this.own() ? this.aynu.awtk.awkl : SFColorRGBA.COLORSHIFT_NEUTRAL;
        this.aynx.abn(sFColorRGBA);
    }

    public int pga() {
        return this.ayod;
    }

    public boolean pgb() {
        return this.ayoe;
    }

    private static String atr(float f) {
        int n;
        int n2;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        if ((n2 = (int)((f - (float)(n = (int)f)) * 10.0f)) < 0) {
            n2 = 0;
        }
        if (n2 > 9) {
            n2 = 9;
        }
        StringBuilder stringBuilder = new StringBuilder(8);
        stringBuilder.append(n).append('.').append(n2).append(" / 100");
        return stringBuilder.toString();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aycg && this.ayoc != null) {
            this.ayoc.pti().aaa(false, this.ayot);
            this.aycg = false;
        }
    }
}

