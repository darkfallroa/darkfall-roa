// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cai
extends caj {
    private Map nxj = ner.rzk();
    private boolean nxk = false;
    private SFGUID nxl = null;

    @Override
    public int fhk() {
        return SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal();
    }

    public Map fhs() {
        return this.nxj;
    }

    public void aad(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            if (!SFGamelogicInfo.sby().aje(string)) {
                // empty if block
            }
            int n = SFGamelogicInfo.sby().arm(string);
            this.nxj.put(n, 0);
        }
    }

    public void bad(int n) {
        Iterator iterator = this.nxj.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            Integer n3 = (Integer)this.nxj.get(n2);
            n3 = n3 + 1;
            this.nxj.put(n2, n3);
            return;
        }
    }

    public int getScore() {
        assert (this.nxj != null && this.nxj.size() == 1);
        Iterator iterator = this.nxj.keySet().iterator();
        if (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            return this.baf(n);
        }
        return 0;
    }

    public int fht() {
        assert (this.nxj != null && this.nxj.size() == 1);
        return (Integer)this.nxj.keySet().iterator().next();
    }

    public boolean bae(int n) {
        if (this.nxj.isEmpty()) {
            return false;
        }
        Iterator iterator = this.nxj.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public int baf(int n) {
        if (this.nxj.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.nxj.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return (Integer)this.nxj.get(n2);
        }
        return -1;
    }

    public int bag(int n) {
        if (this.nxj.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.nxj.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return n2;
        }
        return -1;
    }

    public boolean fhu() {
        return this.nxk;
    }

    public void akc(boolean bl) {
        this.nxk = bl;
    }

    @Override
    public SFGUID fhv() {
        return this.nxl;
    }

    @Override
    public void aqq(SFGUID sFGUID) {
        this.nxl = sFGUID;
    }

    public SFGUID fhw() {
        return this.nxl;
    }
}

