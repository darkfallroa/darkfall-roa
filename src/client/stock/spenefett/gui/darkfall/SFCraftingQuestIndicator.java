// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gui.darkfall.SFCraftingQuestIndicator$Indicators;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentPaperdollTab$QuestTrimTarget;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class SFCraftingQuestIndicator {
    public static final int cqzy = 6;
    public final SFGuiDarkfall amkp;
    public boolean ckea;
    public boolean afns;
    private int cqzz = -1;
    private int craa = -1;
    private int crab = -1;
    private int crac = -1;
    public final ndk crad = new rtb(this);
    private final ndk crae = new rtc(this);

    public SFCraftingQuestIndicator(SFGuiDarkfall sFGuiDarkfall) {
        this.amkp = sFGuiDarkfall;
    }

    public void bal(boolean bl) {
        if (this.afns == bl) {
            return;
        }
        this.afns = bl;
        if (bl) {
            this.amkp.axkj.aag(this.crad);
            return;
        }
        if (this.ckea) {
            SFGuiManagerDarkfall sFGuiManagerDarkfall = this.amkp.mfz();
            if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aogb != null) {
                sFGuiManagerDarkfall.aogb.vze().aaa(false, this.crae);
            }
            if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.aumq != null) {
                sFGuiManagerDarkfall.aofz.aumq.mma().aaa(false, this.crae);
            }
            if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aofz != null) {
                sFGuiManagerDarkfall.aofz.odz().aaa(false, this.crae);
            }
            this.ckea = false;
        }
        this.amkp.xub();
        this.amkp.abu(null);
        this.amkp.abv(null);
        this.amkp.aaa(SFComponentPaperdollTab$QuestTrimTarget.LOOT_BAG, false);
        this.amkp.bxz(false);
        this.amkp.flc(-1);
        this.amkp.bya(false);
    }

    public void imx() {
        rtd rtd2 = this.xrv();
        this.amkp.abt(rtd2.crai);
        this.amkp.aaa(SFComponentPaperdollTab$QuestTrimTarget.LOOT_BAG, rtd2.craj);
        this.amkp.bxz(rtd2.crak);
        this.amkp.flc(rtd2.HotbarSlot > 0 ? rtd2.HotbarSlot - 1 : (rtd2.cral ? 6 : -1));
        this.amkp.abu(rtd2.cram ? SFCraftingQuestIndicator.fks(rtd2.cmcu) : null);
        this.cqzz = rtd2.cran ? rtd2.crao : -1;
        this.craa = rtd2.cran ? rtd2.crap : -1;
        this.amkp.bya(rtd2.cran);
        this.amkp.abv(rtd2.craq);
    }

    public static boolean aaa(int n, Set set2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        if (set2 == null || set2.isEmpty() || sFListItemTree == null || n <= 0) {
            return false;
        }
        for (Integer n2 : set2) {
            if (n2 == null || !sFListItemTree.adz(n2, n)) continue;
            return true;
        }
        return false;
    }

    public static Set fks(int n) {
        Set set2 = ner.rzl();
        if (n <= 0) {
            return set2;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        set2.add(n);
        if (sFListItemTree == null) {
            return set2;
        }
        int n2 = sFListItemTree.dxi(n);
        while (n2 > 0 && set2.add(n2)) {
            n2 = sFListItemTree.dxi(n2);
        }
        return set2;
    }

    private static boolean fkt(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        return sFListItemTree != null && n > 0 && sFListItemTree.dxj(n) != null;
    }

    private boolean apt(int n, int n2) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.amkp.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogg == null) {
            return false;
        }
        return sFGuiManagerDarkfall.aogg.arx(n2 - 1, n);
    }

    public void aaa(SFCraftingQuestIndicator$Indicators sFCraftingQuestIndicator$Indicators) {
        switch (sFCraftingQuestIndicator$Indicators.ordinal()) {
            case 0: {
                this.amkp.xub();
                break;
            }
            case 1: {
                this.amkp.aaa(SFComponentPaperdollTab$QuestTrimTarget.LOOT_BAG, false);
                break;
            }
            case 2: {
                this.amkp.bxz(false);
                break;
            }
            case 3: {
                this.amkp.flc(-1);
                this.amkp.abu(null);
                break;
            }
            case 4: {
                this.crab = this.cqzz;
                this.crac = this.craa;
                this.amkp.bya(false);
            }
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.amkp.mfz();
        if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aogb != null) {
            sFGuiManagerDarkfall.aogb.vza();
        }
    }

    public static boolean fku(int n) {
        if (n <= 0) {
            return false;
        }
        int[] nArray = dhc.ioe();
        for (int i = 0; i < nArray.length; ++i) {
            if (!SFCraftingQuestIndicator.apv(nArray[i], n)) continue;
            return true;
        }
        return false;
    }

    public static Set aac(int n, Set set2) {
        Set set3 = ner.rzl();
        if (set2 == null) {
            return set3;
        }
        int n2 = dhc.bwg(n);
        for (Integer n3 : set2) {
            if (!SFCraftingQuestIndicator.apv(n, n3) && !SFCraftingQuestIndicator.apv(n2, n3)) continue;
            set3.add(n3);
        }
        return set3;
    }

    public static Set aad(int n, Set set2) {
        Set set3 = ner.rzl();
        if (set2 == null) {
            return set3;
        }
        for (Integer n2 : set2) {
            if (!SFCraftingQuestIndicator.apv(n, n2)) continue;
            set3.add(n2);
        }
        return set3;
    }

    public static Set apu(int n, int n2) {
        Set set2 = ner.rzl();
        if (n2 <= 0 || !dhc.eqr(n)) {
            return set2;
        }
        Map map2 = dhc.bwe(n);
        if (map2 == null) {
            return set2;
        }
        if (map2.containsKey(n2)) {
            set2.add(n2);
            return set2;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return set2;
        }
        for (Integer n3 : map2.keySet()) {
            if (n3 == null || !sFListItemTree.adz(n3, n2)) continue;
            set2.add(n3);
        }
        return set2;
    }

    public static boolean aac(Set set2, int n) {
        if (set2 == null || n <= 0) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return set2.contains(n);
        }
        for (Integer n2 : set2) {
            if (n2 == null || !sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public static Set abr(Set set2) {
        Set set3 = ner.rzl();
        if (set2 == null) {
            return set3;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Integer n : set2) {
            set3.add(n);
            if (sFListItemTree == null) continue;
            int n2 = sFListItemTree.dxi(n);
            while (n2 > 0 && set3.add(n2)) {
                n2 = sFListItemTree.dxi(n2);
            }
        }
        return set3;
    }

    public void xru() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.amkp.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null) {
            return;
        }
        this.ckea = true;
        sFGuiManagerDarkfall.aogb.vze().aaa(true, this.crae);
        if (sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.aumq != null) {
            sFGuiManagerDarkfall.aofz.aumq.mma().aaa(true, this.crae);
        }
        if (sFGuiManagerDarkfall.aofz != null) {
            sFGuiManagerDarkfall.aofz.odz().aaa(true, this.crae);
        }
        sFGuiManagerDarkfall.aogb.vza();
        this.imx();
    }

    private rtd xrv() {
        rtd rtd2 = new rtd();
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.amkp.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null) {
            return rtd2;
        }
        are[] areArray = sFGuiManagerDarkfall.aogb.vzd();
        if (areArray == null) {
            return rtd2;
        }
        for (int i = 0; i < areArray.length; ++i) {
            are are2 = areArray[i];
            if (are2 == null || are2.gcx == null || !are2.gcw || are2.gcz || are2.gda >= 100.0f || !SFCraftingQuestIndicator.aab(are2)) continue;
            if (are2.HotbarSlot > 0 && are2.cmcu > 0 && !this.apt(are2.cmcu, are2.HotbarSlot)) {
                rtd2.HotbarSlot = are2.HotbarSlot;
                rtd2.cmcu = are2.cmcu;
                rtd2.cram = SFCraftingQuestIndicator.fkt(are2.cmcu);
            }
            if (SFSkillConstants.vxt > 0 && are2.SkillType == SFSkillConstants.vxt && (are2.gcr != this.crab || are2.gcv != this.crac)) {
                rtd2.cran = true;
                rtd2.crao = are2.gcr;
                rtd2.crap = are2.gcv;
            }
            if (are2.SkillType > 0 && SFCraftingQuestIndicator.aaa(sFGuiManagerDarkfall, are2)) {
                rtd2.craq.add(are2.SkillType);
            }
            for (int j = 0; j < are2.gcx.length; ++j) {
                if (SFCraftingQuestIndicator.aab(are2, j)) continue;
                int n = are2.gcx[j];
                if (SFCraftingQuestIndicator.fkv(n)) {
                    rtd2.cral = true;
                    continue;
                }
                if (SFCraftingQuestIndicator.fkw(n)) continue;
                if (SFCraftingQuestIndicator.fkx(n)) {
                    if (SFCraftingQuestIndicator.aaw(sFGuiManagerDarkfall)) {
                        rtd2.crak = true;
                        continue;
                    }
                    rtd2.craj = true;
                    continue;
                }
                if (!are2.cmct || !SFCraftingQuestIndicator.fku(n)) continue;
                rtd2.crai.add(n);
            }
        }
        return rtd2;
    }

    private static boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, are are2) {
        Map map2;
        if (are2.gcx.length != 1 || are2.gcx[0] != SFResourceConstants.ucs) {
            return false;
        }
        if (!dho.byn(are2.SkillType)) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        Map map3 = map2 = sFGuiManagerDarkfall.aofz == null ? null : sFGuiManagerDarkfall.aofz.oet();
        if (sFListItemTree == null || map2 == null) {
            return false;
        }
        for (SFSkillExtension sFSkillExtension : map2.values()) {
            if (sFSkillExtension == null || sFSkillExtension.xqw == null || sFSkillExtension.xqw.length <= 0 || !sFListItemTree.adz(sFSkillExtension.xqv, are2.SkillType)) continue;
            return false;
        }
        return true;
    }

    private static boolean fkv(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return sFListItemTree != null && n > 0 && SFResourceConstants.uli > 0 && sFListItemTree.adz(n, SFResourceConstants.uli);
    }

    private static boolean fkw(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null || n <= 0 || SFResourceConstants.uks <= 0 || !sFListItemTree.adz(n, SFResourceConstants.uks)) {
            return false;
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        return ngx2 != null && sFListItemTree.aae(ngx2);
    }

    private static boolean fkx(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree == null || n <= 0 ? null : sFListItemTree.dxj(n);
        return ngx2 instanceof njb && ((njb)ngx2).fnn() == SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG;
    }

    private static boolean aaw(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.whb() != null;
    }

    private static boolean aab(are are2, int n) {
        cbk[] cbkArray = are2.gdb;
        if (cbkArray == null || are2.gcy == null || cbkArray.length != are2.gcy.length) {
            return false;
        }
        if (n < 0 || n >= cbkArray.length || cbkArray[n] == null) {
            return false;
        }
        nlg nlg2 = cbkArray[n].fjk();
        if (!(nlg2 instanceof nmd)) {
            return false;
        }
        nlg[] nlgArray = ((nmd)nlg2).ysd();
        if (nlgArray == null || nlgArray.length < 2) {
            return false;
        }
        if (!(nlgArray[0] instanceof nlr) || !(nlgArray[1] instanceof nlr)) {
            return false;
        }
        int n2 = ((nlr)nlgArray[0]).ysa();
        int n3 = ((nlr)nlgArray[1]).ysa();
        return n3 > 0 && n2 >= n3;
    }

    private static boolean aab(are are2) {
        return SFDarkfallConstants.ayl(SFCraftingQuestIndicator.coa(are2.aah));
    }

    private static String coa(String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        String string2 = string.trim();
        Map map2 = SFGamelogicInfo.sdw();
        if (map2 == null) {
            return string2;
        }
        if (string2.equalsIgnoreCase((String)map2.get("ff32"))) {
            return "ff32";
        }
        for (Map.Entry entry : map2.entrySet()) {
            if (!string2.equalsIgnoreCase((String)entry.getValue())) continue;
            return (String)entry.getKey();
        }
        return string2;
    }

    private static boolean apv(int n, int n2) {
        if (n2 <= 0 || !dhc.eqr(n)) {
            return false;
        }
        Map map2 = dhc.bwe(n);
        if (map2 == null) {
            return false;
        }
        if (map2.containsKey(n2)) {
            return true;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return false;
        }
        for (Integer n3 : map2.keySet()) {
            if (n3 == null || !sFListItemTree.adz(n3, n2)) continue;
            return true;
        }
        return false;
    }
}

