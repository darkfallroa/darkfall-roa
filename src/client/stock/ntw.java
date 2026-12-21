// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ntw
extends cgf {
    private SFGUID ple = null;
    private SFVector3 Position = null;
    private boolean bvru = false;
    private float svb = 100.0f;
    private SFGUID dhk = null;
    private Random bvrn = new Random();
    private int akbm = 0;

    public ntw(SFVector3 sFVector3, boolean bl, float f) {
        assert (sFVector3 != null);
        this.Position = sFVector3;
        this.bvru = bl;
        this.svb = f;
    }

    public void shutdown() {
        if (this.dhk != null) {
            this.asr();
        }
        if (this.ple != null) {
            this.sendObjectRemoveRequest();
        }
    }

    public void aku(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.ple != null) {
            this.akw(sFVector3);
        }
    }

    public boolean fya() {
        if (this.bvru) {
            return this.ple != null && this.dhk != null;
        }
        return this.ple != null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.akv(this.Position);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 1: {
                mqd mqd2 = (mqd)sFResourceResponseBase;
                this.ple = mqd2.bsf();
                if (!this.bvru) break;
                this.sxh();
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                mtm mtm2 = (mtm)sFResponseBase;
                this.dhk = mtm2.ple;
                break;
            }
            case 530: {
                break;
            }
            case 531: {
                break;
            }
            case 4865: {
                break;
            }
            case 6144: {
                mtz mtz2 = (mtz)sFResponseBase;
                this.MessageDelegator.bel(mtz2.agm);
                break;
            }
            case 6145: {
                mua mua2 = (mua)sFResponseBase;
                this.aab(mua2);
                break;
            }
        }
    }

    public void sxf() {
        nir nir2 = new nir(new SFVector3(this.bvrn.nextFloat(), this.bvrn.nextFloat(), this.bvrn.nextFloat()));
        mhl mhl2 = (mhl)this.MessageDelegator.aae(2821);
        mhl2.blu(this.GUID);
        mhl2.dpl(0);
        mhl2.bkrc = this.Position;
        mhl2.xnc = nir2.akc(new SFVector3(0.0f, 1.0f, 0.0f));
        mhl2.bkrd = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
        mhl2.xll = 2.0f;
        mhl2.xlk = nhd.axz(60.0f);
        mhl2.bkrg = new SFGUID[]{this.ple};
        this.MessageDelegator.aaa(mhl2);
    }

    public void ebh(int n) {
        while (this.akbm < n) {
            this.sxg();
        }
    }

    private void sxg() {
        SFGUID sFGUID;
        ++this.akbm;
        nir nir2 = new nir(new SFVector3(this.bvrn.nextFloat(), this.bvrn.nextFloat(), this.bvrn.nextFloat()));
        mov mov2 = (mov)this.MessageDelegator.aae(2308);
        mov2.afs = this.GUID;
        mov2.acom = false;
        mov2.ajnu = false;
        mov2.evk = net.boys;
        mov2.bmrl = false;
        mov2.njs = true;
        mov2.saj = sFGUID = this.MessageDelegator.kbu();
        mov2.GUID = sFGUID;
        mov2.eer = this.GUID;
        mov2.Position = this.Position;
        mov2.Rotation = nir2;
        mov2.StartDirection = nir2.akc(new SFVector3(0.0f, 1.0f, 0.0f));
        mov2.gsn = 200.0f;
        mov2.etu = 10.0f;
        mov2.bmqm = 50.0f;
        mov2.yoq = (float)this.MessageDelegator.fcs().TotalTime;
        mov2.bmqh = true;
        mov2.bmqi = false;
        mov2.bmqj = false;
        mov2.gsp = new SFGUID[]{this.ple};
        mov2.bmqk = true;
        mov2.bmql = true;
        this.MessageDelegator.aaa(mov2);
    }

    private void aab(mua mua2) {
        mow mow2 = (mow)this.MessageDelegator.aae(2310);
        mow2.afs = this.GUID;
        mow2.acom = false;
        mow2.ajnu = false;
        mow2.GUID = mua2.agm;
        mow2.evk = mua2.ple;
        mow2.bmrl = false;
        mow2.njs = false;
        this.MessageDelegator.aaa(mow2);
        --this.akbm;
    }

    private void akv(SFVector3 sFVector3) {
        assert (this.GUID != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(8);
        mpd2.blu(this.GUID);
        mpd2.bmk("prop/all/all_bed001.xml");
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(sFVector3);
        mpd2.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
        mpd2.amu(SFResourceConstants.uen);
        this.MessageDelegator.aaa(mpd2);
    }

    private void sendObjectRemoveRequest() {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.blu(this.GUID);
        mjc2.bjk(false);
        mjc2.avf(false);
        mjc2.aiuz = mjc.aiuy;
        mjc2.eer = this.ple;
        this.MessageDelegator.aaa(mjc2);
    }

    private void akw(SFVector3 sFVector3) {
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.avf(false);
        miz2.blac = 8;
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.bbm = 0.0f;
        miz2.bbn = 0.0f;
        miz2.bbo = 0.0f;
        miz2.blag = 1.0f;
        miz2.ahm(this.ple);
        this.MessageDelegator.aaa(miz2);
    }

    private void sxh() {
        assert (this.ple != null);
        mmf mmf2 = (mmf)this.MessageDelegator.aae(531);
        mmf2.blu(this.GUID);
        mmf2.bjk(true);
        mmf2.avf(false);
        mmf2.bmgb = true;
        mmf2.njs = true;
        mmf2.bmle = false;
        mmf2.dhk = net.bovp;
        mmf2.OuterRadius = this.svb;
        mmf2.nkl = this.ple;
        this.MessageDelegator.aaa(mmf2);
    }

    private void asr() {
        assert (this.dhk != null);
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.blu(this.GUID);
        mmm2.bjk(false);
        mmm2.avf(false);
        mmm2.bll(this.dhk);
        this.MessageDelegator.aaa(mmm2);
    }
}

