// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightningGun
extends SFSpecialEffect {
    private SFSpecialEffectLineMeshAtom LineMesh = null;
    private float Length = 1.0f;
    private int NumPoints = 10;
    private List PointList = null;
    private float LineWidth = 1.0f;
    private boolean ConstantSize = false;
    private SFColorRGBA GlobalColor = null;
    private boolean TransformPoints = true;
    private String TextureName = "";
    private boolean HasTexture = false;
    private SFVector3 Position = null;
    private jei Rotation = null;

    SFSpecialEffectLightningGun() {
        this.EffectClassType = 6;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObjects();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateObjects();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createObjects();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.LineMesh.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightningGun sFSpecialEffectLightningGun = (SFSpecialEffectLightningGun)sFSpecialEffect;
    }

    protected void createObjects() {
    }

    protected void removeObjects() {
        if (this.LineMesh != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.LineMesh);
            this.LineMesh = null;
        }
    }

    protected void updateObjects() {
    }
}

