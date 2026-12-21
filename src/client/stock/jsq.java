// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jsq
extends hpd {
    private final ndk avum = new jsr(this);
    private final ndk avun = new jss(this);
    private final ndk avuo = new jst(this);
    private final ndk avup = new jsu(this);
    private final ndk avuq = new jsv(this);

    public jsq(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CITYBUILDING", 12, null);
        this.orh();
        this.bal(true);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.amlx.annr.ango;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angn, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.angq, this.amlx.annr.angp), new hvc(nfb.bqtt), new kec(this.avum), new hvd(true), new hva(this.cxe(256)));
        switch (this.amlx.mfz().aogm.ofv()) {
            case INACTIVE: {
                assert (false);
                break;
            }
            case CATEGORIES: {
                ide ide2 = new ide(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.avum);
                hus2.aaz(ide2);
                break;
            }
            case ITEMS: {
                idl idl2 = new idl(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.avum);
                hus2.aaz(idl2);
                break;
            }
            case MAINTENANCE: {
                assert (false) : "MAINTENANCE state should never reach onNewWindow() -- see updateCategoriesOpenState()";
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return hus2;
    }

    @Override
    protected void lxh() {
        this.bal(false);
        super.lxh();
    }

    void orh() {
        this.bay(false);
        SFManagerForCitybuilding$SESSIONSTATE sFManagerForCitybuilding$SESSIONSTATE = this.amlx.mfz().aogm.ofv();
        if (sFManagerForCitybuilding$SESSIONSTATE == SFManagerForCitybuilding$SESSIONSTATE.MAINTENANCE) {
            this.amlx.ccto.mfn();
            return;
        }
        if (sFManagerForCitybuilding$SESSIONSTATE != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            this.mfo();
        }
    }

    SFGuiManagerDarkfall lyu() {
        return this.amlx.mfz();
    }

    private void bal(boolean bl) {
        this.amlx.mgb().aaa(bl, this.avun);
        this.lyu().aogm.ofr().aaa(bl, this.avuq);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jsq jsq2) {
        return jsq2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jsq jsq2) {
        return jsq2.amlx;
    }
}

