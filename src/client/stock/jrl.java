// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jrl {
    public static final String avrv = "SFManagerForMeditation";
    public final SFGUID avrw;
    public final int avrx;
    private final SFGUID avry;
    private final njj avrz;
    private SFGuiManagerDarkfall auqq;

    public jrl(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.avrw = sFGUID;
        this.avrx = n;
        this.avry = net.dwn(this.avrx);
        this.avrz = njj2;
    }

    public void dispose() {
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.avrz.btqa.atl(n);
    }

    public final void ace(SFMessageBase sFMessageBase) {
        this.avrz.btqb.aah(sFMessageBase);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.avrz.btpz.aab(bl, clazz, ndf2);
    }

    public boolean oqx() {
        gjt gjt2 = (gjt)this.chs(27393);
        if (gjt2 == null) {
            nhv.aav(5, avrv, "requestInfo() failed to create message.");
            return false;
        }
        gjt2.aal(net.bpey);
        gjt2.bfa(this.avry);
        this.ace(gjt2);
        return true;
    }

    public boolean aac(int n, boolean bl, boolean bl2) {
        gjx gjx2 = (gjx)this.chs(27395);
        if (gjx2 == null) {
            nhv.aav(5, avrv, "sendSaveSettings() failed to create message.");
            return false;
        }
        gjx2.aft = 2;
        gjx2.nxt = n;
        gjx2.ajgb = bl;
        gjx2.eaz = bl2;
        gjx2.acom = true;
        gjx2.aal(net.bpey);
        gjx2.bfa(this.avry);
        this.ace(gjx2);
        return true;
    }

    public boolean oqy() {
        gjx gjx2 = (gjx)this.chs(27395);
        if (gjx2 == null) {
            nhv.aav(5, avrv, "sendRemoveActiveSkill() failed to create message.");
            return false;
        }
        gjx2.aft = 1;
        gjx2.acom = true;
        gjx2.aal(net.bpey);
        gjx2.bfa(this.avry);
        this.ace(gjx2);
        return true;
    }

    public boolean ddq(int n) {
        if (n <= 0) {
            nhv.aav(5, avrv, "sendBuyPoints() rejected: non-positive amount " + n);
            return false;
        }
        gjx gjx2 = (gjx)this.chs(27395);
        if (gjx2 == null) {
            nhv.aav(5, avrv, "sendBuyPoints() failed to create message.");
            return false;
        }
        gjx2.aft = 3;
        gjx2.MeditationPoints = n;
        gjx2.acom = true;
        gjx2.aal(net.bpey);
        gjx2.bfa(this.avry);
        this.ace(gjx2);
        return true;
    }
}

