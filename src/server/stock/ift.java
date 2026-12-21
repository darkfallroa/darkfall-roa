// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.util.SFGUID;

public class ift
extends kss {
    private Map iOl = kvs.cgz();
    private boolean iOm = false;
    private SFGUID iOn = null;
    private boolean ChainQuest = false;

    @Override
    public int IF() {
        return SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal();
    }

    public Map bCH() {
        return this.iOl;
    }

    public void b(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            if (!hsj.bvJ().contains(string)) {
                // empty if block
            }
            int n2 = hsj.bvJ().getType(string);
            this.iOl.put(n2, 0);
        }
    }

    public void uE(int n2) {
        Iterator iterator = this.iOl.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            Integer n4 = (Integer)this.iOl.get(n3);
            n4 = n4 + 1;
            this.iOl.put(n3, n4);
            return;
        }
    }

    public int getScore() {
        assert (this.iOl != null && this.iOl.size() == 1);
        Iterator iterator = this.iOl.keySet().iterator();
        if (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            return this.BU(n2);
        }
        return 0;
    }

    public int bCI() {
        assert (this.iOl != null && this.iOl.size() == 1);
        return (Integer)this.iOl.keySet().iterator().next();
    }

    public boolean BT(int n2) {
        if (this.iOl.isEmpty()) {
            return false;
        }
        Iterator iterator = this.iOl.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return true;
        }
        return false;
    }

    public int BU(int n2) {
        if (this.iOl.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.iOl.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return (Integer)this.iOl.get(n3);
        }
        return -1;
    }

    public int BV(int n2) {
        if (this.iOl.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.iOl.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return n3;
        }
        return -1;
    }

    public boolean bCJ() {
        return this.iOm;
    }

    public void lS(boolean bl2) {
        this.iOm = bl2;
    }

    @Override
    public SFGUID bCK() {
        return this.iOn;
    }

    @Override
    public void jT(SFGUID sFGUID) {
        this.iOn = sFGUID;
    }

    public SFGUID bCL() {
        return this.iOn;
    }

    public boolean isChainQuest() {
        return this.ChainQuest;
    }

    public void setChainQuest(boolean bl2) {
        this.ChainQuest = bl2;
    }
}

