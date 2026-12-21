// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bvk
extends cgf
implements cgi {
    private final bvt nes;
    private List net = ner.rzj();

    public bvk(bvt bvt2) {
        this.nes = bvt2;
    }

    public void aad(String string, SFGUID sFGUID) {
        for (cxa cxa2 : this.net) {
            cxa2.aos(string);
        }
    }

    public void faf() {
        if (!this.nes.fce().fau()) {
            return;
        }
        List list = this.nes.fce().fav();
        assert (!list.isEmpty());
        for (bvl bvl2 : list) {
            gsq gsq2 = (gsq)this.MessageDelegator.aap(25089, this.getGUID(), net.bpay);
            gsq2.cto(bvl2.fal());
            gsq2.ahl(bvl2.fam());
            gsq2.acd(bvl2.fan());
            gsq2.ayu(true);
            gsq2.bit(this.getGUID());
            this.MessageDelegator.abd(gsq2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25090: {
                this.aaa((gsr)sFMessageBase);
            }
        }
    }

    private void aaa(gsr gsr2) {
        assert (gsr2.lnq() != null);
        cxa cxa2 = gsr2.lnq();
        cxa2.aab(this);
        cxa2.gxe();
        this.MessageDelegator.aaa(cxa2);
        this.net.add(cxa2);
        if (this.nes.fcj() != null && this.nes.fci() != null) {
            cxa2.aos(this.nes.fci());
        }
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        if (!(cgf2 instanceof cxa)) {
            return false;
        }
        switch (sFMessageBase.kor()) {
            case 25092: {
                this.aaa((gsu)sFMessageBase, (cxa)cgf2);
                return true;
            }
        }
        return false;
    }

    private void aaa(gsu gsu2, cxa cxa2) {
        gsv gsv2 = (gsv)this.MessageDelegator.aap(25093, cxa2.getGUID(), gsu2.aej());
        this.MessageDelegator.aab(gsu2, gsv2);
        gsv2.esz = this.nes.fcj();
        gsv2.fjk = this.nes.fci();
        this.MessageDelegator.abd(gsv2);
    }
}

