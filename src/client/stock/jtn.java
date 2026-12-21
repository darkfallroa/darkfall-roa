// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtn
extends hpd {
    kdw apvw = null;
    ife avvx;
    static final kuw avvy = new kuw(nfb.bqla);
    static final kuw avvz = new kuw(nfb.bqlb, false);
    cho avwa;
    SFGUID avwb;
    boolean avwc;
    final ndk avwd = new jto(this);
    private final nfo avwe = new nfo();
    private final ndk avwf = new jtp(this);

    public final ndi ork() {
        return this.avwe;
    }

    @Override
    public void bav(boolean bl) {
        if (this.amlx.mfz().aofz.xav()) {
            if (this.mfm()) {
                super.bav(bl);
                return;
            }
            this.amlx.mfz().aaa(new nlg[]{nfb.cyhd}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (this.mfm() && this.orl()) {
            this.bcq("");
        } else {
            super.bav(bl);
        }
        this.avwc = false;
    }

    public void aaa(cho cho2, SFGUID sFGUID) {
        if (cho2 != null && sFGUID != null) {
            this.avwa = cho2;
            this.avwb = sFGUID;
            this.avwc = true;
        }
    }

    public void mxx() {
        this.amlx.mfz().aofs.ohw();
        this.amlx.mfz().aofs.ohq();
        this.mfp();
    }

    public boolean bcq(String string) {
        if (string.length() == 0) {
            string = "This will close the current crafting window and cancel any pending items!";
        }
        if (this.mfm()) {
            this.apvw = this.amlx.aaa("Are you sure?", string, new kuw[]{avvy, avvz}, null, avvy, avvz, this.avwd);
            amlu.brn("confirmationClose(): Confirmation Ran");
            this.amlx.aal(true, true);
            return true;
        }
        return false;
    }

    public jtn(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CRAFTINGWINDOW", 324, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = new SFSize(800, 740);
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, sFSize, hvf2, new hvc(nfb.bqtj), new kec(this.avwf), new hvd(false), new hva(this.cxe(256)));
        this.avvx = new ife(this.amlx, null, SFPoint.ZERO, sFSize);
        hus2.aaz(this.avvx);
        SFSize sFSize2 = this.avvx.ovl();
        sFSize2 = sFSize2.aau(hus2.mpd().aorp.axdw.axud.piq());
        SFSize sFSize3 = hus2.ovl();
        SFPoint sFPoint = new SFPoint(Math.max(0, (this.amlx.axln.ovt() - sFSize3.W) / 2), Math.max(0, (this.amlx.axln.ovu() - sFSize3.H) / 2));
        SFPoint sFPoint2 = this.amlx.aae(sFPoint, sFSize3);
        hus2.abk(sFPoint2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        if (!bl) {
            this.amlx.mfz().aofs.ohq();
        }
        if (this.amlx.mfz().aoft.omm()) {
            return;
        }
        if (this.amlx.mfz().aofz.xav()) {
            if (this.mfm()) {
                super.bax(bl);
            } else if (bl) {
                this.amlx.mfz().aaa(new nlg[]{nfb.cyhd}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                this.amlx.mfz().aofs.ohq();
            }
            return;
        }
        super.bax(bl);
        if (this.mfl() != null) {
            this.mfl().aan(this.cxe(32), true);
        }
        ActionObservers$EVENT.CRAFTING.triggerEvent();
        this.avwe.say();
    }

    public void aaf(kok kok2) {
        if (this.avvx != null) {
            this.avvx.aaa(kok2);
        }
    }

    public void myg() {
        if (this.avvx != null) {
            this.avvx.myg();
        }
    }

    public void xyc() {
        if (this.avvx != null) {
            this.avvx.xyc();
        }
    }

    public boolean orl() {
        if (this.avvx != null) {
            return this.avvx.myf();
        }
        return false;
    }

    static /* synthetic */ SFGuiDarkfall aaa(jtn jtn2) {
        return jtn2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jtn jtn2) {
        return jtn2.amlx;
    }
}

