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
    coi jfa = null;
    private int ChangeFlags = 0;

    SFSpecialEffectTracerAtom() {
        this.AtomClassType = 19;
        this.jfa = (coi)SpecialEffectMessageDelegator.ef(779);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    public int getTracerCreationType() {
        return this.jfa.getTracerCreationType();
    }

    public void setTracerCreationType(int n2) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.jfa.setTracerCreationType(n2);
    }

    public SFVector3 getFirstPoint() {
        return this.jfa.getFirstPoint();
    }

    public void setFirstPoint(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.jfa.setFirstPoint(sFVector3);
    }

    public SFVector3 getSecondPoint() {
        return this.jfa.getSecondPoint();
    }

    public void setSecondPoint(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.jfa.setSecondPoint(sFVector3);
    }

    public SFVector3 getOffset() {
        return this.jfa.getOffset();
    }

    public void setOffset(SFVector3 sFVector3) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.jfa.setOffset(sFVector3);
    }

    public boolean isFallOff() {
        return this.jfa.isFallOff();
    }

    public void setFallOff(boolean bl2) {
        this.ChangeFlags |= 0x20;
        this.jfa.setFallOff(bl2);
    }

    public SFColorRGBA getTracerColorStart() {
        return this.jfa.getTracerColorStart();
    }

    public void setTracerColorStart(SFColorRGBA sFColorRGBA) {
        this.ChangeFlags |= 8;
        this.jfa.setTracerColorStart(sFColorRGBA);
    }

    public SFColorRGBA getTracerColorEnd() {
        return this.jfa.getTracerColorEnd();
    }

    public void setTracerColorEnd(SFColorRGBA sFColorRGBA) {
        this.ChangeFlags |= 0x10;
        this.jfa.setTracerColorEnd(sFColorRGBA);
    }

    public int getMaxNumberOfTracePoints() {
        return this.jfa.getMaxNumberOfTracePoints();
    }

    public void setMaxNumberOfTracePoints(int n2) {
        this.ChangeFlags |= 0x80;
        this.jfa.setMaxNumberOfTracePoints(n2);
    }

    public float getUpperTransparencyStart() {
        return this.jfa.getUpperTransparencyStart();
    }

    public void setUpperTransparencyStart(float f2) {
        this.ChangeFlags |= 0x100;
        this.jfa.setUpperTransparencyStart(f2);
    }

    public float getUpperTransparencyEnd() {
        return this.jfa.getUpperTransparencyEnd();
    }

    public void setUpperTransparencyEnd(float f2) {
        this.ChangeFlags |= 0x200;
        this.jfa.setUpperTransparencyEnd(f2);
    }

    public float getLowerTransparencyStart() {
        return this.jfa.getLowerTransparencyStart();
    }

    public void setLowerTransparencyStart(float f2) {
        this.ChangeFlags |= 0x400;
        this.jfa.setLowerTransparencyStart(f2);
    }

    public float getLowerTransparencyEnd() {
        return this.jfa.getLowerTransparencyEnd();
    }

    public void setLowerTransparencyEnd(float f2) {
        this.ChangeFlags |= 0x800;
        this.jfa.setLowerTransparencyEnd(f2);
    }

    public float getScale() {
        return this.jfa.getScale();
    }

    public void setScale(float f2) {
        this.ChangeFlags |= 0x40;
        this.ChangeFlags |= 0x1000;
        this.jfa.setScale(f2);
    }

    public boolean isFaceCamera() {
        return this.jfa.isFaceCamera();
    }

    public void setFaceCamera(boolean bl2) {
        this.jfa.setFaceCamera(bl2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (this.jfa.vj() == null) {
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
        this.jfa.mb(1);
        this.jfa.b(false);
        this.jfa.mP(false);
        this.jfa.ey(false);
        this.jfa.G(this.getGUID());
        this.jfa.i(this.GUID);
        this.jfa.ma(0);
        this.jfa.bi(this.GUID);
        coi coi2 = (coi)SpecialEffectMessageDelegator.ef(779);
        coi2.a(this.jfa);
        coi2.ey(true);
        this.MessageDelegator.a(coi2);
        this.ChangeFlags = 0;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 768) {
            this.ResourceResponseRecieved = true;
            gbx gbx2 = (gbx)sFResponseBase;
            if (gbx2.getResult() == 0) {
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
        this.jfa.mb(this.ChangeFlags);
        this.MessageDelegator.a(this.jfa);
        this.ChangeFlags = 0;
    }

    private void removeTracerRelation() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        coi coi2 = (coi)SpecialEffectMessageDelegator.ef(779);
        coi2.mb(2);
        coi2.b(false);
        coi2.mP(false);
        coi2.ey(false);
        coi2.bh(this.jfa.vj());
        coi2.G(this.getGUID());
        coi2.i(this.GUID);
        coi2.ma(0);
        coi2.bi(this.GUID);
        this.MessageDelegator.a(coi2);
    }

    public SFGUID getTracerTargetObjectGUID() {
        return this.jfa.vj();
    }

    public void setTracerTargetObjectGUID(SFGUID sFGUID) {
        this.jfa.bh(sFGUID);
    }

    public boolean isEnabled() {
        return this.jfa.isEnabled();
    }

    public void setEnabled(boolean bl2) {
        this.ChangeFlags |= 4;
        this.jfa.setEnabled(bl2);
    }

    public float getMaxTracerPointLifeTime() {
        return this.jfa.getMaxTracerPointLifeTime();
    }

    public void setMaxTracerPointLifeTime(float f2) {
        this.ChangeFlags |= 0x8000;
        this.jfa.setMaxTracerPointLifeTime(f2);
    }

    public float getMinDistanceBetweenTracePoints() {
        return this.jfa.getMinDistanceBetweenTracePoints();
    }

    public void setMinDistanceBetweenTracePoints(float f2) {
        this.ChangeFlags |= 0x4000;
        this.jfa.setMinDistanceBetweenTracePoints(f2);
    }
}

