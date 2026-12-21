// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwq
extends cgf {
    private cuv oxy = null;
    private nmy sbo = null;
    private cwr sbp = null;
    private static String sbq = "waw/hum_u_eye_l_01.xml";
    private static String sbr = "waw/hum_u_eye_r_01.xml";
    private SFGUID qmw = null;
    private SFGUID qmz = null;
    private SFGUID sbs = null;
    private SFGUID sbt = null;
    private boolean qmy = false;
    private boolean qmv = false;
    private boolean sbu = false;
    private int sbv = 0;
    private int sbw = -1;
    private boolean sbx = false;
    private boolean sby = false;

    public cuv fvk() {
        return this.oxy;
    }

    public cwr hlz() {
        return this.sbp;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
        this.sbp.aaa(this.oxy);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.sbp = new cwr();
        this.sbp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.sbp);
    }

    public void doTick(SFGameTime sFGameTime) {
        this.abn(sFGameTime);
        this.abm(sFGameTime);
        this.sbp.doTick(sFGameTime);
    }

    public final void api(boolean bl) {
        if (this.sby) {
            return;
        }
        if (bl) {
            if (this.qmw != null && this.qmz != null) {
                return;
            }
            this.gqk();
        } else {
            if (this.qmw == null && this.qmz == null) {
                return;
            }
            this.gql();
        }
    }

    private void abm(SFGameTime sFGameTime) {
        if (!this.sbu || this.sbx) {
            return;
        }
        assert (this.oxy.gdz() instanceof SFAnimatedMeshObjectClient);
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        neg neg2 = sFAnimatedMeshObjectClient.gct();
        if (neg2 == null) {
            return;
        }
        if (neg2.booy == null) {
            return;
        }
        int n = nnk.dzi(neg2.booy.sol());
        int n2 = 666;
        if (neg2.booz != null) {
            n2 = nnk.dzi(neg2.booz.sol());
        }
        int n3 = -1;
        switch (n) {
            case 65536: 
            case 131072: 
            case 327680: 
            case 655360: 
            case 0x140000: 
            case 0x150000: {
                n3 = 0;
                break;
            }
            case 393216: {
                n3 = 3;
                break;
            }
            case 196608: 
            case 262144: 
            case 524288: 
            case 589824: 
            case 720896: 
            case 786432: 
            case 917504: {
                n3 = 1;
                break;
            }
            case 851968: {
                n3 = 1;
                break;
            }
            default: {
                n3 = 1;
            }
        }
        if (neg2.booz != null) {
            int n4 = nnk.dzi(neg2.booz.soi());
            if (sFGameTime.TotalTime < neg2.bopb + (double)neg2.booz.sok() || neg2.booz.isLooping()) {
                switch (n4) {
                    case 0x1000000: 
                    case 0x3000000: 
                    case 0x4000000: 
                    case 0x6000000: {
                        n3 = 1;
                        break;
                    }
                    case 0x2000000: {
                        n3 = 2;
                        break;
                    }
                }
            }
        }
        this.sbw = n3;
        this.sbo.dys(n3);
        this.sbo.doTick(sFGameTime);
    }

    private void abn(SFGameTime sFGameTime) {
        if (this.sbu || this.sbx) {
            return;
        }
        if (this.qmy && this.qmv && sFGameTime.TickCount > this.sbv) {
            this.hma();
        }
    }

    private void hma() {
        this.sbo = new nmy();
        this.sbo.setGUID(this.MessageDelegator.kbu());
        if (this.qmw == null) {
            return;
        }
        if (this.qmz == null) {
            return;
        }
        this.sbo.bly(this.qmw);
        this.sbo.bma(this.qmz);
        this.sbo.blz(this.sbs);
        this.sbo.bmb(this.sbt);
        this.MessageDelegator.aaa(this.sbo);
        this.sbo.snn();
        this.sbu = true;
    }

    private void gqk() {
        int n = this.oxy.getResourceType();
        sbq = SFDarkfallConstants.aba(n);
        sbr = SFDarkfallConstants.abb(n);
        this.qmw = this.MessageDelegator.kbu();
        this.qmz = this.MessageDelegator.kbu();
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        assert (mpd2 != null);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(sbq);
        mpd2.ahm(this.qmw);
        mpd2.amu(0);
        mpd2.blu(this.getGUID());
        mpd2.bmm("");
        mpd2.bml("");
        this.MessageDelegator.aaa(mpd2);
        mpd2 = (mpd)this.MessageDelegator.aag(1);
        assert (mpd2 != null);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(sbr);
        mpd2.ahm(this.qmz);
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
                if (mqd2.bsf().equals(this.qmw)) {
                    if (mqd2.kph() != 0) {
                        return;
                    }
                    Map map2 = afl.acb(this.oxy.gdz().getFileName());
                    assert (map2 != null);
                    afk afk2 = (afk)map2.get("AttachPoint_Left Eye");
                    if (afk2 == null) {
                        return;
                    }
                    this.qmv = true;
                    this.sbs = this.MessageDelegator.kbu();
                    mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
                    mlc2.csq(1);
                    mlc2.abr(afk2.getRotation());
                    mlc2.abq(afk2.amy());
                    mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                    mlc2.ayg(false);
                    mlc2.axs(this.sbs);
                    mlc2.aev(false);
                    mlc2.bim(this.oxy.gwd());
                    mlc2.bin(this.qmw);
                    mlc2.aby(afk2.amx());
                    mlc2.blu(this.getGUID());
                    mlc2.bjk(true);
                    mlc2.blu(this.getGUID());
                    this.MessageDelegator.aaa(mlc2);
                    this.sbv = this.MessageDelegator.fcs().TickCount + 2;
                    break;
                }
                if (!mqd2.bsf().equals(this.qmz)) break;
                if (mqd2.kph() != 0) {
                    return;
                }
                Map map3 = afl.acb(this.oxy.gdz().getFileName());
                assert (map3 != null);
                afk afk3 = (afk)map3.get("AttachPoint_Right Eye");
                if (afk3 == null) {
                    return;
                }
                this.qmy = true;
                this.sbt = this.MessageDelegator.kbu();
                mlc mlc3 = (mlc)this.MessageDelegator.aae(775);
                mlc3.csq(1);
                mlc3.abr(afk3.getRotation());
                mlc3.abq(afk3.amy());
                mlc3.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                mlc3.ayg(false);
                mlc3.axs(this.sbt);
                mlc3.aev(false);
                mlc3.bim(this.oxy.gwd());
                mlc3.bin(this.qmz);
                mlc3.aby(afk3.amx());
                mlc3.blu(this.getGUID());
                mlc3.bjk(false);
                mlc3.blu(this.getGUID());
                mlc3.avf(true);
                this.MessageDelegator.aaa(mlc3);
                this.sbv = this.MessageDelegator.fcs().TickCount + 2;
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        this.gql();
        this.MessageDelegator.aoi(this.sbp.getGUID());
    }

    private void gql() {
        mfr mfr2;
        if (this.sbo != null) {
            this.sbo.sno();
            this.MessageDelegator.aoi(this.sbo.getGUID());
        }
        if (this.qmw != null) {
            mfr2 = (mjc)this.MessageDelegator.aae(1026);
            assert (mfr2 != null);
            ((mje)mfr2).ahm(this.qmw);
            mfr2.blu(this.getGUID());
            ((mjc)mfr2).cqn(mjc.aiuy);
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.qmz != null) {
            mfr2 = (mjc)this.MessageDelegator.aae(1026);
            assert (mfr2 != null);
            ((mje)mfr2).ahm(this.qmz);
            mfr2.blu(this.getGUID());
            ((mjc)mfr2).cqn(mjc.aiuy);
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.sbs != null) {
            mfr2 = (mlc)this.MessageDelegator.aae(775);
            ((mlc)mfr2).csq(2);
            ((mlk)mfr2).axs(this.sbs);
            mfr2.blu(this.getGUID());
            mfr2.avf(true);
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.sbt != null) {
            mfr2 = (mlc)this.MessageDelegator.aae(775);
            ((mlc)mfr2).csq(2);
            ((mlk)mfr2).axs(this.sbt);
            mfr2.blu(this.getGUID());
            mfr2.avf(true);
            this.MessageDelegator.aaa(mfr2);
        }
        this.sbo = null;
        this.qmy = false;
        this.qmv = false;
        this.sbu = false;
        this.sbv = 0;
        this.sbw = -1;
        this.qmw = null;
        this.qmz = null;
        this.sbs = null;
        this.sbt = null;
        this.sbx = true;
    }

    public void hlx() {
        this.sby = true;
        this.gql();
    }
}

