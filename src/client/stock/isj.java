// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class isj
extends kpb {
    private static final int cudz = 18;
    private static final int cuea = 8;
    public static final float cueb = 0.75f;
    public static final float cuec = 2.5f;
    private List cued;
    private ism cuee;
    private int cuef;
    private SFSize arfi;
    private float Scale = 1.0f;
    private boolean cueg;
    private boolean cueh;
    private final List atpa = new ArrayList();
    final ndk arun;
    private boolean Initialized;
    private final ndn aruo = new isk(this);
    private int cuei;
    private int cuej = -1;

    public isj(kbr kbr2, String string, SFPoint sFPoint, ism ism2, int n, List list, ndk ndk2) {
        super(kbr2, string, sFPoint, SFSize.btwg, ism2.aruu);
        this.arun = ndk2;
        this.aaa(list, ism2, n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void aaa(List list, ism ism2, int n) {
        this.cued = list;
        this.cuee = ism2;
        this.cuef = n;
        this.cueh = true;
        try {
            this.aab(list, ism2, n);
        }
        finally {
            this.cueh = false;
        }
    }

    public final void bzl(boolean bl) {
        this.cueg = bl;
    }

    public final SFSize ygz() {
        return this.arfi != null ? this.arfi : this.ovl();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (!this.cueg || this.cueh || this.arfi == null || this.cued == null || this.arfi.W <= 0 || this.arfi.H <= 0) {
            return;
        }
        float f = Math.min((float)this.ovt() / (float)this.arfi.W, (float)this.ovu() / (float)this.arfi.H);
        if (Math.abs((f = Math.max(0.75f, Math.min(2.5f, f))) - this.Scale) < 0.01f && this.ovt() == this.cuej) {
            return;
        }
        this.Scale = f;
        this.cueh = true;
        try {
            this.aab(this.cued, this.cuee, this.cuef);
        }
        finally {
            this.cueh = false;
        }
    }

    private int fnv(int n) {
        return Math.round((float)n * this.Scale);
    }

    private void aab(List list, ism ism2, int n) {
        Object object3;
        int n2;
        Object object2;
        for (lfp lfp2 : this.atpa) {
            if (lfp2.ovj() != this) continue;
            if (lfp2.ouu()) {
                lfp2.ous();
                continue;
            }
            this.aaa((SFComponent)lfp2, false);
        }
        this.atpa.clear();
        int n3 = this.fnv(18);
        int n4 = this.fnv(8);
        kwy kwy2 = ism2.aruv.bbug;
        if (this.Scale != 1.0f && kwy2 instanceof kxa) {
            object2 = (kxa)kwy2;
            kbp kbp2 = ((kxa)object2).bapz;
            kwy2 = new kxa(new kbp(kbp2.axka, Math.max(6, Math.round((float)kbp2.axkb * this.Scale)), kbp2.axkc, kbp2.axkd), ((kxa)object2).baqa, ((kxa)object2).baqd, ((kxa)object2).baqe);
        }
        object2 = new lfq(ism2.aruv.bbuf, kwy2, this.fnv(ism2.aruv.bbuh), this.fnv(ism2.aruv.bbui), this.fnv(ism2.aruv.bbuj), this.fnv(ism2.aruv.bbuk), ism2.aruv.bbul);
        int n5 = list.size();
        String[] stringArray = new String[n5];
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            stringArray[n2] = ((isl)list.get((int)n2)).arus.fjh();
        }
        n2 = 0;
        int n6 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            SFSize sFSize = this.axfv.aaa(((lfq)object2).bbug.bapz, stringArray[i]);
            if (sFSize.H > n6) {
                n6 = sFSize.H;
            }
            if (sFSize.W <= n2) continue;
            n2 = sFSize.W;
        }
        SFSize sFSize = new SFSize((int)((float)n2 * ism2.aruy), n6);
        boolean bl = false;
        for (Object object3 : list) {
            bl |= ((isl)object3).cuek != null;
        }
        Object object4 = !bl ? object2 : new lfq(((lfq)object2).bbuf, ((lfq)object2).bbug, ((lfq)object2).bbuh + n3 + n4, ((lfq)object2).bbui, ((lfq)object2).bbuj, ((lfq)object2).bbuk, ((lfq)object2).bbul);
        object3 = ((lfq)object4).aaq(sFSize);
        int n7 = Math.max(this.fnv(n), ((SFSize)object3).W + this.fnv(ism2.aruw.W) * 2);
        int n8 = (n7 - ((SFSize)object3).W) / 2;
        this.cuei = n7;
        this.cuej = this.ovt();
        int n9 = n8 + (this.arfi != null ? Math.max(0, (this.ovt() - n7) / 2) : 0);
        int n10 = this.fnv(ism2.aruw.H);
        for (int i = 0; i < n5; ++i) {
            if (i > 0) {
                n10 += this.fnv(ism2.arux);
            }
            lfp lfp3 = new lfp(this.axfv, null, new SFPoint(n9, n10), (SFSize)object3, SFControlButton$Mode.Click, (lfq)object4, stringArray[i]);
            this.aal(lfp3);
            this.atpa.add(lfp3);
            if (((isl)list.get((int)i)).cuek != null) {
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(((lfq)object2).bbuh, (((SFSize)object3).H - n3) / 2), new SFSize(n3, n3), ((isl)list.get((int)i)).cuek);
                lfp3.aal(kvo2);
            }
            if (((isl)list.get((int)i)).arur != null) {
                lfp3.pti().aaa(true, ((isl)list.get((int)i)).arur);
            } else {
                lfp3.bga(true);
            }
            n10 += ((SFSize)object3).H;
        }
        n10 += this.fnv(ism2.aruw.H);
        if (this.arfi == null) {
            this.arfi = new SFSize(n7, n10);
            this.ahm(n7, n10);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aruo, 27, SFKeyModifier.SetOfNone);
    }
}

