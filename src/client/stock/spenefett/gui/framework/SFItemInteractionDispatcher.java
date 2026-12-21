// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionEvent;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionType;
import spenefett.util.SFGamelogicInfo;

public class SFItemInteractionDispatcher
implements jzz {
    private Map axmq = ner.rzk();
    private Map axmr = ner.rzk();
    private Map axms = ner.rzk();
    private List axmt = ner.rzj();

    @Override
    public void aaa(boolean bl, int n, SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType, kaa kaa2, SFItemInteractionDispatcher$InteractionEvent[] sFItemInteractionDispatcher$InteractionEventArray) {
        if (kaa2 == null) {
            return;
        }
        if (bl) {
            this.axmq.put(new nhz(n, (Object)sFItemInteractionDispatcher$InteractionType), new kbz(this, kaa2, sFItemInteractionDispatcher$InteractionEventArray));
            this.axmt.add(n);
        } else {
            this.axmq.remove(new nhz(n, (Object)sFItemInteractionDispatcher$InteractionType));
            this.axmt.remove(n);
        }
    }

    @Override
    public boolean aac(fps fps2) {
        int n = fps2.ahxp;
        SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType = fps2.ahxq;
        kbz kbz2 = this.aaa(n, sFItemInteractionDispatcher$InteractionType);
        if (kbz2 == null) {
            return false;
        }
        boolean bl = kbz2.axmv.aaa(this, fps2);
        if (!bl) {
            return false;
        }
        if (!sFItemInteractionDispatcher$InteractionType.AllowsConcurrent) {
            if (sFItemInteractionDispatcher$InteractionType.IsAwaitingEvents) {
                if (this.axmr.containsKey((Object)sFItemInteractionDispatcher$InteractionType)) {
                    ((kbz)this.axmr.get((Object)((Object)sFItemInteractionDispatcher$InteractionType))).axmv.oji();
                }
                this.axmr.put(sFItemInteractionDispatcher$InteractionType, kbz2);
            }
        } else if (sFItemInteractionDispatcher$InteractionType.IsAwaitingEvents) {
            ArrayList arrayList = (ArrayList)this.axms.get((Object)sFItemInteractionDispatcher$InteractionType);
            if (arrayList != null) {
                if (!arrayList.contains(kbz2)) {
                    arrayList.add(kbz2);
                }
            } else {
                arrayList = ner.rzj();
                arrayList.add(kbz2);
                this.axms.put(sFItemInteractionDispatcher$InteractionType, arrayList);
            }
        }
        return bl;
    }

    @Override
    public boolean aaa(SFItemInteractionDispatcher$InteractionEvent sFItemInteractionDispatcher$InteractionEvent, Object[] objectArray) {
        boolean bl = false;
        for (SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType : SFItemInteractionDispatcher$InteractionType.ListOfValue) {
            Object object;
            if (!sFItemInteractionDispatcher$InteractionType.IsAwaitingEvents) continue;
            kbz kbz2 = (kbz)this.axmr.get((Object)sFItemInteractionDispatcher$InteractionType);
            if (kbz2 != null) {
                for (SFItemInteractionDispatcher$InteractionEvent[] sFItemInteractionDispatcher$InteractionEventArray2 : object = kbz2.axmw) {
                    if (sFItemInteractionDispatcher$InteractionEventArray2 != sFItemInteractionDispatcher$InteractionEvent) continue;
                    if (!kbz2.axmv.aaa(sFItemInteractionDispatcher$InteractionType, sFItemInteractionDispatcher$InteractionEvent, objectArray)) break;
                    bl = true;
                    break;
                }
            }
            if ((object = (ArrayList)this.axms.get((Object)sFItemInteractionDispatcher$InteractionType)) == null) continue;
            Iterator iterator = ((ArrayList)object).iterator();
            block2: while (iterator.hasNext()) {
                SFItemInteractionDispatcher$InteractionEvent[] sFItemInteractionDispatcher$InteractionEventArray;
                SFItemInteractionDispatcher$InteractionEvent[] sFItemInteractionDispatcher$InteractionEventArray2;
                kbz kbz3 = (kbz)iterator.next();
                if (kbz3 == null) continue;
                sFItemInteractionDispatcher$InteractionEventArray2 = sFItemInteractionDispatcher$InteractionEventArray = kbz3.axmw;
                int n = sFItemInteractionDispatcher$InteractionEventArray2.length;
                for (int i = 0; i < n; ++i) {
                    SFItemInteractionDispatcher$InteractionEvent sFItemInteractionDispatcher$InteractionEvent2 = sFItemInteractionDispatcher$InteractionEventArray2[i];
                    if (sFItemInteractionDispatcher$InteractionEvent2 != sFItemInteractionDispatcher$InteractionEvent) continue;
                    if (!kbz3.axmv.aaa(sFItemInteractionDispatcher$InteractionType, sFItemInteractionDispatcher$InteractionEvent, objectArray)) continue block2;
                    bl = true;
                    continue block2;
                }
            }
        }
        return bl;
    }

    @Override
    public void aaa(SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType, kaa kaa2) {
        if (!sFItemInteractionDispatcher$InteractionType.IsAwaitingEvents) {
            return;
        }
        if (sFItemInteractionDispatcher$InteractionType.AllowsConcurrent) {
            ArrayList arrayList = (ArrayList)this.axms.get((Object)sFItemInteractionDispatcher$InteractionType);
            if (arrayList != null) {
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    kbz kbz2 = (kbz)iterator.next();
                    if (kbz2.axmv != kaa2) continue;
                    iterator.remove();
                }
            }
        } else {
            kbz kbz3 = (kbz)this.axmr.get((Object)sFItemInteractionDispatcher$InteractionType);
            if (kbz3.axmv != kaa2) {
                return;
            }
            this.axmr.remove((Object)sFItemInteractionDispatcher$InteractionType);
        }
    }

    public void pbc() {
        for (SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType : SFItemInteractionDispatcher$InteractionType.ListOfValue) {
            List list;
            kbz kbz2 = (kbz)this.axmr.get((Object)sFItemInteractionDispatcher$InteractionType);
            if (kbz2 != null && kbz2.axmv != null) {
                kbz2.axmv.oji();
            }
            if ((list = (List)this.axms.get((Object)sFItemInteractionDispatcher$InteractionType)) == null) continue;
            for (kbz kbz3 : list) {
                if (kbz3.axmv == null) continue;
                kbz3.axmv.oji();
            }
        }
        this.axmr.clear();
        this.axms.clear();
    }

    private kbz aaa(int n, SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType) {
        Iterator iterator = this.axmt.iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return (kbz)this.axmq.get(new nhz(n2, (Object)sFItemInteractionDispatcher$InteractionType));
        }
        return null;
    }
}

