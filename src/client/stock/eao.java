// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class eao
extends cgf {
    private final eap aawd;
    private final ConcurrentHashMap aawe = new ConcurrentHashMap();

    public eao(eap eap2) {
        this.aawd = eap2;
    }

    public void aaa(cck cck2) {
        SFGUID sFGUID = cck2.fkz();
        this.aawe.put(sFGUID, cck2);
    }

    public void bfm(SFGUID sFGUID) {
        this.aawe.remove(sFGUID);
    }

    public boolean acq(SFGUID sFGUID, int n) {
        for (Map.Entry entry : this.aawe.entrySet()) {
            SFGUID sFGUID2 = (SFGUID)entry.getKey();
            Integer n2 = ((cck)entry.getValue()).fkq();
            if (!sFGUID2.equals(sFGUID) || n2 != n) continue;
            return true;
        }
        return false;
    }

    public int aab(cck cck2) {
        int n = cck2.fla();
        SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(n);
        int n2 = sFSimpleTaskDefinition.getStageCount();
        if (cck2.flb() >= n2) {
            this.aawe.remove(cck2.fkz());
            return -1;
        }
        cck2.dgh();
        return cck2.flb();
    }

    public Map kij() {
        return this.aawe;
    }
}

