// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cqu
extends cgf {
    private final SFPhysicalObject quh;
    private boolean qui = false;
    private boolean quj = false;
    private String MeshXML = null;
    private SFGUID quk = null;
    private SFVector3 qul = null;
    private nir qum = null;
    private SFVector3 qun = null;
    private nir quo = null;
    private boolean qup = true;
    private double quq = 0.0;
    private static final double qur = 12.0;
    private static final double qus = 10.0;
    private int hal = 0;
    private boolean qut = false;
    private SFVector3 quu = new SFVector3();
    private nir quv = new nir();
    private SFVector3 quw = null;
    private nir qux = null;

    public cqu(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        this.quh = sFPhysicalObject;
        this.fcd();
    }

    public boolean gvj() {
        return this.MessageDelegator.fcs().TotalTime > this.quq + 12.0 && this.quj;
    }

    public void aoc(boolean bl) {
        this.qup = bl;
        if (this.quj) {
            this.gvo();
            this.aan(this.quu, this.quv);
        }
    }

    public void gvk() {
        assert (this.quh.gvu());
        this.qup = !this.qup;
        this.quq = this.MessageDelegator.fcs().TotalTime;
        this.qut = true;
        this.gvm();
        gdm gdm2 = (gdm)this.MessageDelegator.aap(1045, this.quh.getGUID(), this.quh.getGUID());
        gdm2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gdm2.aivu = this.qup;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)(this.MessageDelegator.fcs().TotalTime + 10.0);
        gxo2.aiwv = gdm2;
        this.MessageDelegator.abd(gxo2);
    }

    public void aaa(boolean bl, double d) {
        if (!this.quj) {
            return;
        }
        assert (!this.quh.gvu());
        this.qup = bl;
        this.quq = d;
        this.qut = true;
        this.gvm();
        if (this.quh.gdz() != null) {
            SFVector3 sFVector3 = this.quh.gdz().gav();
            sFVector3.add(this.qul);
            this.aab(sFVector3, SFSpecialEffectConstants.yfx);
        }
    }

    private void fcd() {
        this.qul = new SFVector3();
        this.qum = new nir();
        this.qun = new SFVector3();
        this.quo = new nir();
        assert (this.quh.gdz() != null);
        if (this.quh.gdz() == null) {
            nhv.aav(5, "SFGateManager", "setupAttachPoints() meshobhect == null");
            return;
        }
        Map map2 = afl.acb(this.quh.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint Structure Gate Open");
        if (afk2 == null) {
            assert (false);
        } else {
            this.qun = new SFVector3(afk2.amy());
            this.quo = new nir(afk2.getRotation());
        }
        if ((afk2 = (afk)map2.get("AttachPoint Structure Gate Closed")) == null) {
            assert (false);
        } else {
            this.qul = new SFVector3(afk2.amy());
            this.qum = new nir(afk2.getRotation());
        }
    }

    public void remove() {
        if (this.quj) {
            this.MessageDelegator.aoi(this.getGUID());
        } else {
            this.qui = true;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.qut) {
            if (this.quh.gdz() != null && this.quh.gdz().gaw() != null && this.quh.gdz().gay() != null && !this.quh.gdz().gaw().equals(this.quw)) {
                this.quw = this.quh.gdz().gav();
                this.qux = this.quh.gdz().gax();
                this.gvo();
                this.aan(this.quu, this.quv);
            }
        } else {
            this.gvl();
        }
    }

    private void gvl() {
        nir nir2;
        nir nir3;
        SFVector3 sFVector3;
        SFVector3 sFVector32;
        if (this.quh.gvu()) {
            int n = nsl.ajp(this.MessageDelegator.fcs().TotalTime);
            if (n == this.hal) {
                return;
            }
            this.hal = n;
        }
        if (this.qup) {
            sFVector32 = this.qun;
            sFVector3 = this.qul;
            nir3 = this.quo;
            nir2 = this.qum;
        } else {
            sFVector32 = this.qul;
            sFVector3 = this.qun;
            nir3 = this.qum;
            nir2 = this.quo;
        }
        float f = (float)((this.MessageDelegator.fcs().TotalTime - this.quq) / 10.0);
        f = nhd.aax(f, 0.0f, 1.0f);
        SFVector3 sFVector33 = SFVector3.lerp(sFVector32, sFVector3, f);
        nir nir4 = nir.aab(nir3, nir2, f);
        this.aao(sFVector33, nir4);
        this.aan(this.quu, this.quv);
        if (this.quq + 10.0 < this.MessageDelegator.fcs().TotalTime) {
            this.qut = false;
            this.gvn();
        }
    }

    private void gvm() {
        if (this.quh.gvu()) {
            return;
        }
    }

    private void aab(SFVector3 sFVector3, int n) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.adm(sFVector3);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    private void gvn() {
        if (this.quh.gvu()) {
            afs afs2 = this.quh.gvx().acz(1408);
            if (afs2 == null) {
                return;
            }
            afs2.acc(this.qup);
            return;
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 1: {
                this.aaa((mqd)sFResourceResponseBase);
            }
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void aaa(mqd mqd2) {
        this.quj = true;
        if (mqd2.kph() != 0) {
            assert (false);
            this.quk = null;
            if (this.qui) {
                this.MessageDelegator.aoi(this.getGUID());
            }
        } else {
            this.quk = mqd2.bsf();
            if (this.qui) {
                this.MessageDelegator.aoi(this.getGUID());
            } else {
                if (this.quh.gdz() != null) {
                    this.quw = new SFVector3(this.quh.gdz().gaw());
                    this.qux = new nir(this.quh.gdz().gay());
                }
                this.gvo();
                this.aan(this.quu, this.quv);
            }
        }
    }

    private void aan(SFVector3 sFVector3, nir nir2) {
        if (this.quk == null) {
            return;
        }
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.eer = this.quk;
        miz2.acom = false;
        miz2.ajnu = false;
        miz2.afs = this.getGUID();
        miz2.blac = 8;
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        this.MessageDelegator.aaa(miz2);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.MeshXML == null) {
            return;
        }
        this.gbf();
    }

    private void gvo() {
        if (this.quh.gdz() == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3(this.quh.gdz().gaw());
        nir nir2 = new nir(this.quh.gdz().gay());
        if (this.qup) {
            sFVector3.add(nir2.akc(this.qul));
            nir2.aco(this.qum);
        } else {
            sFVector3.add(nir2.akc(this.qun));
            nir2.aco(this.quo);
        }
        this.quu = sFVector3;
        this.quv = nir2;
    }

    private void aao(SFVector3 sFVector3, nir nir2) {
        if (this.quh.gdz() == null) {
            return;
        }
        SFVector3 sFVector32 = new SFVector3(this.quh.gdz().gaw());
        nir nir3 = new nir(this.quh.gdz().gay());
        sFVector32.add(nir3.akc(sFVector3));
        nir3.aco(nir2);
        this.quu = sFVector32;
        this.quv = nir3;
    }

    private void gbf() {
        if (this.quh.gdz() != null) {
            this.quw = this.quh.gdz().gav();
            this.qux = this.quh.gdz().gax();
        }
        this.gvo();
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.quh.gvu()) {
            mpd2.dua(8);
        } else {
            mpd2.dua(4);
        }
        mpd2.ahm(this.GUID);
        mpd2.blu(this.GUID);
        mpd2.bmk(this.MeshXML);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.quu);
        mpd2.setRotation(this.quv);
        mpd2.amu(SFResourceConstants.uvz);
        this.MessageDelegator.aaa(mpd2);
    }

    private void gvp() {
        if (this.quk == null) {
            return;
        }
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiuy);
        mjc2.ahm(this.quk);
        this.MessageDelegator.aaa(mjc2);
        this.quk = null;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.gvp();
    }

    public final boolean gvq() {
        return this.qup;
    }

    public final void aod(boolean bl) {
        this.qup = bl;
    }

    public final String gvr() {
        return this.MeshXML;
    }

    public final void setMeshXML(String string) {
        this.MeshXML = string;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5635: {
                this.aab((gdv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gdv gdv2) {
        gdw gdw2 = (gdw)this.MessageDelegator.aap(5636, this.GUID, gdv2.aej());
        this.MessageDelegator.aab(gdv2, gdw2);
        gdw2.aiwq = gdv2.lib();
        if ((gdv2.lib() & 1) != 0) {
            gdw2.nla = null;
        }
        if ((gdv2.lib() & 4) != 0) {
            gdw2.dhp = this.quk;
        }
        this.MessageDelegator.abd(gdw2);
    }
}

