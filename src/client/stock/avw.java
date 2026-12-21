// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class avw
extends aws {
    private SFVector3 gta = null;

    public avw() {
        super(2);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PARTY;
    }

    public void abv(SFVector3 sFVector3) {
        this.gta = sFVector3;
    }

    private boolean aaa(int n, SFGUID sFGUID, int n2, int n3, int n4) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (n3 > 0);
        avv avv2 = this.amr(n);
        if (avv2 != null) {
            avv2.afb(n2);
            avv2.abn(2, this.cco());
            this.aaa(avv2.cba(), (Integer)n4);
            if (this.dfl.aah(this.cci(), avv2.caz())) {
                this.dfl.aaa(this, avv2.caz());
            } else {
                nhv.aav(5, "SFPartyStateObject", "createMemberProperty() Could not find eventpropertytimer for member " + avv2.cca());
                assert (false);
            }
            return true;
        }
        avv2 = new avv();
        avv2.aly(this.cdb());
        avv2.amq(n);
        avv2.aip(sFGUID);
        avv2.afb(n2);
        avv2.aai(n3);
        avv2.abn(1, this.cco());
        this.aaa(avv2);
        this.aaa(avv2.cba(), (Integer)n4);
        return true;
    }

    private avv amr(int n) {
        for (auw auw2 : this.hac.values()) {
            avv avv2;
            if (!(auw2 instanceof avv) || (avv2 = (avv)auw2).cca() != n) continue;
            return avv2;
        }
        return null;
    }

    private boolean abm(int n, int n2) {
        assert (n > 0);
        avv avv2 = this.amr(n);
        if (avv2 == null) {
            nhv.aav(5, "SFPartyStateObject", "removeMemberProperty() A memberproperty for member " + n + " was not found.");
            return false;
        }
        avv2.abn(4, this.cco());
        this.aaa(avv2.cba(), (Integer)n2);
        this.dfl.aab(this, avv2.caz());
        return true;
    }

    private boolean aab(int n, int n2, int n3) {
        assert (n > 0);
        avv avv2 = this.amr(n);
        if (avv2 == null) {
            nhv.aav(5, "SFPartyStateObject", "updateMemberProperty() A memberproperty for member " + n + " was not found.");
            return false;
        }
        avv2.afb(n2);
        avv2.abn(8, this.cco());
        this.aaa(avv2.cba(), (Integer)n3);
        return true;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "WaypointPosition";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        boolean bl = false;
        switch (hec2.kor()) {
            case 12043: {
                heh heh2 = (heh)hec2;
                boolean bl2 = false;
                int n2 = heh2.goz;
                if ((n2 & 1) > 0) {
                    bl2 = this.aaa(heh2.gpk, heh2.eiy, heh2.dak, heh2.ResourceType, n);
                }
                if ((n2 & 2) > 0) {
                    bl2 = this.aab(heh2.gpk, heh2.dak, n);
                }
                if ((n2 & 4) > 0) {
                    bl2 = this.abm(heh2.gpk, n);
                }
                if (!bl2) break;
                bl = true;
                break;
            }
            case 12044: {
                hei hei2 = (hei)hec2;
                if ((hei2.afnn & 1) <= 0) break;
                this.abv(hei2.gta);
                this.abo(1, n);
                bl = true;
                break;
            }
            default: {
                nhv.aav(5, "SFPartyStateObject", "handleUpdateMessage() Invalid updatemessage provided: " + hec2.getClass().getName());
                return;
            }
        }
        if (bl) {
            this.ccr();
        } else {
            nhv.aav(5, "SFPartyStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    public void alg(int n) {
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.aav(5, "SFPartyStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n + " was not found.");
            return;
        }
        this.aab(auw2);
        this.aaj(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = this.gta;
                return asw2;
            }
        }
        return super.abi(n, n2);
    }
}

