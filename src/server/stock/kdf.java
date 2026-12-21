// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;

public class kdf
extends esw
implements lct {
    private LinkedList kkF = kvs.cgD();
    private LinkedList kkG = kvs.cgD();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bXh();
    }

    public void a(SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom, double d2, double d3) {
        if (d2 <= this.MessageDelegator.yx().TotalTime) {
            return;
        }
        sFSpecialEffectParticleAtom.setGlobalEndTime(d2);
        sFSpecialEffectParticleAtom.setGlobalFadeStartTime(d3);
        this.kkF.add(sFSpecialEffectParticleAtom);
        this.MessageDelegator.a(sFSpecialEffectParticleAtom);
    }

    private void bXh() {
        this.bXi();
        this.bXj();
    }

    private void bXi() {
        if (this.kkF.isEmpty()) {
            return;
        }
        Iterator iterator = this.kkF.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)iterator.next();
            if (sFSpecialEffectParticleAtom.getGlobalEndTime() <= this.MessageDelegator.yx().TotalTime) {
                iterator.remove();
                this.MessageDelegator.bv(sFSpecialEffectParticleAtom.getGUID());
                continue;
            }
            if (!(sFSpecialEffectParticleAtom.getGlobalFadeStartTime() <= this.MessageDelegator.yx().TotalTime)) continue;
            this.kkG.add(sFSpecialEffectParticleAtom);
            iterator.remove();
        }
    }

    private void bXj() {
        if (this.kkG.isEmpty()) {
            return;
        }
        Iterator iterator = this.kkG.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)iterator.next();
            if (sFSpecialEffectParticleAtom.getGlobalEndTime() <= this.MessageDelegator.yx().TotalTime) {
                iterator.remove();
                this.MessageDelegator.bv(sFSpecialEffectParticleAtom.getGUID());
                continue;
            }
            double d2 = sFSpecialEffectParticleAtom.getGlobalEndTime() - sFSpecialEffectParticleAtom.getGlobalFadeStartTime();
            if (d2 == 0.0) continue;
            double d3 = this.MessageDelegator.yx().TotalTime - sFSpecialEffectParticleAtom.getGlobalFadeStartTime();
            double d4 = d3 / d2;
            if (d4 > 1.0) {
                d4 = 1.0;
            }
            if (d4 < 0.0) {
                d4 = 0.0;
            }
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(sFSpecialEffectParticleAtom.getStartColor(), sFSpecialEffectParticleAtom.getEndColor(), (float)d4);
            sFSpecialEffectParticleAtom.setStartColor(sFColorRGBA);
        }
    }
}

