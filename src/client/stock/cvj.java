// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cvj
extends cvi {
    private boolean rvx = false;
    private SFVector3 rvy;
    private nir rvz;
    private String rwa;
    private SFGUID rwb;
    private ckg qvx = null;
    private gdl qvy = null;
    private static final String cjgn = "r_Beneath Roots Storm Marker";
    private static int cjgo = 0;
    private static boolean cjgp = false;
    private cjc cjgq = null;
    private cjc cnyi = null;

    public cvj() {
        super(false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hic();
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = null;
        this.hie();
        this.vsv();
        this.xba();
    }

    private void hib() {
        if (this.gvy() == null) {
            return;
        }
        if (!this.gvy().acw(10432)) {
            return;
        }
        afm afm2 = this.gvy().acx(10432);
        if (afm2 == null) {
            return;
        }
        if (!(afm2 instanceof agi)) {
            return;
        }
        agi agi2 = (agi)afm2;
        this.aoq(agi2.aqc());
    }

    @Override
    public void aad(agi agi2) {
        if (agi2.getType() == 10432) {
            this.aoq(agi2.aqc());
        }
        super.aad(agi2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            this.qvy = gdl2;
            return;
        }
        this.aab(gdl2);
        this.qvy = null;
    }

    private void aoq(String string) {
        if (this.rvy == null || this.rvz == null) {
            this.hif();
        }
        if (this.rvx && this.rwa != null && this.rwa.equalsIgnoreCase(string)) {
            return;
        }
        this.hic();
        this.aor(string);
    }

    private void hic() {
        if (!this.rvx) {
            return;
        }
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.afs = this.GUID;
        mjc2.aiuz = mjc.aiuy;
        mjc2.ahm(this.GUID);
        this.MessageDelegator.aaa(mjc2);
        this.rvx = false;
    }

    private void aor(String string) {
        if (string == null) {
            return;
        }
        if (string.isEmpty()) {
            return;
        }
        if (this.rvy == null || this.rvz == null) {
            return;
        }
        assert (!this.rvx);
        this.rwa = string;
        mis mis2 = (mis)this.MessageDelegator.aae(1041);
        mis2.ajnu = false;
        mis2.acom = false;
        mis2.afs = this.getGUID();
        mis2.eer = this.getGUID();
        mis2.gnq = string;
        nts.aaa(mis2);
        mis2.Position = this.rvy;
        mis2.Rotation = this.rvz;
        this.MessageDelegator.aaa(mis2);
        this.rvx = true;
    }

    @Override
    public void gwm() {
        super.gwm();
        this.hif();
        this.hib();
        this.hid();
        this.vsu();
        this.xaz();
        if (this.qvy != null) {
            this.aab(this.qvy);
            this.qvy = null;
        }
    }

    @Override
    public void gwn() {
        super.gwn();
        this.hie();
        this.vsv();
        this.xba();
    }

    private static int vst() {
        if (cjgp) {
            return cjgo;
        }
        if (SFGamelogicInfo.sby() == null) {
            return 0;
        }
        cjgo = SFGamelogicInfo.sby().arm(cjgn);
        cjgp = true;
        return cjgo;
    }

    private void vsu() {
        int n = cvj.vst();
        if (n <= 0) {
            return;
        }
        if (this.getResourceType() != n) {
            return;
        }
        cjc cjc2 = this.gdz();
        if (cjc2 == null) {
            return;
        }
        this.vsv();
        this.cjgq = cjc2;
        qwd.aag(cjc2);
    }

    private void vsv() {
        if (this.cjgq == null) {
            return;
        }
        qwd.aah(this.cjgq);
        this.cjgq = null;
    }

    private void xaz() {
        int n = rpp.fih(this.getResourceType());
        if (n == 0) {
            return;
        }
        cjc cjc2 = this.gdz();
        if (cjc2 == null) {
            return;
        }
        this.xba();
        this.cnyi = cjc2;
        rpp.aaa(cjc2, n);
    }

    private void xba() {
        if (this.cnyi == null) {
            return;
        }
        rpp.aah(this.cnyi);
        this.cnyi = null;
    }

    private void hid() {
        Integer n = (Integer)SFGamelogicInfo.sef().get(this.getResourceType());
        if (n == null) {
            return;
        }
        this.rwb = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.rwb;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        gsk2.ajtk = 0;
        this.MessageDelegator.abd(gsk2);
    }

    private void hie() {
        if (this.rwb == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rwb;
        this.MessageDelegator.abd(gsm2);
        this.rwb = null;
    }

    private void hif() {
        if (this.rvy != null && this.rvz != null) {
            return;
        }
        assert (this.gdz() != null);
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        if (map2 == null) {
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint Object Owner Display");
        if (afk2 == null) {
            return;
        }
        this.rvy = new SFVector3();
        this.rvz = new nir();
        afk2.aaa(this.gdz().gaw(), this.gdz().gay(), this.rvy, this.rvz);
    }

    private void aab(gdl gdl2) {
        assert (this.gdz() != null);
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = new ckg();
        this.qvx.ams(false);
        this.qvx.amt(false);
        this.qvx.aad(this.gdz());
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.initialize();
    }
}

