// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;

public class aut
extends aws {
    public static final String grc = aut.class.getSimpleName();
    private int grd = -1;
    private int gre = -1;
    private String cmcx = "0:-1";

    public aut() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.DUEL;
    }

    @Override
    public void aaa(hec hec2, int n) {
        boolean bl;
        switch (hec2.kor()) {
            case 12062: {
                bl = this.aaa((hdv)hec2, n);
                break;
            }
            case 12061: {
                bl = this.aaa((hdt)hec2, n);
                break;
            }
            case 12060: {
                bl = this.aaa((hdu)hec2, n);
                break;
            }
            default: {
                nhv.acz(grc, "handleUpdateMessage() Invalid message received: " + hec2.getClass().getSimpleName());
                return;
            }
        }
        if (!bl) {
            nhv.acz(grc, "handleUpdateMessage() Nothing changed!");
            return;
        }
        this.ccr();
    }

    private boolean aaa(hdu hdu2, int n) {
        int n2 = hdu2.aikx;
        boolean bl = false;
        if ((n2 & 4) > 0) {
            this.cmcx = hdu2.cief + ":" + hdu2.cnba;
            this.abo(3, n);
            bl = true;
        }
        if ((n2 & 1) > 0) {
            this.grd = hdu2.gog;
            this.abo(1, n);
            bl = true;
        }
        if ((n2 & 2) > 0) {
            this.gre = hdu2.gre;
            this.abo(2, n);
            bl = true;
        }
        return bl;
    }

    private boolean aaa(hdt hdt2, int n) {
        int n2 = hdt2.aikx;
        if ((n2 & 1) > 0) {
            return this.aaa(hdt2.goe, hdt2.ggx, hdt2.edl, hdt2.edm, hdt2.gof, hdt2.gog, n);
        }
        if ((n2 & 2) > 0) {
            return this.abm(hdt2.goe, n);
        }
        if ((n2 & 4) > 0) {
            return this.aaa(hdt2.goe, hdt2.gof, hdt2.gog, n);
        }
        return false;
    }

    private boolean aaa(hdv hdv2, int n) {
        int n2 = hdv2.aikx;
        if ((n2 & 1) > 0) {
            return this.aaa(hdv2.gof, hdv2.amo, hdv2.goi, hdv2.goh, n);
        }
        if ((n2 & 2) > 0) {
            return this.abl(hdv2.gof, n);
        }
        if ((n2 & 4) > 0) {
            return this.aab(hdv2.gof, hdv2.amo, hdv2.goi, hdv2.goh, n);
        }
        return false;
    }

    private boolean aaa(int n, String string, int n2, int n3, int n4) {
        auu auu2 = this.alu(n);
        if (auu2 != null) {
            return false;
        }
        auu2 = new auu();
        auu2.aly(this.cdb());
        auu2.alt(n);
        auu2.setName(string);
        auu2.alx(n2);
        auu2.alw(n3);
        auu2.abn(1, this.cco());
        this.aaa(auu2);
        this.aaa(auu2.cba(), (Integer)n4);
        return true;
    }

    private boolean abl(int n, int n2) {
        auu auu2 = this.alu(n);
        if (auu2 == null) {
            nhv.acz(grc, "removeTeamProperty() Could not find property for teamId " + n);
            return false;
        }
        auu2.abn(4, this.cco());
        this.aaa(auu2.cba(), (Integer)n2);
        this.dfl.aab(this, auu2.caz());
        return true;
    }

    private boolean aab(int n, String string, int n2, int n3, int n4) {
        auu auu2 = this.alu(n);
        if (auu2 == null) {
            nhv.acz(grc, "updateTeamProperty() Could not find property for teamId " + n);
            return false;
        }
        auu2.alt(n);
        auu2.setName(string);
        auu2.alx(n2);
        auu2.alw(n3);
        auu2.abn(8, this.cco());
        this.aaa(auu2.cba(), (Integer)n4);
        return true;
    }

    private boolean aaa(int n, int n2, String string, String string2, int n3, int n4, int n5) {
        aus aus2 = this.alv(n);
        if (aus2 != null) {
            return false;
        }
        aus2 = new aus();
        aus2.aly(this.cdb());
        aus2.als(n);
        aus2.aai(n2);
        aus2.setFirstName(string);
        aus2.setLastName(string2);
        aus2.alt(n3);
        aus2.alm(n4);
        aus2.abn(1, this.cco());
        this.aaa(aus2);
        this.aaa(aus2.cba(), (Integer)n5);
        return true;
    }

    private boolean abm(int n, int n2) {
        aus aus2 = this.alv(n);
        if (aus2 == null) {
            nhv.acz(grc, "removeMemberProperty() Could not find property for memberId " + n);
            return false;
        }
        aus2.abn(4, this.cco());
        this.aaa(aus2.cba(), (Integer)n2);
        this.dfl.aab(this, aus2.caz());
        return true;
    }

    private boolean aaa(int n, int n2, int n3, int n4) {
        aus aus2 = this.alv(n);
        if (aus2 == null) {
            nhv.acz(grc, "updateMemberProperty() Could not find property for memberId " + n);
            return false;
        }
        aus2.alt(n2);
        aus2.alm(n3);
        aus2.abn(8, this.cco());
        this.aaa(aus2.cba(), (Integer)n4);
        return true;
    }

    private auu alu(int n) {
        for (auw auw2 : this.hac.values()) {
            auu auu2;
            if (!(auw2 instanceof auu) || (auu2 = (auu)auw2).cav() != n) continue;
            return auu2;
        }
        return null;
    }

    private aus alv(int n) {
        for (auw auw2 : this.hac.values()) {
            aus aus2;
            if (!(auw2 instanceof aus) || (aus2 = (aus)auw2).cau() != n) continue;
            return aus2;
        }
        return null;
    }

    @Override
    public void alg(int n) {
        auw auw2 = this.ane(n);
        if (auw2 == null) {
            nhv.acz(grc, "notifyEventPropertyTimerTimedOut() EventProperty " + n + " was not found.");
            return;
        }
        this.aab(auw2);
        this.aaj(n);
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "DuelResult";
            }
            case 1: {
                return "Status";
            }
            case 2: {
                return "DuelCountdown";
            }
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.cmcx;
                return asu2;
            }
            case 1: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.grd;
                return asn2;
            }
            case 2: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.gre;
                return asn3;
            }
        }
        return super.abi(n, n2);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(SFDuelStatus.fromOrdinal(this.grd).name());
        stringBuilder.append(", countdown: ");
        stringBuilder.append(this.gre);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public void aaa(SFDuelStatus sFDuelStatus) {
        this.grd = sFDuelStatus.ordinal();
    }
}

