// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bms
extends cgf {
    private final evm laj;
    private final Set lak;
    private final List lal = new ArrayList();
    private erz[] lam = null;
    private int lan = 0;

    public bms(evm evm2, Set set2) {
        this.laj = evm2;
        this.lak = set2;
    }

    public void eck() {
        if (this.lak == null) {
            this.ecl();
            return;
        }
        this.lal.addAll(this.lak);
        if (this.lal.isEmpty()) {
            this.ecl();
            return;
        }
        this.lam = new erz[this.lal.size()];
        for (int i = 0; i < this.lal.size(); ++i) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)this.lal.get(i));
            ery2.blt(i);
            this.MessageDelegator.abd(ery2);
            ++this.lan;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(erz erz2) {
        --this.lan;
        int n = erz2.hqo();
        if (this.lam != null && n >= 0 && n < this.lam.length) {
            this.lam[n] = erz2;
        }
        if (this.lan == 0) {
            this.ecl();
        }
    }

    private void ecl() {
        if (this.laj == null || this.laj.aej() == null) {
            this.ecm();
            return;
        }
        int n = this.lal.size();
        evn evn2 = (evn)this.MessageDelegator.aap(18719, this.getGUID(), this.laj.aej());
        evn2.abaf = new String[n];
        evn2.agfa = new String[n];
        evn2.agfb = new String[n];
        evn2.agfc = new String[n];
        evn2.agfd = new int[n];
        evn2.agev = new SFGUID[n];
        for (int i = 0; i < n; ++i) {
            erz erz2 = this.lam == null ? null : this.lam[i];
            evn2.agev[i] = (SFGUID)this.lal.get(i);
            if (erz2 != null) {
                evn2.abaf[i] = erz2.awc();
                evn2.agfa[i] = SFClanAccessLevelType.getClanAccessLevelTypeFromType(erz2.ava()).fjh();
                evn2.agfb[i] = SFDarkfallConstants.aal(erz2.axu());
                evn2.agfc[i] = erz2.avw() + " " + erz2.avy();
                evn2.agfd[i] = erz2.aqf();
                continue;
            }
            evn2.abaf[i] = "";
            evn2.agfa[i] = "";
            evn2.agfb[i] = "";
            evn2.agfc[i] = "";
            evn2.agfd[i] = 0;
        }
        evn2.agew = n;
        evn2.agn = 2;
        this.MessageDelegator.abd(evn2);
        this.ecm();
    }

    private void ecm() {
        this.lam = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

