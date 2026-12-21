// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFSpecialEffectAtomGarbageCollector
extends esw
implements lct {
    private int NumberOfAtomsPostPhoned = 0;
    private LinkedList EffectList = kvs.cgD();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.EffectList.isEmpty()) {
            return;
        }
        Iterator iterator = this.EffectList.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAtom sFSpecialEffectAtom = (SFSpecialEffectAtom)iterator.next();
            if (!sFSpecialEffectAtom.canAtomBeRemoved()) continue;
            this.removeEffect(sFSpecialEffectAtom.getGUID());
            iterator.remove();
        }
    }

    public void setAtomScheduledForRemoval(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom == null) {
            return;
        }
        if (sFSpecialEffectAtom.canAtomBeRemoved()) {
            this.removeEffect(sFSpecialEffectAtom.getGUID());
            return;
        }
        this.EffectList.add(sFSpecialEffectAtom);
        ++this.NumberOfAtomsPostPhoned;
    }

    private void removeEffect(SFGUID sFGUID) {
        if (sFGUID.getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.bv(sFGUID);
            return;
        }
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        aon2.eE(aon.aMk);
        this.MessageDelegator.w(aon2);
    }
}

