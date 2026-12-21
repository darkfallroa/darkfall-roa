// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lno
extends cgf
implements cgj {
    SFGUID bdxt = null;
    dpv rha = null;
    private final SFSpecialEffectAtomFactory bdxu = new SFSpecialEffectAtomFactory();
    private final String bdxv = "red_sprite.dds";
    private final int bdxw = 16;
    private SFSpecialEffectRenderEffect2DAtom bdxx = null;
    private final SFVector3 bdxy = new SFVector3(0.0f, 10.0f, 0.0f);
    private final SFVector3 bdxz = new SFVector3(1.5707964f, 0.0f, 0.0f);
    private final SFColorRGBA bdya = SFColorRGBA.BRIGHT_WHITE;
    private final SFColorRGBA bdyb = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private final float bdyc = 1.0f;
    private double StartTime = 0.0;
    private double gcg = 0.0;
    private SFGameTime CurrentTime = null;
    private boolean bdyd = false;
    private boolean bdye = false;
    private nir bdyf = null;
    private nir aivs = null;
    private nir aivt = null;
    private double bdyg = 0.0;
    private SFVector3 ppg = null;
    private SFVector3 ppi = null;
    private final boolean bdyh = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.qii();
        this.qij();
    }

    private void qii() {
        if (!this.bdyd) {
            return;
        }
        if (this.gcg <= this.CurrentTime.TotalTime) {
            nhv.aav(0, "SFEventSFXManager", "checkDeathCamera() STOPPING DEATHCAMERA!");
            this.bdyd = false;
            this.bdye = true;
            this.aivs = this.aivt;
            this.ppg = this.ppi;
            this.StartTime = this.CurrentTime.TotalTime;
            this.bdyg = this.gcg = this.CurrentTime.TotalTime + 1.0;
            this.bdxx.setVisible(false);
            return;
        }
        double d = this.CurrentTime.TotalTime - this.StartTime;
        float f = (float)(d / (this.gcg - this.StartTime));
        SFVector3 sFVector3 = SFVector3.lerp(this.ppg, this.ppi, f);
        float f2 = (float)(d / (this.bdyg - this.StartTime));
        if (f2 >= 0.99f) {
            f2 = 0.99f;
        }
        nir nir2 = new nir();
        nir2.aac(this.aivs, this.aivt, f2);
        this.aay(sFVector3, nir2);
        this.bdxx.setVisible(true);
        float f3 = f * f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        SFVector2 sFVector2 = new SFVector2();
        int n = SFDarkfallConfig.bpja;
        int n2 = SFDarkfallConfig.bpjb;
        sFVector2.x = (float)n / 16.0f;
        sFVector2.y = (float)n2 / 16.0f;
        this.bdxx.setScaling(sFVector2);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, f3);
        this.bdxx.setColor(sFColorRGBA);
    }

    private void qij() {
        if (!this.bdye) {
            return;
        }
        if (this.gcg <= this.CurrentTime.TotalTime) {
            nhv.aav(0, "SFEventSFXManager", "checkDeathCamera() STOPPING LIFECAMERA!");
            this.bdye = false;
            this.acx(this.bdxt, this.rha.jst());
            this.aad(false, this.bdxt);
            this.aad(true, this.rha.jst());
            return;
        }
        double d = this.CurrentTime.TotalTime - this.StartTime;
        float f = (float)(d / (this.gcg - this.StartTime));
        SFVector3 sFVector3 = null;
        sFVector3 = f < 1.0f ? SFVector3.lerp(this.ppg, this.ppi, f) : this.ppi;
        f = (float)(d / (this.bdyg - this.StartTime));
        if (f >= 0.99f) {
            f = 0.99f;
        }
        nir nir2 = new nir();
        nir2.aac(this.aivs, this.aivt, f);
        this.aay(sFVector3, nir2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.rha != null);
            this.qik();
            this.qio();
        }
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void qik() {
        this.jhw();
    }

    public void qil() {
        this.blf(this.rha.jst());
    }

    private void qim() {
        assert (this.rha != null);
        float f = cqq.bhi(1);
        this.aay(this.ppg, this.bdyf);
        this.acx(this.rha.jst(), this.bdxt);
        this.aad(false, this.rha.jst());
        this.aad(true, this.bdxt);
        this.StartTime = this.CurrentTime.TotalTime;
        this.gcg = this.StartTime + ((double)f - this.CurrentTime.FrameTime * 2.0);
        this.aivs = this.bdyf;
        if (this.aivs == null) {
            this.aivs = new nir();
        }
        SFVector3 sFVector3 = new SFVector3(this.bdxz);
        sFVector3.y = (float)(Math.PI * 2 * Math.random());
        this.aivt = new nir(sFVector3);
        this.bdyg = this.StartTime + ((double)f * 1.0 - this.CurrentTime.FrameTime * 2.0);
        this.ppi = new SFVector3(this.ppg);
        this.ppi.add(this.bdxy);
        this.bdyd = true;
        this.bdye = false;
    }

    private void aay(SFVector3 sFVector3, nir nir2) {
        assert (this.bdxt != null);
        mhb mhb2 = (mhb)this.MessageDelegator.aae(2049);
        mhb2.blu(this.GUID);
        mhb2.bgk(this.bdxt);
        mhb2.cqj(12);
        mhb2.setRotation(nir2);
        mhb2.setPosition(sFVector3);
        mhb2.agx(sFVector3);
        this.MessageDelegator.aaa(mhb2);
    }

    private void jhw() {
        this.bdxt = this.MessageDelegator.kbu();
        mgy mgy2 = (mgy)this.MessageDelegator.aae(2051);
        mgy2.dpe(1);
        mgy2.blu(this.getGUID());
        mgy2.bgk(this.bdxt);
        mgy2.aod(this.rha.jhf());
        mgy2.aoe(this.rha.jhg());
        mgy2.ccs(this.rha.jhi());
        mgy2.ccr(this.rha.jhh());
        mgy2.aof(this.rha.jhj());
        mgy2.aog(this.rha.jhk());
        mgy2.aoh(this.rha.jhl());
        mgy2.aoi(this.rha.jhm());
        mgy2.setActive(false);
        this.MessageDelegator.aaa(mgy2);
    }

    private void aad(boolean bl, SFGUID sFGUID) {
        assert (sFGUID != null);
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.setActive(bl);
        mha2.bgk(sFGUID);
        mha2.blu(this.getGUID());
        mha2.dpg(256);
        this.MessageDelegator.aaa(mha2);
    }

    private void acx(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.bgk(sFGUID2);
        mha2.bmf(sFGUID);
        mha2.blu(this.getGUID());
        mha2.dpg(512);
        this.MessageDelegator.aaa(mha2);
    }

    public dpv qin() {
        return this.rha;
    }

    public void aab(dpv dpv2) {
        this.rha = dpv2;
    }

    private void blf(SFGUID sFGUID) {
        mgz mgz2 = (mgz)this.MessageDelegator.aae(2050);
        mgz2.dpf(1);
        mgz2.bgk(sFGUID);
        mgz2.blu(this.getGUID());
        this.MessageDelegator.aaa(mgz2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 2306: {
                mqw mqw2 = (mqw)sFResponseBase;
                this.ppg = mqw2.getPosition();
                this.bdyf = mqw2.getRotation();
                this.qim();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void qio() {
        this.bdxx = (SFSpecialEffectRenderEffect2DAtom)this.bdxu.createSpecialEffectAtom(15);
        this.bdxx.setTextureName("red_sprite.dds");
        this.bdxx.setVisible(false);
        this.bdxx.setGUID(this.MessageDelegator.kbu());
        int n = SFDarkfallConfig.bpja;
        int n2 = SFDarkfallConfig.bpjb;
        SFVector2 sFVector2 = new SFVector2();
        this.bdxx.setUseClipping(false);
        this.bdxx.setUseRotation(false);
        this.bdxx.setUseScaling(true);
        this.bdxx.setTranslation(new SFVector2(0.0f, 0.0f));
        sFVector2.x = (float)n / 16.0f;
        sFVector2.y = (float)n2 / 16.0f;
        this.bdxx.setScaling(sFVector2);
        this.bdxx.setColor(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
        this.MessageDelegator.aaa(this.bdxx);
    }
}

