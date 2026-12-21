// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffect
extends cgf
implements Comparable {
    public static final int STATE_UNINITIALIZED = 1;
    public static final int STATE_AWAITING_OBSERVER_RESPONSE = 2;
    public static final int STATE_SOURCE_OBJECT_FOUND = 3;
    public static final int STATE_TARGET_OBJECT_FOUND = 4;
    public static final int STATE_INITIALIZED = 5;
    public static final int STATE_AWAITING_REMOVAL = 6;
    protected static final float ZVAL_2D_EFFECTLAYER = 0.01f;
    protected static final float ZVAL_2D_INFOLAYER = 0.02f;
    protected static final float ZVAL_2D_OVERLAY = 1.01f;
    private static final float POSITION_LENGTH_DELTA = 0.0f;
    private static final float ROTATION_LENGTH_DELTA = 0.0f;
    private static final float TIME_DELTA = 0.0f;
    protected int EffectClassType;
    private int EffectInstanceID = 0;
    protected int SpecialEffectType = 0;
    protected boolean ServerObject = true;
    private boolean MainEffect = false;
    private boolean RelationEffect = false;
    private rop ShipAnchor = null;
    private boolean InheritDuration = false;
    private boolean OverWriteStartTimeWithCurrentTime = true;
    private boolean TargetObjectExistsInEngineOnly = false;
    protected boolean Enabled = true;
    private boolean SubEffect = false;
    private dpo ContainerManager = null;
    private dpp Relation = null;
    private boolean AffectCamera = false;
    private float MaxAffectCameraDistance = 100.0f;
    private float AffectCameraPower = 1.0f;
    protected SFVector3 DeltaPos = null;
    protected nir DeltaRot = null;
    private SFVector3 SourceDeltaPos = new SFVector3(0.0f, 1.4f, 0.3f);
    private nir SourceDeltaRot = new nir(0.0f, 0.0f, 0.0f, 1.0f);
    private int RelationType = 128;
    protected SFGUID TargetObjectGUID = null;
    protected SFVector3 TargetPosition = null;
    protected int InstrumentId = 0;
    protected int NoteIndex = 0;
    private int State = 1;
    protected int targetObjectPvpFlag = 0;
    protected SFGameTime StartTime = null;
    protected SFGUID SourceObjectGUID = null;
    protected SFVector3 SourcePosition = null;
    private nir SourceRotation = null;
    protected boolean CauseObjectLawful = false;
    protected boolean CauseObjectAlignmentSuspicious = false;
    protected int CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
    protected azk CauseObjectDuelData = null;
    private double Duration = -2.0;
    private boolean InfiniteDuration = true;
    private float Power = 0.5f;
    private float PowerRadius = 0.0f;
    private float WearerScale = 1.0f;
    private float EffectDelayTime = 0.0f;
    protected SFSpecialEffect ParentEffect = null;
    protected SFGameTime CurrentTime = null;
    protected static dou SpecialEffectCameraManager = null;
    protected static dpc SpecialEffectSplatterManager = null;
    protected static dpa SpecialEffectParticleManager = null;
    protected static dow SpecialEffectHitSoundManager = null;
    protected static dot SpecialEffectAttachPointManager = null;
    protected static dov SpecialEffectDynamicHitManager = null;
    private static final SFSpecialEffectFactory Factory = new SFSpecialEffectFactory();
    protected static final SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    protected List EffectRelationList = ner.rzj();
    protected List EffectSensorList = ner.rzj();
    protected boolean UpdateOutsideCameraRange = false;
    protected boolean CheckRangeTimeBased = true;
    protected double RecheckTime = 30.0;
    protected double LastRangeCheckTime = -1000.0;
    protected boolean InsideLastCheck = true;
    protected List Components = null;
    protected Float AudioDuration = null;
    protected boolean CanBeParried = false;
    protected static final float SHIP_RECREATE_DISTANCE = 0.15f;
    protected static final double SHIP_RECREATE_INTERVAL = 0.1;

    SFSpecialEffect() {
        this.ObjectType = 73;
        this.EffectClassType = 1;
    }

    public final boolean getCanBeParried() {
        return this.CanBeParried;
    }

    public final void setCanBeParried(boolean bl) {
        this.CanBeParried = bl;
    }

    public final int getEffectClassType() {
        return this.EffectClassType;
    }

    public final String getEffectClassName() {
        return SFSpecialEffectConstants.cca(this.EffectClassType);
    }

    public final int getEffectInstanceID() {
        return this.EffectInstanceID;
    }

    public final void setEffectInstanceID(int n) {
        this.EffectInstanceID = n;
    }

    public final int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public final void setSpecialEffectType(int n) {
        this.SpecialEffectType = n;
    }

    public final String getSpecialEffectName() {
        return SFSpecialEffectConstants.cch(this.SpecialEffectType);
    }

    public final boolean isServerObject() {
        return this.ServerObject;
    }

    public final void setServerObject(boolean bl) {
        this.ServerObject = bl;
    }

    public final boolean isMainEffect() {
        return this.MainEffect;
    }

    public final void setMainEffect(boolean bl) {
        this.MainEffect = bl;
    }

    public final boolean isRelationEffect() {
        return this.RelationEffect || this.ShipAnchor != null;
    }

    public final void setShipAnchor(rop rop2) {
        this.ShipAnchor = rop2;
    }

    public final rop getShipAnchor() {
        return this.ShipAnchor;
    }

    protected final boolean ridesShipWorldPlaced() {
        return this.ShipAnchor != null && !this.RelationEffect;
    }

    protected final SFVector3 getShipCarriedPointIfMoved(SFVector3 sFVector3) {
        if (!this.ridesShipWorldPlaced() || this.MainEffect) {
            return null;
        }
        return this.ShipAnchor.aay(sFVector3, 0.15f);
    }

    public final void setRelationEffect(boolean bl) {
        this.RelationEffect = bl;
    }

    public final boolean isInheritDuration() {
        return this.InheritDuration;
    }

    public final void setInheritDuration(boolean bl) {
        this.InheritDuration = bl;
    }

    public final boolean isOverWriteStartTimeWithCurrentTime() {
        return this.OverWriteStartTimeWithCurrentTime;
    }

    public final void setOverWriteStartTimeWithCurrentTime(boolean bl) {
        this.OverWriteStartTimeWithCurrentTime = bl;
    }

    public final boolean isTargetObjectExistsInEngineOnly() {
        return this.TargetObjectExistsInEngineOnly;
    }

    public final void setTargetObjectExistsInEngineOnly(boolean bl) {
        this.TargetObjectExistsInEngineOnly = bl;
    }

    public final boolean isSubEffect() {
        return this.SubEffect;
    }

    public final void setSubEffect(boolean bl) {
        this.SubEffect = bl;
    }

    public dpo getContainerManager() {
        return this.ContainerManager;
    }

    public void setContainerManager(dpo dpo2) {
        this.ContainerManager = dpo2;
        if (this.ContainerManager != null) {
            this.ContainerManager.aab(this);
        }
    }

    public final dpp getRelation() {
        return this.Relation;
    }

    public final void setRelation(dpp dpp2) {
        this.Relation = dpp2;
    }

    public boolean isAffectCamera() {
        return this.AffectCamera;
    }

    public void setAffectCamera(boolean bl) {
        this.AffectCamera = bl;
    }

    public float getMaxAffectCameraDistance() {
        return this.MaxAffectCameraDistance;
    }

    public void setMaxAffectCameraDistance(float f) {
        this.MaxAffectCameraDistance = f;
    }

    public float getAffectCameraPower() {
        return this.AffectCameraPower;
    }

    public void setAffectCameraPower(float f) {
        this.AffectCameraPower = f;
    }

    public static dou getSpecialEffectCameraManager() {
        return SpecialEffectCameraManager;
    }

    public static void setSpecialEffectCameraManager(dou dou2) {
        SpecialEffectCameraManager = dou2;
    }

    public final SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public final void setDeltaPos(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public final nir getDeltaRot() {
        return this.DeltaRot;
    }

    public final void setDeltaRot(nir nir2) {
        this.DeltaRot = nir2;
    }

    public final int getRelationType() {
        return this.RelationType;
    }

    public final void setRelationType(int n) {
        this.RelationType = n;
    }

    public final SFGUID getSourceObjectGUID() {
        return this.SourceObjectGUID;
    }

    public final void setSourceObjectGUID(SFGUID sFGUID) {
        this.SourceObjectGUID = sFGUID;
    }

    public final SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public final void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final SFGUID getTargetObjectGUID() {
        return this.TargetObjectGUID;
    }

    public final void setTargetObjectGUID(SFGUID sFGUID) {
        this.TargetObjectGUID = sFGUID;
    }

    public final SFVector3 getTargetPosition() {
        SFVector3 sFVector3;
        if (this.ShipAnchor != null && (sFVector3 = this.ShipAnchor.xje()) != null) {
            return sFVector3;
        }
        return this.TargetPosition;
    }

    public final void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }

    public int getTargetObjectPvpFlag() {
        return this.targetObjectPvpFlag;
    }

    public int getInstrumentId() {
        return this.InstrumentId;
    }

    public int getNoteIndex() {
        return this.NoteIndex;
    }

    public void setTargetObjectPvpFlag(int n) {
        this.targetObjectPvpFlag = n;
    }

    public boolean isCauseObjectLawful() {
        return this.CauseObjectLawful;
    }

    public void setCauseObjectLawful(boolean bl) {
        this.CauseObjectLawful = bl;
    }

    public int getCauseObjectRaceAlliance() {
        return this.CauseObjectRaceAlliance;
    }

    public void setCauseObjectRaceAlliance(int n) {
        this.CauseObjectRaceAlliance = n;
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

    public final int getState() {
        return this.State;
    }

    public final SFGameTime getStartTime() {
        return this.StartTime;
    }

    public final void setStartTime(SFGameTime sFGameTime) {
        this.StartTime = sFGameTime;
    }

    public final double getDuration() {
        return this.Duration;
    }

    public final void setDuration(double d) {
        this.Duration = d;
        this.InfiniteDuration = this.Duration == -2.0;
    }

    public final void setParentEffect(SFSpecialEffect sFSpecialEffect) {
        this.ParentEffect = sFSpecialEffect;
    }

    public final SFSpecialEffect getParentEffect() {
        return this.ParentEffect;
    }

    public final void setEffectDelayTime(float f) {
        this.EffectDelayTime = f;
    }

    public final float getEffectDelayTime() {
        return this.EffectDelayTime;
    }

    public final boolean hasInfiniteDuration() {
        return this.InfiniteDuration;
    }

    public final float getPower() {
        return this.Power;
    }

    public final void setPower(float f) {
        this.Power = f;
    }

    public final float getPowerRadius() {
        return this.PowerRadius;
    }

    public final void setPowerRadius(float f) {
        this.PowerRadius = f;
    }

    public final float getWearerScale() {
        return this.WearerScale;
    }

    public final void setWearerScale(float f) {
        if (f > 0.0f) {
            this.WearerScale = f;
        }
    }

    public final nir getSourceRotation() {
        return this.SourceRotation;
    }

    public final void setSourceRotation(nir nir2) {
        this.SourceRotation = nir2;
    }

    public int compareTo(Object object) {
        if (object instanceof SFSpecialEffect) {
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)object;
            SFGameTime sFGameTime = sFSpecialEffect.getStartTime();
            if (this.StartTime.TotalTime < sFGameTime.TotalTime) {
                return -1;
            }
            if (this.StartTime.TotalTime > sFGameTime.TotalTime) {
                return 1;
            }
            if (this.EffectInstanceID < sFSpecialEffect.getEffectInstanceID()) {
                return -1;
            }
            if (this.EffectInstanceID > sFSpecialEffect.getEffectInstanceID()) {
                return 1;
            }
            return 0;
        }
        throw new IllegalArgumentException("Can't compare to non SFSpecialEffect");
    }

    public final SFSpecialEffect createCopy() {
        SFSpecialEffect sFSpecialEffect = Factory.createSpecialEffect(this.EffectClassType);
        this.copyValues(sFSpecialEffect);
        return sFSpecialEffect;
    }

    public final void doTick(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            this.initialize();
            return;
        }
        assert (!this.ServerObject);
        if (this.isScheduledForRemoval()) {
            // empty if block
        }
        this.CurrentTime = sFGameTime;
        switch (this.State) {
            case 1: {
                assert (false);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                this.doTickSpecialEffect();
                if (this.ContainerManager != null) {
                    this.ContainerManager.doTick(sFGameTime);
                }
                this.updateComponents();
                break;
            }
            case 6: {
                return;
            }
            default: {
                return;
            }
        }
    }

    public String getMeshFileNameForRepository() {
        return null;
    }

    public static SFSpecialEffectAtomFactory getAtomFactory() {
        return AtomFactory;
    }

    public static dpc getSpecialEffectSplatterManager() {
        return SpecialEffectSplatterManager;
    }

    public static void setSpecialEffectSplatterManager(dpc dpc2) {
        SpecialEffectSplatterManager = dpc2;
    }

    public final void handleSpecialEffectConfig(SFSpecialEffectConfig sFSpecialEffectConfig, SFGameTime sFGameTime) {
        assert (!this.ServerObject);
        assert (sFSpecialEffectConfig != null);
        assert (sFSpecialEffectConfig.TargetObjectGUID != null);
        assert (sFSpecialEffectConfig.TargetPosition != null);
        this.TargetObjectGUID = this.convertToLocalGUID(sFSpecialEffectConfig.TargetObjectGUID);
        this.TargetPosition = sFSpecialEffectConfig.TargetPosition;
        this.InstrumentId = sFSpecialEffectConfig.InstrumentId;
        this.NoteIndex = sFSpecialEffectConfig.NoteIndex;
        this.CauseObjectLawful = sFSpecialEffectConfig.CauseObjectLawful;
        this.targetObjectPvpFlag = sFSpecialEffectConfig.targetObjectPvpFlag;
        this.CauseObjectAlignmentSuspicious = sFSpecialEffectConfig.CauseObjectAlignmentSuspicious;
        this.CauseObjectRaceAlliance = sFSpecialEffectConfig.CauseObjectRaceAlliance;
        this.CauseObjectDuelData = sFSpecialEffectConfig.CauseObjectDuelData;
        this.StartTime = this.OverWriteStartTimeWithCurrentTime ? sFGameTime : new SFGameTime(0.0, sFSpecialEffectConfig.StartTime, 0, 0);
        if ((sFSpecialEffectConfig.ConfigType & 1) > 0) {
            assert (sFSpecialEffectConfig.SourceObjectGUID != null);
            this.setSourceObjectGUID(this.convertToLocalGUID(sFSpecialEffectConfig.SourceObjectGUID));
        }
        if ((sFSpecialEffectConfig.ConfigType & 2) > 0) {
            assert (sFSpecialEffectConfig.SourcePosition != null);
            this.setSourcePosition(sFSpecialEffectConfig.SourcePosition);
        }
        if ((sFSpecialEffectConfig.ConfigType & 4) > 0) {
            assert (sFSpecialEffectConfig.SourceRotation != null);
            this.setSourceRotation(sFSpecialEffectConfig.SourceRotation);
        }
        if ((sFSpecialEffectConfig.ConfigType & 8) > 0) {
            this.setDuration(sFSpecialEffectConfig.Duration);
        }
        if ((sFSpecialEffectConfig.ConfigType & 0x10) > 0) {
            this.setPower(sFSpecialEffectConfig.Power);
            this.setPowerRadius(sFSpecialEffectConfig.PowerRadius);
        }
        if ((sFSpecialEffectConfig.ConfigType & 0x40) > 0) {
            this.setWearerScale(sFSpecialEffectConfig.PowerRadius);
        }
        if ((sFSpecialEffectConfig.ConfigType & 0x20) > 0) {
            this.setTargetObjectExistsInEngineOnly(true);
            if (SFDarkfallConfig.sah()) {
                this.setTargetObjectGUID(sFSpecialEffectConfig.TargetObjectGUID);
            }
        }
    }

    @Override
    public final void initialize() {
        if (!this.Initialized) {
            if (this.MessageDelegator != null && this.MessageDelegator.fcs() != null && this.StartTime != null) {
                double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
                if (d < (double)this.EffectDelayTime) {
                    return;
                }
            } else {
                return;
            }
        }
        if (this.EffectDelayTime > 0.0f) {
            this.StartTime = new SFGameTime(0.0, this.StartTime.TotalTime + (double)this.EffectDelayTime, 0, 0);
        }
        if (!this.Initialized) {
            assert (this.StartTime != null);
            if (this.ServerObject) {
                this.State = 5;
            } else if (this.SubEffect) {
                this.initializeSpecialEffect();
            } else {
                this.State = 2;
                if (this.MainEffect) {
                    if (this.isAwaitingSourceObject()) {
                        this.sendAddStatusObserverMessage(this.SourceObjectGUID);
                    } else {
                        this.initializeSpecialEffect();
                    }
                } else if (this.RelationEffect) {
                    assert (this.TargetObjectGUID != null);
                    if (this.isAwaitingSourceObject()) {
                        this.sendAddStatusObserverMessage(this.SourceObjectGUID);
                        if (this.isAwaitingTargetObject()) {
                            this.sendAddStatusObserverMessage(this.TargetObjectGUID);
                        } else {
                            this.initializeSpecialEffect();
                        }
                    } else if (this.isAwaitingTargetObject()) {
                        this.sendAddStatusObserverMessage(this.TargetObjectGUID);
                    } else {
                        this.initializeSpecialEffect();
                    }
                } else if (this.isAwaitingSourceObject()) {
                    this.sendAddStatusObserverMessage(this.SourceObjectGUID);
                    if (this.isAwaitingTargetObject()) {
                        this.sendAddStatusObserverMessage(this.TargetObjectGUID);
                    }
                } else if (this.isAwaitingTargetObject()) {
                    this.sendAddStatusObserverMessage(this.TargetObjectGUID);
                } else {
                    this.initializeSpecialEffect();
                }
            }
            this.Initialized = true;
        }
    }

    @Override
    public final void cleanUp() {
        if (!this.isScheduledForRemoval()) {
            return;
        }
        super.cleanUp();
        if (this.ServerObject) {
            this.State = 6;
        } else if (this.State != 6) {
            // empty if block
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (!this.ServerObject) {
            this.cleanUpSpecialEffect();
        }
    }

    public final boolean isMarkedForDeletion() {
        return this.State == 6;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.handleObserverObserveStatusMessage((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            default: 
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.SubEffect) {
            stringBuilder.append("SFSpecialEffect: ClassType='" + this.getEffectClassName() + " MainEffect=" + this.MainEffect + " RelationEffect=" + this.RelationEffect);
        } else {
            stringBuilder.append("SFSpecialEffect: Type='" + this.getSpecialEffectName() + "' ClassType='" + this.getEffectClassName() + " MainEffect=" + this.MainEffect + " RelationEffect=" + this.RelationEffect);
        }
        if (this.SourcePosition != null) {
            stringBuilder.append(" SourcePosition=" + String.valueOf(this.SourcePosition) + " (" + SFDarkfallConfig.ajj(this.SourcePosition) + ")");
        }
        if (this.SourceObjectGUID != null) {
            stringBuilder.append(" SourceObjectGUID=" + String.valueOf(this.SourceObjectGUID));
        }
        if (this.TargetPosition != null) {
            stringBuilder.append(" TargetPosition=" + String.valueOf(this.TargetPosition) + " (" + SFDarkfallConfig.ajj(this.TargetPosition) + ")");
        }
        if (this.TargetObjectGUID != null) {
            stringBuilder.append(" TargetObjectGUID=" + String.valueOf(this.TargetObjectGUID));
        }
        return stringBuilder.toString();
    }

    public void setDefaultValues() {
        this.InheritDuration = false;
        this.setDuration(-2.0);
    }

    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        sFSpecialEffect.setSpecialEffectType(this.SpecialEffectType);
        sFSpecialEffect.setMainEffect(this.MainEffect);
        sFSpecialEffect.setRelationEffect(this.RelationEffect);
        sFSpecialEffect.setInheritDuration(this.InheritDuration);
        sFSpecialEffect.setOverWriteStartTimeWithCurrentTime(this.OverWriteStartTimeWithCurrentTime);
        sFSpecialEffect.setAffectCamera(this.AffectCamera);
        sFSpecialEffect.setMaxAffectCameraDistance(this.MaxAffectCameraDistance);
        sFSpecialEffect.setAffectCameraPower(this.AffectCameraPower);
        sFSpecialEffect.setEffectDelayTime(this.EffectDelayTime);
        sFSpecialEffect.setCanBeParried(this.CanBeParried);
        if (this.ContainerManager != null) {
            sFSpecialEffect.setContainerManager(this.ContainerManager.jfn());
        }
        if (this.Relation != null) {
            sFSpecialEffect.setRelation(this.Relation.jft());
        }
        sFSpecialEffect.setDuration(this.Duration);
        if (this.Components != null) {
            sFSpecialEffect.Components = null;
            for (SFSpecialEffectComponent sFSpecialEffectComponent : this.Components) {
                SFSpecialEffectComponent sFSpecialEffectComponent2 = SFSpecialEffectComponentFactory.createSpecialEffectComponent(sFSpecialEffectComponent.getComponentType());
                sFSpecialEffectComponent.copyValues(sFSpecialEffectComponent2);
                sFSpecialEffect.addComponent(sFSpecialEffectComponent2);
            }
        }
    }

    protected void doTickSpecialEffect() {
    }

    protected final String getName() {
        if (this.SpecialEffectType <= 0) {
            assert (!this.MainEffect);
            return this.getEffectClassName();
        }
        return this.getSpecialEffectName();
    }

    protected void initializeSpecialEffect() {
        this.State = 5;
        if (this.CurrentTime == null) {
            this.CurrentTime = this.MessageDelegator.fcs();
        }
        if (!this.ServerObject && this.ContainerManager != null) {
            this.ContainerManager.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ContainerManager);
        }
        this.checkCameraAffectTargetObject();
    }

    protected void cleanUpSpecialEffect() {
        switch (this.State) {
            case 2: {
                if (this.isAwaitingSourceObject()) {
                    this.sendRemoveStatusObserverMessage(this.SourceObjectGUID);
                }
                if (!this.isAwaitingTargetObject()) break;
                this.sendRemoveStatusObserverMessage(this.TargetObjectGUID);
                break;
            }
            case 3: {
                if (!this.isAwaitingTargetObject()) break;
                this.sendRemoveStatusObserverMessage(this.TargetObjectGUID);
                break;
            }
            case 4: {
                if (!this.isAwaitingSourceObject()) break;
                this.sendRemoveStatusObserverMessage(this.SourceObjectGUID);
                break;
            }
            case 5: {
                break;
            }
        }
        this.State = 6;
        for (cgf cgf2 : this.EffectRelationList) {
            this.MessageDelegator.aoi(cgf2.getGUID());
        }
        this.EffectRelationList.clear();
        for (cgf cgf2 : this.EffectSensorList) {
            this.MessageDelegator.aoi(cgf2.getGUID());
        }
        if (!this.ServerObject && this.ContainerManager != null) {
            if (this.ContainerManager.jfm()) {
                this.MessageDelegator.aoi(this.ContainerManager.getGUID());
            } else {
                this.ContainerManager.setActive(true);
                this.ContainerManager.aab(null);
                this.ContainerManager.jfp();
            }
        }
        if (this.MainEffect && this.TargetObjectGUID != null) {
            this.MessageDelegator.bel(this.TargetObjectGUID);
            this.TargetObjectGUID = null;
        }
    }

    private boolean isAwaitingTargetObject() {
        if (this.TargetObjectGUID == null) {
            return false;
        }
        if (this.TargetObjectExistsInEngineOnly) {
            this.State = 4;
            return false;
        }
        if (this.objectExists(this.TargetObjectGUID)) {
            this.State = 4;
            return false;
        }
        return true;
    }

    private boolean isAwaitingSourceObject() {
        if (this.SourceObjectGUID == null) {
            return false;
        }
        if (this.objectExists(this.SourceObjectGUID)) {
            this.State = 3;
            return false;
        }
        return true;
    }

    private boolean objectExists(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return false;
        }
        if (sFObject instanceof cjc) {
            cjc cjc2 = (cjc)sFObject;
            return cjc2.isReadyToRun();
        }
        return true;
    }

    private void handleObserverObserveStatusMessage(get get2) {
        assert (!this.ServerObject);
        assert (this.SourceObjectGUID != null || this.TargetObjectGUID != null);
        if (get2.aixj == null) {
            return;
        }
        SFGUID sFGUID = get2.aixj;
        if (this.SourceObjectGUID != null && sFGUID.equals(this.SourceObjectGUID)) {
            if (this.State == 3 && this.TargetObjectGUID != null && this.SourceObjectGUID.equals(this.TargetObjectGUID)) {
                this.initializeSpecialEffect();
                return;
            }
            assert (this.State != 3);
            if (this.TargetObjectGUID == null) {
                assert (this.State == 2);
                this.initializeSpecialEffect();
            } else if (this.State == 4) {
                this.initializeSpecialEffect();
            } else {
                this.State = 3;
            }
        } else if (this.TargetObjectGUID != null && sFGUID.equals(this.TargetObjectGUID)) {
            assert (this.State != 4);
            if (this.SourceObjectGUID == null) {
                assert (this.State == 2);
                this.initializeSpecialEffect();
            } else if (this.State == 3) {
                this.initializeSpecialEffect();
            } else {
                this.State = 4;
            }
        }
    }

    private void sendAddStatusObserverMessage(SFGUID sFGUID) {
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }

    private void sendRemoveStatusObserverMessage(SFGUID sFGUID) {
        gev gev2 = (gev)this.MessageDelegator.aap(12293, this.GUID, net.bowd);
        gev2.aakf = sFGUID;
        this.MessageDelegator.abd(gev2);
    }

    protected int getMainEffectObjectType() {
        return 0;
    }

    protected final SFGUID getMainAtomGuid() {
        if (this.MainEffect) {
            return this.TargetObjectGUID;
        }
        return this.getNewEffectGuid();
    }

    protected final dpp createEffectRelation() {
        dpp dpp2 = new dpp();
        dpp2.setGUID(this.getNewEffectGuid());
        return dpp2;
    }

    protected final dpp setupPositionalRelation(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        int n2 = n;
        int n3 = 0;
        assert (n2 != 0) : "getMainEffectObjectType not overridden OR wrong info from effect";
        if (n2 == 1) {
            n3 = 1;
        } else if (n2 == 2) {
            n3 = 2;
        } else if (n2 == 3) {
            n3 = 3;
        }
        if (n3 == 0) {
            assert (false);
            return null;
        }
        if (this.ShipAnchor != null) {
            sFGUID = this.ShipAnchor.aci(sFGUID, this.RelationEffect);
        }
        this.Relation = this.createEffectRelation();
        this.Relation.bcf(sFGUID);
        this.Relation.bcg(sFGUID2);
        this.Relation.cco(n2);
        this.Relation.setRelationType(this.getRelationType());
        if (this.getDeltaPos() != null) {
            this.Relation.abu(this.getDeltaPos());
        } else {
            this.Relation.abu(new SFVector3());
        }
        if (this.getDeltaRot() != null) {
            this.Relation.aac(this.getDeltaRot());
        } else {
            this.Relation.aac(new nir());
        }
        if (this.ShipAnchor != null) {
            this.Relation.ahc(this.ShipAnchor.bxr(this.RelationEffect));
        }
        this.updateComponents();
        this.MessageDelegator.aaa(this.Relation);
        this.EffectRelationList.add(this.Relation);
        return this.Relation;
    }

    protected final dpq createEffectSensor() {
        dpq dpq2 = new dpq();
        dpq2.setGUID(this.getNewEffectGuid());
        return dpq2;
    }

    protected final dpq setupPositionalSensorOnSourceObject() {
        if (this.getSourceObjectGUID() == null) {
            return null;
        }
        dpq dpq2 = this.createEffectSensor();
        dpq2.bch(this.getSourceObjectGUID());
        if (this.getSourcePosition() != null) {
            dpq2.setPosition(this.getSourcePosition());
        } else {
            dpq2.setPosition(new SFVector3());
        }
        dpq2.setRotation(new nir());
        this.MessageDelegator.aaa(dpq2);
        this.EffectSensorList.add(dpq2);
        return dpq2;
    }

    protected final dpq setupPositionalSensorOnTargetObject() {
        if (this.getTargetObjectGUID() == null) {
            return null;
        }
        dpq dpq2 = this.createEffectSensor();
        dpq2.bch(this.getTargetObjectGUID());
        if (this.getTargetPosition() != null) {
            dpq2.setPosition(this.getTargetPosition());
        } else {
            dpq2.setPosition(new SFVector3());
        }
        dpq2.setRotation(new nir());
        this.MessageDelegator.aaa(dpq2);
        this.EffectSensorList.add(dpq2);
        return dpq2;
    }

    protected final SFGUID getNewEffectGuid() {
        SFGUID sFGUID = this.MessageDelegator.kbu();
        dxg dxg2 = (dxg)this.MessageDelegator;
        return sFGUID;
    }

    protected SFVector3 getSourceObjectDeltaPos() {
        return this.SourceDeltaPos;
    }

    protected nir getSourceObjectDeltaRot() {
        return this.SourceDeltaRot;
    }

    protected float calculateTimeVal(double d, double d2) {
        double d3 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f = 1.0f;
        if (d3 < d) {
            f = (float)(d3 / d);
            f = nhd.aax(f, 0.0f, 1.0f);
            return f;
        }
        if (d2 < 0.0) {
            f = nhd.aax(f, 0.0f, 1.0f);
            return f;
        }
        if (d3 > d2) {
            f = (float)((this.getDuration() - d3) / (this.getDuration() - d2));
            f = nhd.aax(f, 0.0f, 1.0f);
            return f;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        return f;
    }

    protected float getRandomFloatValue(float f, float f2) {
        return f + (f2 - f) * (float)Math.random();
    }

    protected SFGUID startGenericMainEffectReturnGUID(String string, SFVector3 sFVector3) {
        if (string == null) {
            return null;
        }
        if (string.equals("")) {
            return null;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return null;
        }
        return this.startGenericMainEffectReturnGUID(n, sFVector3);
    }

    protected void startGenericMainEffect(String string, SFVector3 sFVector3) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        this.startGenericMainEffect(n, sFVector3);
    }

    protected void startGenericFullEffect(String string, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID, SFGUID sFGUID2, nir nir2) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        if (sFVector32 == null) {
            sFVector32 = new SFVector3();
        }
        if (sFGUID2 == null) {
            sFGUID2 = sFGUID == null ? SFGUID.RESERVED_GUID : sFGUID;
        }
        if (nir2 == null) {
            nir2 = new nir();
        }
        this.startGenericFullEffect(n, sFVector3, sFVector32, sFGUID, sFGUID2, nir2);
    }

    protected void startGenericFullEffect(int n, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID, SFGUID sFGUID2, nir nir2) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.abu(this.getPower());
        gsk2.adm(sFVector3);
        gsk2.adl(sFVector32);
        gsk2.setSourceRotation(nir2);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.setSourceObjectGUID(sFGUID2);
        gsk2.ctm(23);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    protected SFGUID startGenericMainEffectReturnGUID(int n, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        SFGUID sFGUID = this.MessageDelegator.azx(net.bowk);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.abu(this.getPower());
        gsk2.adm(sFVector3);
        gsk2.aix(sFGUID);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
        return sFGUID;
    }

    protected final void startGenericMainEffectOnShip(String string, SFVector3 sFVector3) {
        if (string == null || string.equals("") || sFVector3 == null) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.azx(net.bowk);
        rop.aaa(sFGUID, this.ShipAnchor);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.abu(this.getPower());
        gsk2.adm(sFVector3);
        gsk2.aix(sFGUID);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    protected void startGenericMainEffect(int n, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.abu(this.getPower());
        gsk2.adm(sFVector3);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    protected SFGUID startGenericRelationEffectReturnGUID(String string, SFVector3 sFVector3, SFGUID sFGUID) {
        if (string == null) {
            return null;
        }
        if (string.equals("")) {
            return null;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return null;
        }
        return this.startGenericRelationEffectReturnGUID(n, sFVector3, sFGUID);
    }

    protected void startGenericRelationEffect(String string, SFVector3 sFVector3, SFGUID sFGUID) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        this.startGenericRelationEffect(n, sFVector3, sFGUID);
    }

    protected SFGUID startGenericRelationEffectReturnGUID(int n, SFVector3 sFVector3, SFGUID sFGUID) {
        assert (sFVector3 != null);
        assert (sFGUID != null);
        SFGUID sFGUID2 = this.MessageDelegator.azx(net.bowk);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.adm(sFVector3);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.aix(sFGUID2);
        gsk2.ays(true);
        gsk2.abu(this.getPower());
        this.MessageDelegator.abd(gsk2);
        return sFGUID2;
    }

    protected void startGenericRelationEffect(int n, SFVector3 sFVector3, SFGUID sFGUID) {
        assert (sFVector3 != null);
        assert (sFGUID != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.adm(sFVector3);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.ays(true);
        gsk2.abu(this.getPower());
        this.MessageDelegator.abd(gsk2);
    }

    protected void checkCameraAffectTargetObject() {
        if (!this.isAffectCamera()) {
            return;
        }
        if (SpecialEffectCameraManager == null) {
            if (!this.isServerObject()) {
                // empty if block
            }
            return;
        }
        if (this.getTargetPosition() == null) {
            return;
        }
        SpecialEffectCameraManager.aaa(this.getTargetPosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    protected void checkCameraAffectSourceObject() {
        if (!this.isAffectCamera()) {
            return;
        }
        if (SpecialEffectCameraManager == null) {
            if (!this.isServerObject()) {
                // empty if block
            }
            return;
        }
        if (this.getSourcePosition() == null) {
            return;
        }
        SpecialEffectCameraManager.aaa(this.getSourcePosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    protected void updateCameraEffectTargetObject() {
        if (!this.isAffectCamera()) {
            return;
        }
        if (SpecialEffectCameraManager == null) {
            if (!this.isServerObject()) {
                // empty if block
            }
            return;
        }
        if (this.getTargetPosition() == null) {
            return;
        }
        SpecialEffectCameraManager.aab(this.getTargetPosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    protected void updateCameraEffectSourceObject() {
        if (!this.isAffectCamera()) {
            return;
        }
        if (SpecialEffectCameraManager == null) {
            if (!this.isServerObject()) {
                // empty if block
            }
            return;
        }
        if (this.getSourcePosition() == null) {
            return;
        }
        SpecialEffectCameraManager.aab(this.getSourcePosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    protected void updateCameraEffect(SFVector3 sFVector3) {
        if (!this.isAffectCamera()) {
            return;
        }
        if (SpecialEffectCameraManager == null) {
            if (!this.isServerObject()) {
                // empty if block
            }
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        SpecialEffectCameraManager.aab(sFVector3, this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    public static dpa getSpecialEffectParticleManager() {
        return SpecialEffectParticleManager;
    }

    public static void setSpecialEffectParticleManager(dpa dpa2) {
        SpecialEffectParticleManager = dpa2;
    }

    public static dow getSpecialEffectHitSoundManager() {
        return SpecialEffectHitSoundManager;
    }

    public static void setSpecialEffectHitSoundManager(dow dow2) {
        SpecialEffectHitSoundManager = dow2;
    }

    public static dot getSpecialEffectAttachPointManager() {
        return SpecialEffectAttachPointManager;
    }

    public static void setSpecialEffectAttachPointManager(dot dot2) {
        SpecialEffectAttachPointManager = dot2;
    }

    public static dov getSpecialEffectDynamicHitManager() {
        return SpecialEffectDynamicHitManager;
    }

    public static void setSpecialEffectDynamicHitManager(dov dov2) {
        SpecialEffectDynamicHitManager = dov2;
    }

    protected SFVector3 getCameraPosition() {
        return SpecialEffectCameraManager.getCameraPosition();
    }

    protected SFVector3 getCameraDirection() {
        return SpecialEffectCameraManager.getCameraDirection();
    }

    protected SFVector3 getCameraDirectionReadOnly() {
        return SpecialEffectCameraManager.getCameraDirectionReadOnly();
    }

    protected SFVector3 getCameraReadOnlyPosition() {
        return SpecialEffectCameraManager.getCameraReadOnlyPosition();
    }

    protected float getCameraFarPlane() {
        return SpecialEffectCameraManager.jcs().jhg();
    }

    protected float getMaxCamDistUpdateSpecialEffect() {
        return SpecialEffectCameraManager.jcs().jhg() - 100.0f;
    }

    protected boolean isCameraReady() {
        return SpecialEffectCameraManager.jcs() != null;
    }

    protected boolean isTargetPositionFacingCamera(float f) {
        if (!this.isCameraReady()) {
            return false;
        }
        SFVector3 sFVector3 = SFVector3.subtract(this.getTargetPosition(), this.getCameraReadOnlyPosition());
        sFVector3.normalize();
        float f2 = SFVector3.dot(this.getCameraDirectionReadOnly(), sFVector3);
        return !(f2 < 0.0f) && !(f2 < f);
    }

    protected boolean isTargetPositionWithinCameraDistance() {
        if (!this.isCameraReady()) {
            return false;
        }
        return !(SFVector3.subtract(this.getTargetPosition(), this.getCameraReadOnlyPosition()).length() > this.getMaxAffectCameraDistance());
    }

    protected float getTargetPositionDistanceFromCamera() {
        return SFVector3.subtract(this.getTargetPosition(), this.getCameraReadOnlyPosition()).length();
    }

    protected void updateRangeCheckTime() {
        this.LastRangeCheckTime = this.CurrentTime.TotalTime + Math.random();
    }

    public int getAtomCount() {
        return 0;
    }

    public SFSpecialEffectAtom getAtom(int n) {
        return null;
    }

    protected final void sendAtomOverideToChildren(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom == null) {
            return;
        }
        if (this.ContainerManager != null) {
            for (int i = 0; i < this.ContainerManager.jfl().length; ++i) {
                if (this.ContainerManager.jfl()[i] == null) continue;
                this.ContainerManager.jfl()[i].overideParentAtomParameters(sFSpecialEffectAtom);
            }
        }
        if (this.Components == null) {
            return;
        }
        double d = this.getDuration();
        for (SFSpecialEffectComponent sFSpecialEffectComponent : this.Components) {
            if (sFSpecialEffectComponent == null) continue;
            sFSpecialEffectComponent.setParameters(sFSpecialEffectAtom, this.Relation, this.TargetPosition, this.StartTime, this.CurrentTime, d);
            sFSpecialEffectComponent.updateAtom();
        }
    }

    private void updateComponents() {
        if (this.Components == null) {
            return;
        }
        double d = this.getDuration();
        for (int i = 0; i < this.Components.size(); ++i) {
            SFSpecialEffectComponent sFSpecialEffectComponent = (SFSpecialEffectComponent)this.Components.get(i);
            int n = this.getAtomCount();
            for (int j = 0; j < n; ++j) {
                SFSpecialEffectAtom sFSpecialEffectAtom = this.getAtom(j);
                if (sFSpecialEffectAtom == null) continue;
                sFSpecialEffectComponent.setParameters(sFSpecialEffectAtom, this.Relation, this.TargetPosition, this.StartTime, this.CurrentTime, d);
                sFSpecialEffectComponent.updateAtom();
            }
        }
    }

    public void overideParentAtomParameters(SFSpecialEffectAtom sFSpecialEffectAtom) {
    }

    public List getComponents() {
        return this.Components;
    }

    public void addComponent(SFSpecialEffectComponent sFSpecialEffectComponent) {
        if (this.Components == null) {
            this.Components = ner.rzj();
        }
        this.Components.add(sFSpecialEffectComponent);
    }

    public void removeComponent(SFSpecialEffectComponent sFSpecialEffectComponent) {
        this.Components.remove(sFSpecialEffectComponent);
        if (this.Components.size() == 0) {
            this.Components = null;
        }
    }

    public Float getAudioDuration() {
        return this.AudioDuration;
    }

    public void receiveAudioDuration(float f) {
        if (f > this.AudioDuration.floatValue()) {
            this.AudioDuration = Float.valueOf(f);
        }
    }
}

