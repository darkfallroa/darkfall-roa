// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class erm
extends esw
implements lct {
    public static boolean fyj = true;
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffectRenderEffect2DAtom fyk = null;
    private SFSpecialEffectRenderEffect2DAtom fyl = null;
    private SFSpecialEffectRenderEffect2DAtom fym = null;
    private SFSpecialEffectRenderEffect2DAtom fyn = null;
    private SFSpecialEffectRenderEffect2DAtom fyo = null;
    private String fyp = "ls_backdrop.dds";
    private int fyq = 1024;
    private int fyr = 1024;
    private String fys = "ls_vortex_01.dds";
    private int fyt = 512;
    private int fyu = 512;
    private String fyv = "ls_vortex_02.dds";
    private int fyw = 512;
    private int fyx = 512;
    private String fyy = "ls_frame.dds";
    private int fyz = 1024;
    private int fyA = 1024;
    private String[] fyB = new String[]{"ls_element_01.dds", "ls_element_02.dds", "ls_element_03.dds", "ls_element_04.dds", "ls_element_05.dds", "ls_element_06.dds", "ls_element_07.dds"};
    private int fyC = 1024;
    private int fyD = 1024;
    private float fyE = Math.abs(0.01f);
    private boolean Enabled = false;
    private float fyF = 0.001f;
    private float fyG = 0.0023f;
    private float fyH = -0.0037f;
    private float fyI = 0.3f;
    private float fyJ = 0.3f;
    private float fyK = 0.9f;
    private float fyL = 0.9f;
    private boolean fyM = true;
    private boolean fyN = false;
    private boolean fyO = true;
    private boolean fyP = false;
    private float fyQ = 0.05f;
    private float fyR = 0.01f;

    public erm() {
        this.GUID = bvd.cVW;
    }

    @Override
    public void initialize() {
        if (hip.bqz() || hip.bqA()) {
            this.enable();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFVector2 sFVector2;
        if (!this.Enabled || hip.bqD() || hip.bqE()) {
            return;
        }
        this.fyn.setRotation(this.fyn.getRotation() + this.fyF);
        this.fyo.setRotation(this.fyo.getRotation() + this.fyG);
        if (this.fyk != null) {
            sFVector2 = new SFVector2();
            sFVector2.x = (float)hip.idk / (float)this.fyq;
            sFVector2.y = (float)hip.idl / (float)this.fyr;
            this.fyk.setScaling(sFVector2);
        }
        if (this.fyn != null) {
            sFVector2 = new SFVector2();
            sFVector2.x = (float)hip.idk / (float)this.fyt * 2.0f;
            sFVector2.y = (float)hip.idl / (float)this.fyu * 2.0f;
            this.fyn.setScaling(sFVector2);
        }
        if (this.fyo != null) {
            sFVector2 = new SFVector2();
            sFVector2.x = (float)hip.idk / (float)this.fyw;
            sFVector2.y = (float)hip.idl / (float)this.fyx;
            this.fyo.setScaling(sFVector2);
        }
        if (this.fym != null) {
            sFVector2 = new SFVector2();
            sFVector2.x = (float)hip.idk / (float)this.fyz;
            sFVector2.y = (float)hip.idl / (float)this.fyA;
            this.fym.setScaling(sFVector2);
        }
        if (this.fyl != null) {
            sFVector2 = new SFVector2();
            sFVector2.x = (float)hip.idk / (float)this.fyC;
            sFVector2.y = (float)hip.idl / (float)this.fyD;
            SFVector2 sFVector22 = new SFVector2();
            if (sFVector2.y > sFVector2.x) {
                sFVector2.y = sFVector2.x;
            }
            if (sFVector2.x > sFVector2.y) {
                sFVector2.x = sFVector2.y;
            }
            float f2 = sFVector2.y;
            int n2 = (int)((float)this.fyC * f2);
            int n3 = hip.idk - n2;
            sFVector22.x += (float)(n3 /= 2);
            this.fyl.setTranslation(sFVector22);
            this.fyl.setScaling(sFVector2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11072: {
                this.a((ebo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ebo ebo2) {
        if (ebo2.fdC) {
            this.enable();
        } else {
            this.disable();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public void enable() {
        dkh.c(0, "SFLevelLoaderScreen", "enable() ENABLING ?");
        if (this.Enabled || hip.bqD() || hip.bqE()) {
            return;
        }
        cze.ams().setLoadScreenVisible(true);
        if (!fyj) {
            return;
        }
        dkh.c(0, "SFLevelLoaderScreen", "enable() ENABLING yes");
        SFVector2 sFVector2 = new SFVector2();
        this.fyk = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.fyk.setTextureName(this.fyp);
        this.fyk.setVisible(true);
        this.fyk.setTranslation(new SFVector2(0.0f, 0.0f));
        this.fyk.setUseClipping(false);
        this.fyk.setUseRotation(false);
        this.fyk.setUseScaling(true);
        sFVector2.x = (float)hip.idk / (float)this.fyq;
        sFVector2.y = (float)hip.idl / (float)this.fyr;
        this.fyk.setScaling(sFVector2);
        this.fyk.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.fyk.setGUID(this.MessageDelegator.DT());
        this.fyk.setZ(0.0f + this.fyE);
        this.MessageDelegator.a(this.fyk);
        this.fyn = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.fyn.setTextureName(this.fys);
        this.fyn.setVisible(true);
        this.fyn.setUseClipping(false);
        this.fyn.setUseRotation(true);
        this.fyn.setUseScaling(true);
        sFVector2.x = (float)hip.idk / (float)this.fyt;
        sFVector2.y = (float)hip.idl / (float)this.fyu;
        this.fyn.setScaling(sFVector2);
        this.fyn.setColor(SFColorRGBA.BRIGHT_WHITE);
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)this.fyt / 2.0f;
        sFVector3.y = (float)this.fyu / 2.0f;
        sFVector3.z = 0.0f;
        SFVector2 sFVector22 = new SFVector2((float)hip.idk / 2.0f, (float)hip.idl / 2.0f);
        this.fyn.setTranslation(sFVector22);
        this.fyn.setRotationCenter(sFVector3);
        this.fyn.setZ(0.0f + this.fyE * 2.0f);
        this.fyn.setGUID(this.MessageDelegator.DT());
        this.fyn.setRotation(0.0f);
        this.MessageDelegator.a(this.fyn);
        this.fyo = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.fyo.setTextureName(this.fyv);
        this.fyo.setVisible(true);
        this.fyo.setUseClipping(false);
        this.fyo.setUseRotation(true);
        this.fyo.setUseScaling(true);
        sFVector2 = new SFVector2();
        sFVector2.x = (float)hip.idk / (float)this.fyw;
        sFVector2.y = (float)hip.idl / (float)this.fyx;
        this.fyo.setScaling(sFVector2);
        this.fyo.setColor(SFColorRGBA.BRIGHT_WHITE);
        sFVector3 = new SFVector3();
        sFVector3.x = (float)this.fyw / 2.0f;
        sFVector3.y = (float)this.fyx / 2.0f;
        sFVector3.z = 0.0f;
        this.fyo.setTranslation(sFVector22);
        this.fyo.setRotationCenter(sFVector3);
        this.fyo.setZ(0.0f + this.fyE * 3.0f);
        this.fyo.setGUID(this.MessageDelegator.DT());
        this.fyo.setRotation(1.0f);
        this.MessageDelegator.a(this.fyo);
        this.fym = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        this.fym.setTextureName(this.fyy);
        this.fym.setVisible(true);
        this.fym.setTranslation(new SFVector2(0.0f, 0.0f));
        this.fym.setUseClipping(false);
        this.fym.setUseRotation(false);
        this.fym.setUseScaling(true);
        sFVector2.x = (float)hip.idk / (float)this.fyz;
        sFVector2.y = (float)hip.idl / (float)this.fyA;
        this.fym.setScaling(sFVector2);
        this.fym.setColor(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.fym.setGUID(this.MessageDelegator.DT());
        this.fym.setZ(0.0f + 5.0f * this.fyE);
        this.MessageDelegator.a(this.fym);
        this.fyl = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
        int n2 = (int)((double)this.fyB.length * Math.random());
        if (n2 < 0 || n2 >= this.fyB.length) {
            n2 = this.fyB.length - 1;
        }
        String string = this.fyB[n2];
        this.fyl.setTextureName(string);
        this.fyl.setVisible(true);
        this.fyl.setTranslation(new SFVector2(0.0f, 0.0f));
        this.fyl.setUseClipping(false);
        this.fyl.setUseRotation(false);
        this.fyl.setUseScaling(true);
        this.fyl.setTranslation(new SFVector2(0.0f, 0.0f));
        sFVector2.x = (float)hip.idk / (float)this.fyC;
        sFVector2.y = (float)hip.idl / (float)this.fyD;
        SFVector2 sFVector23 = new SFVector2();
        if (sFVector2.y > sFVector2.x) {
            sFVector2.y = sFVector2.x;
        }
        if (sFVector2.x > sFVector2.y) {
            sFVector2.x = sFVector2.y;
        }
        float f2 = sFVector2.y;
        int n3 = (int)((float)this.fyC * f2);
        int n4 = hip.idk - n3;
        sFVector23.x += (float)(n4 /= 2);
        this.fyl.setTranslation(sFVector23);
        this.fyl.setScaling(sFVector2);
        this.fyl.setColor(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.fyl.setGUID(this.MessageDelegator.DT());
        this.fyl.setZ(0.0f + 4.0f * this.fyE);
        this.MessageDelegator.a(this.fyl);
        this.Enabled = true;
    }

    public void disable() {
        dkh.c(0, "SFLevelLoaderScreen", "disable() DISABLING ?");
        cze.ams().setLoadScreenVisible(false);
        if (!fyj) {
            return;
        }
        if (!this.Enabled || hip.bqD() || hip.bqE()) {
            return;
        }
        dkh.c(0, "SFLevelLoaderScreen", "disable() DISABLING yes");
        this.Enabled = false;
        this.MessageDelegator.bv(this.fyk.getGUID());
        this.MessageDelegator.bv(this.fyn.getGUID());
        this.MessageDelegator.bv(this.fyo.getGUID());
        this.MessageDelegator.bv(this.fym.getGUID());
        this.MessageDelegator.bv(this.fyl.getGUID());
    }

    private boolean a(SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom, boolean bl2, SFGameTime sFGameTime, float f2, float f3, float f4) {
        SFColorRGBA sFColorRGBA = sFSpecialEffectRenderEffect2DAtom.getColor();
        if (bl2) {
            float f5 = sFColorRGBA.a + f4;
            if (f5 > f2) {
                f5 = f2;
                bl2 = false;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f5, true);
            sFSpecialEffectRenderEffect2DAtom.setColor(sFColorRGBA);
        } else {
            float f6 = sFColorRGBA.a - f4;
            if (f6 <= f3) {
                f6 = f3;
                bl2 = true;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f6, true);
            sFSpecialEffectRenderEffect2DAtom.setColor(sFColorRGBA);
        }
        return bl2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }
}

