// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentTextScroller$VerticalOrdering;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentTextScroller
extends kay {
    private final ndk asuh = new izb(this);
    private final SFGuiDarkfall asui;
    private SFComponentTextScroller$VerticalOrdering asuj = SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP;
    private final List asuk = ner.rzj();
    private final List asul = ner.rzj();
    private final izd asum;
    private boolean asun;
    private float asuo = 0.5f;
    private float asup = 0.6f;
    private int tog = 300;
    private int asuq = 5;
    private int asur = 1000;
    private int asus = 5000;
    private int asut = 250;
    private int asuu = 250;
    private int asuv = 2;
    private int asuw = 10;
    private boolean asux = false;

    public SFComponentTextScroller(SFGuiDarkfall sFGuiDarkfall, String string, izd izd2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, SFSize.btwg);
        this.asum = izd2;
        this.asui = sFGuiDarkfall;
        this.asui.mfz().bcal.rym().aaa(true, this.asuh);
        this.nqb();
    }

    public void bdg(boolean bl) {
        if (this.asux != bl) {
            this.asux = bl;
            this.nqb();
        }
    }

    @Override
    public void cne() {
        this.asui.mfz().bcal.rym().aaa(false, this.asuh);
        super.cne();
    }

    private void nqb() {
        this.asun = true;
    }

    private boolean aaa(izc izc2) {
        if (izc2.apnx == null || izc2.apnx.almc == null) {
            return false;
        }
        for (hkb hkb2 : izc2.apnx.almc) {
            if (hkb2.alkw == null || hkb2.alkw.Y <= 0) continue;
            return true;
        }
        return false;
    }

    private void moy() {
        block11: {
            int n;
            block10: {
                int n2 = this.asui.anux.ovw().W;
                int n3 = this.asui.anux.ovw().H;
                if (n2 < 10 || n3 < 10) {
                    return;
                }
                this.asun = false;
                n = 0;
                for (izc izc2 : this.asul) {
                    izc2.apnx.afy(this.tog, this.tog / 2);
                    n += izc2.apnx.lzt();
                }
                int n4 = n3 - n;
                assert (n4 > 0);
                int n5 = (int)(this.asup * (float)n4);
                int n6 = n2 - this.tog;
                if (n6 <= 0) {
                    n6 = 1;
                }
                int n7 = (int)(this.asuo * (float)n6);
                this.aaj(n7, n5, this.tog, n);
                if (this.asuj != SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM) break block10;
                int n8 = 0;
                for (izc izc3 : this.asul) {
                    int n9 = 0;
                    int n10 = this.tog;
                    if (this.asux && !this.aaa(izc3)) {
                        n10 = izc3.apnx.lzs();
                        if (n10 > this.tog) {
                            n10 = this.tog;
                        }
                        n9 = (this.tog - n10) / 2;
                    }
                    izc3.apkh.aaj(n9, n8, n10, izc3.apnx.lzt());
                    izc3.Y = n8;
                    n8 += izc3.apnx.lzt();
                }
                break block11;
            }
            if (this.asuj != SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP) break block11;
            int n11 = 0;
            for (izc izc4 : this.asul) {
                int n12 = 0;
                int n13 = this.tog;
                if (this.asux && !this.aaa(izc4)) {
                    n13 = izc4.apnx.lzs();
                    if (n13 > this.tog) {
                        n13 = this.tog;
                    }
                    n12 = (this.tog - n13) / 2;
                }
                izc4.apkh.aaj(n12, n - n11 - izc4.apnx.lzt(), n13, izc4.apnx.lzt());
                izc4.Y = n11;
                n11 += izc4.apnx.lzt();
            }
        }
    }

    public void bbn(String string) {
        izc izc2 = new izc(this);
        izc2.apnx = new hkc(this.asui.anur.anyk, "", this.asum.asve.bapz, this.asum.asve.baqa, false, 0L);
        izc2.apnx.aah(string, this.tog, this.tog / 2);
        this.asuk.add(izc2);
        this.nqb();
    }

    private void aab(izc izc2) {
        assert (izc2.apkh == null);
        izc2.apkh = new icc(this.asui, "OnScreen Text", SFPoint.ZERO, SFSize.btwg, izc2.apnx, true);
        izc2.asvb = System.currentTimeMillis();
        izc2.asvd = 1;
        izc2.asvc = 0;
        this.aal(izc2.apkh);
        izc2.apkh.abd(new SFColorRGBA(0.0f, 0.0f, 0.0f, (float)izc2.asvc / 255.0f));
    }

    private void aac(izc izc2) {
        assert (izc2.apkh != null);
        assert (izc2.asvb == 0L);
        izc2.asvb = System.currentTimeMillis();
        izc2.asvd = -1;
        izc2.asvc = 255;
        izc2.apkh.abd(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)izc2.asvc / 256.0f));
    }

    private void aad(izc izc2) {
        if (izc2.apkh == null) {
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = l - izc2.asvb;
        float f = (float)l2 / (float)(izc2.asvd > 0 ? this.asut : this.asuu);
        int n = (int)(f * 255.0f);
        if (n >= 255) {
            n = 255;
            if (izc2.asvd < 0) {
                izc2.apkh.ous();
                izc2.apkh = null;
            } else {
                izc2.asva = l;
                izc2.asvd = 0;
                izc2.asvb = 0L;
                izc2.asvc = n;
                izc2.apkh.abd(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)izc2.asvc / 256.0f));
            }
        } else {
            if (izc2.asvd < 0) {
                n = 255 - n;
            }
            if (n != izc2.asvc) {
                izc2.asvc = n;
                izc2.apkh.abd(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)izc2.asvc / 256.0f));
            }
        }
    }

    private void aae(izc izc2) {
        if (izc2.apkh != null) {
            izc2.apkh.ous();
            izc2.apkh = null;
        }
    }

    private int nqc() {
        int n = this.asuk.size();
        if (n <= this.asuv) {
            return this.asus;
        }
        if (n >= this.asuw) {
            return this.asur;
        }
        int n2 = this.asus - this.asur;
        int n3 = this.asuw - this.asuv;
        int n4 = n - this.asuv;
        return this.asus - n4 * n2 / n3;
    }

    public void tick() {
        long l = System.currentTimeMillis();
        if (this.asun) {
            this.moy();
        }
        boolean bl = false;
        boolean bl2 = false;
        for (izc izc2 : this.asul) {
            if (izc2.asvd > 0) {
                bl = true;
            } else if (izc2.asvd < 0) {
                bl2 = true;
            }
            if (izc2.asvb != 0L) {
                this.aad(izc2);
                continue;
            }
            if (l - izc2.asva <= (long)this.nqc() || bl2) continue;
            this.aac(izc2);
        }
        while (!this.asul.isEmpty() && ((izc)this.asul.get((int)0)).apkh == null) {
            this.asul.remove(0);
            this.nqb();
        }
        int n = 0;
        if (!this.asul.isEmpty()) {
            n = ((izc)this.asul.get((int)(this.asul.size() - 1))).Y + ((izc)this.asul.get((int)(this.asul.size() - 1))).apnx.lzt();
        }
        while (!bl && !this.asuk.isEmpty() && this.asul.size() < this.asuq) {
            izc izc2;
            izc2 = (izc)this.asuk.get(0);
            izc2.apnx.afy(this.tog, this.tog / 2);
            this.aab(izc2);
            bl = true;
            this.asuk.remove(0);
            this.asul.add(izc2);
            this.nqb();
        }
    }

    public SFComponentTextScroller$VerticalOrdering nqd() {
        return this.asuj;
    }

    public void aaa(SFComponentTextScroller$VerticalOrdering sFComponentTextScroller$VerticalOrdering) {
        if (sFComponentTextScroller$VerticalOrdering != this.asuj) {
            this.asuj = sFComponentTextScroller$VerticalOrdering;
            this.nqb();
        }
    }

    public float nqe() {
        return this.asuo;
    }

    public void atf(float f) {
        if (!nhd.aay(f, this.asuo, 0.005f)) {
            this.asuo = f;
            this.nqb();
        }
    }

    public float nqf() {
        return this.asup;
    }

    public void atg(float f) {
        if (!nhd.aay(f, this.asup, 0.005f)) {
            this.asup = f;
            this.nqb();
        }
    }

    public int nqg() {
        return this.tog;
    }

    public void daj(int n) {
        if (n != this.tog) {
            this.tog = n;
            this.nqb();
        }
    }

    public int nqh() {
        return this.asuq;
    }

    public void dak(int n) {
        if (this.asuq != n) {
            this.asuq = n;
            this.nqb();
        }
    }

    public int nqi() {
        return this.asur;
    }

    public void dal(int n) {
        this.asur = n;
    }

    public int nqj() {
        return this.asus;
    }

    public void dam(int n) {
        this.asus = n;
    }

    public int nqk() {
        return this.asut;
    }

    public void dan(int n) {
        this.asut = n;
    }

    public int nql() {
        return this.asuu;
    }

    public void dao(int n) {
        this.asuu = n;
    }

    public int nqm() {
        return this.asuv;
    }

    public void dap(int n) {
        this.asuv = n;
    }

    public int nqn() {
        return this.asuw;
    }

    public void daq(int n) {
        this.asuw = n;
    }
}

