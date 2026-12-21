// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class itk
extends kay
implements itj {
    public static final nkh arzq = new nkh(452, 361, "gui/vendor/vendor_background_item.dds");
    private final kvo arzr;
    private int arxb;
    private int arzs;
    private int arxc;
    private int arxd;
    int arxe;
    private final boolean arzt;
    ldl arxi;
    private final SFGuiDarkfall arzu;
    private final itq arzv;
    private int arxk;
    int arxl;
    private ArrayList arxm;
    private final ndk arzw;
    private final ndk arzx;
    private final ndk arzy;
    private final ndk arzz;
    private final ndk asaa;

    public itk(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, boolean bl, itq itq2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.arxb = itg.arza.btxx.H - 4;
        this.arzs = itg.arza.btxx.W;
        this.arxc = 2;
        this.arxd = 0;
        this.arxe = this.arxb + this.arxc + this.arxd;
        this.arxk = -1;
        this.arxl = 0;
        this.arxm = ner.rzj();
        this.arzw = new itl(this);
        this.arzx = new itm(this);
        this.arzy = new itn(this);
        this.arzz = new ito(this);
        this.asaa = new itp(this);
        this.arzu = sFGuiDarkfall;
        this.arzt = bl;
        this.arzv = itq2;
        this.arzr = new kvo((kbr)this.arzu, "Background", SFPoint.ZERO, itk.arzq.btxx, arzq);
        this.aal(this.arzr);
        int n = this.arzu.awzw.bbnh.btyc.aaf(SFDimension.HORIZONTAL);
        this.arxi = new ldl(this.arzu, null, SFPoint.ZERO, SFSize.btwg, this.arzu.awzw, SFDimension.VERTICAL, this.arzw, this.arzx, this.asaa, this.arzz, this.arzy);
        this.arxi.aaj(sFSize.W - n, 0, n, sFSize.H);
        this.aal(this.arxi);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.arxi.aaj(this.ovt() - this.arxi.ovt(), 0, this.arxi.ovt(), this.ovu());
        this.czp(this.arxl);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.czp(0);
    }

    @Override
    public boolean cww(int n) {
        if (super.cww(n)) {
            return true;
        }
        this.czp(this.arxl + this.arxe * -n);
        return true;
    }

    public void czr(int n) {
        if (n == this.arxm.size()) {
            return;
        }
        while (n < this.arxm.size()) {
            int n2 = this.arxm.size() - 1;
            ((itg)this.arxm.get(n2)).ous();
            this.arxm.remove(n2);
        }
        while (n > this.arxm.size()) {
            itg itg2 = new itg(this.arzu, "Button " + this.arxm.size(), SFPoint.ZERO, SFSize.btwg, this, this.arzt);
            this.arxm.add(itg2);
            this.aal(itg2);
        }
        this.czq(this.arxk);
        this.czp(this.arxl);
    }

    public void agr(int n, int n2) {
        if (n < 0 || n >= this.arxm.size()) {
            return;
        }
        ((itg)this.arxm.get(n)).czt(n2);
    }

    public void ags(int n, int n2) {
        if (n < 0 || n >= this.arxm.size()) {
            return;
        }
        ((itg)this.arxm.get(n)).akx(n2);
    }

    public void czu(int n) {
        ((itg)this.arxm.get(n)).aag((duf)null);
        this.nlh();
    }

    public void aah(duf duf2) {
        ((itg)this.arxm.get(duf2.jok().zhj)).aag(duf2);
        this.nlh();
    }

    private int aab(itg itg2) {
        return this.arxm.indexOf(itg2);
    }

    int nle() {
        if (this.arzt) {
            return this.arxm.size();
        }
        int n = 0;
        for (int i = 0; i < this.arxm.size(); ++i) {
            if (((itg)this.arxm.get(i)).nln() == null) continue;
            ++n;
        }
        return n;
    }

    void czp(int n) {
        int n2;
        int n3 = this.nle() * this.arxe;
        if (n > n3 - (n2 = this.ovu())) {
            n = n3 - n2;
        }
        if (n < 0) {
            n = 0;
        }
        this.arxl = n;
        this.nlh();
    }

    private void nlh() {
        int n = this.arxc;
        boolean bl = false;
        for (int i = 0; i < this.arxm.size(); ++i) {
            itg itg2 = (itg)this.arxm.get(i);
            int n2 = n;
            int n3 = (this.ovt() - this.arxi.ovt() - this.arzs) / 2;
            int n4 = this.arzs;
            int n5 = this.arxb;
            itg2.aaj(n3, n2 -= this.arxl, n4, n5);
            boolean bl2 = false;
            if (!this.arzt) {
                if (itg2.nln() == null) {
                    bl2 = true;
                } else if (itg2.nlo() <= 0) {
                    bl2 = true;
                }
            }
            bl = bl || itg2.ovr() != bl2;
            itg2.bew(bl2);
            if (bl2) continue;
            n += this.arxe;
        }
        this.arxi.aip(n, this.arxl);
        if (bl) {
            this.czp(0);
        }
    }

    void czq(int n) {
        if (n >= this.arxm.size()) {
            n = -1;
        } else if (n < 0) {
            n = -1;
        }
        if (n == this.arxk) {
            return;
        }
        for (int i = 0; i < this.arxm.size(); ++i) {
            ((itg)this.arxm.get(i)).bcs(n == i);
        }
        this.arxk = n;
    }

    public void abd(int n, boolean bl) {
        if (n >= 0 && n < this.arxm.size()) {
            ((itg)this.arxm.get(n)).bct(bl);
        }
    }

    public boolean czv(int n) {
        if (n >= 0 && n < this.arxm.size()) {
            return ((itg)this.arxm.get(n)).nlp();
        }
        return false;
    }

    public void agt(int n, int n2) {
        if (n >= 0 && n < this.arxm.size()) {
            ((itg)this.arxm.get(n)).akx(n2);
        }
    }

    public int czw(int n) {
        if (n >= 0 && n < this.arxm.size()) {
            return ((itg)this.arxm.get(n)).nlq();
        }
        return 0;
    }

    @Override
    public void aaa(SFGUID sFGUID, itg itg2) {
        int n = this.aab(itg2);
        if (n < 0) {
            assert (false);
            return;
        }
        this.arzv.abb(this.aab(itg2), sFGUID);
    }

    @Override
    public void aaa(duf duf2, int n) {
        this.arzv.aaa(duf2, n);
    }

    @Override
    public void aab(duf duf2, boolean bl) {
        this.arzv.aaa(duf2, bl);
    }

    @Override
    public void aad(duf duf2, int n) {
        this.arzv.aab(duf2, n);
    }

    @Override
    public void aae(duf duf2) {
        this.arzv.aae(duf2);
    }

    @Override
    public void aac(duf duf2, int n) {
        this.arzv.aac(duf2, n);
    }

    @Override
    public void aaa(itg itg2) {
    }
}

