// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSplatterLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kdq
extends esw
implements lct {
    private List kkO = null;
    private List kkP = kvs.cgL();
    private List kkQ = null;
    private double kkR = 0.2f;
    private double kkS = 30.0;
    private double kkT = 2.0;
    private float StartScale = 0.0f;
    private float kkU = 2.0f;
    private float kkV = 4.0f;
    private int kkW = 200;
    private double kkX = 0.0;
    private double kkY = 0.0;
    private List kkZ = null;
    private List kla = null;

    public kdq() {
        this.kkO = kvs.cgL();
        this.kkQ = kvs.cgL();
        this.kkZ = kvs.cgL();
        this.kla = kvs.cgL();
        this.bXs();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bXr();
    }

    @Override
    public void initialize() {
        super.initialize();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0.275f, 0.0f, 0.0f, 0.5f);
        iob iob2 = (iob)this.MessageDelegator.ef(1541);
        iob2.ey(false);
        iob2.mP(false);
        iob2.gh(this.getGUID());
        iob2.i(this.getGUID());
        iob2.DE(iob.iZZ);
        iob2.V(sFColorRGBA);
        iob2.setColorNumber(0);
        this.MessageDelegator.a(iob2);
    }

    public void cN(SFVector3 sFVector3) {
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.MessageDelegator.yx().TotalTime - this.kkY < this.kkX) {
            return;
        }
        this.kkY = this.MessageDelegator.yx().TotalTime;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(22);
        sFSpecialEffectSplatterLightAtom.setActive(true);
        sFSpecialEffectSplatterLightAtom.setGUID(this.MessageDelegator.DT());
        sFSpecialEffectSplatterLightAtom.setOn(true);
        sFSpecialEffectSplatterLightAtom.setColorNumber(0);
        sFSpecialEffectSplatterLightAtom.setRotation(this.bXn());
        float f2 = this.bXo();
        SFVector3 sFVector32 = this.a(this.MessageDelegator.yx().TotalTime, this.MessageDelegator.yx().TotalTime, this.kkR, f2, true);
        sFSpecialEffectSplatterLightAtom.setScale(sFVector32);
        float f3 = sFVector32.getMaxMember();
        sFSpecialEffectSplatterLightAtom.setRadius(f2);
        sFSpecialEffectSplatterLightAtom.setMaxRadius(f2);
        sFSpecialEffectSplatterLightAtom.setPosition(sFVector3);
        sFSpecialEffectSplatterLightAtom.setMeshName(this.bXt());
        this.MessageDelegator.a(sFSpecialEffectSplatterLightAtom);
        sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.yx().TotalTime);
        sFSpecialEffectSplatterLightAtom.setDuration(this.kkR);
        this.kkO.add(sFSpecialEffectSplatterLightAtom);
    }

    public void j(SFVector3 sFVector3, float f2) {
        if (this.MessageDelegator == null) {
            return;
        }
        this.kkY = this.MessageDelegator.yx().TotalTime;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(22);
        sFSpecialEffectSplatterLightAtom.setActive(true);
        sFSpecialEffectSplatterLightAtom.setGUID(this.MessageDelegator.DT());
        sFSpecialEffectSplatterLightAtom.setOn(true);
        sFSpecialEffectSplatterLightAtom.setColorNumber(0);
        sFSpecialEffectSplatterLightAtom.setRotation(this.bXn());
        sFSpecialEffectSplatterLightAtom.setRadius(f2);
        sFSpecialEffectSplatterLightAtom.setMaxRadius(f2);
        sFSpecialEffectSplatterLightAtom.setPosition(sFVector3);
        sFSpecialEffectSplatterLightAtom.setMeshName(this.bXt());
        sFSpecialEffectSplatterLightAtom.setScale(new SFVector3(f2, f2, f2));
        sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.yx().TotalTime);
        sFSpecialEffectSplatterLightAtom.setDuration(this.kkS);
        this.MessageDelegator.a(sFSpecialEffectSplatterLightAtom);
        this.kkP.add(sFSpecialEffectSplatterLightAtom);
    }

    private jei bXn() {
        return new jei((float)(Math.random() * Math.PI), (float)(Math.random() * Math.PI), (float)(Math.random() * Math.PI));
    }

    private float bXo() {
        float f2 = (float)Math.random();
        f2 = this.kkU + (this.kkV - this.kkU) * f2;
        return f2;
    }

    private SFVector3 bXp() {
        float f2 = this.bXo();
        return new SFVector3(f2, f2, f2);
    }

    private SFVector3 iY(float f2) {
        return new SFVector3(f2, this.StartScale, f2);
    }

    private SFVector3 a(double d2, double d3, double d4, float f2, boolean bl2) {
        float f3 = (float)((d3 - d2) / d4);
        if (!bl2) {
            f3 = 1.0f - f3;
        }
        float f4 = this.StartScale + (f2 - this.StartScale) * f3;
        if (bl2) {
            return new SFVector3(f2, f4, f2);
        }
        return new SFVector3(f4, f4, f4);
    }

    private double bXq() {
        return this.kkS;
    }

    private void bXr() {
        SFVector3 sFVector3;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom;
        Iterator iterator;
        if (!this.kkO.isEmpty()) {
            iterator = this.kkO.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.yx().TotalTime) {
                    sFSpecialEffectSplatterLightAtom.setScale(new SFVector3(sFSpecialEffectSplatterLightAtom.getMaxRadius(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), sFSpecialEffectSplatterLightAtom.getMaxRadius()));
                    sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.yx().TotalTime);
                    sFSpecialEffectSplatterLightAtom.setDuration(this.kkS);
                    iterator.remove();
                    this.kkP.add(sFSpecialEffectSplatterLightAtom);
                    continue;
                }
                sFVector3 = this.a(sFSpecialEffectSplatterLightAtom.getStartTime(), this.MessageDelegator.yx().TotalTime, sFSpecialEffectSplatterLightAtom.getDuration(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), true);
                sFSpecialEffectSplatterLightAtom.setScale(sFVector3);
            }
        }
        if (this.kkP.size() > this.kkW) {
            iterator = this.kkP.iterator();
            while (iterator.hasNext() && this.kkP.size() > this.kkW) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.yx().TotalTime);
                sFSpecialEffectSplatterLightAtom.setDuration(this.kkT);
                iterator.remove();
                this.kkQ.add(sFSpecialEffectSplatterLightAtom);
            }
        }
        if (!this.kkP.isEmpty()) {
            iterator = this.kkP.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (!(sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.yx().TotalTime)) continue;
                sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.yx().TotalTime);
                sFSpecialEffectSplatterLightAtom.setDuration(this.kkT);
                iterator.remove();
                this.kkQ.add(sFSpecialEffectSplatterLightAtom);
            }
        }
        if (!this.kkQ.isEmpty()) {
            iterator = this.kkQ.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.yx().TotalTime) {
                    iterator.remove();
                    SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSplatterLightAtom);
                    continue;
                }
                sFVector3 = this.a(sFSpecialEffectSplatterLightAtom.getStartTime(), this.MessageDelegator.yx().TotalTime, sFSpecialEffectSplatterLightAtom.getDuration(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), false);
                sFSpecialEffectSplatterLightAtom.setScale(sFVector3);
            }
        }
    }

    private void bXs() {
        this.kkZ.add(new Float(0.7));
        this.kkZ.add(new Float(1.0));
        this.kla.add("squirt_ball_05.x");
        this.kla.add("squirt_ball_04.x");
        assert (this.kkZ.size() == this.kla.size());
    }

    private String bXt() {
        float f2 = (float)Math.random();
        for (int i2 = 0; i2 < this.kkZ.size(); ++i2) {
            if (!(f2 <= ((Float)this.kkZ.get(i2)).floatValue())) continue;
            return (String)this.kla.get(i2);
        }
        return (String)this.kla.get(0);
    }
}

