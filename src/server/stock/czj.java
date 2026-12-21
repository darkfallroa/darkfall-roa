// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class czj
extends gmv {
    private SFVector3 dCt = null;

    public czj() {
        super(2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PARTY;
    }

    public void ao(SFVector3 sFVector3) {
        this.dCt = sFVector3;
    }

    private boolean a(int n2, SFGUID sFGUID, int n3, int n4, int n5) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (n4 > 0);
        vl vl2 = this.na(n2);
        if (vl2 != null) {
            vl2.setAlignment(n3);
            vl2.bd(2, this.baS());
            this.a(vl2.aWz(), (Integer)n5);
            if (this.aFA.O(this.getGUID(), vl2.aPj())) {
                this.aFA.b(this, vl2.aPj());
            } else {
                dkh.c(5, "SFPartyStateObject", "createMemberProperty() Could not find eventpropertytimer for member " + vl2.ow());
                assert (false);
            }
            return true;
        }
        vl2 = new vl();
        vl2.th(this.bgn());
        vl2.ck(n2);
        vl2.ar(sFGUID);
        vl2.setAlignment(n3);
        vl2.S(n4);
        vl2.bd(1, this.baS());
        this.a(vl2);
        this.a(vl2.aWz(), (Integer)n5);
        return true;
    }

    private vl na(int n2) {
        for (fui fui2 : this.hub.values()) {
            vl vl2;
            if (!(fui2 instanceof vl) || (vl2 = (vl)fui2).ow() != n2) continue;
            return vl2;
        }
        return null;
    }

    private boolean aj(int n2, int n3) {
        assert (n2 > 0);
        vl vl2 = this.na(n2);
        if (vl2 == null) {
            dkh.c(5, "SFPartyStateObject", "removeMemberProperty() A memberproperty for member " + n2 + " was not found.");
            return false;
        }
        vl2.bd(4, this.baS());
        this.a(vl2.aWz(), (Integer)n3);
        this.aFA.c(this, vl2.aPj());
        return true;
    }

    private boolean l(int n2, int n3, int n4) {
        assert (n2 > 0);
        vl vl2 = this.na(n2);
        if (vl2 == null) {
            dkh.c(5, "SFPartyStateObject", "updateMemberProperty() A memberproperty for member " + n2 + " was not found.");
            return false;
        }
        vl2.setAlignment(n3);
        vl2.bd(8, this.baS());
        this.a(vl2.aWz(), (Integer)n4);
        return true;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "WaypointPosition";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        boolean bl2 = false;
        switch (cps2.caC()) {
            case 12043: {
                cbi cbi2 = (cbi)cps2;
                boolean bl3 = false;
                int n3 = cbi2.aGI;
                if ((n3 & 1) > 0) {
                    bl3 = this.a(cbi2.TZ, cbi2.OB, cbi2.kS, cbi2.ResourceType, n2);
                }
                if ((n3 & 2) > 0) {
                    bl3 = this.l(cbi2.TZ, cbi2.kS, n2);
                }
                if ((n3 & 4) > 0) {
                    bl3 = this.aj(cbi2.TZ, n2);
                }
                if (!bl3) break;
                bl2 = true;
                break;
            }
            case 12044: {
                evy evy2 = (evy)cps2;
                if ((evy2.RV & 1) <= 0) break;
                this.ao(evy2.dCt);
                this.bg(1, n2);
                bl2 = true;
                break;
            }
            default: {
                dkh.c(5, "SFPartyStateObject", "handleUpdateMessage() Invalid updatemessage provided: " + cps2.getClass().getName());
                return;
            }
        }
        if (bl2) {
            this.baU();
        } else {
            dkh.c(5, "SFPartyStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    public void nb(int n2) {
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            dkh.c(5, "SFPartyStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n2 + " was not found.");
            return;
        }
        this.b(fui2);
        this.e(n2);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = this.dCt;
                return gne2;
            }
        }
        return super.h(n2, n3);
    }
}

