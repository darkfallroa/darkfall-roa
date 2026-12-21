// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jrg {
    public static final String avqq = "SFManagerForFriends";
    public final SFGUID avqr;
    public final int avqs;
    private final SFGUID avqt;
    private final njj avqu;
    private SFGuiManagerDarkfall auqq;

    public jrg(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.avqr = sFGUID;
        this.avqs = n;
        this.avqt = net.dwn(this.avqs);
        this.avqu = njj2;
    }

    public void dispose() {
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.avqu.btqa.atl(n);
    }

    public final void acc(SFMessageBase sFMessageBase) {
        this.avqu.btqb.aah(sFMessageBase);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.avqu.btpz.aab(bl, clazz, ndf2);
    }

    public boolean abq(String string, String string2) {
        if (string == null || string2 == null) {
            nhv.aav(5, avqq, "sendFriendAddRequest() rejected: null name(s).");
            return false;
        }
        string = string.trim();
        string2 = string2.trim();
        if (string.length() == 0 || string2.length() == 0) {
            nhv.aav(5, avqq, "sendFriendAddRequest() rejected: empty name(s).");
            return false;
        }
        ere ere2 = (ere)this.chs(12835);
        if (ere2 == null) {
            nhv.aav(5, avqq, "sendFriendAddRequest() failed to create message.");
            return false;
        }
        ere2.FirstName = string;
        ere2.LastName = string2;
        ere2.bfa(this.avqt);
        this.acc(ere2);
        return true;
    }

    public boolean abr(String string, String string2) {
        if (string == null || string2 == null) {
            nhv.aav(5, avqq, "sendFriendRemoveRequest() rejected: null name(s).");
            return false;
        }
        string = string.trim();
        string2 = string2.trim();
        if (string.length() == 0 || string2.length() == 0) {
            nhv.aav(5, avqq, "sendFriendRemoveRequest() rejected: empty name(s).");
            return false;
        }
        erp erp2 = (erp)this.chs(12847);
        if (erp2 == null) {
            nhv.aav(5, avqq, "sendFriendRemoveRequest() failed to create message.");
            return false;
        }
        erp2.FirstName = string;
        erp2.LastName = string2;
        erp2.bfa(this.avqt);
        this.acc(erp2);
        return true;
    }

    public boolean aaj(int n, String string, String string2) {
        if (n <= 0) {
            nhv.aav(5, avqq, "sendFriendAcceptRequest() rejected: invalid TargetCharacterID.");
            return false;
        }
        erd erd2 = (erd)this.chs(12848);
        if (erd2 == null) {
            nhv.aav(5, avqq, "sendFriendAcceptRequest() failed to create message.");
            return false;
        }
        erd2.abwe = n;
        erd2.FirstName = string == null ? "" : string.trim();
        erd2.LastName = string2 == null ? "" : string2.trim();
        erd2.bfa(this.avqt);
        this.acc(erd2);
        return true;
    }

    public boolean aak(int n, String string, String string2) {
        if (n <= 0) {
            nhv.aav(5, avqq, "sendFriendRejectRequest() rejected: invalid TargetCharacterID.");
            return false;
        }
        ero ero2 = (ero)this.chs(12849);
        if (ero2 == null) {
            nhv.aav(5, avqq, "sendFriendRejectRequest() failed to create message.");
            return false;
        }
        ero2.abwe = n;
        ero2.FirstName = string == null ? "" : string.trim();
        ero2.LastName = string2 == null ? "" : string2.trim();
        ero2.bfa(this.avqt);
        this.acc(ero2);
        return true;
    }

    public boolean aal(int n, String string, String string2) {
        if (n <= 0) {
            nhv.aav(5, avqq, "sendFriendCancelOutgoingRequest() rejected: invalid TargetCharacterID.");
            return false;
        }
        erg erg2 = (erg)this.chs(12850);
        if (erg2 == null) {
            nhv.aav(5, avqq, "sendFriendCancelOutgoingRequest() failed to create message.");
            return false;
        }
        erg2.abwe = n;
        erg2.FirstName = string == null ? "" : string.trim();
        erg2.LastName = string2 == null ? "" : string2.trim();
        erg2.bfa(this.avqt);
        this.acc(erg2);
        return true;
    }

    public boolean aam(int n, String string, String string2) {
        if (n <= 0) {
            nhv.aav(5, avqq, "sendFriendIgnoreRequest() rejected: invalid TargetCharacterID.");
            return false;
        }
        erk erk2 = (erk)this.chs(12851);
        if (erk2 == null) {
            nhv.aav(5, avqq, "sendFriendIgnoreRequest() failed to create message.");
            return false;
        }
        erk2.abwe = n;
        erk2.FirstName = string == null ? "" : string.trim();
        erk2.LastName = string2 == null ? "" : string2.trim();
        erk2.bfa(this.avqt);
        this.acc(erk2);
        return true;
    }

    public boolean oqk() {
        erm erm2 = (erm)this.chs(12852);
        if (erm2 == null) {
            nhv.aav(5, avqq, "requestPendingFriendRequestsList() failed to create message.");
            return false;
        }
        erm2.bfa(this.avqt);
        nhv.aav(3, avqq, "requestPendingFriendRequestsList() dispatching to PSOGUID=" + String.valueOf(this.avqt));
        this.acc(erm2);
        return true;
    }

    public boolean oql() {
        eri eri2 = (eri)this.chs(12856);
        if (eri2 == null) {
            nhv.aav(5, avqq, "requestFriendDetailsList() failed to create message.");
            return false;
        }
        eri2.bfa(this.avqt);
        nhv.aav(3, avqq, "requestFriendDetailsList() dispatching to PSOGUID=" + String.valueOf(this.avqt));
        this.acc(eri2);
        return true;
    }

    public boolean abs(String string, String string2) {
        if (string == null || string2 == null) {
            nhv.aav(5, avqq, "sendFriendBlockRequest() rejected: null name(s).");
            return false;
        }
        string = string.trim();
        string2 = string2.trim();
        if (string.length() == 0 || string2.length() == 0) {
            nhv.aav(5, avqq, "sendFriendBlockRequest() rejected: empty name(s).");
            return false;
        }
        erf erf2 = (erf)this.chs(12854);
        if (erf2 == null) {
            nhv.aav(5, avqq, "sendFriendBlockRequest() failed to create message.");
            return false;
        }
        erf2.FirstName = string;
        erf2.LastName = string2;
        erf2.bfa(this.avqt);
        this.acc(erf2);
        return true;
    }

    public boolean abt(String string, String string2) {
        if (string == null || string2 == null) {
            nhv.aav(5, avqq, "sendFriendUnblockRequest() rejected: null name(s).");
            return false;
        }
        string = string.trim();
        string2 = string2.trim();
        if (string.length() == 0 || string2.length() == 0) {
            nhv.aav(5, avqq, "sendFriendUnblockRequest() rejected: empty name(s).");
            return false;
        }
        erq erq2 = (erq)this.chs(12855);
        if (erq2 == null) {
            nhv.aav(5, avqq, "sendFriendUnblockRequest() failed to create message.");
            return false;
        }
        erq2.FirstName = string;
        erq2.LastName = string2;
        erq2.bfa(this.avqt);
        this.acc(erq2);
        return true;
    }
}

