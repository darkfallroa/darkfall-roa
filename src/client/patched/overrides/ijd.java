// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFCraftingQuestIndicator;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ijd
extends ixk {
    final jok aqmq;
    private boolean Initialized;
    private int ctmz = -1;
    private int ctna = -1;
    private int ctnb = -1;
    private sfi ctnc;
    private sfi ctnd;
    private sfi ctne;

    public ijd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jok jok2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axco, false, false);
        this.aqmq = jok2;
        int n = -1;
        if (this.aqmq.ojy() != null) {
            super.aaa((kag)new ije(this));
        }
        if (this.aqmq.ojz() != null) {
            super.aaa((kag)new ijg(this));
        }
        if (this.aqmq.okd() != null) {
            super.aaa((kag)new ijh(this));
        }
        if (this.aqmq.oke() != null) {
            n = this.banq.pqi();
            super.aaa((kag)new iji(this));
        }
        if (this.aqmq.oka() != null) {
            super.aaa((kag)new ijj(this));
        }
        if (this.aqmq.okb() != null) {
            this.ctmz = this.banq.pqi();
            super.aaa((kag)new ijk(this));
            this.ctna = this.banq.pqi();
            super.aaa((kag)new ijl(this));
            this.ctnb = this.banq.pqi();
            super.aaa((kag)new ijm(this));
        }
        if (this.aqmq.okc() != null) {
            super.aaa((kag)new ijn(this));
        }
        if (this.aqmq.ylo() != null && !this.aqmq.ylp()) {
            super.aaa((kag)new ijf(this));
        }
        if (this.aqmq.yln() != null) {
            super.aaa((kag)new qxb(this));
        }
        if (this.aqmq.vuz() != null) {
            super.aaa((kag)new rzp(this));
        }
        if (this.aqmq.okj() != null) {
            super.aaa((kag)new rzq(this));
        }
        if (n >= 0) {
            this.banq.abp(n, false);
        } else if (this.banq.pqi() > 0) {
            this.banq.abp(0, false);
        }
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.ctnc = this.foh(this.ctmz);
        this.ctnd = this.foh(this.ctna);
        this.ctne = this.foh(this.ctnb);
        this.xyc();
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.aaa(this.ctnc, this.ctmz, false);
        this.aaa(this.ctnd, this.ctna, false);
        this.aaa(this.ctne, this.ctnb, false);
        super.cne();
        this.Initialized = false;
    }

    public void xyc() {
        if (!this.Initialized) {
            return;
        }
        Set set = this.nax().xuf();
        this.aaa(this.ctnc, this.ctmz, SFCraftingQuestIndicator.aaa((int)SFSkillConstants.wdl, (Set)set));
        this.aaa(this.ctnd, this.ctna, SFCraftingQuestIndicator.aaa((int)SFSkillConstants.wap, (Set)set));
        this.aaa(this.ctne, this.ctnb, SFCraftingQuestIndicator.aaa((int)SFSkillConstants.wad, (Set)set));
    }

    private sfi foh(int n) {
        lfl lfl2 = this.banq.frt(n);
        return lfl2 == null ? null : new sfi(this.axfv, (lfp)lfl2, lfl2.bbtq.bbtw.bbug);
    }

    private void aaa(sfi sfi2, int n, boolean bl) {
        if (sfi2 == null) {
            return;
        }
        boolean bl2 = bl && !sfi2.isActive();
        sfi2.setActive(bl);
        if (bl2) {
            this.frs(n);
        }
    }

    protected final SFGuiDarkfall nax() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    private void bal(boolean bl) {
        nfe.bpc((boolean)bl);
    }
}

