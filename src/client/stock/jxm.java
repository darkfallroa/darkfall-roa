// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$SESSIONSTATE;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jxm
extends hpd {
    private final ndk awdf = new jxn(this);
    private final ndk awdg = new jxo(this);
    private final ndk awdh = new jxp(this);

    public jxm(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TERRITORYCONTROL", 12, null);
        this.bal(true);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = this.amlx.annr.ango;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angn, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.bqtu), new kec(this.awdf), new hvd(true), new hva(this.cxe(256)));
        iys iys2 = new iys(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.awdf);
        hus2.aaz(iys2);
        return hus2;
    }

    @Override
    protected void lxh() {
        this.bal(false);
        super.lxh();
    }

    void osi() {
        this.bay(false);
        SFManagerForTerritoryControl$SESSIONSTATE sFManagerForTerritoryControl$SESSIONSTATE = this.lyu().aogn.ooc();
        if (sFManagerForTerritoryControl$SESSIONSTATE != SFManagerForTerritoryControl$SESSIONSTATE.INACTIVE) {
            this.mfo();
        }
    }

    SFGuiManagerDarkfall lyu() {
        return this.amlx.mfz();
    }

    private void bal(boolean bl) {
        this.lyu().aogn.oob().aaa(bl, this.awdh);
        this.amlx.mgb().aaa(bl, this.awdg);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jxm jxm2) {
        return jxm2.amlx;
    }
}

