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

public class dpc
extends cgf
implements cgj {
    private List yiy = null;
    private List yiz = ner.rzv();
    private List yja = null;
    private double yjb = 0.2f;
    private double yjc = 30.0;
    private double yjd = 2.0;
    private float StartScale = 0.0f;
    private float yje = 2.0f;
    private float yjf = 4.0f;
    private int yjg = 200;
    private double yjh = 0.0;
    private double yji = 0.0;
    private List yjj = null;
    private List yjk = null;

    public dpc() {
        this.yiy = ner.rzv();
        this.yja = ner.rzv();
        this.yjj = ner.rzv();
        this.yjk = ner.rzv();
        this.jdw();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.jdv();
    }

    @Override
    public void initialize() {
        super.initialize();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0.275f, 0.0f, 0.0f, 0.5f);
        miq miq2 = (miq)this.MessageDelegator.aae(1541);
        miq2.bjk(false);
        miq2.avf(false);
        miq2.bhx(this.getGUID());
        miq2.blu(this.getGUID());
        miq2.dqf(miq.bkxx);
        miq2.acm(sFColorRGBA);
        miq2.setColorNumber(0);
        this.MessageDelegator.aaa(miq2);
    }

    public void afk(SFVector3 sFVector3) {
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.MessageDelegator.fcs().TotalTime - this.yji < this.yjh) {
            return;
        }
        this.yji = this.MessageDelegator.fcs().TotalTime;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(22);
        sFSpecialEffectSplatterLightAtom.setActive(true);
        sFSpecialEffectSplatterLightAtom.setGUID(this.MessageDelegator.kbu());
        sFSpecialEffectSplatterLightAtom.setOn(true);
        sFSpecialEffectSplatterLightAtom.setColorNumber(0);
        sFSpecialEffectSplatterLightAtom.setRotation(this.jdr());
        float f = this.jds();
        SFVector3 sFVector32 = this.aaa(this.MessageDelegator.fcs().TotalTime, this.MessageDelegator.fcs().TotalTime, this.yjb, f, true);
        sFSpecialEffectSplatterLightAtom.setScale(sFVector32);
        float f2 = sFVector32.getMaxMember();
        sFSpecialEffectSplatterLightAtom.setRadius(f);
        sFSpecialEffectSplatterLightAtom.setMaxRadius(f);
        sFSpecialEffectSplatterLightAtom.setPosition(sFVector3);
        sFSpecialEffectSplatterLightAtom.setMeshName(this.jdx());
        this.MessageDelegator.aaa(sFSpecialEffectSplatterLightAtom);
        sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.fcs().TotalTime);
        sFSpecialEffectSplatterLightAtom.setDuration(this.yjb);
        this.yiy.add(sFSpecialEffectSplatterLightAtom);
    }

    public void aao(SFVector3 sFVector3, float f) {
        if (this.MessageDelegator == null) {
            return;
        }
        this.yji = this.MessageDelegator.fcs().TotalTime;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(22);
        sFSpecialEffectSplatterLightAtom.setActive(true);
        sFSpecialEffectSplatterLightAtom.setGUID(this.MessageDelegator.kbu());
        sFSpecialEffectSplatterLightAtom.setOn(true);
        sFSpecialEffectSplatterLightAtom.setColorNumber(0);
        sFSpecialEffectSplatterLightAtom.setRotation(this.jdr());
        sFSpecialEffectSplatterLightAtom.setRadius(f);
        sFSpecialEffectSplatterLightAtom.setMaxRadius(f);
        sFSpecialEffectSplatterLightAtom.setPosition(sFVector3);
        sFSpecialEffectSplatterLightAtom.setMeshName(this.jdx());
        sFSpecialEffectSplatterLightAtom.setScale(new SFVector3(f, f, f));
        sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.fcs().TotalTime);
        sFSpecialEffectSplatterLightAtom.setDuration(this.yjc);
        this.MessageDelegator.aaa(sFSpecialEffectSplatterLightAtom);
        this.yiz.add(sFSpecialEffectSplatterLightAtom);
    }

    private nir jdr() {
        return new nir((float)(Math.random() * Math.PI), (float)(Math.random() * Math.PI), (float)(Math.random() * Math.PI));
    }

    private float jds() {
        float f = (float)Math.random();
        f = this.yje + (this.yjf - this.yje) * f;
        return f;
    }

    private SFVector3 jdt() {
        float f = this.jds();
        return new SFVector3(f, f, f);
    }

    private SFVector3 ane(float f) {
        return new SFVector3(f, this.StartScale, f);
    }

    private SFVector3 aaa(double d, double d2, double d3, float f, boolean bl) {
        float f2 = (float)((d2 - d) / d3);
        if (!bl) {
            f2 = 1.0f - f2;
        }
        float f3 = this.StartScale + (f - this.StartScale) * f2;
        if (bl) {
            return new SFVector3(f, f3, f);
        }
        return new SFVector3(f3, f3, f3);
    }

    private double jdu() {
        return this.yjc;
    }

    private void jdv() {
        SFVector3 sFVector3;
        SFSpecialEffectSplatterLightAtom sFSpecialEffectSplatterLightAtom;
        Iterator iterator;
        if (!this.yiy.isEmpty()) {
            iterator = this.yiy.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.fcs().TotalTime) {
                    sFSpecialEffectSplatterLightAtom.setScale(new SFVector3(sFSpecialEffectSplatterLightAtom.getMaxRadius(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), sFSpecialEffectSplatterLightAtom.getMaxRadius()));
                    sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.fcs().TotalTime);
                    sFSpecialEffectSplatterLightAtom.setDuration(this.yjc);
                    iterator.remove();
                    this.yiz.add(sFSpecialEffectSplatterLightAtom);
                    continue;
                }
                sFVector3 = this.aaa(sFSpecialEffectSplatterLightAtom.getStartTime(), this.MessageDelegator.fcs().TotalTime, sFSpecialEffectSplatterLightAtom.getDuration(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), true);
                sFSpecialEffectSplatterLightAtom.setScale(sFVector3);
            }
        }
        if (this.yiz.size() > this.yjg) {
            iterator = this.yiz.iterator();
            while (iterator.hasNext() && this.yiz.size() > this.yjg) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.fcs().TotalTime);
                sFSpecialEffectSplatterLightAtom.setDuration(this.yjd);
                iterator.remove();
                this.yja.add(sFSpecialEffectSplatterLightAtom);
            }
        }
        if (!this.yiz.isEmpty()) {
            iterator = this.yiz.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (!(sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.fcs().TotalTime)) continue;
                sFSpecialEffectSplatterLightAtom.setStartTime(this.MessageDelegator.fcs().TotalTime);
                sFSpecialEffectSplatterLightAtom.setDuration(this.yjd);
                iterator.remove();
                this.yja.add(sFSpecialEffectSplatterLightAtom);
            }
        }
        if (!this.yja.isEmpty()) {
            iterator = this.yja.iterator();
            while (iterator.hasNext()) {
                sFSpecialEffectSplatterLightAtom = (SFSpecialEffectSplatterLightAtom)iterator.next();
                if (sFSpecialEffectSplatterLightAtom.getStartTime() + sFSpecialEffectSplatterLightAtom.getDuration() < this.MessageDelegator.fcs().TotalTime) {
                    iterator.remove();
                    SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSplatterLightAtom);
                    continue;
                }
                sFVector3 = this.aaa(sFSpecialEffectSplatterLightAtom.getStartTime(), this.MessageDelegator.fcs().TotalTime, sFSpecialEffectSplatterLightAtom.getDuration(), sFSpecialEffectSplatterLightAtom.getMaxRadius(), false);
                sFSpecialEffectSplatterLightAtom.setScale(sFVector3);
            }
        }
    }

    private void jdw() {
        this.yjj.add(new Float(0.7));
        this.yjj.add(new Float(1.0));
        this.yjk.add("squirt_ball_05.x");
        this.yjk.add("squirt_ball_04.x");
        assert (this.yjj.size() == this.yjk.size());
    }

    private String jdx() {
        float f = (float)Math.random();
        for (int i = 0; i < this.yjj.size(); ++i) {
            if (!(f <= ((Float)this.yjj.get(i)).floatValue())) continue;
            return (String)this.yjk.get(i);
        }
        return (String)this.yjk.get(0);
    }
}

