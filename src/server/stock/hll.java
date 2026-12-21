// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class hll
extends esw
implements lct {
    SFGUID ioD = null;
    gqz acF = null;
    private final SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private final String ioE = "red_sprite.dds";
    private final int ioF = 16;
    private SFSpecialEffectRenderEffect2DAtom ioG = null;
    private final SFVector3 ioH = new SFVector3(0.0f, 10.0f, 0.0f);
    private final SFVector3 ioI = new SFVector3(1.5707964f, 0.0f, 0.0f);
    private final SFColorRGBA StartColor = SFColorRGBA.BRIGHT_WHITE;
    private final SFColorRGBA EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private final float ioJ = 1.0f;
    private double StartTime = 0.0;
    private double aDn = 0.0;
    private SFGameTime CurrentTime = null;
    private boolean ioK = false;
    private boolean ioL = false;
    private jei ioM = null;
    private jei QX = null;
    private jei QY = null;
    private double ioN = 0.0;
    private SFVector3 aDj = null;
    private SFVector3 aDk = null;
    private final boolean ioO = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.bsk();
        this.bsl();
    }

    private void bsk() {
        if (!this.ioK) {
            return;
        }
        if (this.aDn <= this.CurrentTime.TotalTime) {
            dkh.c(0, "SFEventSFXManager", "checkDeathCamera() STOPPING DEATHCAMERA!");
            this.ioK = false;
            this.ioL = true;
            this.QX = this.QY;
            this.aDj = this.aDk;
            this.StartTime = this.CurrentTime.TotalTime;
            this.ioN = this.aDn = this.CurrentTime.TotalTime + 1.0;
            this.ioG.setVisible(false);
            return;
        }
        double d2 = this.CurrentTime.TotalTime - this.StartTime;
        float f2 = (float)(d2 / (this.aDn - this.StartTime));
        SFVector3 sFVector3 = SFVector3.lerp(this.aDj, this.aDk, f2);
        float f3 = (float)(d2 / (this.ioN - this.StartTime));
        if (f3 >= 0.99f) {
            f3 = 0.99f;
        }
        jei jei2 = new jei();
        jei2.c(this.QX, this.QY, f3);
        this.r(sFVector3, jei2);
        this.ioG.setVisible(true);
        float f4 = f2 * f2;
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        SFVector2 sFVector2 = new SFVector2();
        int n2 = hip.idk;
        int n3 = hip.idl;
        sFVector2.x = (float)n2 / 16.0f;
        sFVector2.y = (float)n3 / 16.0f;
        this.ioG.setScaling(sFVector2);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, f4);
        this.ioG.setColor(sFColorRGBA);
    }

    private void bsl() {
        if (!this.ioL) {
            return;
        }
        if (this.aDn <= this.CurrentTime.TotalTime) {
            dkh.c(0, "SFEventSFXManager", "checkDeathCamera() STOPPING LIFECAMERA!");
            this.ioL = false;
            this.M(this.ioD, this.acF.Jr());
            this.b(false, this.ioD);
            this.b(true, this.acF.Jr());
            return;
        }
        double d2 = this.CurrentTime.TotalTime - this.StartTime;
        float f2 = (float)(d2 / (this.aDn - this.StartTime));
        SFVector3 sFVector3 = null;
        sFVector3 = f2 < 1.0f ? SFVector3.lerp(this.aDj, this.aDk, f2) : this.aDk;
        f2 = (float)(d2 / (this.ioN - this.StartTime));
        if (f2 >= 0.99f) {
            f2 = 0.99f;
        }
        jei jei2 = new jei();
        jei2.c(this.QX, this.QY, f2);
        this.r(sFVector3, jei2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.acF != null);
            this.bsm();
            this.bsq();
        }
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void bsm() {
        this.biu();
    }

    public void bsn() {
        this.jd(this.acF.Jr());
    }

    private void bso() {
        assert (this.acF != null);
        float f2 = gdt.vF(1);
        this.r(this.aDj, this.ioM);
        this.M(this.acF.Jr(), this.ioD);
        this.b(false, this.acF.Jr());
        this.b(true, this.ioD);
        this.StartTime = this.CurrentTime.TotalTime;
        this.aDn = this.StartTime + ((double)f2 - this.CurrentTime.FrameTime * 2.0);
        this.QX = this.ioM;
        if (this.QX == null) {
            this.QX = new jei();
        }
        SFVector3 sFVector3 = new SFVector3(this.ioI);
        sFVector3.y = (float)(Math.PI * 2 * Math.random());
        this.QY = new jei(sFVector3);
        this.ioN = this.StartTime + ((double)f2 * 1.0 - this.CurrentTime.FrameTime * 2.0);
        this.aDk = new SFVector3(this.aDj);
        this.aDk.add(this.ioH);
        this.ioK = true;
        this.ioL = false;
    }

    private void r(SFVector3 sFVector3, jei jei2) {
        assert (this.ioD != null);
        fhv fhv2 = (fhv)this.MessageDelegator.ef(2049);
        fhv2.i(this.GUID);
        fhv2.ba(this.ioD);
        fhv2.qT(12);
        fhv2.setRotation(jei2);
        fhv2.setPosition(sFVector3);
        fhv2.D(sFVector3);
        this.MessageDelegator.a(fhv2);
    }

    private void biu() {
        this.ioD = this.MessageDelegator.DT();
        bjn bjn2 = (bjn)this.MessageDelegator.ef(2051);
        bjn2.hX(1);
        bjn2.i(this.getGUID());
        bjn2.ba(this.ioD);
        bjn2.cr(this.acF.On());
        bjn2.cs(this.acF.Oo());
        bjn2.hZ(this.acF.Oq());
        bjn2.hY(this.acF.Op());
        bjn2.ct(this.acF.Or());
        bjn2.cu(this.acF.Os());
        bjn2.cv(this.acF.Ot());
        bjn2.cw(this.acF.Ou());
        bjn2.setActive(false);
        this.MessageDelegator.a(bjn2);
    }

    private void b(boolean bl2, SFGUID sFGUID) {
        assert (sFGUID != null);
        cxg cxg2 = (cxg)this.MessageDelegator.ef(2054);
        cxg2.setActive(bl2);
        cxg2.ba(sFGUID);
        cxg2.i(this.getGUID());
        cxg2.mL(256);
        this.MessageDelegator.a(cxg2);
    }

    private void M(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        cxg cxg2 = (cxg)this.MessageDelegator.ef(2054);
        cxg2.ba(sFGUID2);
        cxg2.eT(sFGUID);
        cxg2.i(this.getGUID());
        cxg2.mL(512);
        this.MessageDelegator.a(cxg2);
    }

    public gqz bsp() {
        return this.acF;
    }

    public void b(gqz gqz2) {
        this.acF = gqz2;
    }

    private void jd(SFGUID sFGUID) {
        kfx kfx2 = (kfx)this.MessageDelegator.ef(2050);
        kfx2.Hf(1);
        kfx2.ba(sFGUID);
        kfx2.i(this.getGUID());
        this.MessageDelegator.a(kfx2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 2306: {
                cwr cwr2 = (cwr)sFResponseBase;
                this.aDj = cwr2.getPosition();
                this.ioM = cwr2.getRotation();
                this.bso();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void bsq() {
        this.ioG = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.ioG.setTextureName("red_sprite.dds");
        this.ioG.setVisible(false);
        this.ioG.setGUID(this.MessageDelegator.DT());
        int n2 = hip.idk;
        int n3 = hip.idl;
        SFVector2 sFVector2 = new SFVector2();
        this.ioG.setUseClipping(false);
        this.ioG.setUseRotation(false);
        this.ioG.setUseScaling(true);
        this.ioG.setTranslation(new SFVector2(0.0f, 0.0f));
        sFVector2.x = (float)n2 / 16.0f;
        sFVector2.y = (float)n3 / 16.0f;
        this.ioG.setScaling(sFVector2);
        this.ioG.setColor(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
        this.MessageDelegator.a(this.ioG);
    }
}

