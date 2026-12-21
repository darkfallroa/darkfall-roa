// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFColor;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightAtom
extends SFSpecialEffectAtom {
    public static final int CREATE_LIGHT = 2;
    public static final int MODIFY_RANGE = 4;
    public static final int MODIFY_POSITION = 8;
    public static final int MODIFY_DIRECTION = 16;
    public static final int MODIFY_COLOR_AMBIENT = 32;
    public static final int MODIFY_COLOR_DIFFUSE = 64;
    public static final int MODIFY_COLOR_SPECULAR = 128;
    private int LightEffectType = 0;
    private float StartRange = 10.0f;
    private float EndRange = 150.0f;
    private SFVector3 StartPosition;
    private SFVector3 EndPosition;
    private SFVector3 StartDirection;
    private SFVector3 EndDirection;
    private SFColor StartColorAmbient = new SFColor();
    private SFColor EndColorAmbient = new SFColor();
    private SFColor StartColorDiffuse = new SFColor();
    private SFColor EndColorDiffuse = new SFColor();
    private SFColor StartColorSpecular = new SFColor();
    private SFColor EndColorSpecular = new SFColor();
    private SFGUID LightGUID;
    private afc PointLight = null;

    SFSpecialEffectLightAtom() {
        this.AtomClassType = 8;
    }

    public int getLightEffectType() {
        return this.LightEffectType;
    }

    public void setLightEffectType(int n2) {
        this.LightEffectType = n2;
    }

    public float getStartRange() {
        return this.StartRange;
    }

    public void setStartRange(float f2) {
        this.StartRange = f2;
    }

    public float getEndRange() {
        return this.EndRange;
    }

    public void setEndRange(float f2) {
        this.EndRange = f2;
    }

    public SFVector3 getStartPosition() {
        return this.StartPosition;
    }

    public void setStartPosition(SFVector3 sFVector3) {
        this.StartPosition = sFVector3;
    }

    public SFVector3 getEndPosition() {
        return this.EndPosition;
    }

    public void setEndPosition(SFVector3 sFVector3) {
        this.EndPosition = sFVector3;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public SFVector3 getEndDirection() {
        return this.EndDirection;
    }

    public void setEndDirection(SFVector3 sFVector3) {
        this.EndDirection = sFVector3;
    }

    public SFColor getStartColorAmbient() {
        return this.StartColorAmbient;
    }

    public void setStartColorAmbient(SFColor sFColor) {
        this.StartColorAmbient = sFColor;
    }

    public SFColor getStartColorDiffuse() {
        return this.StartColorDiffuse;
    }

    public void setStartColorDiffuse(SFColor sFColor) {
        this.StartColorDiffuse = sFColor;
    }

    public SFColor getStartColorSpecular() {
        return this.StartColorSpecular;
    }

    public void setStartColorSpecular(SFColor sFColor) {
        this.StartColorSpecular = sFColor;
    }

    public SFColor getEndColorAmbient() {
        return this.EndColorAmbient;
    }

    public void setEndColorAmbient(SFColor sFColor) {
        this.EndColorAmbient = sFColor;
    }

    public SFColor getEndColorDiffuse() {
        return this.EndColorDiffuse;
    }

    public void setEndColorDiffuse(SFColor sFColor) {
        this.EndColorDiffuse = sFColor;
    }

    public SFColor getEndColorSpecular() {
        return this.EndColorSpecular;
    }

    public void setEndColorSpecular(SFColor sFColor) {
        this.EndColorSpecular = sFColor;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.doEffect();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createLightObject();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (this.PointLight != null) {
            this.MessageDelegator.bv(this.PointLight.getGUID());
            this.PointLight = null;
        }
    }

    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
        SFSpecialEffectLightAtom sFSpecialEffectLightAtom = (SFSpecialEffectLightAtom)sFSpecialEffectAtom;
        sFSpecialEffectLightAtom.setLightEffectType(this.LightEffectType);
        sFSpecialEffectLightAtom.setStartRange(this.StartRange);
        sFSpecialEffectLightAtom.setEndRange(this.EndRange);
        sFSpecialEffectLightAtom.setStartPosition(new SFVector3(this.StartPosition));
        sFSpecialEffectLightAtom.setEndPosition(new SFVector3(this.EndPosition));
        sFSpecialEffectLightAtom.setStartDirection(this.StartDirection);
        sFSpecialEffectLightAtom.setEndDirection(this.EndDirection);
        sFSpecialEffectLightAtom.setStartColorAmbient(new SFColor(this.StartColorAmbient));
        sFSpecialEffectLightAtom.setEndColorAmbient(new SFColor(this.EndColorAmbient));
        sFSpecialEffectLightAtom.setStartColorDiffuse(new SFColor(this.StartColorDiffuse));
        sFSpecialEffectLightAtom.setEndColorDiffuse(new SFColor(this.EndColorDiffuse));
        sFSpecialEffectLightAtom.setStartColorSpecular(new SFColor(this.StartColorSpecular));
        sFSpecialEffectLightAtom.setEndColorSpecular(new SFColor(this.EndColorSpecular));
    }

    private void createLightObject() {
        this.PointLight = new afc();
        this.PointLight.setGUID(this.MessageDelegator.DT());
        this.PointLight.setRange(this.StartRange);
        this.PointLight.setPosition(null);
        this.PointLight.a(this.StartColorAmbient);
        this.PointLight.b(this.StartColorDiffuse);
        this.PointLight.c(this.StartColorSpecular);
        this.MessageDelegator.a(this.PointLight);
    }

    private void doEffect() {
        if (this.PointLight == null) {
            return;
        }
        float f2 = (float)((this.MessageDelegator.yx().TotalTime - this.StartTime) / this.Duration);
        assert ((double)f2 <= 1.0) : "Lerp is bigger than 1.0";
        fcw fcw2 = (fcw)this.MessageDelegator.a(1537, this.GUID, this.PointLight.getGUID());
        fcw2.gh(this.PointLight.getGUID());
        int n2 = 4;
        if ((this.LightEffectType & 4) > 0) {
            n2 |= 0x100;
            float f3 = this.lerp(f2, this.StartRange, this.EndRange);
            fcw2.setRange(f3);
        }
        if ((this.LightEffectType & 0x10) > 0) {
            // empty if block
        }
        if ((this.LightEffectType & 0x20) > 0) {
            n2 |= 8;
            SFColor sFColor = this.lerpSFColor(f2, this.StartColorAmbient, this.EndColorAmbient);
            fcw2.a(sFColor);
        }
        if ((this.LightEffectType & 0x40) > 0) {
            n2 |= 0x10;
            SFColor sFColor = this.lerpSFColor(f2, this.StartColorDiffuse, this.EndColorDiffuse);
            fcw2.b(sFColor);
        }
        if ((this.LightEffectType & 0x80) > 0) {
            n2 |= 0x20;
            SFColor sFColor = this.lerpSFColor(f2, this.StartColorSpecular, this.EndColorSpecular);
            fcw2.c(sFColor);
        }
        if ((this.LightEffectType & 8) > 0) {
            n2 |= 0x80;
            SFVector3 sFVector3 = SFVector3.lerp(this.StartPosition, this.EndPosition, f2);
            fcw2.setPosition(sFVector3);
        }
        if (n2 != 0) {
            fcw2.sD(n2);
            this.MessageDelegator.w(fcw2);
        }
    }
}

