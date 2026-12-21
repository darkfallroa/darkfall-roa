// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class aua
extends cgf {
    private final aiq gpo;
    private SFRaceAlliance fxw = SFRaceAlliance.UNKNOWN;

    public aua(aiq aiq2) {
        this.gpo = aiq2;
    }

    public void bce() {
        if (!this.gpo.isLawful()) {
            return;
        }
        if (this.fxw == SFRaceAlliance.UNKNOWN) {
            return;
        }
        if (this.gpo.awu()) {
            this.bzo();
        } else {
            this.bzp();
        }
    }

    private void bzo() {
        gna gna2 = (gna)this.MessageDelegator.aap(30977, this.GUID, (SFGUID)net.bpaw.get((Object)this.fxw));
        gna2.dcl = this.gpo.axt();
        gna2.dbz = this.gpo.getGUID();
        gna2.ljs = this.gpo.awb();
        this.MessageDelegator.abd(gna2);
    }

    private void bzp() {
        gnb gnb2 = (gnb)this.MessageDelegator.aap(30978, this.GUID, (SFGUID)net.bpaw.get((Object)this.fxw));
        gnb2.dbz = this.gpo.getGUID();
        this.MessageDelegator.abd(gnb2);
    }

    public void bzq() {
        if (this.fxw == SFRaceAlliance.UNKNOWN) {
            return;
        }
        boolean bl = this.gpo.isLawful();
        if (bl) {
            this.aaa(this.fxw);
        } else {
            this.aab(this.fxw);
        }
    }

    private void bzr() {
        SFRaceAlliance sFRaceAlliance = this.fxw;
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromRaceType(this.gpo.axu());
        if (sFRaceAlliance == sFRaceAlliance2) {
            return;
        }
        this.fxw = sFRaceAlliance2;
        this.bzs();
        this.gpo.bbd();
        if (!this.gpo.isLawful()) {
            return;
        }
        if (sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            this.aab(sFRaceAlliance);
        }
        if (sFRaceAlliance2 != SFRaceAlliance.UNKNOWN) {
            this.aaa(sFRaceAlliance2);
        }
    }

    public void bzs() {
        if (this.gpo.axp() == null) {
            return;
        }
        this.gpo.axp().aam(11136, this.fxw.ordinal());
    }

    private void aaa(SFRaceAlliance sFRaceAlliance) {
        gnc gnc2 = (gnc)this.MessageDelegator.aap(30979, this.GUID, (SFGUID)net.bpaw.get((Object)sFRaceAlliance));
        gnc2.dcl = this.gpo.axt();
        gnc2.dbz = this.gpo.getGUID();
        gnc2.afxl = this.gpo.awu();
        gnc2.ljs = this.gpo.awb();
        this.MessageDelegator.abd(gnc2);
    }

    private void aab(SFRaceAlliance sFRaceAlliance) {
        gnd gnd2 = (gnd)this.MessageDelegator.aap(30980, this.GUID, (SFGUID)net.bpaw.get((Object)sFRaceAlliance));
        gnd2.dbz = this.gpo.getGUID();
        gnd2.afxl = this.gpo.awu();
        this.MessageDelegator.abd(gnd2);
    }

    public void bzt() {
        this.bzr();
    }

    public SFRaceAlliance bbc() {
        if (this.gpo.axp() != null) {
            return SFRaceAlliance.getRaceAllianceFromOrdinal(this.gpo.axp().adj(11136));
        }
        return this.fxw;
    }
}

