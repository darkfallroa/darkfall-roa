// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qeq {
    public static final String cefe = "SFManagerForJournalRecords";
    public final SFGUID ceff;
    public final int cefg;
    private final SFGUID cefh;
    private final njj cefi;
    private SFGuiManagerDarkfall auqq;

    public qeq(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.ceff = sFGUID;
        this.cefg = n;
        this.cefh = net.dwn(n);
        this.cefi = njj2;
    }

    public void dispose() {
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.cefi.btqa.atl(n);
    }

    public final void acm(SFMessageBase sFMessageBase) {
        this.cefi.btqb.aah(sFMessageBase);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.cefi.btpz.aab(bl, clazz, ndf2);
    }

    public boolean aky(int n, int n2) {
        return this.aaj(n, n2, null);
    }

    public boolean aaj(int n, int n2, String string) {
        qec qec2 = (qec)this.chs(35073);
        if (qec2 == null) {
            nhv.aav(5, cefe, "requestGrid() failed to create message.");
            return false;
        }
        qec2.nhn = n;
        qec2.baad = n;
        qec2.atqs = n2 < 0 ? 0 : n2;
        qec2.cecu = -1;
        qec2.abls = string;
        qec2.bxmu = -1;
        qec2.obv = 0;
        qec2.cecv = -1;
        qec2.aal(net.cesd);
        qec2.bfa(this.cefh);
        this.acm(qec2);
        return true;
    }

    public boolean aab(int n, int n2, int n3, String string, String string2) {
        qea qea2 = (qea)this.chs(35075);
        if (qea2 == null) {
            nhv.aav(5, cefe, "sendAction() failed to create message.");
            return false;
        }
        qea2.nhn = n;
        qea2.baad = n;
        qea2.agur = n2;
        qea2.cecn = n3;
        qea2.ceco = string;
        qea2.cecp = string2;
        qea2.aal(net.cesd);
        qea2.bfa(this.cefh);
        this.acm(qea2);
        return true;
    }
}

