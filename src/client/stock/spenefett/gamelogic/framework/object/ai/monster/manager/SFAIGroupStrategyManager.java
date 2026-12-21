// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Set;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIGroupStrategyManager$StrategyType;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFAIGroupStrategyManager {
    private static final float cdxi = SFAIConstants.cdyu;
    private final SFAISpawnpoint cdxj;
    private final Set cdxk = ner.rzl();
    private final Set cdxl = ner.rzl();
    private final Set cdxm = ner.rzl();
    private final Set cdxn = ner.rzl();
    private final Set cdxo = ner.rzl();
    private double cdxp;

    public SFAIGroupStrategyManager(SFAISpawnpoint sFAISpawnpoint) {
        this.cdxj = sFAISpawnpoint;
    }

    public static SFAIGroupStrategyManager$StrategyType aku(int n, int n2) {
        if (n2 > 0 && n > n2) {
            return SFAIGroupStrategyManager$StrategyType.PATROL;
        }
        return SFAIGroupStrategyManager$StrategyType.GUARD;
    }

    public void aab(SFAIMonster sFAIMonster) {
        if (sFAIMonster == null) {
            return;
        }
        this.cdxk.add(sFAIMonster);
        boolean bl = false;
        if (sFAIMonster.csj()) {
            this.cdxl.add(sFAIMonster);
            bl = true;
        }
        if (sFAIMonster.csl()) {
            this.cdxm.add(sFAIMonster);
            bl = true;
        }
        if (SFAIGroupStrategyManager.aad(sFAIMonster)) {
            this.cdxn.add(sFAIMonster);
            bl = true;
        }
        if (SFAIGroupStrategyManager.aae(sFAIMonster)) {
            this.cdxo.add(sFAIMonster);
            bl = true;
        }
        if (!bl) {
            this.cdxl.add(sFAIMonster);
        }
    }

    public void aac(SFAIMonster sFAIMonster) {
        if (sFAIMonster == null) {
            return;
        }
        this.cdxk.remove(sFAIMonster);
        this.cdxl.remove(sFAIMonster);
        this.cdxm.remove(sFAIMonster);
        this.cdxn.remove(sFAIMonster);
        this.cdxo.remove(sFAIMonster);
    }

    public void akw(double d) {
        Object object;
        SFAIMonster sFAIMonster3;
        if (!SFAIConstants.cdyx) {
            return;
        }
        if (d < this.cdxp) {
            return;
        }
        float f = (SFAIConstants.dkw() - 0.5f) * 2.0f;
        this.cdxp = d + (double)SFAIConstants.cdyz + (double)f;
        if (this.cdxj == null) {
            return;
        }
        if (this.cdxk.isEmpty()) {
            return;
        }
        Set set2 = ner.rzl();
        SFAIMonster sFAIMonster2 = null;
        float f2 = Float.MAX_VALUE;
        for (SFAIMonster sFAIMonster3 : this.cdxk) {
            float f3;
            SFAIMonsterTarget sFAIMonsterTarget;
            if (sFAIMonster3 == null || !sFAIMonster3.cub() || (object = sFAIMonster3.cte()) == null || (sFAIMonsterTarget = object.cxu()) == null) continue;
            if (sFAIMonsterTarget.cwn() != null) {
                set2.add(sFAIMonsterTarget.cwn());
            }
            SFVector3 sFVector3 = sFAIMonster3.getPosition();
            SFVector3 sFVector32 = sFAIMonster3.ctd();
            if (sFVector3 == null || sFVector32 == null || !((f3 = SFVector3.distance(sFVector3, sFVector32)) < f2)) continue;
            f2 = f3;
            sFAIMonster2 = sFAIMonster3;
        }
        int n = set2.size();
        sFAIMonster3 = sFAIMonster2 != null ? sFAIMonster2.cte().cxu() : null;
        object = SFAIGroupStrategyManager.aku(this.cdxk.size(), n);
        if (object == SFAIGroupStrategyManager$StrategyType.PATROL && sFAIMonster3 != null) {
            this.aaa((SFAIMonsterTarget)((Object)sFAIMonster3), d);
        } else {
            this.utj();
        }
    }

    private static boolean aad(SFAIMonster sFAIMonster) {
        if (sFAIMonster.csg()) {
            return true;
        }
        if (sFAIMonster.csi()) {
            return true;
        }
        if (sFAIMonster.csh()) {
            return true;
        }
        return sFAIMonster.csa();
    }

    private static boolean aae(SFAIMonster sFAIMonster) {
        if (sFAIMonster.cse()) {
            return true;
        }
        if (sFAIMonster.csf()) {
            return true;
        }
        if (sFAIMonster.csb()) {
            return true;
        }
        return sFAIMonster.csc();
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, double d) {
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        if (sFVector3 == null) {
            return;
        }
        SFGUID sFGUID = sFAIMonsterTarget.cwn();
        int n = 0;
        for (SFAIMonster sFAIMonster : this.cdxk) {
            Object object;
            SFVector3 sFVector32;
            if (n >= SFAIConstants.cdzb) break;
            if (sFAIMonster == null || sFAIMonster.cub() || (sFVector32 = sFAIMonster.getPosition()) == null || SFVector3.distance(sFVector32, sFVector3) > SFAIConstants.cdzc) continue;
            SFAILocalTargetManagerComplex sFAILocalTargetManagerComplex = sFAIMonster.ctf();
            if (SFAIConstants.cdyo && sFAILocalTargetManagerComplex != null && sFGUID != null && (object = sFAILocalTargetManagerComplex.utl()) != null) {
                ((qdo)object).aaa(sFGUID, sFAIMonsterTarget, SFAIConstants.cdza, d);
                ++n;
                continue;
            }
            object = sFAIMonster.cte();
            if (object == null) continue;
            ((bda)object).aam(sFAIMonsterTarget);
            ++n;
        }
    }

    private void utj() {
        for (SFAIMonster sFAIMonster : this.cdxk) {
            if (sFAIMonster == null || sFAIMonster.cub()) continue;
            SFVector3 sFVector3 = sFAIMonster.getPosition();
            SFVector3 sFVector32 = sFAIMonster.ctd();
            if (sFVector3 == null || sFVector32 == null || !(SFVector3.distance(sFVector3, sFVector32) > cdxi)) continue;
            sFAIMonster.aab(sFVector32, false);
        }
    }
}

