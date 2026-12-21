// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.Objects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectPhysicsForceFieldAtom
extends SFSpecialEffectAtom {
    private mkf ForceFieldRequest = null;
    private boolean CanBeParried = false;
    private int TargetTileRating = 0;
    private boolean CauseObjectLawful = false;
    private int CauseObjectRaceAlliance = 0;
    private boolean CauseObjectAlignmentSuspicious = false;
    private azk CauseObjectDuelData = null;
    private SFGUID SourceObjectGUID = null;

    SFSpecialEffectPhysicsForceFieldAtom() {
        this.AtomClassType = 26;
        this.ObjectType = SFResourceConstants.urv;
        this.ForceFieldRequest = (mkf)SpecialEffectMessageDelegator.aae(3340);
        this.ForceFieldRequest.bjk(false);
        this.ForceFieldRequest.avf(false);
        this.ForceFieldRequest.njs = false;
        this.ForceFieldRequest.Active = true;
    }

    public void initialize() {
        if (!this.Initialized) {
            this.createPhysicsForceField();
            this.Initialized = true;
        }
    }

    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removePhysicsForceField();
            }
            this.CleanedUp = true;
        }
    }

    private void createPhysicsForceField() {
        this.ForceFieldRequest.blu(this.getGUID());
        this.ForceFieldRequest.ahm(this.getGUID());
        int n = this.ForceFieldRequest.blne | 1;
        if (this.CanBeParried) {
            n |= 0x80;
        }
        this.ForceFieldRequest.blne = n;
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = SFDarkfallConfig.aom;
        if (this.getCauseObjectDuelData() != null && sFGUID2 != null) {
            sFGUID = this.getCauseObjectDuelData().evu(sFGUID2.getObjectSpaceGUID());
        }
        mkf mkf2 = (mkf)SpecialEffectMessageDelegator.aae(3340);
        mkf2.aaa(this.ForceFieldRequest);
        mkf2.CauseObjectLawful = this.isCauseObjectLawful();
        mkf2.afol = this.getTargetTileRating();
        mkf2.CauseObjectAlignmentSuspicious = this.isCauseObjectAlignmentSuspicious();
        mkf2.CauseObjectRaceAlliance = this.getCauseObjectRaceAlliance();
        if (sFGUID != null) {
            mkf2.blni = sFGUID;
        }
        mkf2.SourceObjectGUID = (SFGUID)Objects.requireNonNullElse((Object)this.SourceObjectGUID, (Object)SFGUID.RESERVED_GUID);
        mkf2.blne = mkf2.blne | 1 | 0x100;
        this.MessageDelegator.aaa((mfr)mkf2);
    }

    private void removePhysicsForceField() {
        this.ForceFieldRequest.blne = 2;
        this.MessageDelegator.aaa((mfr)this.ForceFieldRequest);
    }

    public void setDirectionalAcceleration(float f) {
        this.ForceFieldRequest.DirectionalAcceleration = f;
    }

    public float getDirectionalAcceleration() {
        return this.ForceFieldRequest.DirectionalAcceleration;
    }

    public void setRadialAcceleration(float f) {
        this.ForceFieldRequest.RadialAcceleration = f;
    }

    public float getRadialAcceleration() {
        return this.ForceFieldRequest.RadialAcceleration;
    }

    public void setForceDirection(SFVector3 sFVector3) {
        this.ForceFieldRequest.ForceDirection = sFVector3;
    }

    public SFVector3 getForceDirection() {
        return this.ForceFieldRequest.ForceDirection;
    }

    public void setShapeCylinder(nez nez2) {
        this.ForceFieldRequest.blnf = nez2;
    }

    public nez getShapeCylinder() {
        return this.ForceFieldRequest.blnf;
    }

    public void setShapeSphere(njv njv2) {
        this.ForceFieldRequest.blnh = njv2;
    }

    public njv getShapeSphere() {
        return this.ForceFieldRequest.blnh;
    }

    public void setShapeOBB(nhp nhp2) {
        this.ForceFieldRequest.blng = nhp2;
    }

    public nhp getShapeOBB() {
        return this.ForceFieldRequest.blng;
    }

    public void setForceFieldType(int n) {
        this.ForceFieldRequest.blne = n;
    }

    public void setCanBeParried(boolean bl) {
        this.CanBeParried = bl;
    }

    public boolean getCanBeParried() {
        return this.CanBeParried;
    }

    public int getTargetTileRating() {
        return this.TargetTileRating;
    }

    public void setTargetTileRating(int n) {
        this.TargetTileRating = n;
    }

    public SFGUID getSourceObjectGUID() {
        return this.SourceObjectGUID;
    }

    public void setSourceObjectGUID(SFGUID sFGUID) {
        this.SourceObjectGUID = sFGUID;
    }

    public int getCauseObjectRaceAlliance() {
        return this.CauseObjectRaceAlliance;
    }

    public void setCauseObjectRaceAlliance(int n) {
        this.CauseObjectRaceAlliance = n;
    }

    public boolean isCauseObjectLawful() {
        return this.CauseObjectLawful;
    }

    public void setCauseObjectLawful(boolean bl) {
        this.CauseObjectLawful = bl;
    }

    public boolean isCauseObjectAlignmentSuspicious() {
        return this.CauseObjectAlignmentSuspicious;
    }

    public void setCauseObjectAlignmentSuspicious(boolean bl) {
        this.CauseObjectAlignmentSuspicious = bl;
    }

    public azk getCauseObjectDuelData() {
        return this.CauseObjectDuelData;
    }

    public void setCauseObjectDuelData(azk azk2) {
        this.CauseObjectDuelData = azk2;
    }
}

