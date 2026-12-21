// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ami
extends cgf {
    public static boolean ezo = true;
    public static final double ezp = 86400.0;
    private final aiq ezq;
    private double evv;
    private static final double ezr = 1.0;
    private static final double ezs = 120.0;
    private boolean ezt = false;
    private double ezu = -1.0;
    private double ezv = 120.0;
    private boolean ezw = false;
    private static Set etz = ner.rzl();

    public ami(aiq aiq2) {
        this.ezq = aiq2;
        this.evv = 0.0;
        if (etz.isEmpty()) {
            for (int i = 0; i < amj.ezy.length; ++i) {
                etz.add(amj.ezy[i].toLowerCase());
            }
        }
    }

    public void bjs() {
        assert (this.ezq.axi() != null);
        if (this.ezq.axi() == null) {
            nhv.aav(5, "SFNewbieProtectionManager", "notifyPlayerLoggedIn() CharacterObject is null");
            return;
        }
        if (!this.ezt) {
            return;
        }
        this.bkr();
    }

    public void bjr() {
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!ezo) {
            return;
        }
        if (!this.ezt) {
            return;
        }
        if (!this.ezq.awu()) {
            return;
        }
        if (this.ezq.axi() == null) {
            return;
        }
        this.ezu -= sFGameTime.FrameTime;
        if (this.ezu < 0.0) {
            this.bkt();
            return;
        }
        if (this.ezw) {
            this.ezv -= sFGameTime.FrameTime;
            if (this.ezv < 0.0) {
                this.bkt();
                return;
            }
        }
        this.evv -= sFGameTime.FrameTime;
        if (this.evv > 0.0) {
            return;
        }
        this.evv = 1.0;
        if (this.ezq.axi() == null) {
            return;
        }
        if (this.ezq.axi().gdz() == null) {
            return;
        }
        if (this.ezq.axi().gdz().gaw() == null) {
            return;
        }
        this.abe(this.ezq.axi().gdz().gaw());
    }

    public void aah(double d) {
        this.ezu = d;
        this.bkr();
    }

    public void bkr() {
        this.ezt = true;
        if (this.ezq.axi() == null) {
            return;
        }
        if (this.ezq.axi().gvz() == null) {
            return;
        }
        if (this.ezq.axi().gvz().acw(10928)) {
            afm afm2 = this.ezq.axi().gvz().acx(10928);
            if (!(afm2 instanceof afs)) {
                return;
            }
            afs afs2 = (afs)afm2;
            afs2.acc(true);
        } else {
            afs afs3 = new afs();
            afs3.setType(10928);
            afs3.acc(true);
            this.ezq.axi().gvz().aab(afs3);
        }
        this.ezq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ENABLED);
        this.bkv();
    }

    public void bks() {
        if (!this.ezq.awu()) {
            return;
        }
        if (!this.ezt) {
            return;
        }
        this.ezq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_DISABLED_SYSTEM);
        this.ezt = false;
        this.ezu = 0.0;
        this.ezw = false;
        this.ezv = 0.0;
        this.bkt();
    }

    public void bkt() {
        this.ezt = false;
        this.ezu = 0.0;
        this.ezq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_LOST);
        if (this.ezq.axi() == null) {
            return;
        }
        if (this.ezq.axi().gvz() == null) {
            return;
        }
        if (!this.ezq.axi().gvz().acw(10928)) {
            return;
        }
        afm afm2 = this.ezq.axi().gvz().acx(10928);
        if (afm2 == null) {
            assert (false) : "Impossible!";
            return;
        }
        if (!(afm2 instanceof afs)) {
            assert (false);
            return;
        }
        afs afs2 = (afs)afm2;
        afs2.acc(false);
        this.bkv();
        this.ezq.bal();
    }

    public final double bku() {
        return this.ezu;
    }

    public final void aap(double d) {
        this.ezu = d;
    }

    private void abe(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            return;
        }
        if (etz.contains(string.toLowerCase())) {
            if (this.ezw) {
                this.ezq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_NO_LONGER_OUT_OF_AREA);
                this.ezw = false;
                this.bkv();
            }
            return;
        }
        if (!this.ezw) {
            this.ezw = true;
            this.ezv = 120.0;
            this.bkv();
            this.ezq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_OUT_OF_AREA_WARNING);
        }
    }

    private void bkv() {
        SFGUID sFGUID = new SFGUID(this.ezq.axt(), net.bpfc.getObjectSpaceGUID(), net.bpfc.getObjectGUID());
        hdq hdq2 = (hdq)this.MessageDelegator.aap(12057, this.getGUID(), sFGUID);
        hdq2.ezt = this.ezt;
        hdq2.ezu = this.ezu;
        hdq2.ezw = this.ezw;
        hdq2.ezv = this.ezv;
        this.MessageDelegator.abd(hdq2);
    }

    public final boolean bkw() {
        return this.ezt;
    }
}

