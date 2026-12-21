// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qeo {
    public static final String ceeu = "SFManagerForAchievements";
    public final SFGUID ceev;
    public final int ceew;
    private final SFGUID ceex;
    private final njj ceey;
    private SFGuiManagerDarkfall auqq;

    public qeo(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.ceev = sFGUID;
        this.ceew = n;
        this.ceex = net.dwn(n);
        this.ceey = njj2;
    }

    public void dispose() {
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.ceey.btqa.atl(n);
    }

    public final void ack(SFMessageBase sFMessageBase) {
        this.ceey.btqb.aah(sFMessageBase);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.ceey.btpz.aab(bl, clazz, ndf2);
    }

    public boolean oqx() {
        glq glq2 = (glq)this.chs(10267);
        if (glq2 == null) {
            nhv.aav(5, ceeu, "requestInfo() failed to create message.");
            return false;
        }
        glq2.clt(2);
        glq2.ayb(true);
        glq2.blt(7101);
        glq2.aal(net.cesb);
        glq2.bfa(this.ceex);
        this.ack(glq2);
        return true;
    }

    public boolean ehq(int n) {
        glq glq2 = (glq)this.chs(10267);
        if (glq2 == null) {
            nhv.aav(5, ceeu, "sendSetActive() failed to create message.");
            return false;
        }
        glq2.clt(1);
        glq2.crs(n);
        glq2.ayb(true);
        glq2.blt(7102);
        glq2.aal(net.cesb);
        glq2.bfa(this.ceex);
        this.ack(glq2);
        return true;
    }

    public boolean uvr() {
        return this.ehq(-1);
    }
}

