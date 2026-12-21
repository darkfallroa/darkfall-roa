// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kup
extends kpb {
    final kuw[] bagl;
    final SFControlButton[] bagm;
    private final kuw bagn;
    private final kuw bago;
    private final String bagp;
    private final rds[] clry;
    private final kuy bagq;
    private final boolean bagr;
    final lez bags;
    private final Object bagt;
    private final ndk bagu;
    private final ndk bagv = new kuq(this);
    private final ndk bagw = new kur(this);
    private final ndk bagx = new kus(this);
    private final ndk bagy = new kut(this);
    private final ndn bagz = new kuu(this);
    private final ndn baha = new kuv(this);
    private final ndk[] bahb = new ndk[]{this.bagv, this.bagw, this.bagx};
    boolean Initialized;
    boolean bahc;
    private kuw bahd;
    private final ndn cwzr = new sly(this);

    private ndk frp(int n) {
        if (n < this.bahb.length) {
            return this.bahb[n];
        }
        return new slx(this, n);
    }

    public static SFSize aaa(kbr kbr2, String string, String string2, kuy kuy2, kuw[] kuwArray, String string3, int n) {
        return kup.aab((kbr)kbr2, (String)string, (String)string2, (kuy)kuy2, (kuw[])kuwArray, (String)string3, (int)n).baht;
    }

    public kup(kbr kbr2, String string, SFPoint sFPoint, kuy kuy2, String string2, String string3, kuw[] kuwArray, String string4, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2, int n) {
        this(kbr2, string, sFPoint, kuy2, kup.aab(kbr2, string2, string3, kuy2, kuwArray, string4, n), string2, string3, null, kuwArray, string4, bl, object, kuw2, kuw3, ndk2);
    }

    public kup(kbr kbr2, String string, SFPoint sFPoint, kuy kuy2, String string2, String string3, rds[] rdsArray, kuw[] kuwArray, String string4, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2, int n) {
        this(kbr2, string, sFPoint, kuy2, kup.aab(kbr2, string2, string3, kuy2, kuwArray, string4, n), string2, string3, rdsArray, kuwArray, string4, bl, object, kuw2, kuw3, ndk2);
    }

    private kup(kbr kbr2, String string, SFPoint sFPoint, kuy kuy2, kux kux2, String string2, String string3, rds[] rdsArray, kuw[] kuwArray, String string4, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2) {
        super(kbr2, string, sFPoint, kux2.baht, kuy2.baic);
        SFComponentText sFComponentText;
        assert (kuwArray != null);
        this.bagp = string4;
        this.clry = rdsArray;
        this.bagq = kuy2;
        this.bagl = kuwArray;
        this.bagn = kuw2;
        this.bago = kuw3;
        this.bagu = ndk2;
        this.bagt = object;
        this.bagr = bl;
        if (kux2.bahu.W != 0) {
            sFComponentText = new SFComponentText(kbr2, null, kux2.bahu.getLocation(), kux2.bahu.getSize(), this.bagq.baif, string2);
            this.aal(sFComponentText);
        }
        if (kux2.bahv.W != 0) {
            if (this.clry == null) {
                sFComponentText = new SFComponentText(kbr2, null, kux2.bahv.getLocation(), kux2.bahv.getSize(), this.bagq.baig, string3);
                this.aal(sFComponentText);
            } else {
                int n = kux2.bahv.getLocation().X;
                int n2 = kux2.bahv.getSize().W;
                int n3 = kux2.bahv.getLocation().Y;
                for (int i = 0; i < this.clry.length; ++i) {
                    rds rds2 = this.clry[i];
                    int n4 = kbr2.aaa(rds2.bapv.bapz, rds2.clrz, true, n2, true);
                    SFComponentText sFComponentText2 = new SFComponentText(kbr2, null, new SFPoint(n, n3), new SFSize(n2, n4), rds2.bapv, rds2.clrz);
                    this.aal(sFComponentText2);
                    n3 += n4;
                }
            }
        }
        if (this.bagp != null) {
            this.bags = new lez(kbr2, null, new SFPoint(kux2.baib.getLocation().X, kux2.baht.H - kux2.baib.H - 10), kux2.baib.getSize(), this.bagq.baih, this.bagp);
            this.bags.pti().aaa(true, this.bagy);
            this.bags.cat(false);
            this.aal(this.bags);
            this.bags.bgn(this.bagr);
        } else {
            this.bags = null;
        }
        this.bagm = new SFControlButton[this.bagl.length];
        for (int i = 0; i < this.bagl.length; ++i) {
            this.bagm[i] = new lfp(kbr2, null, new SFPoint(kux2.baia[i].getLocation().X, this.bags == null ? kux2.baht.H - kux2.baia[i].getSize().H - 10 : this.bags.ovo() - kux2.baia[i].H - 10), kux2.baia[i].getSize(), SFControlButton$Mode.Click, this.bagq.baid, this.bagl[i].bahr.fjh());
            this.bagm[i].pti().aaa(true, this.frp(i));
            this.bagm[i].cat(false);
            this.aal(this.bagm[i]);
            if (!this.bagl[i].clsa || this.bagp == null) continue;
            this.bagm[i].bga(!this.bagr);
        }
    }

    public final boolean poo() {
        return this.bahc;
    }

    public final Object pop() {
        return this.bagt;
    }

    public final kuw poq() {
        return this.bahd;
    }

    public final void por() {
        assert (this.Initialized);
        this.aaa(this.bagn);
    }

    public final void pos() {
        assert (this.Initialized);
        this.aaa(this.bago);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    protected final kdw pot() {
        return (kdw)this.ovj();
    }

    private static kux aab(kbr kbr2, String string, String string2, kuy kuy2, kuw[] kuwArray, String string3, int n) {
        SFRectangle sFRectangle;
        SFRectangle sFRectangle2;
        int n2;
        int n3;
        SFSize sFSize;
        int n4 = kuy2.baid.pvo().H;
        int n5 = kuy2.baid.pvo().W / 2;
        SFSize sFSize2 = string == null ? SFSize.btwg : kbr2.aab(kuy2.baif.bapz, string);
        SFSize sFSize3 = sFSize = string2 == null ? SFSize.btwg : kbr2.aab(kuy2.baig.bapz, string2);
        if (sFSize2.W > n) {
            n3 = kbr2.aaa(kuy2.baif.bapz, string, true, n, true);
            sFSize2 = new SFSize(n, n3);
        }
        if (sFSize.W > n) {
            n3 = kbr2.aaa(kuy2.baig.bapz, string2, true, n, true);
            sFSize = new SFSize(n, n3);
        }
        n3 = 0;
        int n6 = kuy2.baie.H;
        int[] nArray = new int[kuwArray.length];
        for (int i = 0; i < kuwArray.length; ++i) {
            if (i > 0) {
                n3 += n5;
            }
            SFSize sFSize4 = kbr2.aaa(kuy2.baid.bbug.bapz, kuwArray[i].bahr.fjh());
            SFSize sFSize5 = kuy2.baid.aaq(sFSize4);
            nArray[i] = Math.max(kuy2.baie.W, sFSize5.W);
            n3 += nArray[i];
            n6 = Math.max(n6, sFSize5.H);
        }
        SFSize sFSize6 = null;
        if (string3 != null) {
            sFSize6 = lez.aaa(kbr2, kuy2.baih, string3);
        }
        if (n3 > (n2 = Math.max(sFSize2.W, sFSize.W))) {
            n2 = n3;
        }
        if (sFSize6 != null && sFSize6.W > n2) {
            n2 = sFSize6.W;
        }
        int n7 = n5;
        int n8 = 10;
        if (sFSize2.W == 0) {
            sFRectangle2 = new SFRectangle();
        } else {
            sFRectangle2 = new SFRectangle(n7, n8, n2, sFSize2.H);
            n8 += sFSize2.H;
            n8 += 15;
        }
        if (sFSize.W == 0) {
            sFRectangle = new SFRectangle();
            n8 += 15;
        } else {
            sFRectangle = new SFRectangle(n7, n8, n2, sFSize.H);
            n8 += sFSize.H;
            n8 += 15;
        }
        n7 = n5 + (n2 - n3) / 2;
        SFRectangle[] sFRectangleArray = new SFRectangle[kuwArray.length];
        for (int i = 0; i < kuwArray.length; ++i) {
            if (i > 0) {
                n7 += n5;
            }
            sFRectangleArray[i] = new SFRectangle(n7, n8, nArray[i], n6);
            n7 += nArray[i];
        }
        n8 += n6;
        SFRectangle sFRectangle3 = null;
        if (sFSize6 != null) {
            n7 = n5 + (n2 - sFSize6.W) / 2;
            sFRectangle3 = new SFRectangle(n7, n8, sFSize6);
            n8 += sFSize6.H;
            n8 += n4;
        }
        SFSize sFSize7 = new SFSize(n5 + n2 + n5, n8);
        return new kux(sFSize7, sFRectangle2, sFRectangle, n4, sFSize, sFSize6, n5, sFRectangleArray, sFRectangle3);
    }

    void aaa(kuw kuw2) {
        for (int i = 0; i < this.bagl.length; ++i) {
            if (this.bagl[i] != kuw2 || this.bagm[i] == null || !this.bagm[i].pjr()) continue;
            return;
        }
        this.bahd = kuw2;
        this.bagu.observeEvent();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.cwzr, 13, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.cwzr, 13, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.cwzr, 27, SFKeyModifier.SetOfNone);
    }
}

