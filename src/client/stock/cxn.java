// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cxn
extends cxr {
    private static final double sjo = 10.0;
    private int sjp = 0;
    private SFVector3 sjq = null;
    private double sjr = 10.0;
    private int sjs = 0;
    private cxs sjt = null;
    private int sju = 0;
    private Map sjv = ner.rzk();

    public void aaa(int n, SFVector3 sFVector3, double d) {
        this.sjp = n;
        this.sjq = sFVector3;
        this.sjr = d > 0.0 ? d : 10.0;
        this.sjt = cxt.aaa(this.sjp, this);
    }

    public void hot() {
        if (this.sjq == null) {
            return;
        }
        String string = SFGamelogicInfo.ajs(this.sjq);
        if (string != null) {
            this.aoh(string);
        }
    }

    public SFVector3 ddv() {
        return this.sjq;
    }

    public double hou() {
        return this.sjr;
    }

    public int hov() {
        return this.sjp;
    }

    public int how() {
        return this.sjs;
    }

    public void blm(int n) {
        this.sjs = n;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24580: {
                this.aab((hbd)sFMessageBase);
                break;
            }
            case 9251: {
                this.aac((fov)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(hbd hbd2) {
        if (this.sjt == null) {
            this.aaa(hbd2, 0);
            return;
        }
        this.sjt.aaa(this, hbd2);
    }

    public void aac(hbd hbd2) {
        if (this.sjq == null) {
            this.aaa(hbd2, 0);
            return;
        }
        int n = this.sju++;
        this.sjv.put(n, hbd2);
        fou fou2 = (fou)this.MessageDelegator.aap(9250, this.getGUID(), hbd2.SourceObjectGUID);
        fou2.blt(n);
        fou2.awv(true);
        fou2.agv(this.sjr);
        this.MessageDelegator.abd(fou2);
    }

    public void aaa(hbd hbd2, int n) {
        hbe hbe2 = (hbe)this.MessageDelegator.aap(24581, this.getGUID(), hbd2.aej());
        this.MessageDelegator.aab(hbd2, hbe2);
        hbe2.agn = n;
        this.MessageDelegator.abd(hbe2);
    }

    private void aac(fov fov2) {
        hbd hbd2 = (hbd)this.sjv.remove(fov2.hqo());
        if (hbd2 == null) {
            return;
        }
        if (fov2.lcb() && this.sjt != null && this.sjt.aab(this, hbd2)) {
            return;
        }
        hbe hbe2 = (hbe)this.MessageDelegator.aap(24581, this.getGUID(), hbd2.aej());
        this.MessageDelegator.aab(hbd2, hbe2);
        if (fov2.lcb() && this.sjq != null) {
            hbe2.agn = 4;
            hbe2.akfv = new SFVector3(this.sjq);
        } else {
            hbe2.agn = 0;
        }
        this.MessageDelegator.abd(hbe2);
    }

    public void aat(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    public void bpa(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), sFGUID);
        gmk2.csm(1);
        gmk2.csn(21039);
        gmk2.bij(this.getGUID());
        gmk2.bik(this.getGUID());
        this.MessageDelegator.abd(gmk2);
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            this.gvx().aac(352, this.gvx().adc(352));
            return;
        }
        super.aaf(afu2);
    }
}

