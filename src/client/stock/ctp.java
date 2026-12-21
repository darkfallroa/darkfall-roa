// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class ctp
extends ctq {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffectRenderEffect2DAtom rgp = null;
    private dpr rgq = null;
    private double StartTime = 0.0;
    private double gcg = 0.0;
    private double rgr = 0.0;
    private double rgs = 0.0;
    private boolean rgt = false;
    private boolean rgu = false;
    private SFColorRGBA StartColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private float rgv = 0.0f;
    private float rgw = 0.1f;
    private SFGameTime rgx;
    private SFSpecialEffectAudio2DAtom[] rgk = null;
    private int rgl;

    @Override
    public ctq hci() {
        ctp ctp2 = new ctp();
        return ctp2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.Initialized);
        this.rgx = sFGameTime;
        this.abk(sFGameTime);
        this.abl(sFGameTime);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.hcl();
            this.hck();
            this.Initialized = true;
        }
    }

    @Override
    public void aac(afu afu2, float f) {
        if (afu2.getType() == 352) {
            float f2 = afu2.aom() - f;
            float f3 = this.rgz.gpr().gvx().adc(afu2.getType());
            this.aaq(f2, f3);
        }
    }

    public void aaq(float f, float f2) {
        if (f > 0.0f) {
            return;
        }
        float f3 = -f / f2;
        if (f < 0.0f) {
            if (f3 > this.rgv) {
                this.rgt = true;
            }
            if (f3 > this.rgw) {
                this.rgu = true;
            }
        }
    }

    private void abk(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.rgt) {
            this.rgt = false;
            int n = SFDarkfallConfig.sab();
            int n2 = SFDarkfallConfig.sac();
            int n3 = 256;
            int n4 = 128;
            this.rgp.setVisible(true);
            this.StartTime = sFGameTime.TotalTime + 0.1;
            this.gcg = this.StartTime + 0.2;
            SFVector2 sFVector2 = new SFVector2();
            sFVector2.x = (float)n / (float)n3;
            sFVector2.y = (float)n2 / (float)n3;
            this.rgp.setScaling(sFVector2);
            this.bjf(0);
        }
        if (sFGameTime.TotalTime > this.gcg && this.rgp.isVisible()) {
            this.rgp.setVisible(false);
        }
        if (sFGameTime.TotalTime >= this.StartTime && sFGameTime.TotalTime <= this.gcg) {
            float f = (float)((sFGameTime.TotalTime - this.StartTime) / (this.gcg - this.StartTime));
            f = nhd.aax(f, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f);
            this.rgp.setColor(sFColorRGBA);
        }
    }

    private void abl(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.rgu) {
            this.rgr = sFGameTime.TotalTime;
            this.rgs = sFGameTime.TotalTime + (double)0.3f;
            this.rgq.setStartTime((float)this.rgr);
            this.rgq.ans((float)this.rgs);
            this.rgq.ant(0.7853982f);
            this.rgu = false;
        }
        if (sFGameTime.TotalTime > (double)this.rgq.jgb()) {
            return;
        }
        float f = this.rgq.anr((float)sFGameTime.TotalTime);
        nir nir2 = new nir(f, 0.0f, 0.0f);
        assert (this.rha != null);
        this.rha.abl(nir2);
    }

    private void bjf(int n) {
        if (this.rgk != null && n < this.rgk.length && this.rgk[n] != null && this.rgk[n].isInitialized()) {
            this.rgk[n].playAudio();
        }
    }

    private void hcl() {
        this.rgp = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.rgp.setTextureName("sfx_bloodsplatter_frame_01.dds");
        this.rgp.setVisible(false);
        this.rgp.setGUID(this.MessageDelegator.kbu());
        int n = 256;
        int n2 = 256;
        int n3 = SFDarkfallConfig.sab();
        int n4 = SFDarkfallConfig.sac();
        SFVector2 sFVector2 = new SFVector2();
        this.rgp.setUseClipping(false);
        this.rgp.setUseRotation(false);
        this.rgp.setUseScaling(true);
        this.rgp.setTranslation(new SFVector2(0.0f, 0.0f));
        sFVector2.x = (float)n3 / (float)n;
        sFVector2.y = (float)n4 / (float)n2;
        this.rgp.setScaling(sFVector2);
        this.rgp.setColor(this.StartColor);
        this.MessageDelegator.aaa(this.rgp);
        this.rgq = new dpr();
    }

    private void hck() {
        this.rgl = 1;
        int n = 0;
        this.rgk = new SFSpecialEffectAudio2DAtom[this.rgl];
        this.rgk[n] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.rgk[n].setDefaultValues();
        this.rgk[n].setXMLFileName("Audio/2headshotself.xml");
        this.rgk[n].setPlaying(false);
        this.rgk[n].setLooping(false);
        this.rgk[n].setPlayingOnce(false);
        this.rgk[n].setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rgk[n]);
    }

    @Override
    public void cleanUp() {
        if (this.rgp != null) {
            this.MessageDelegator.aoi(this.rgp.getGUID());
            this.rgp = null;
        }
        super.cleanUp();
    }
}

