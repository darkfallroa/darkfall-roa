// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class fiz
extends aay {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffectRenderEffect2DAtom geJ = null;
    private ehl geK = null;
    private double StartTime = 0.0;
    private double aDn = 0.0;
    private double geL = 0.0;
    private double geM = 0.0;
    private boolean geN = false;
    private boolean geO = false;
    private SFColorRGBA StartColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private float geP = 0.0f;
    private float geQ = 0.1f;
    private SFGameTime geR;
    private SFSpecialEffectAudio2DAtom[] geS = null;
    private int geT;

    @Override
    public aay bF() {
        fiz fiz2 = new fiz();
        return fiz2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (this.Initialized);
        this.geR = sFGameTime;
        this.H(sFGameTime);
        this.I(sFGameTime);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.aQh();
            this.aQi();
            this.Initialized = true;
        }
    }

    @Override
    public void b(efr efr2, float f2) {
        if (efr2.getType() == 352) {
            float f3 = efr2.OX() - f2;
            float f4 = this.acE.vK().aup().ps(efr2.getType());
            this.p(f3, f4);
        }
    }

    public void p(float f2, float f3) {
        if (f2 > 0.0f) {
            return;
        }
        float f4 = -f2 / f3;
        if (f2 < 0.0f) {
            if (f4 > this.geP) {
                this.geN = true;
            }
            if (f4 > this.geQ) {
                this.geO = true;
            }
        }
    }

    private void H(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.geN) {
            this.geN = false;
            int n2 = hip.idk;
            int n3 = hip.idl;
            int n4 = 256;
            int n5 = 128;
            this.geJ.setVisible(true);
            this.StartTime = sFGameTime.TotalTime + 0.1;
            this.aDn = this.StartTime + 0.2;
            SFVector2 sFVector2 = new SFVector2();
            sFVector2.x = (float)n2 / (float)n4;
            sFVector2.y = (float)n3 / (float)n4;
            this.geJ.setScaling(sFVector2);
            this.tx(0);
        }
        if (sFGameTime.TotalTime > this.aDn && this.geJ.isVisible()) {
            this.geJ.setVisible(false);
        }
        if (sFGameTime.TotalTime >= this.StartTime && sFGameTime.TotalTime <= this.aDn) {
            float f2 = (float)((sFGameTime.TotalTime - this.StartTime) / (this.aDn - this.StartTime));
            f2 = izc.r(f2, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
            this.geJ.setColor(sFColorRGBA);
        }
    }

    private void I(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.geO) {
            this.geL = sFGameTime.TotalTime;
            this.geM = sFGameTime.TotalTime + (double)0.3f;
            this.geK.setStartTime((float)this.geL);
            this.geK.fz((float)this.geM);
            this.geK.fA(0.7853982f);
            this.geO = false;
        }
        if (sFGameTime.TotalTime > (double)this.geK.aCR()) {
            return;
        }
        float f2 = this.geK.fy((float)sFGameTime.TotalTime);
        jei jei2 = new jei(f2, 0.0f, 0.0f);
        assert (this.acF != null);
        this.acF.I(jei2);
    }

    private void tx(int n2) {
        if (this.geS != null && n2 < this.geS.length && this.geS[n2] != null && this.geS[n2].isInitialized()) {
            this.geS[n2].playAudio();
        }
    }

    private void aQh() {
        this.geJ = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.geJ.setTextureName("sfx_bloodsplatter_frame_01.dds");
        this.geJ.setVisible(false);
        this.geJ.setGUID(this.MessageDelegator.DT());
        int n2 = 256;
        int n3 = 256;
        int n4 = hip.idk;
        int n5 = hip.idl;
        SFVector2 sFVector2 = new SFVector2();
        this.geJ.setUseClipping(false);
        this.geJ.setUseRotation(false);
        this.geJ.setUseScaling(true);
        this.geJ.setTranslation(new SFVector2(0.0f, 0.0f));
        sFVector2.x = (float)n4 / (float)n2;
        sFVector2.y = (float)n5 / (float)n3;
        this.geJ.setScaling(sFVector2);
        this.geJ.setColor(this.StartColor);
        this.MessageDelegator.a(this.geJ);
        this.geK = new ehl();
    }

    private void aQi() {
        this.geT = 1;
        int n2 = 0;
        this.geS = new SFSpecialEffectAudio2DAtom[this.geT];
        this.geS[n2] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.geS[n2].setDefaultValues();
        this.geS[n2].setXMLFileName("Audio/2headshotself.xml");
        this.geS[n2].setPlaying(false);
        this.geS[n2].setLooping(false);
        this.geS[n2].setPlayingOnce(false);
        this.geS[n2].setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.geS[n2]);
    }

    @Override
    public void cleanUp() {
        if (this.geJ != null) {
            this.MessageDelegator.bv(this.geJ.getGUID());
            this.geJ = null;
        }
        super.cleanUp();
    }
}

