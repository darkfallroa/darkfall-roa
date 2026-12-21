// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.util.SFGameTime;

public class dpa
extends cgf
implements cgj {
    private LinkedList yiw = ner.rzo();
    private LinkedList yix = ner.rzo();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.jdm();
    }

    public void aaa(SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom, double d, double d2) {
        if (d <= this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        sFSpecialEffectParticleAtom.setGlobalEndTime(d);
        sFSpecialEffectParticleAtom.setGlobalFadeStartTime(d2);
        this.yiw.add(sFSpecialEffectParticleAtom);
        this.MessageDelegator.aaa(sFSpecialEffectParticleAtom);
    }

    private void jdm() {
        this.jdn();
        this.jdo();
    }

    private void jdn() {
        if (this.yiw.isEmpty()) {
            return;
        }
        Iterator iterator = this.yiw.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)iterator.next();
            if (sFSpecialEffectParticleAtom.getGlobalEndTime() <= this.MessageDelegator.fcs().TotalTime) {
                iterator.remove();
                this.MessageDelegator.aoi(sFSpecialEffectParticleAtom.getGUID());
                continue;
            }
            if (!(sFSpecialEffectParticleAtom.getGlobalFadeStartTime() <= this.MessageDelegator.fcs().TotalTime)) continue;
            this.yix.add(sFSpecialEffectParticleAtom);
            iterator.remove();
        }
    }

    private void jdo() {
        if (this.yix.isEmpty()) {
            return;
        }
        Iterator iterator = this.yix.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)iterator.next();
            if (sFSpecialEffectParticleAtom.getGlobalEndTime() <= this.MessageDelegator.fcs().TotalTime) {
                iterator.remove();
                this.MessageDelegator.aoi(sFSpecialEffectParticleAtom.getGUID());
                continue;
            }
            double d = sFSpecialEffectParticleAtom.getGlobalEndTime() - sFSpecialEffectParticleAtom.getGlobalFadeStartTime();
            if (d == 0.0) continue;
            double d2 = this.MessageDelegator.fcs().TotalTime - sFSpecialEffectParticleAtom.getGlobalFadeStartTime();
            double d3 = d2 / d;
            if (d3 > 1.0) {
                d3 = 1.0;
            }
            if (d3 < 0.0) {
                d3 = 0.0;
            }
            sFSpecialEffectParticleAtom.getStartColor().aaa(sFSpecialEffectParticleAtom.getEndColor(), (float)d3);
            sFSpecialEffectParticleAtom.setStartColor(sFSpecialEffectParticleAtom.getStartColor());
        }
    }
}

