// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectTargetingLine
extends SFSpecialEffect {
    private SFVector3 TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 TargetSpaceDirection = new SFVector3(0.0f, 0.0f, 1.0f);
    private bds PositionSensor = null;
    private float MaxLength = 100.0f;
    private float LineWidth = 0.2f;
    private SFColorRGBA LineColor = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private SFSpecialEffectLineMeshAtom LineMeshAtom = null;
    private kli PosRelation = null;
    private String TextureName = "";
    private boolean HasTexture = false;
    private String AttachPointName = "";
    private float UVScaleFactor = -1.0f;
    private float TexSpeedU = 0.0f;
    private float TexSpeedV = 0.0f;
    private float TexPanU = 0.0f;
    private float TexPanV = 0.0f;
    private float MinDistanceToIgnoreCollision = 1.0f;
    float kqG = -1.0f;

    public SFSpecialEffectTargetingLine() {
        this.EffectClassType = 98;
    }

    @Override
    public void initializeSpecialEffect() {
        SFObjectSpaceManager sFObjectSpaceManager;
        kof kof2;
        super.initializeSpecialEffect();
        if (this.TargetObjectGUID == null) {
            return;
        }
        this.PositionSensor = this.setupPositionalSensorOnTargetObject();
        if (this.AttachPointName.length() > 0 && (kof2 = (sFObjectSpaceManager = this.MessageDelegator.aKm().bkz()).br(this.TargetObjectGUID)) != null) {
            Map map2 = (Map)hsj.bwc().get(kof2.getObjectDescriptionFilename());
            if (map2 == null) {
                dkh.c(5, this.getClass().getName(), "initializeSpecialEffect() : couldnt find attach points for object " + kof2.getObjectDescriptionFilename());
                return;
            }
            dqc dqc2 = (dqc)map2.get(this.AttachPointName);
            if (dqc2 == null) {
                dkh.c(5, this.getClass().getName(), "initializeSpecialEffect() : couldnt find attaach point " + this.AttachPointName + " for object " + kof2.getObjectDescriptionFilename());
                return;
            }
            this.TargetOffset.add(dqc2.kD());
        }
    }

    public void updateLineMesh(float f2) {
        if (f2 == this.kqG) {
            return;
        }
        this.kqG = f2;
        boolean bl2 = false;
        if (this.LineMeshAtom == null) {
            this.LineMeshAtom = (SFSpecialEffectLineMeshAtom)this.getAtomFactory().createSpecialEffectAtom(9);
            bl2 = true;
            this.LineMeshAtom.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
            this.LineMeshAtom.setRotation(new jei());
            this.LineMeshAtom.setTextureName(this.TextureName);
            this.LineMeshAtom.setGUID(this.MessageDelegator.DT());
            this.LineMeshAtom.setHasTexture(this.HasTexture);
            this.LineMeshAtom.setGlobalColor(this.LineColor);
            this.LineMeshAtom.setLineWidth(this.LineWidth);
            this.LineMeshAtom.setTransformPoints(true);
            this.LineMeshAtom.setAmbientColor(new lkp(this.TexPanU, this.TexSpeedV, this.TexSpeedU, this.TexPanV));
        }
        SFVector3[] sFVector3Array = new SFVector3[]{new SFVector3(0.0f, 0.0f, 0.0f), this.TargetSpaceDirection.createCopy()};
        sFVector3Array[1].multiply(f2);
        sFVector3Array[0].add(this.TargetOffset);
        sFVector3Array[1].add(this.TargetOffset);
        if (this.UVScaleFactor < 0.0f) {
            this.LineMeshAtom.setUVScale(new SFVector2(1.0f, 1.0f));
        } else {
            this.LineMeshAtom.setUVScale(new SFVector2(f2 / this.UVScaleFactor, 1.0f));
        }
        this.LineMeshAtom.setPoints(sFVector3Array);
        if (bl2) {
            this.MessageDelegator.a(this.LineMeshAtom);
        }
    }

    @Override
    public void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.LineMeshAtom != null) {
            this.MessageDelegator.bv(this.LineMeshAtom.getGUID());
        }
    }

    @Override
    public void doTickSpecialEffect() {
        if (this.PositionSensor == null) {
            return;
        }
        if (!this.PositionSensor.JU()) {
            return;
        }
        SFVector3 sFVector3 = this.TargetOffset.createCopy();
        SFVector3 sFVector32 = this.TargetSpaceDirection.createCopy();
        SFVector3 sFVector33 = this.PositionSensor.getPosition();
        jei jei2 = this.PositionSensor.getRotation();
        sFVector3 = jei2.cx(sFVector3);
        sFVector3.add(sFVector33);
        sFVector32 = jei2.cx(sFVector32);
        if (this.isRelationEffect() && this.LineMeshAtom != null && this.LineMeshAtom.isResourceAssembledOK() && this.PosRelation == null) {
            this.PosRelation = this.setupPositionalRelation(this.TargetObjectGUID, this.LineMeshAtom.getGUID(), 1);
        }
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.setLength(this.MaxLength);
        dho2.i(this.GUID);
        dho2.vp(0);
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector32);
        dho2.ey(true);
        this.MessageDelegator.a(dho2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 4866) {
            bpi bpi2 = (bpi)sFResponseBase;
            int n2 = -1;
            float f2 = this.MaxLength;
            for (int i2 = 0; i2 < bpi2.cKr.length; ++i2) {
                if (bpi2.cKp[i2].equals(this.TargetObjectGUID) || bpi2.cKp[i2].equals(this.SourceObjectGUID) || bpi2.cKr[i2] < this.MinDistanceToIgnoreCollision || n2 != -1 && !(bpi2.cKr[i2] < f2)) continue;
                n2 = i2;
                f2 = bpi2.cKr[i2];
            }
            this.updateLineMesh(f2);
        }
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectTargetingLine sFSpecialEffectTargetingLine = (SFSpecialEffectTargetingLine)sFSpecialEffect;
        sFSpecialEffectTargetingLine.TargetOffset = this.TargetOffset.createCopy();
        sFSpecialEffectTargetingLine.TargetSpaceDirection = this.TargetSpaceDirection.createCopy();
        sFSpecialEffectTargetingLine.MaxLength = this.MaxLength;
        sFSpecialEffectTargetingLine.LineWidth = this.LineWidth;
        sFSpecialEffectTargetingLine.LineColor = this.LineColor;
        sFSpecialEffectTargetingLine.TextureName = this.TextureName;
        sFSpecialEffectTargetingLine.HasTexture = this.HasTexture;
        sFSpecialEffectTargetingLine.AttachPointName = this.AttachPointName;
        sFSpecialEffectTargetingLine.UVScaleFactor = this.UVScaleFactor;
        sFSpecialEffectTargetingLine.TexSpeedU = this.TexSpeedU;
        sFSpecialEffectTargetingLine.TexSpeedV = this.TexSpeedV;
        sFSpecialEffectTargetingLine.TexPanU = this.TexPanU;
        sFSpecialEffectTargetingLine.TexPanV = this.TexPanV;
        sFSpecialEffectTargetingLine.MinDistanceToIgnoreCollision = this.MinDistanceToIgnoreCollision;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public SFVector3 getTargetSpaceDirection() {
        return this.TargetSpaceDirection;
    }

    public void setTargetSpaceDirection(SFVector3 sFVector3) {
        this.TargetSpaceDirection = sFVector3;
    }

    public float getMaxLength() {
        return this.MaxLength;
    }

    public void setMaxLength(float f2) {
        this.MaxLength = f2;
    }

    public float getLineWidth() {
        return this.LineWidth;
    }

    public void setLineWidth(float f2) {
        this.LineWidth = f2;
    }

    public SFColorRGBA getLineColor() {
        return this.LineColor;
    }

    public void setLineColor(SFColorRGBA sFColorRGBA) {
        this.LineColor = sFColorRGBA;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public SFSpecialEffectLineMeshAtom getLineMeshAtom() {
        return this.LineMeshAtom;
    }

    public void setLineMeshAtom(SFSpecialEffectLineMeshAtom sFSpecialEffectLineMeshAtom) {
        this.LineMeshAtom = sFSpecialEffectLineMeshAtom;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl2) {
        this.HasTexture = bl2;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public float getUVScaleFactor() {
        return this.UVScaleFactor;
    }

    public void setUVScaleFactor(float f2) {
        this.UVScaleFactor = f2;
    }

    public float getTexSpeedU() {
        return this.TexSpeedU;
    }

    public void setTexSpeedU(float f2) {
        this.TexSpeedU = f2;
    }

    public float getTexSpeedV() {
        return this.TexSpeedV;
    }

    public void setTexSpeedV(float f2) {
        this.TexSpeedV = f2;
    }

    public float getTexPanU() {
        return this.TexPanU;
    }

    public void setTexPanU(float f2) {
        this.TexPanU = f2;
    }

    public float getTexPanV() {
        return this.TexPanV;
    }

    public void setTexPanV(float f2) {
        this.TexPanV = f2;
    }

    public float getMinDistanceToIgnoreCollision() {
        return this.MinDistanceToIgnoreCollision;
    }

    public void setMinDistanceToIgnoreCollision(float f2) {
        this.MinDistanceToIgnoreCollision = f2;
    }
}

