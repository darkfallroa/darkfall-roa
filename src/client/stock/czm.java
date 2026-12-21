// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class czm
extends cgf
implements cgi {
    czz sws;
    private czj swt;
    private czj swu;
    private czj swv;
    private List sww;
    private Map swx = ner.rzk();
    private Map swy = ner.rzk();
    private static final int swz = 1;
    private static final int sxa = 10000;
    private static final int sxb = 500000;
    private static final int sxc = 1000000;
    private int sxd = 1000000;
    private int sxe = 1;
    private int sxf = 500000;
    private int sxg = 0;
    private int sxh = 0;
    private boolean dlx = true;

    public czm(czz czz2) {
        this.sws = czz2;
    }

    public boolean hvo() {
        return this.swx.size() == this.sww.size();
    }

    public void acn(List list) {
        this.sww = list;
        for (czr czr2 : this.sww) {
            assert (czr2.hww());
            int n = czr2.hwz();
            assert (n > 0);
            fig fig2 = (fig)this.MessageDelegator.aap(29441, this.getGUID(), net.bpaq);
            fig2.blt(this.sxe);
            fig2.Position = czr2.hxc();
            fig2.Rotation = czr2.hxd();
            fig2.ResourceType = czr2.hxb();
            fig2.afsg = true;
            fig2.afuh = this.getGUID();
            this.MessageDelegator.abd(fig2);
            this.swy.put(this.sxe, czr2);
            ++this.sxe;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    public czz hvp() {
        return this.sws;
    }

    public void aab(dae dae2) {
        for (csb csb2 : this.swx.values()) {
            csb2.aab(dae2);
        }
    }

    private void hvq() {
        for (csb csb2 : this.swx.values()) {
            csb2.cqz();
        }
        this.sws.gyp();
    }

    private void hvr() {
        this.sxg = 0;
        this.sxh = 0;
        for (csb csb2 : this.swx.values()) {
            csb2.cqy();
        }
    }

    public void bmh(int n) {
        this.sxg |= n;
    }

    public void bmi(int n) {
        this.sxg &= ~n;
    }

    public int hvs() {
        return this.sxg;
    }

    public void bmj(int n) {
        this.sxh |= n;
    }

    public void bmk(int n) {
        this.sxh &= ~n;
    }

    public int hvt() {
        return this.sxh;
    }

    public void apu(boolean bl) {
        this.dlx = bl;
        if (!this.dlx) {
            this.hvr();
        } else {
            this.hvq();
        }
    }

    public boolean ehz() {
        return this.dlx;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 29442: {
                this.aaa((fih)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        return false;
    }

    private void aaa(fih fih2) {
        czj czj2;
        if (fih2.swk == null || fih2.ahlm == null) {
            return;
        }
        czr czr2 = (czr)this.swy.remove(fih2.hqo());
        if (fih2.swk instanceof cse) {
            this.swu = new czj(czr2, this, czj.swh);
            this.swu.setGUID(this.MessageDelegator.kbu());
            czj2 = this.swu;
            this.MessageDelegator.aaa(this.swu);
        } else if (fih2.swk instanceof csf) {
            this.swv = new czj(czr2, this, czj.swi);
            this.swv.setGUID(this.MessageDelegator.kbu());
            czj2 = this.swv;
            this.MessageDelegator.aaa(this.swv);
        } else {
            this.swt = new czj(czr2, this, czj.swg);
            this.swt.setGUID(this.MessageDelegator.kbu());
            czj2 = this.swt;
            this.MessageDelegator.aaa(this.swt);
        }
        csb csb2 = fih2.swk;
        csb2.aaa(this);
        csb2.aaa(czr2);
        csb2.gxe();
        csb2.aaa(czj2);
        this.swx.put(csb2.getGUID(), csb2);
        this.MessageDelegator.aaa(csb2);
        czj2.aaa(csb2);
    }
}

