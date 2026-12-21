// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFSpecialEffectAtomGarbageCollector
extends cgf
implements cgj {
    private int NumberOfAtomsPostPhoned = 0;
    private LinkedList EffectList = ner.rzo();
    private static final long POSTPONE_DEADLINE_MS = 10000L;
    private int NextSizeReport = 256;
    private int NumberOfAtomsTimedOut = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.EffectList.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = this.EffectList.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAtom sFSpecialEffectAtom = (SFSpecialEffectAtom)iterator.next();
            if (!sFSpecialEffectAtom.canAtomBeRemoved() && sFSpecialEffectAtom.getPostponedAtMs() != 0L && l - sFSpecialEffectAtom.getPostponedAtMs() >= 10000L) {
                this.removeEffect(sFSpecialEffectAtom.getGUID());
                iterator.remove();
                ++this.NumberOfAtomsTimedOut;
                if (this.NumberOfAtomsTimedOut != 1) continue;
                nhv.aav(4, "SFSpecialEffectAtomGarbageCollector", "Atom-GC deadline is ACTIVE: first timeout after " + (l - sFSpecialEffectAtom.getPostponedAtMs()) + " ms, backlog now " + (this.EffectList.size() - 1) + ", postponed so far " + this.NumberOfAtomsPostPhoned + ". Atoms whose resource response never arrived are being dropped instead of being rescanned every tick.");
                continue;
            }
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
        sFSpecialEffectAtom.setPostponedAtMs(System.currentTimeMillis());
        this.EffectList.add(sFSpecialEffectAtom);
        ++this.NumberOfAtomsPostPhoned;
        if (this.EffectList.size() >= this.NextSizeReport) {
            nhv.aav(4, "SFSpecialEffectAtomGarbageCollector", "Postponed-atom backlog is " + this.EffectList.size() + " (postponed " + this.NumberOfAtomsPostPhoned + ", timed out " + this.NumberOfAtomsTimedOut + "). This list is walked every tick.");
            this.NextSizeReport *= 2;
        }
    }

    private void removeEffect(SFGUID sFGUID) {
        Object object;
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.aoi(sFGUID);
            return;
        }
        if (this.GUID.getNodeID() >= 1024 && (object = this.MessageDelegator.kbw().kbs().beo(sFGUID.getOSGUID())) != null) {
            ((dxg)object).aoi(sFGUID);
            return;
        }
        nfz.bmy(sFGUID);
        object = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        ((gdg)object).cqn(gdg.aiuy);
        this.MessageDelegator.abd((SFMessageBase)object);
    }
}

