// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffect
extends esw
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
    private boolean InheritDuration = false;
    private boolean OverWriteStartTimeWithCurrentTime = true;
    private boolean TargetObjectExistsInEngineOnly = false;
    protected boolean Enabled = true;
    private boolean SubEffect = false;
    private jsp ContainerManager = null;
    private kli Relation = null;
    private boolean AffectCamera = false;
    private float MaxAffectCameraDistance = 100.0f;
    private float AffectCameraPower = 1.0f;
    protected SFVector3 DeltaPos = null;
    protected jei DeltaRot = null;
    private SFVector3 SourceDeltaPos = new SFVector3(0.0f, 1.4f, 0.3f);
    private jei SourceDeltaRot = new jei(0.0f, 0.0f, 0.0f, 1.0f);
    private int RelationType = 128;
    protected SFGUID TargetObjectGUID = null;
    protected SFVector3 TargetPosition = null;
    private int State = 1;
    protected SFGameTime StartTime = null;
    protected SFGUID SourceObjectGUID = null;
    protected SFVector3 SourcePosition = null;
    private jei SourceRotation = null;
    private double Duration = -2.0;
    private boolean InfiniteDuration = true;
    private float Power = 0.5f;
    private float PowerRadius = 0.0f;
    private float EffectDelayTime = 0.0f;
    protected SFSpecialEffect ParentEffect = null;
    protected SFGameTime CurrentTime = null;
    protected static cgq SpecialEffectCameraManager = null;
    protected static kdq SpecialEffectSplatterManager = null;
    protected static kdf SpecialEffectParticleManager = null;
    protected static gcv SpecialEffectHitSoundManager = null;
    protected static bbf SpecialEffectAttachPointManager = null;
    protected static akf SpecialEffectDynamicHitManager = null;
    private static final SFSpecialEffectFactory Factory = new SFSpecialEffectFactory();
    protected static final SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    protected List EffectRelationList = kvs.cgy();
    protected List EffectSensorList = kvs.cgy();
    protected boolean UpdateOutsideCameraRange = false;
    protected boolean CheckRangeTimeBased = true;
    protected double RecheckTime = 30.0;
    protected double LastRangeCheckTime = -1000.0;
    protected boolean InsideLastCheck = true;
    protected List Components = null;
    protected Float AudioDuration = null;

    SFSpecialEffect() {
        this.ObjectType = 73;
        this.EffectClassType = 1;
    }

    public final int getEffectClassType() {
        return this.EffectClassType;
    }

    public final String getEffectClassName() {
        return lut.LO(this.EffectClassType);
    }

    public final int getEffectInstanceID() {
        return this.EffectInstanceID;
    }

    public final void setEffectInstanceID(int n2) {
        this.EffectInstanceID = n2;
    }

    public final int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public final void setSpecialEffectType(int n2) {
        this.SpecialEffectType = n2;
    }

    public final String getSpecialEffectName() {
        return lut.N(this.SpecialEffectType);
    }

    public final boolean isServerObject() {
        return this.ServerObject;
    }

    public final void setServerObject(boolean bl2) {
        this.ServerObject = bl2;
    }

    public final boolean isMainEffect() {
        return this.MainEffect;
    }

    public final void setMainEffect(boolean bl2) {
        this.MainEffect = bl2;
    }

    public final boolean isRelationEffect() {
        return this.RelationEffect;
    }

    public final void setRelationEffect(boolean bl2) {
        this.RelationEffect = bl2;
    }

    public final boolean isInheritDuration() {
        return this.InheritDuration;
    }

    public final void setInheritDuration(boolean bl2) {
        this.InheritDuration = bl2;
    }

    public final boolean isOverWriteStartTimeWithCurrentTime() {
        return this.OverWriteStartTimeWithCurrentTime;
    }

    public final void setOverWriteStartTimeWithCurrentTime(boolean bl2) {
        this.OverWriteStartTimeWithCurrentTime = bl2;
    }

    public final boolean isTargetObjectExistsInEngineOnly() {
        return this.TargetObjectExistsInEngineOnly;
    }

    public final void setTargetObjectExistsInEngineOnly(boolean bl2) {
        this.TargetObjectExistsInEngineOnly = bl2;
    }

    public final boolean isSubEffect() {
        return this.SubEffect;
    }

    public final void setSubEffect(boolean bl2) {
        this.SubEffect = bl2;
    }

    public jsp getContainerManager() {
        return this.ContainerManager;
    }

    public void setContainerManager(jsp jsp2) {
        this.ContainerManager = jsp2;
        if (this.ContainerManager != null) {
            this.ContainerManager.d(this);
        }
    }

    public final kli getRelation() {
        return this.Relation;
    }

    public final void setRelation(kli kli2) {
        this.Relation = kli2;
    }

    public boolean isAffectCamera() {
        return this.AffectCamera;
    }

    public void setAffectCamera(boolean bl2) {
        this.AffectCamera = bl2;
    }

    public float getMaxAffectCameraDistance() {
        return this.MaxAffectCameraDistance;
    }

    public void setMaxAffectCameraDistance(float f2) {
        this.MaxAffectCameraDistance = f2;
    }

    public float getAffectCameraPower() {
        return this.AffectCameraPower;
    }

    public void setAffectCameraPower(float f2) {
        this.AffectCameraPower = f2;
    }

    public static cgq getSpecialEffectCameraManager() {
        return SpecialEffectCameraManager;
    }

    public static void setSpecialEffectCameraManager(cgq cgq2) {
        SpecialEffectCameraManager = cgq2;
    }

    public final SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public final void setDeltaPos(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public final jei getDeltaRot() {
        return this.DeltaRot;
    }

    public final void setDeltaRot(jei jei2) {
        this.DeltaRot = jei2;
    }

    public final int getRelationType() {
        return this.RelationType;
    }

    public final void setRelationType(int n2) {
        this.RelationType = n2;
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
        return this.TargetPosition;
    }

    public final void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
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

    public final void setDuration(double d2) {
        this.Duration = d2;
        this.InfiniteDuration = this.Duration == -2.0;
    }

    public final void setParentEffect(SFSpecialEffect sFSpecialEffect) {
        this.ParentEffect = sFSpecialEffect;
    }

    public final SFSpecialEffect getParentEffect() {
        return this.ParentEffect;
    }

    public final void setEffectDelayTime(float f2) {
        this.EffectDelayTime = f2;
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

    public final void setPower(float f2) {
        this.Power = f2;
    }

    public final float getPowerRadius() {
        return this.PowerRadius;
    }

    public final void setPowerRadius(float f2) {
        this.PowerRadius = f2;
    }

    public final jei getSourceRotation() {
        return this.SourceRotation;
    }

    public final void setSourceRotation(jei jei2) {
        this.SourceRotation = jei2;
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

    public static kdq getSpecialEffectSplatterManager() {
        return SpecialEffectSplatterManager;
    }

    public static void setSpecialEffectSplatterManager(kdq kdq2) {
        SpecialEffectSplatterManager = kdq2;
    }

    public final void handleSpecialEffectConfig(SFSpecialEffectConfig sFSpecialEffectConfig, SFGameTime sFGameTime) {
        assert (!this.ServerObject);
        assert (sFSpecialEffectConfig != null);
        assert (sFSpecialEffectConfig.TargetObjectGUID != null);
        assert (sFSpecialEffectConfig.TargetPosition != null);
        this.TargetObjectGUID = this.convertToLocalGUID(sFSpecialEffectConfig.TargetObjectGUID);
        this.TargetPosition = sFSpecialEffectConfig.TargetPosition;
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
        if ((sFSpecialEffectConfig.ConfigType & 0x20) > 0) {
            this.setTargetObjectExistsInEngineOnly(true);
            if (hip.bqA()) {
                this.setTargetObjectGUID(sFSpecialEffectConfig.TargetObjectGUID);
            }
        }
    }

    @Override
    public final void initialize() {
        double d2;
        if (!this.Initialized && (d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime) < (double)this.EffectDelayTime) {
            return;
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
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.handleObserverObserveStatusMessage((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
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
            stringBuilder.append(" SourcePosition=" + this.SourcePosition + " (" + hip.ca(this.SourcePosition) + ")");
        }
        if (this.SourceObjectGUID != null) {
            stringBuilder.append(" SourceObjectGUID=" + this.SourceObjectGUID);
        }
        if (this.TargetPosition != null) {
            stringBuilder.append(" TargetPosition=" + this.TargetPosition + " (" + hip.ca(this.TargetPosition) + ")");
        }
        if (this.TargetObjectGUID != null) {
            stringBuilder.append(" TargetObjectGUID=" + this.TargetObjectGUID);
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
        if (this.ContainerManager != null) {
            sFSpecialEffect.setContainerManager(this.ContainerManager.bUi());
        }
        if (this.Relation != null) {
            sFSpecialEffect.setRelation(this.Relation.ccv());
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
            this.CurrentTime = this.MessageDelegator.yx();
        }
        if (!this.ServerObject && this.ContainerManager != null) {
            this.ContainerManager.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.ContainerManager);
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
        for (esw esw2 : this.EffectRelationList) {
            this.MessageDelegator.bv(esw2.getGUID());
        }
        this.EffectRelationList.clear();
        for (esw esw2 : this.EffectSensorList) {
            this.MessageDelegator.bv(esw2.getGUID());
        }
        if (!this.ServerObject && this.ContainerManager != null) {
            if (this.ContainerManager.bUh()) {
                this.MessageDelegator.bv(this.ContainerManager.getGUID());
            } else {
                this.ContainerManager.setActive(true);
                this.ContainerManager.d(null);
                this.ContainerManager.bUk();
            }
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
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID);
        if (kof2 == null) {
            return false;
        }
        if (kof2 instanceof bdf) {
            bdf bdf2 = (bdf)kof2;
            return bdf2.isReadyToRun();
        }
        return true;
    }

    private void handleObserverObserveStatusMessage(kae kae2) {
        assert (!this.ServerObject);
        assert (this.SourceObjectGUID != null || this.TargetObjectGUID != null);
        if (kae2.jXC == null) {
            return;
        }
        SFGUID sFGUID = kae2.jXC;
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
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
    }

    private void sendRemoveStatusObserverMessage(SFGUID sFGUID) {
        hki hki2 = (hki)this.MessageDelegator.a(12293, this.GUID, bvd.cUM);
        hki2.rj = sFGUID;
        this.MessageDelegator.w(hki2);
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

    protected final kli createEffectRelation() {
        kli kli2 = new kli();
        kli2.setGUID(this.getNewEffectGuid());
        return kli2;
    }

    protected final kli setupPositionalRelation(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        int n3 = n2;
        int n4 = 0;
        assert (n3 != 0) : "getMainEffectObjectType not overridden OR wrong info from effect";
        if (n3 == 1) {
            n4 = 1;
        } else if (n3 == 2) {
            n4 = 2;
        } else if (n3 == 3) {
            n4 = 3;
        }
        if (n4 == 0) {
            assert (false);
            return null;
        }
        this.Relation = this.createEffectRelation();
        this.Relation.lU(sFGUID);
        this.Relation.lV(sFGUID2);
        this.Relation.Hu(n3);
        this.Relation.setRelationType(this.getRelationType());
        if (this.getDeltaPos() != null) {
            this.Relation.setDeltaPos(this.getDeltaPos());
        } else {
            this.Relation.setDeltaPos(new SFVector3());
        }
        if (this.getDeltaRot() != null) {
            this.Relation.setDeltaRot(this.getDeltaRot());
        } else {
            this.Relation.setDeltaRot(new jei());
        }
        this.updateComponents();
        this.MessageDelegator.a(this.Relation);
        this.EffectRelationList.add(this.Relation);
        return this.Relation;
    }

    protected final bds createEffectSensor() {
        bds bds2 = new bds();
        bds2.setGUID(this.getNewEffectGuid());
        return bds2;
    }

    protected final bds setupPositionalSensorOnSourceObject() {
        if (this.getSourceObjectGUID() == null) {
            return null;
        }
        bds bds2 = this.createEffectSensor();
        bds2.cI(this.getSourceObjectGUID());
        if (this.getSourcePosition() != null) {
            bds2.setPosition(this.getSourcePosition());
        } else {
            bds2.setPosition(new SFVector3());
        }
        bds2.setRotation(new jei());
        this.MessageDelegator.a(bds2);
        this.EffectSensorList.add(bds2);
        return bds2;
    }

    protected final bds setupPositionalSensorOnTargetObject() {
        if (this.getTargetObjectGUID() == null) {
            return null;
        }
        bds bds2 = this.createEffectSensor();
        bds2.cI(this.getTargetObjectGUID());
        if (this.getTargetPosition() != null) {
            bds2.setPosition(this.getTargetPosition());
        } else {
            bds2.setPosition(new SFVector3());
        }
        bds2.setRotation(new jei());
        this.MessageDelegator.a(bds2);
        this.EffectSensorList.add(bds2);
        return bds2;
    }

    protected final SFGUID getNewEffectGuid() {
        SFGUID sFGUID = this.MessageDelegator.DT();
        guv guv2 = (guv)this.MessageDelegator;
        if (guv2.bkH().aVU() > 20000) {
            dkh.c(5, this.getClass().getName(), "getNewEffectGuid() : over 20000  guids  for sfx in sfx:" + this.getSpecialEffectName() + " class " + this.getEffectClassName() + " number " + sFGUID.getObjectGUID());
        }
        return sFGUID;
    }

    protected SFVector3 getSourceObjectDeltaPos() {
        return this.SourceDeltaPos;
    }

    protected jei getSourceObjectDeltaRot() {
        return this.SourceDeltaRot;
    }

    protected float calculateTimeVal(double d2, double d3) {
        double d4 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f2 = 1.0f;
        if (d4 < d2) {
            f2 = (float)(d4 / d2);
            f2 = izc.r(f2, 0.0f, 1.0f);
            return f2;
        }
        if (d3 < 0.0) {
            f2 = izc.r(f2, 0.0f, 1.0f);
            return f2;
        }
        if (d4 > d3) {
            f2 = (float)((this.getDuration() - d4) / (this.getDuration() - d3));
            f2 = izc.r(f2, 0.0f, 1.0f);
            return f2;
        }
        f2 = izc.r(f2, 0.0f, 1.0f);
        return f2;
    }

    protected float getRandomFloatValue(float f2, float f3) {
        return f2 + (f3 - f2) * (float)Math.random();
    }

    protected SFGUID startGenericMainEffectReturnGUID(String string, SFVector3 sFVector3) {
        if (string == null) {
            return null;
        }
        if (string.equals("")) {
            return null;
        }
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return null;
        }
        return this.startGenericMainEffectReturnGUID(n2, sFVector3);
    }

    protected void startGenericMainEffect(String string, SFVector3 sFVector3) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        this.startGenericMainEffect(n2, sFVector3);
    }

    protected void startGenericFullEffect(String string, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID, SFGUID sFGUID2, jei jei2) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        if (sFVector32 == null) {
            sFVector32 = new SFVector3();
        }
        if (sFGUID2 == null) {
            sFGUID2 = sFGUID == null ? SFGUID.RESERVED_GUID : sFGUID;
        }
        if (jei2 == null) {
            jei2 = new jei();
        }
        this.startGenericFullEffect(n2, sFVector3, sFVector32, sFGUID, sFGUID2, jei2);
    }

    protected void startGenericFullEffect(int n2, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID, SFGUID sFGUID2, jei jei2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setPower(this.getPower());
        gmp2.setTargetPosition(sFVector3);
        gmp2.setSourcePosition(sFVector32);
        gmp2.setSourceRotation(jei2);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.setSourceObjectGUID(sFGUID2);
        gmp2.wC(23);
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
    }

    protected SFGUID startGenericMainEffectReturnGUID(int n2, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        SFGUID sFGUID = this.MessageDelegator.bk(bvd.cUT);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setPower(this.getPower());
        gmp2.setTargetPosition(sFVector3);
        gmp2.fL(sFGUID);
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
        return sFGUID;
    }

    protected void startGenericMainEffect(int n2, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setPower(this.getPower());
        gmp2.setTargetPosition(sFVector3);
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
    }

    protected SFGUID startGenericRelationEffectReturnGUID(String string, SFVector3 sFVector3, SFGUID sFGUID) {
        if (string == null) {
            return null;
        }
        if (string.equals("")) {
            return null;
        }
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return null;
        }
        return this.startGenericRelationEffectReturnGUID(n2, sFVector3, sFGUID);
    }

    protected void startGenericRelationEffect(String string, SFVector3 sFVector3, SFGUID sFGUID) {
        if (string == null) {
            return;
        }
        if (string.equals("")) {
            return;
        }
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        this.startGenericRelationEffect(n2, sFVector3, sFGUID);
    }

    protected SFGUID startGenericRelationEffectReturnGUID(int n2, SFVector3 sFVector3, SFGUID sFGUID) {
        assert (sFVector3 != null);
        assert (sFGUID != null);
        SFGUID sFGUID2 = this.MessageDelegator.bk(bvd.cUT);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.fL(sFGUID2);
        gmp2.kt(true);
        gmp2.setPower(this.getPower());
        this.MessageDelegator.w(gmp2);
        return sFGUID2;
    }

    protected void startGenericRelationEffect(int n2, SFVector3 sFVector3, SFGUID sFGUID) {
        assert (sFVector3 != null);
        assert (sFGUID != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.kt(true);
        gmp2.setPower(this.getPower());
        this.MessageDelegator.w(gmp2);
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
        SpecialEffectCameraManager.a(this.getTargetPosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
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
        SpecialEffectCameraManager.a(this.getSourcePosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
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
        SpecialEffectCameraManager.b(this.getTargetPosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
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
        SpecialEffectCameraManager.b(this.getSourcePosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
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
        SpecialEffectCameraManager.b(sFVector3, this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this);
    }

    public static kdf getSpecialEffectParticleManager() {
        return SpecialEffectParticleManager;
    }

    public static void setSpecialEffectParticleManager(kdf kdf2) {
        SpecialEffectParticleManager = kdf2;
    }

    public static gcv getSpecialEffectHitSoundManager() {
        return SpecialEffectHitSoundManager;
    }

    public static void setSpecialEffectHitSoundManager(gcv gcv2) {
        SpecialEffectHitSoundManager = gcv2;
    }

    public static bbf getSpecialEffectAttachPointManager() {
        return SpecialEffectAttachPointManager;
    }

    public static void setSpecialEffectAttachPointManager(bbf bbf2) {
        SpecialEffectAttachPointManager = bbf2;
    }

    public static akf getSpecialEffectDynamicHitManager() {
        return SpecialEffectDynamicHitManager;
    }

    public static void setSpecialEffectDynamicHitManager(akf akf2) {
        SpecialEffectDynamicHitManager = akf2;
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
        return SpecialEffectCameraManager.adP().Oo();
    }

    protected float getMaxCamDistUpdateSpecialEffect() {
        return SpecialEffectCameraManager.adP().Oo() - 100.0f;
    }

    protected boolean isCameraReady() {
        return SpecialEffectCameraManager.adP() != null;
    }

    protected boolean isTargetPositionFacingCamera(float f2) {
        if (!this.isCameraReady()) {
            return false;
        }
        SFVector3 sFVector3 = SFVector3.subtract(this.getTargetPosition(), this.getCameraReadOnlyPosition());
        sFVector3.normalize();
        float f3 = SFVector3.dot(this.getCameraDirectionReadOnly(), sFVector3);
        return !(f3 < 0.0f) && !(f3 < f2);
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

    public SFSpecialEffectAtom getAtom(int n2) {
        return null;
    }

    protected final void sendAtomOverideToChildren(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom == null) {
            return;
        }
        if (this.ContainerManager != null) {
            for (int i2 = 0; i2 < this.ContainerManager.bUg().length; ++i2) {
                this.ContainerManager.bUg()[i2].overideParentAtomParameters(sFSpecialEffectAtom);
            }
        }
        if (this.Components == null) {
            return;
        }
        double d2 = this.getDuration();
        for (SFSpecialEffectComponent sFSpecialEffectComponent : this.Components) {
            sFSpecialEffectComponent.setParameters(sFSpecialEffectAtom, this.Relation, this.TargetPosition, this.StartTime, this.CurrentTime, d2);
            sFSpecialEffectComponent.updateAtom();
        }
    }

    private void updateComponents() {
        if (this.Components == null) {
            return;
        }
        double d2 = this.getDuration();
        for (SFSpecialEffectComponent sFSpecialEffectComponent : this.Components) {
            int n2 = this.getAtomCount();
            for (int i2 = 0; i2 < n2; ++i2) {
                SFSpecialEffectAtom sFSpecialEffectAtom = this.getAtom(i2);
                if (sFSpecialEffectAtom == null) continue;
                sFSpecialEffectComponent.setParameters(sFSpecialEffectAtom, this.Relation, this.TargetPosition, this.StartTime, this.CurrentTime, d2);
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
            this.Components = kvs.cgy();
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

    public void receiveAudioDuration(float f2) {
        if (f2 > this.AudioDuration.floatValue()) {
            this.AudioDuration = Float.valueOf(f2);
        }
    }
}

