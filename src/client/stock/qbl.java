// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class qbl {
    private static final long cdwg = 12000L;
    private final aiq cdeq;
    private String cdes = null;
    private int cdwj = 0;
    private String cdwl = null;
    private boolean cdet = false;
    private boolean cdeu = false;
    private boolean aysr = false;
    private int cfez = 0;
    private long cdwm = 0L;

    public qbl(aiq aiq2) {
        this.cdeq = aiq2;
    }

    public void aez(String string, String string2) {
        if (this.cdet) {
            boolean bl = this.cdes != null && this.cdes.equals(string);
            this.ums();
            if (bl) {
                return;
            }
        }
        if (string == null) {
            return;
        }
        SFVector3 sFVector3 = this.wmj();
        if (sFVector3 == null) {
            return;
        }
        if (!qbu.aaa(this.cdeq.getGUID(), string, sFVector3, string2, this.cdeq.getMessageDelegator())) {
            return;
        }
        this.cdes = string;
        this.cdwj = qbl.chi(string);
        this.cdwl = string2;
        this.cdwm = System.currentTimeMillis();
        this.cdet = true;
        nhv.aav(3, "SFPersonalPetManager", "summonFromCollection() summoned '" + string + "' for owner " + String.valueOf(this.cdeq.getGUID()));
        this.cdeu = false;
        this.aysr = false;
    }

    public String wmi() {
        return this.cdet && this.cdes != null ? this.cdes : "";
    }

    public void afa(String string, String string2) {
        if (this.cdet && this.cdes != null && this.cdes.equals(string)) {
            this.cdwl = string2;
        }
    }

    public void ums() {
        this.bvk(true);
    }

    private void bvk(boolean bl) {
        if (!this.cdet) {
            return;
        }
        nlg nlg2 = this.chh(this.cdwl);
        this.wgm();
        qbu.aaa(this.cdeq.getGUID(), this.cdeq.getMessageDelegator());
        if (bl) {
            this.cdeq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_DISMISSED, nlg2);
        }
    }

    public void acq(int n, String string) {
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType;
        if (n == 0) {
            this.cdwm = 0L;
        }
        nlg nlg2 = this.chh(string != null && string.trim().length() > 0 ? string : this.cdwl);
        if (rdi.etd(n)) {
            nhv.aav(3, "SFPersonalPetManager", "handlePetStatus() owner " + String.valueOf(this.cdeq.getGUID()) + " pet is gone (status " + n + "); clearing the pet slot.");
            this.wgm();
        }
        if ((sFChatConstants$ChatNotificationType = rdi.etc(n)) != null) {
            this.cdeq.aac(sFChatConstants$ChatNotificationType, nlg2);
        }
    }

    public void wgl() {
        if (this.cdwm == 0L) {
            return;
        }
        if (System.currentTimeMillis() - this.cdwm < 12000L) {
            return;
        }
        this.cdwm = 0L;
        nhv.aav(3, "SFPersonalPetManager", "checkSummonTimeout() owner " + String.valueOf(this.cdeq.getGUID()) + " summoned '" + this.cdes + "' but no AI node reported hosting it within 12s; releasing the pet slot.");
        nlg nlg2 = this.chh(this.cdwl);
        this.wgm();
        this.cdeq.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_NOT_SUMMONED, nlg2);
    }

    private void wgm() {
        this.cdet = false;
        this.cdeu = false;
        this.aysr = false;
        this.cdes = null;
        this.cdwj = 0;
        this.cdwl = null;
        this.cdwm = 0L;
    }

    private nlg chh(String string) {
        if (string != null && string.trim().length() > 0) {
            return new nly(string.trim());
        }
        if (this.cdwj > 0) {
            return SFResourceConstants.brs(this.cdwj);
        }
        return new nly("");
    }

    private static int chi(String string) {
        if (string == null || SFGamelogicInfo.sby() == null) {
            return 0;
        }
        return SFGamelogicInfo.sby().arm(string);
    }

    public void cem(String string) {
        this.cdes = string;
        this.cdwj = qbl.chi(string);
        this.cdwl = null;
        this.cdwm = System.currentTimeMillis();
        this.cdet = true;
        this.cdeu = false;
        this.aysr = false;
        nhv.aav(3, "SFPersonalPetManager", "notifyExternalSummon() '" + string + "' registered for owner " + String.valueOf(this.cdeq.getGUID()) + " (GM summon).");
    }

    public void vlw() {
        this.wgm();
    }

    public void vlx() {
        if (this.cdet && !this.aysr && !this.cdeu) {
            this.aysr = true;
            nhv.aav(3, "SFPersonalPetManager", "notifyCombatStarted() owner " + String.valueOf(this.cdeq.getGUID()) + " entered combat; stowing the pet.");
            qbu.aaa(this.cdeq.getGUID(), this.cdeq.getMessageDelegator());
            return;
        }
        if (!this.aysr && this.cfez < 3 && ++this.cfez > 0) {
            nhv.aav(3, "SFPersonalPetManager", "notifyCombatStarted() owner " + String.valueOf(this.cdeq.getGUID()) + " in combat but not stowing (petOut=" + this.cdet + " stowedMount=" + this.cdeu + " manager@" + System.identityHashCode(this) + " pso@" + System.identityHashCode(this.cdeq) + ").");
        }
    }

    public void vly() {
        if (!this.cdet || !this.aysr || this.cdeu) {
            return;
        }
        if (this.cdeq.axp() != null && this.cdeq.axp().ada(4102)) {
            return;
        }
        SFVector3 sFVector3 = this.wmj();
        if (sFVector3 == null || this.cdes == null) {
            return;
        }
        if (qbu.aaa(this.cdeq.getGUID(), this.cdes, sFVector3, this.cdwl, this.cdeq.getMessageDelegator())) {
            this.aysr = false;
            nhv.aav(3, "SFPersonalPetManager", "checkCombatResummon() owner " + String.valueOf(this.cdeq.getGUID()) + " left combat; pet resummoned.");
        }
    }

    public void umt() {
        if (this.cdet && !this.cdeu) {
            this.cdeu = true;
            qbu.aaa(this.cdeq.getGUID(), this.cdeq.getMessageDelegator());
        }
    }

    public void umu() {
        if (!this.cdet || !this.cdeu) {
            return;
        }
        if (this.aysr) {
            this.cdeu = false;
            return;
        }
        SFVector3 sFVector3 = this.wmj();
        if (sFVector3 == null || this.cdes == null) {
            return;
        }
        if (qbu.aaa(this.cdeq.getGUID(), this.cdes, sFVector3, this.cdwl, this.cdeq.getMessageDelegator())) {
            this.cdeu = false;
        }
    }

    public void umv() {
        this.bvk(false);
    }

    private SFVector3 wmj() {
        if (this.cdeq.axi() == null || this.cdeq.axi().gdz() == null) {
            return null;
        }
        return this.cdeq.axi().gdz().gav();
    }
}

