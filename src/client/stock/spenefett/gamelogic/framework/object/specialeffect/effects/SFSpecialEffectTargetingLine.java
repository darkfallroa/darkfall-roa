// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectTargetingLine
extends SFSpecialEffect {
    private SFVector3 TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 TargetSpaceDirection = new SFVector3(0.0f, 0.0f, 1.0f);
    private dpq PositionSensor = null;
    private float MaxLength = 100.0f;
    private float LineWidth = 0.2f;
    private SFColorRGBA LineColor = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private SFSpecialEffectLineMeshAtom LineMeshAtom = null;
    private dpp PosRelation = null;
    private String TextureName = "";
    private boolean HasTexture = false;
    private String AttachPointName = "";
    private float UVScaleFactor = -1.0f;
    private float TexSpeedU = 0.0f;
    private float TexSpeedV = 0.0f;
    private float TexPanU = 0.0f;
    private float TexPanV = 0.0f;
    private float MinDistanceToIgnoreCollision = 1.0f;
    float yml = -1.0f;

    public SFSpecialEffectTargetingLine() {
        this.EffectClassType = 99;
    }

    @Override
    public void initializeSpecialEffect() {
        SFObjectSpaceManager sFObjectSpaceManager;
        SFObject sFObject;
        super.initializeSpecialEffect();
        if (this.TargetObjectGUID == null) {
            return;
        }
        this.PositionSensor = this.setupPositionalSensorOnTargetObject();
        if (this.AttachPointName.length() > 0 && (sFObject = (sFObjectSpaceManager = this.MessageDelegator.kbw().kbs()).aad(this.TargetObjectGUID)) != null) {
            Map map2 = (Map)SFGamelogicInfo.scq().get(sFObject.getObjectDescriptionFilename());
            if (map2 == null) {
                nhv.aav(5, this.getClass().getName(), "initializeSpecialEffect() : couldnt find attach points for object " + sFObject.getObjectDescriptionFilename());
                return;
            }
            afk afk2 = (afk)map2.get(this.AttachPointName);
            if (afk2 == null) {
                nhv.aav(5, this.getClass().getName(), "initializeSpecialEffect() : couldnt find attaach point " + this.AttachPointName + " for object " + sFObject.getObjectDescriptionFilename());
                return;
            }
            this.TargetOffset.add(afk2.amy());
        }
    }

    public void updateLineMesh(float f) {
        if (f == this.yml) {
            return;
        }
        this.yml = f;
        boolean bl = false;
        if (this.LineMeshAtom == null) {
            this.LineMeshAtom = (SFSpecialEffectLineMeshAtom)this.getAtomFactory().createSpecialEffectAtom(9);
            bl = true;
            this.LineMeshAtom.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
            this.LineMeshAtom.setRotation(new nir());
            this.LineMeshAtom.setTextureName(this.TextureName);
            this.LineMeshAtom.setGUID(this.MessageDelegator.kbu());
            this.LineMeshAtom.setHasTexture(this.HasTexture);
            this.LineMeshAtom.setGlobalColor(this.LineColor);
            this.LineMeshAtom.setLineWidth(this.LineWidth);
            this.LineMeshAtom.setTransformPoints(true);
            this.LineMeshAtom.setAmbientColor(new nmh(this.TexPanU, this.TexSpeedV, this.TexSpeedU, this.TexPanV));
        }
        SFVector3[] sFVector3Array = new SFVector3[]{new SFVector3(0.0f, 0.0f, 0.0f), this.TargetSpaceDirection.createCopy()};
        sFVector3Array[1].multiply(f);
        sFVector3Array[0].add(this.TargetOffset);
        sFVector3Array[1].add(this.TargetOffset);
        if (this.UVScaleFactor < 0.0f) {
            this.LineMeshAtom.setUVScale(new SFVector2(1.0f, 1.0f));
        } else {
            this.LineMeshAtom.setUVScale(new SFVector2(f / this.UVScaleFactor, 1.0f));
        }
        this.LineMeshAtom.setPoints(sFVector3Array);
        if (bl) {
            this.MessageDelegator.aaa(this.LineMeshAtom);
        }
    }

    @Override
    public void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.LineMeshAtom != null) {
            this.MessageDelegator.aoi(this.LineMeshAtom.getGUID());
        }
    }

    @Override
    public void doTickSpecialEffect() {
        if (this.PositionSensor == null) {
            return;
        }
        if (!this.PositionSensor.jga()) {
            return;
        }
        SFVector3 sFVector3 = this.TargetOffset.createCopy();
        SFVector3 sFVector32 = this.TargetSpaceDirection.createCopy();
        SFVector3 sFVector33 = this.PositionSensor.getPosition();
        nir nir2 = this.PositionSensor.getRotation();
        sFVector3 = nir2.akc(sFVector3);
        sFVector3.add(sFVector33);
        sFVector32 = nir2.akc(sFVector32);
        if (this.isRelationEffect() && this.LineMeshAtom != null && this.LineMeshAtom.isResourceAssembledOK() && this.PosRelation == null) {
            this.PosRelation = this.setupPositionalRelation(this.TargetObjectGUID, this.LineMeshAtom.getGUID(), 1);
        }
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.setLength(this.MaxLength);
        mhp2.blu(this.GUID);
        mhp2.dpl(0);
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector32);
        mhp2.bjk(true);
        this.MessageDelegator.aaa(mhp2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 4866) {
            mrn mrn2 = (mrn)sFResponseBase;
            int n = -1;
            float f = this.MaxLength;
            for (int i = 0; i < mrn2.bldl.length; ++i) {
                if (mrn2.ajev[i].equals(this.TargetObjectGUID) || mrn2.ajev[i].equals(this.SourceObjectGUID) || mrn2.bldl[i] < this.MinDistanceToIgnoreCollision || n != -1 && !(mrn2.bldl[i] < f)) continue;
                n = i;
                f = mrn2.bldl[i];
            }
            this.updateLineMesh(f);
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

    public void setMaxLength(float f) {
        this.MaxLength = f;
    }

    public float getLineWidth() {
        return this.LineWidth;
    }

    public void setLineWidth(float f) {
        this.LineWidth = f;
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

    public void setHasTexture(boolean bl) {
        this.HasTexture = bl;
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

    public void setUVScaleFactor(float f) {
        this.UVScaleFactor = f;
    }

    public float getTexSpeedU() {
        return this.TexSpeedU;
    }

    public void setTexSpeedU(float f) {
        this.TexSpeedU = f;
    }

    public float getTexSpeedV() {
        return this.TexSpeedV;
    }

    public void setTexSpeedV(float f) {
        this.TexSpeedV = f;
    }

    public float getTexPanU() {
        return this.TexPanU;
    }

    public void setTexPanU(float f) {
        this.TexPanU = f;
    }

    public float getTexPanV() {
        return this.TexPanV;
    }

    public void setTexPanV(float f) {
        this.TexPanV = f;
    }

    public float getMinDistanceToIgnoreCollision() {
        return this.MinDistanceToIgnoreCollision;
    }

    public void setMinDistanceToIgnoreCollision(float f) {
        this.MinDistanceToIgnoreCollision = f;
    }
}

