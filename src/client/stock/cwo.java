// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwo
extends cgf {
    private static final String sax = "creature/horse_tail_01.xml";
    private static final String cobn = "creature/swift_horse_tail_01.xml";
    private static final String say = "Herre_min_hatt.xml";
    private static final String saz = "se_horse_gallopp";
    private static int sba = -1;
    private static final int sbb = 1;
    private int sbc = 0;
    private int sbd = -1;
    private int sbe = -1;
    private SFGUID sbf = null;
    private boolean sbg = false;
    private boolean sbh = false;
    private SFGUID sbi = null;
    private SFGUID sbj = null;
    private cyp sbk = null;
    private rmc cobo = null;
    private static boolean cobp = false;

    public void doTick(SFGameTime sFGameTime) {
        this.hls();
        this.ado(sFGameTime);
    }

    private void aag(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        try {
            this.cobo = rmc.cll(sFAnimatedMeshObjectClient.gar());
        }
        catch (Throwable throwable) {
            this.aae(throwable);
        }
    }

    private void ado(SFGameTime sFGameTime) {
        if (this.cobo == null || this.sbk == null) {
            return;
        }
        try {
            if (!this.cobo.aaa(sFGameTime, this.sbk, this.MessageDelegator, this.getGUID())) {
                this.cobo = null;
            }
        }
        catch (Throwable throwable) {
            this.aae(throwable);
        }
    }

    private void aae(Throwable throwable) {
        this.cobo = null;
        if (cobp) {
            return;
        }
        cobp = true;
        nhv.aav(5, "SFMountSFXManager", "Mount footprints failed and are off for this mount (logged once): " + String.valueOf(throwable));
        throwable.printStackTrace();
    }

    private void hls() {
        if (this.sbk == null) {
            return;
        }
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.sbk.gdz();
        neg neg2 = sFAnimatedMeshObjectClient.gct();
        if (neg2 == null || neg2.booy == null) {
            return;
        }
        int n = nnk.dzi(neg2.booy.sol());
        int n2 = 666;
        if (neg2.booz != null) {
            n2 = nnk.dzi(neg2.booz.sol());
        }
        int n3 = 0;
        switch (n) {
            case 917504: {
                n3 = 1;
                break;
            }
            default: {
                n3 = 0;
            }
        }
        if (n3 != this.sbc) {
            int n4 = this.bkw(n3);
            if (this.sbg) {
                this.sbh = true;
                this.sbe = n4;
            } else {
                if (this.sbf != null) {
                    this.hlt();
                }
                if (n3 != 0) {
                    this.bkv(n4);
                }
            }
            this.sbc = n3;
        }
    }

    private void bkv(int n) {
        if (n > 0) {
            this.sbd = n;
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
            gsk2.avf(false);
            gsk2.ayt(true);
            gsk2.setTargetObjectGUID(this.sbk.gdz().gau());
            gsk2.adm(this.sbk.gdz().gav());
            gsk2.setSpecialEffectType(n);
            gsk2.abu(0.0f);
            gsk2.ays(true);
            gsk2.setStartTime(0.0);
            gsk2.ctm(0);
            gsk2.blt(1);
            this.MessageDelegator.abd(gsk2);
            this.sbg = true;
        }
    }

    private void hlt() {
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.getGUID(), net.bpfw);
        gsm2.avf(false);
        gsm2.ajtn = 1;
        gsm2.hjp = this.sbf;
        this.MessageDelegator.abd(gsm2);
        this.sbf = null;
    }

    private int bkw(int n) {
        return -1;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (sba < 0) {
            sba = SFSpecialEffectConstants.ago(saz);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13059: {
                assert (this.sbf == null);
                this.sbg = false;
                gse gse2 = (gse)sFMessageBase;
                this.sbf = gse2.hjp;
                if (!this.sbh) break;
                if (this.sbe != this.sbd) {
                    this.hlt();
                }
                this.sbh = false;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public cyp hlu() {
        return this.sbk;
    }

    public void aab(cyp cyp2) {
        this.sbk = cyp2;
        assert (this.sbk.gdz() instanceof SFAnimatedMeshObjectClient);
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.sbk.gdz();
        this.aag(sFAnimatedMeshObjectClient);
        if (sFAnimatedMeshObjectClient.gba() != SFResourceConstants.uxb && sFAnimatedMeshObjectClient.gba() != SFResourceConstants.cebr) {
            return;
        }
        this.hlv();
    }

    private String xbn() {
        if (this.sbk != null && this.sbk.gdz() instanceof SFAnimatedMeshObjectClient) {
            SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.sbk.gdz();
            String string = res.ciq(sFAnimatedMeshObjectClient.gar());
            if (string != null) {
                return string;
            }
            if (sFAnimatedMeshObjectClient.gba() == SFResourceConstants.cebr) {
                return cobn;
            }
        }
        return sax;
    }

    public void hlv() {
        this.sbi = this.MessageDelegator.kbu();
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        assert (mpd2 != null);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(this.xbn());
        mpd2.ahm(this.sbi);
        mpd2.amu(0);
        mpd2.blu(this.getGUID());
        mpd2.bmm("");
        mpd2.bml("");
        this.MessageDelegator.aaa(mpd2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 1: {
                mqd mqd2 = (mqd)sFResourceResponseBase;
                if (!mqd2.bsf().equals(this.sbi)) break;
                if (mqd2.kph() != 0) {
                    return;
                }
                Map map2 = afl.acb(this.sbk.gdz().getFileName());
                assert (map2 != null);
                afk afk2 = (afk)map2.get("AttachPoint_Mount_Horse_Tail");
                if (afk2 == null) {
                    return;
                }
                this.sbj = this.MessageDelegator.kbu();
                mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
                mlc2.csq(1);
                mlc2.abr(afk2.getRotation());
                mlc2.abq(afk2.amy());
                mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                mlc2.ayg(false);
                mlc2.axs(this.sbj);
                mlc2.aev(false);
                mlc2.bim(this.sbk.gdz().gau());
                mlc2.bin(this.sbi);
                mlc2.aby(afk2.amx());
                mlc2.blu(this.getGUID());
                mlc2.avf(true);
                mlc2.bjk(true);
                this.MessageDelegator.aaa(mlc2);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void cleanUp() {
        mfr mfr2;
        super.cleanUp();
        this.cobo = null;
        if (this.sbi != null) {
            mfr2 = (mjc)this.MessageDelegator.aae(1026);
            assert (mfr2 != null);
            ((mje)mfr2).ahm(this.sbi);
            mfr2.blu(this.getGUID());
            ((mjc)mfr2).cqn(mjc.aiuy);
            this.MessageDelegator.aaa(mfr2);
            this.MessageDelegator.bel(this.sbi);
            this.sbi = null;
        }
        if (this.sbj != null) {
            mfr2 = (mlc)this.MessageDelegator.aae(775);
            ((mlc)mfr2).csq(2);
            ((mlk)mfr2).axs(this.sbj);
            mfr2.blu(this.getGUID());
            mfr2.avf(true);
            this.MessageDelegator.aaa(mfr2);
            this.MessageDelegator.bel(this.sbj);
            this.sbj = null;
        }
    }
}

