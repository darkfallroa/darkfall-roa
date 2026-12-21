// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dae
extends esw {
    public static boolean ekw = true;
    public static final double ekx = 86400.0;
    private final jis gT;
    private double eky;
    private static final double ekz = 1.0;
    private static final double ekA = 120.0;
    private boolean anq = false;
    private double ekB = -1.0;
    private double ekC = 120.0;
    private boolean cnN = false;
    private static Set ekD = kvs.cgA();

    public dae(jis jis2) {
        this.gT = jis2;
        this.eky = 0.0;
        if (ekD.isEmpty()) {
            for (int i2 = 0; i2 < cmo.dMN.length; ++i2) {
                ekD.add(cmo.dMN[i2].toLowerCase());
            }
        }
    }

    public void amQ() {
        assert (this.gT.bQR() != null);
        if (this.gT.bQR() == null) {
            dkh.c(5, "SFNewbieProtectionManager", "notifyPlayerLoggedIn() CharacterObject is null");
            return;
        }
        if (!this.anq) {
            return;
        }
        this.amS();
    }

    public void amR() {
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!ekw) {
            return;
        }
        if (!this.anq) {
            return;
        }
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.gT.bQR() == null) {
            return;
        }
        this.ekB -= sFGameTime.FrameTime;
        if (this.ekB < 0.0) {
            this.amU();
            return;
        }
        if (this.cnN) {
            this.ekC -= sFGameTime.FrameTime;
            if (this.ekC < 0.0) {
                this.amU();
                return;
            }
        }
        this.eky -= sFGameTime.FrameTime;
        if (this.eky > 0.0) {
            return;
        }
        this.eky = 1.0;
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bQR().bu() == null) {
            return;
        }
        if (this.gT.bQR().bu().Js() == null) {
            return;
        }
        this.aq(this.gT.bQR().bu().Js());
    }

    public void Z(double d2) {
        this.ekB = d2;
        this.amS();
    }

    public void amS() {
        this.anq = true;
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bQR().baZ() == null) {
            return;
        }
        if (this.gT.bQR().baZ().jr(10928)) {
            dsy dsy2 = this.gT.bQR().baZ().js(10928);
            if (!(dsy2 instanceof exf)) {
                return;
            }
            exf exf2 = (exf)dsy2;
            exf2.hL(true);
        } else {
            exf exf3 = new exf();
            exf3.setType(10928);
            exf3.hL(true);
            this.gT.bQR().baZ().d(exf3);
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ENABLED);
        this.amW();
    }

    public void amT() {
        if (!this.gT.bQJ()) {
            return;
        }
        if (!this.anq) {
            return;
        }
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_DISABLED_SYSTEM);
        this.anq = false;
        this.ekB = 0.0;
        this.cnN = false;
        this.ekC = 0.0;
        this.amU();
    }

    public void amU() {
        this.anq = false;
        this.ekB = 0.0;
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_LOST);
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bQR().baZ() == null) {
            return;
        }
        if (!this.gT.bQR().baZ().jr(10928)) {
            return;
        }
        dsy dsy2 = this.gT.bQR().baZ().js(10928);
        if (dsy2 == null) {
            assert (false) : "Impossible!";
            return;
        }
        if (!(dsy2 instanceof exf)) {
            assert (false);
            return;
        }
        exf exf2 = (exf)dsy2;
        exf2.hL(false);
        this.amW();
        this.gT.bRF();
    }

    public final double amV() {
        return this.ekB;
    }

    public final void aa(double d2) {
        this.ekB = d2;
    }

    private void aq(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        String string = hip.ca(sFVector3);
        if (string == null) {
            return;
        }
        if (ekD.contains(string.toLowerCase())) {
            if (this.cnN) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_NO_LONGER_OUT_OF_AREA);
                this.cnN = false;
                this.amW();
            }
            return;
        }
        if (!this.cnN) {
            this.cnN = true;
            this.ekC = 120.0;
            this.amW();
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_OUT_OF_AREA_WARNING);
        }
    }

    private void amW() {
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYH.getObjectSpaceGUID(), bvd.cYH.getObjectGUID());
        ggx ggx2 = (ggx)this.MessageDelegator.a(12057, this.getGUID(), sFGUID);
        ggx2.anq = this.anq;
        ggx2.ekB = this.ekB;
        ggx2.cnN = this.cnN;
        ggx2.ekC = this.ekC;
        this.MessageDelegator.w(ggx2);
    }

    public final boolean ur() {
        return this.anq;
    }
}

