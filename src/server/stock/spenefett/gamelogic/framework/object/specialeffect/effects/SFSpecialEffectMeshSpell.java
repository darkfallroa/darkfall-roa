// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshSpell
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private SFVector3 Rotation = null;
    private String MeshXML = null;
    private String TextureName = null;
    private String GlobalShader = null;
    private boolean RotateMesh = false;
    private boolean UseRandomRotationAxis = false;
    private SFVector3 RotationAxis = new SFVector3();
    private float RotationSpeedPrSec = 0.3f;
    private float CurrentRotAngle = 0.0f;
    private boolean LerpMeshDiffuse = false;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private float ScrollTextureU = 1.0f;
    private float ScrollTextureV = 1.0f;
    private float FadeOutTimePercent = 0.8f;
    kli EffectRelation = null;
    private int TickCreation = 0;

    public SFSpecialEffectMeshSpell() {
        this.EffectClassType = 40;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.isRelationEffect() && this.EffectRelation == null && this.CurrentTime.TickCount > this.TickCreation + 2) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
        this.checkMeshRotation();
        this.checkMeshColor();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMesh();
        this.TickCreation = this.CurrentTime.TickCount;
        if (this.UseRandomRotationAxis) {
            this.RotationAxis = new SFVector3((float)Math.random(), (float)Math.random(), (float)Math.random());
            this.RotationAxis.normalize();
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshSpell sFSpecialEffectMeshSpell = (SFSpecialEffectMeshSpell)sFSpecialEffect;
        sFSpecialEffectMeshSpell.Rotation = this.Rotation;
        sFSpecialEffectMeshSpell.MeshXML = this.MeshXML;
        sFSpecialEffectMeshSpell.TextureName = this.TextureName;
        sFSpecialEffectMeshSpell.GlobalShader = this.GlobalShader;
        sFSpecialEffectMeshSpell.RotateMesh = this.RotateMesh;
        sFSpecialEffectMeshSpell.UseRandomRotationAxis = this.UseRandomRotationAxis;
        sFSpecialEffectMeshSpell.RotationAxis = this.RotationAxis;
        sFSpecialEffectMeshSpell.RotationSpeedPrSec = this.RotationSpeedPrSec;
        sFSpecialEffectMeshSpell.LerpMeshDiffuse = this.LerpMeshDiffuse;
        sFSpecialEffectMeshSpell.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshSpell.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshSpell.ScrollTextureU = this.ScrollTextureU;
        sFSpecialEffectMeshSpell.ScrollTextureV = this.ScrollTextureV;
        sFSpecialEffectMeshSpell.FadeOutTimePercent = this.FadeOutTimePercent;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Rotation = new SFVector3();
        this.MeshXML = "";
        this.TextureName = "";
        this.GlobalShader = "";
        this.RotateMesh = false;
        this.UseRandomRotationAxis = false;
        this.RotationAxis = new SFVector3();
        this.RotationSpeedPrSec = 0.3f;
        this.LerpMeshDiffuse = false;
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE;
        this.ScrollTextureU = 1.0f;
        this.ScrollTextureV = 1.0f;
        this.FadeOutTimePercent = 0.8f;
    }

    private void checkMeshColor() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.LerpMeshDiffuse) {
            double d2 = (this.CurrentTime.TotalTime - this.getStartTime().TotalTime) / this.getDuration();
            if (d2 > 1.0) {
                d2 = 1.0;
            }
            if (d2 < 0.0) {
                d2 = 0.0;
            }
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, (float)d2);
            this.MeshAtom.setDiffuseColor(sFColorRGBA);
        } else if ((double)this.FadeOutTimePercent < 1.0) {
            double d3 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
            float f2 = (float)(d3 / this.getDuration());
            if (f2 < this.FadeOutTimePercent) {
                return;
            }
            float f3 = (f2 - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            f3 = izc.r(f3, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f3);
            this.MeshAtom.setDiffuseColor(sFColorRGBA);
        }
    }

    private void checkMeshRotation() {
        if (!this.RotateMesh) {
            return;
        }
        jei jei2 = new jei(this.Rotation);
        this.CurrentRotAngle = (float)((double)this.CurrentRotAngle + this.CurrentTime.FrameTime * (double)this.RotationSpeedPrSec);
        jei jei3 = new jei(this.RotationAxis, this.CurrentRotAngle);
        jei2.P(jei3);
        this.MeshAtom.setRotation(jei2);
        if (this.EffectRelation != null) {
            this.EffectRelation.setDeltaRot(jei2);
        }
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new jei(this.Rotation));
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.ScrollTextureU, this.ScrollTextureV, 1.0f, 1.0f);
        this.MeshAtom.setAmbientColor(sFColorRGBA);
        if (this.GlobalShader != null && !this.GlobalShader.equals("")) {
            this.MeshAtom.setGlobalShader(this.GlobalShader);
        }
        if (this.TextureName != null && !this.TextureName.equals("")) {
            this.MeshAtom.setTexture(0, this.TextureName);
        }
        this.MessageDelegator.a(this.MeshAtom);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f2) {
        this.FadeOutTimePercent = f2;
    }

    public String getGlobalShader() {
        return this.GlobalShader;
    }

    public void setGlobalShader(String string) {
        this.GlobalShader = string;
    }

    public boolean isLerpMeshDiffuse() {
        return this.LerpMeshDiffuse;
    }

    public void setLerpMeshDiffuse(boolean bl2) {
        this.LerpMeshDiffuse = bl2;
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public boolean isRotateMesh() {
        return this.RotateMesh;
    }

    public void setRotateMesh(boolean bl2) {
        this.RotateMesh = bl2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 getRotationAxis() {
        return this.RotationAxis;
    }

    public void setRotationAxis(SFVector3 sFVector3) {
        this.RotationAxis = sFVector3;
    }

    public float getRotationSpeedPrSec() {
        return this.RotationSpeedPrSec;
    }

    public void setRotationSpeedPrSec(float f2) {
        this.RotationSpeedPrSec = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUseRandomRotationAxis() {
        return this.UseRandomRotationAxis;
    }

    public void setUseRandomRotationAxis(boolean bl2) {
        this.UseRandomRotationAxis = bl2;
    }

    public float getScrollTextureU() {
        return this.ScrollTextureU;
    }

    public void setScrollTextureU(float f2) {
        this.ScrollTextureU = f2;
    }

    public float getScrollTextureV() {
        return this.ScrollTextureV;
    }

    public void setScrollTextureV(float f2) {
        this.ScrollTextureV = f2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

