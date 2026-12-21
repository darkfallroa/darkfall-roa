// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbu
extends kay {
    private final List cufx;
    private nlg cufy;
    final /* synthetic */ sbs cufz;

    sbu(sbs sbs2, SFSize sFSize, rbz rbz2, int n, boolean bl) {
        boolean bl2;
        boolean bl3;
        int n2;
        String[] stringArray;
        int n3;
        int n4;
        this.cufz = sbs2;
        super(sbs2.cufk, null, SFPoint.ZERO, sFSize);
        this.cufx = new ArrayList();
        sbs2.aaa((kay)this, SFPoint.ZERO, sFSize);
        sbs2.aaa((kay)this, 0, 0, sFSize.W, sjj.cwcp);
        SFGuiDarkfall sFGuiDarkfall = sbs2.cufk;
        kbp kbp2 = sFGuiDarkfall.awtk.awix;
        kbp kbp3 = sFGuiDarkfall.awtk.awiz;
        kbp kbp4 = sFGuiDarkfall.awtk.awim;
        String string = nfb.cyhe.fjh();
        String string2 = sbs.fon(n);
        int n5 = sbs2.aae(kbp2, string);
        int n6 = sbs2.aae(kbp3, string2);
        List list = sbs2.aab(rbz2);
        int n7 = 0;
        int n8 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            n4 = (Integer)iterator.next();
            n3 = sbs2.aaa(rbz2, n4);
            n7 += Math.max(16, sbs2.aae(kbp4, sbs.fon(n3))) + 6;
            n8 += 24;
        }
        int n9 = sFSize.W - 8 - 12 - 8;
        n4 = n5 + 6 + n6 + 10;
        String string3 = null;
        kbp kbp5 = sFGuiDarkfall.awtk.awix;
        String[] stringArray2 = stringArray = n == 0 ? sbs2.aad(rbz2) : null;
        if (stringArray != null) {
            this.cufy = stringArray[2] != null ? nfb.cyhp : nfb.cyho;
            n2 = sbs2.aae(kbp5, stringArray[0]);
            int n10 = sbs2.aae(kbp5, stringArray[1]);
            int n11 = n5 + 6 + n6 + 8;
            bl3 = false;
            if (n11 + n2 + 10 + n8 <= n9) {
                n3 = 1;
                bl2 = true;
                string3 = stringArray[0];
            } else if (n11 + n2 <= n9) {
                n3 = 1;
                bl2 = false;
                string3 = stringArray[0];
            } else if (n11 + n10 <= n9) {
                n3 = 1;
                bl2 = false;
                string3 = stringArray[1];
            } else if (n6 + 8 + n2 <= n9) {
                n3 = 0;
                bl2 = false;
                string3 = stringArray[0];
            } else if (n6 + 8 + n10 <= n9) {
                n3 = 0;
                bl2 = false;
                string3 = stringArray[1];
            } else {
                n3 = 0;
                bl2 = false;
            }
        } else if (n4 + n7 <= n9) {
            n3 = 1;
            bl3 = true;
            bl2 = true;
        } else if (bl && n4 + n8 <= n9) {
            n3 = 1;
            bl3 = false;
            bl2 = true;
        } else if (n6 + 10 + n7 <= n9) {
            n3 = 0;
            bl3 = true;
            bl2 = true;
        } else if (bl && n6 + 10 + n8 <= n9) {
            n3 = 0;
            bl3 = false;
            bl2 = true;
        } else {
            n3 = n5 + 6 + n6 <= n9 ? 1 : 0;
            bl3 = false;
            bl2 = false;
        }
        n2 = 8;
        if (n3 != 0) {
            sbs2.aaa(this, n2, 1, n5 + 2, 29, kbp2, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT, string);
            n2 += n5 + 6;
        }
        sbs2.aaa(this, n2, 0, n6 + 2, 30, kbp3, n > 0 ? sjj.cwby : sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, string2);
        if (string3 != null) {
            sbs2.aaa(this, n2 + n6 + 8, 1, sbs2.aae(kbp5, string3) + 2, 29, kbp5, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, string3);
        }
        nkh nkh2 = sbs2.apuf ? sFGuiDarkfall.awtk.cwei : sFGuiDarkfall.awtk.cwef;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 8 - 12, 9), new SFSize(12, 12), nkh2);
        kvo2.abi(0.75f, 0.75f);
        this.aal(kvo2);
        if (!bl2) {
            return;
        }
        int n12 = sFSize.W - 8 - 12 - 4;
        for (int i = list.size() - 1; i >= 0; --i) {
            int n13 = (Integer)list.get(i);
            int n14 = sbs2.aaa(rbz2, n13);
            int n15 = bl3 ? Math.max(16, sbs2.aae(kbp4, sbs.fon(n14))) : 18;
            sbv sbv2 = new sbv(sbs2, n13, n14, new SFPoint(n12 -= n15, 0), new SFSize(n15, 30), bl3, kbp4);
            this.aal(sbv2);
            this.cufx.add(sbv2);
            n12 -= 6;
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.cufz.cufp = true;
        this.cufz.yhf();
    }

    @Override
    public void muh() {
        super.muh();
        this.cufz.cufp = false;
        this.cufz.yhf();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cufz.bzm(!this.cufz.apuf);
    }

    @Override
    public void lzu() {
        Object object2;
        super.lzu();
        for (Object object2 : this.cufx) {
            if (!((SFComponent)object2).own()) continue;
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = this.cufz.cufk;
        object2 = new ArrayList();
        object2.add(new kdu(sFGuiDarkfall.axbn, nfb.cleg.fjh()));
        String string = this.cufz.yhe();
        if (string.length() > 0) {
            object2.add(new kdu(sFGuiDarkfall.axba, string));
        }
        if (this.cufy != null) {
            object2.add(new kdu(sFGuiDarkfall.cfun, this.cufy.fjh()));
        }
        object2.add(new kdu(sFGuiDarkfall.axbq, (this.cufz.apuf ? nfb.cyhg : nfb.cyhf).fjh()));
        sFGuiDarkfall.aaa(null, (List)object2);
    }
}

