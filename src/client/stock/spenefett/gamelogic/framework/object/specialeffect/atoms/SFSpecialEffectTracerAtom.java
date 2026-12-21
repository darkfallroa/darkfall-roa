// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectTracerAtom
extends SFSpecialEffectAtom {
    mlm yki = null;
    private int ChangeFlags = 0;

    SFSpecialEffectTracerAtom() {
        this.AtomClassType = 19;
        this.yki = (mlm)SpecialEffectMessageDelegator.aae(779);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    public int getTracerCreationType() {
        return this.yki.getTracerCreationType();
    }

    public void setTracerCreationType(int n) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.yki.setTracerCreationType(n);
    }

    public SFVector3 getFirstPoint() {
        return this.yki.getFirstPoint();
    }

    public void setFirstPoint(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.yki.setFirstPoint(sFVector3);
    }

    public SFVector3 getSecondPoint() {
        return this.yki.getSecondPoint();
    }

    public void setSecondPoint(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.yki.setSecondPoint(sFVector3);
    }

    public SFVector3 getOffset() {
        return this.yki.getOffset();
    }

    public void setOffset(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.yki.setOffset(sFVector3);
    }

    public boolean isFallOff() {
        return this.yki.isFallOff();
    }

    public void setFallOff(boolean bl) {
        this.ChangeFlags |= 0x20;
        this.yki.setFallOff(bl);
    }

    public SFColorRGBA getTracerColorStart() {
        return this.yki.getTracerColorStart();
    }

    public void setTracerColorStart(SFColorRGBA sFColorRGBA) {
        this.ChangeFlags |= 8;
        this.yki.setTracerColorStart(sFColorRGBA);
    }

    public SFColorRGBA getTracerColorEnd() {
        return this.yki.getTracerColorEnd();
    }

    public void setTracerColorEnd(SFColorRGBA sFColorRGBA) {
        this.ChangeFlags |= 0x10;
        this.yki.setTracerColorEnd(sFColorRGBA);
    }

    public int getMaxNumberOfTracePoints() {
        return this.yki.getMaxNumberOfTracePoints();
    }

    public void setMaxNumberOfTracePoints(int n) {
        this.ChangeFlags |= 0x80;
        this.yki.setMaxNumberOfTracePoints(n);
    }

    public float getUpperTransparencyStart() {
        return this.yki.getUpperTransparencyStart();
    }

    public void setUpperTransparencyStart(float f) {
        this.ChangeFlags |= 0x100;
        this.yki.setUpperTransparencyStart(f);
    }

    public float getUpperTransparencyEnd() {
        return this.yki.getUpperTransparencyEnd();
    }

    public void setUpperTransparencyEnd(float f) {
        this.ChangeFlags |= 0x200;
        this.yki.setUpperTransparencyEnd(f);
    }

    public float getLowerTransparencyStart() {
        return this.yki.getLowerTransparencyStart();
    }

    public void setLowerTransparencyStart(float f) {
        this.ChangeFlags |= 0x400;
        this.yki.setLowerTransparencyStart(f);
    }

    public float getLowerTransparencyEnd() {
        return this.yki.getLowerTransparencyEnd();
    }

    public void setLowerTransparencyEnd(float f) {
        this.ChangeFlags |= 0x800;
        this.yki.setLowerTransparencyEnd(f);
    }

    public float getScale() {
        return this.yki.getScale();
    }

    public void setScale(float f) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.yki.setScale(f);
    }

    public boolean isFaceCamera() {
        return this.yki.isFaceCamera();
    }

    public void setFaceCamera(boolean bl) {
        this.yki.setFaceCamera(bl);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (this.yki.llg() == null) {
                assert (false);
                return;
            }
            this.createTracer();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removeTracerRelation();
            }
            this.CleanedUp = true;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateTracer();
    }

    private void createTracer() {
        this.yki.drv(1);
        this.yki.ayg(false);
        this.yki.avf(false);
        this.yki.bjk(false);
        this.yki.axs(this.getGUID());
        this.yki.blu(this.GUID);
        this.yki.dru(0);
        this.yki.bin(this.GUID);
        mlm mlm2 = (mlm)SpecialEffectMessageDelegator.aae(779);
        mlm2.aaa(this.yki);
        mlm2.bjk(true);
        this.MessageDelegator.aaa(mlm2);
        this.ChangeFlags = 0;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 768) {
            this.ResourceResponseRecieved = true;
            mrb mrb2 = (mrb)sFResponseBase;
            if (mrb2.kph() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void updateTracer() {
        if (this.ChangeFlags == 0) {
            return;
        }
        this.yki.drv(this.ChangeFlags);
        this.MessageDelegator.aaa(this.yki);
        this.ChangeFlags = 0;
    }

    private void removeTracerRelation() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        mlm mlm2 = (mlm)SpecialEffectMessageDelegator.aae(779);
        mlm2.drv(2);
        mlm2.ayg(false);
        mlm2.avf(false);
        mlm2.bjk(false);
        mlm2.bim(this.yki.llg());
        mlm2.axs(this.getGUID());
        mlm2.blu(this.GUID);
        mlm2.dru(0);
        mlm2.bin(this.GUID);
        this.MessageDelegator.aaa(mlm2);
    }

    public SFGUID getTracerTargetObjectGUID() {
        return this.yki.llg();
    }

    public void setTracerTargetObjectGUID(SFGUID sFGUID) {
        this.yki.bim(sFGUID);
    }

    public boolean isEnabled() {
        return this.yki.isEnabled();
    }

    public void setEnabled(boolean bl) {
        this.ChangeFlags |= 4;
        this.yki.setEnabled(bl);
    }

    public float getMaxTracerPointLifeTime() {
        return this.yki.getMaxTracerPointLifeTime();
    }

    public void setMaxTracerPointLifeTime(float f) {
        this.ChangeFlags |= 0x8000;
        this.yki.setMaxTracerPointLifeTime(f);
    }

    public float getMinDistanceBetweenTracePoints() {
        return this.yki.getMinDistanceBetweenTracePoints();
    }

    public void setMinDistanceBetweenTracePoints(float f) {
        this.ChangeFlags |= 0x4000;
        this.yki.setMinDistanceBetweenTracePoints(f);
    }
}

