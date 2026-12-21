// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class aqo
extends amu {
    private aiq aop;

    public aqo() {
        super(SFPersistenceWorkerType.UPDATE_TASK_INFORMATION);
    }

    public void aaa(aiq aiq2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateNoobProtectionTime", "setPSO: Can't set PSO while working");
            assert (false);
            return;
        }
        this.aop = aiq2;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.aop == null) {
            this.adx("PSO is null");
            return;
        }
        ana ana2 = new ana();
        Map map2 = this.aop.ayp().bwh();
        mck mck2 = new mck();
        for (Map.Entry object2 : map2.entrySet()) {
            String string = (String)object2.getKey();
            Map map3 = (Map)object2.getValue();
            String[] stringArray = new String[map3.size()];
            int[] nArray = new int[map3.size()];
            int n = 0;
            for (Map.Entry entry : map3.entrySet()) {
                stringArray[n] = (String)entry.getKey();
                nArray[n] = (Integer)entry.getValue();
                ++n;
            }
            mck2.aaa(string, stringArray, nArray);
        }
        mck2.qsn();
        this.aaa("character_use_skills", mck2, this.aop.getGUID());
        Map map4 = this.aop.ayp().bwg();
        Set set2 = this.aop.ayp().bwi();
        ana2.aaa(set2, map4, this.aop.getGUID());
        this.adx(null);
    }
}

