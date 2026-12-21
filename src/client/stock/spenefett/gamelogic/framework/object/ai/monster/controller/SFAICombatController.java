// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.util.SFGUID;

public class SFAICombatController {
    private static final String ijl = "antitank";
    private static final String ijm = "disabling";
    private static final String ijn = "alt special";

    public static void aaa(SFAIInventoryManager sFAIInventoryManager, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo, boolean bl) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return;
        }
        if (sFAIInventoryManager == null) {
            return;
        }
        if (sFAICombatController$SFAIAttackInfo.ikc != null && sFAIInventoryManager.ajh(sFAICombatController$SFAIAttackInfo.ikc)) {
            sFAIInventoryManager.aaa(sFAICombatController$SFAIAttackInfo.ikc, SFAIInventoryManager$SFAIInventoryRequestType.ATTACH);
        }
        SFGUID sFGUID = sFAICombatController$SFAIAttackInfo.ijv;
        if (bl) {
            sFGUID = sFAICombatController$SFAIAttackInfo.ijw;
        }
        if (sFGUID != null && sFAIInventoryManager.ajh(sFGUID)) {
            sFAIInventoryManager.aaa(sFGUID, SFAIInventoryManager$SFAIInventoryRequestType.ATTACH);
        }
    }

    public static boolean aac(SFActiveSkill sFActiveSkill) {
        if (sFActiveSkill == null) {
            return false;
        }
        return sFActiveSkill.ilr() != SFActiveSkill$SkillStates.IDLE;
    }

    public static boolean aad(SFActiveSkill sFActiveSkill) {
        if (sFActiveSkill == null) {
            return false;
        }
        if (sFActiveSkill.ilr() == SFActiveSkill$SkillStates.IDLE) {
            return false;
        }
        return sFActiveSkill.ilr() != SFActiveSkill$SkillStates.CHARGING;
    }

    public static boolean aaa(bfx bfx2, SFGUID sFGUID, SFActiveSkill sFActiveSkill, ekm ekm2, SFGUID sFGUID2) {
        if (sFActiveSkill == null) {
            return false;
        }
        switch (sFActiveSkill.ilr()) {
            case IDLE: {
                return SFAICombatController.aab(bfx2, sFGUID, sFActiveSkill, ekm2, sFGUID2);
            }
            case AWAITING_STOP_MESSAGE: 
            case CHARGING: {
                dne dne2 = (dne)sFActiveSkill.ima();
                if (dne2.xqn || !(sFActiveSkill.imf() >= dne2.xql)) break;
                SFAICombatController.aac(bfx2, sFGUID, sFActiveSkill, ekm2, sFGUID2);
                break;
            }
        }
        return false;
    }

    public static boolean aab(bfx bfx2, SFGUID sFGUID, SFActiveSkill sFActiveSkill, ekm ekm2, SFGUID sFGUID2) {
        if (sFActiveSkill == null) {
            return false;
        }
        if (!bfx2.ass(sFActiveSkill.aod())) {
            return false;
        }
        if (bfx2.asv(sFActiveSkill.aod())) {
            return false;
        }
        grh grh2 = (grh)ekm2.aap(4617, sFGUID2, sFGUID);
        grh2.SkillType = sFActiveSkill.aod();
        ekm2.abd(grh2);
        return true;
    }

    public static boolean aac(bfx bfx2, SFGUID sFGUID, SFActiveSkill sFActiveSkill, ekm ekm2, SFGUID sFGUID2) {
        if (sFActiveSkill == null) {
            return false;
        }
        if (!bfx2.ast(sFActiveSkill.aod())) {
            return false;
        }
        grj grj2 = (grj)ekm2.aap(4618, sFGUID2, sFGUID);
        grj2.SkillType = sFActiveSkill.aod();
        ekm2.abd(grj2);
        return true;
    }

    public static boolean aac(SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return false;
        }
        if (!sFAICombatController$SFAIAttackInfo.ijs.isEnabled()) {
            return false;
        }
        if (sFAICombatController$SFAIAttackInfo.ijx != null) {
            for (int i = 0; i < sFAICombatController$SFAIAttackInfo.ijx.length; ++i) {
                if (sFAICombatController$SFAIAttackInfo.ijx[i].isEnabled()) continue;
                return false;
            }
        }
        return true;
    }

    public static void aaa(SFAIInventoryManager sFAIInventoryManager, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return;
        }
        if (sFAIInventoryManager == null) {
            return;
        }
        if (sFAICombatController$SFAIAttackInfo.ikc != null && sFAIInventoryManager.aji(sFAICombatController$SFAIAttackInfo.ikc)) {
            sFAIInventoryManager.aaa(sFAICombatController$SFAIAttackInfo.ikc, SFAIInventoryManager$SFAIInventoryRequestType.DETACH);
        }
        if (sFAICombatController$SFAIAttackInfo.ijv != null && sFAIInventoryManager.aji(sFAICombatController$SFAIAttackInfo.ijv)) {
            sFAIInventoryManager.aaa(sFAICombatController$SFAIAttackInfo.ijv, SFAIInventoryManager$SFAIInventoryRequestType.DETACH);
        }
    }

    public static boolean aaa(SFAIInventoryManager sFAIInventoryManager, bab[] babArray) {
        if (sFAIInventoryManager == null) {
            return false;
        }
        if (!sFAIInventoryManager.cqx()) {
            return false;
        }
        if (babArray == null) {
            return false;
        }
        List list = SFAICombatController.aaf(sFAIInventoryManager);
        if (list == null) {
            return false;
        }
        for (cfl cfl2 : list) {
            if (cfl2.fsk().toLowerCase().contains("stamina") || cfl2.fsk().toLowerCase().contains("health") || cfl2.fsk().toLowerCase().contains("mana")) continue;
            for (bab bab2 : babArray) {
                if (!SFResourceConstants.adt(cfl2.getResourceType(), bab2.cff())) continue;
                return sFAIInventoryManager.aaa(cfl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
            }
        }
        return false;
    }

    public static boolean aaa(SFAIInventoryManager sFAIInventoryManager) {
        if (sFAIInventoryManager == null) {
            return false;
        }
        if (!sFAIInventoryManager.cqx()) {
            return false;
        }
        List list = SFAICombatController.aaf(sFAIInventoryManager);
        if (list == null) {
            return false;
        }
        for (cfl cfl2 : list) {
            if (!cfl2.fsk().toLowerCase().contains("health")) continue;
            return sFAIInventoryManager.aaa(cfl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean aab(SFAIInventoryManager sFAIInventoryManager) {
        if (sFAIInventoryManager == null) {
            return false;
        }
        if (!sFAIInventoryManager.cqx()) {
            return false;
        }
        List list = SFAICombatController.aaf(sFAIInventoryManager);
        if (list == null) {
            return false;
        }
        for (cfl cfl2 : list) {
            if (!cfl2.fsk().toLowerCase().contains("mana")) continue;
            return sFAIInventoryManager.aaa(cfl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean aac(SFAIInventoryManager sFAIInventoryManager) {
        if (sFAIInventoryManager == null) {
            return false;
        }
        if (!sFAIInventoryManager.cqx()) {
            return false;
        }
        List list = SFAICombatController.aaf(sFAIInventoryManager);
        if (list == null) {
            return false;
        }
        for (cfl cfl2 : list) {
            if (!cfl2.fsk().toLowerCase().contains("stamina")) continue;
            return sFAIInventoryManager.aaa(cfl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean aad(SFAIInventoryManager sFAIInventoryManager) {
        if (sFAIInventoryManager == null) {
            return false;
        }
        Iterator iterator = SFAICombatController.aae(sFAIInventoryManager).iterator();
        if (iterator.hasNext()) {
            cfl cfl2 = (cfl)iterator.next();
            sFAIInventoryManager.aaa(cfl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
            return true;
        }
        return false;
    }

    public static SFActiveSkill aaa(bfx bfx2, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType, SFAICombatController$PhysicalAttackType sFAICombatController$PhysicalAttackType) {
        SFActiveSkill sFActiveSkill = null;
        if (sFAICombatController$SFAIAttackInfo == null) {
            return sFActiveSkill;
        }
        switch (sFAICombatController$SFAIAttackInfo.ikb.ordinal()) {
            case 1: 
            case 2: {
                if (sFAICombatController$PhysicalAttackType == SFAICombatController$PhysicalAttackType.ANTITANK) {
                    sFActiveSkill = sFAICombatController$SFAIAttackInfo.ijy;
                    break;
                }
                if (sFAICombatController$PhysicalAttackType != SFAICombatController$PhysicalAttackType.DISARM ? sFAICombatController$PhysicalAttackType == SFAICombatController$PhysicalAttackType.ALTSPECIAL && (sFActiveSkill = sFAICombatController$SFAIAttackInfo.ika) != null : (sFActiveSkill = sFAICombatController$SFAIAttackInfo.ijz) != null) break;
                if (sFAICombatController$SFAIAttackInfo.ijx != null && SFAIConstants.dkv() < SFAIConstants.cdyn) {
                    sFActiveSkill = sFAICombatController$SFAIAttackInfo.ijx[SFAIConstants.asl(sFAICombatController$SFAIAttackInfo.ijx.length)];
                    break;
                }
                sFActiveSkill = sFAICombatController$SFAIAttackInfo.ijs;
                break;
            }
            case 0: {
                sFActiveSkill = SFAICombatController.aaa(bfx2, sFAICombatController$SFAIAttackInfo, sFAICombatController$SpellAttackType);
                break;
            }
        }
        return sFActiveSkill;
    }

    public static SFAICombatController$SFAIAttackInfo aaa(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cyy()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugp);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(bdc2);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        sFAICombatController$SFAIAttackInfo.ikc = ((cfl)list.get(0)).getGUID();
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC;
        sFAICombatController$SFAIAttackInfo.ijw = null;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFAICombatController$SFAIAttackInfo aab(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cyz()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugq);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(list, sFAIInventoryManager, bdc2, SFSkillConstants.waq);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        List list2 = SFAICombatController.aag(sFAIInventoryManager);
        if (list2 != null && SFInventoryConstants$WeaponTypes.isOneHandedWeapon(SFInventoryConstants$WeaponTypes.getWeaponType(sFAIInventoryManager.ajl(sFAICombatController$SFAIAttackInfo.ikc).getResourceType()))) {
            sFAICombatController$SFAIAttackInfo.ijv = ((cfl)list2.get(0)).getGUID();
        }
        sFAICombatController$SFAIAttackInfo.ijw = null;
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFAICombatController$SFAIAttackInfo aac(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cza()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugr);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(list, sFAIInventoryManager, bdc2, SFSkillConstants.waq);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        List list2 = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ulg);
        if (list2 != null) {
            int n;
            for (n = 0; n < list2.size(); ++n) {
                if (!((cfl)list2.get(n)).fsk().toLowerCase().contains(ijl)) continue;
                sFAICombatController$SFAIAttackInfo.ijw = ((cfl)list2.get(n)).getGUID();
                break;
            }
            for (n = 0; n < list2.size(); ++n) {
                if (((cfl)list2.get(n)).fsk().toLowerCase().contains(ijl)) continue;
                sFAICombatController$SFAIAttackInfo.ijv = ((cfl)list2.get(n)).getGUID();
                break;
            }
        }
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFAICombatController$SFAIAttackInfo aad(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cyy()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugn);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(bdc2);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        sFAICombatController$SFAIAttackInfo.ikc = ((cfl)list.get(0)).getGUID();
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC;
        sFAICombatController$SFAIAttackInfo.ijw = null;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFAICombatController$SFAIAttackInfo aae(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cyz()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugo);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(list, sFAIInventoryManager, bdc2, SFSkillConstants.wap);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        List list2 = SFAICombatController.aag(sFAIInventoryManager);
        if (list2 != null && SFInventoryConstants$WeaponTypes.isOneHandedWeapon(SFInventoryConstants$WeaponTypes.getWeaponType(sFAIInventoryManager.ajl(sFAICombatController$SFAIAttackInfo.ikc).getResourceType()))) {
            sFAICombatController$SFAIAttackInfo.ijv = ((cfl)list2.get(0)).getGUID();
        }
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE;
        sFAICombatController$SFAIAttackInfo.ijw = null;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFAICombatController$SFAIAttackInfo aaf(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.cza()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.uge);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(list, sFAIInventoryManager, bdc2, SFSkillConstants.wav);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        List list2 = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ujp);
        if (list2 != null) {
            int n;
            for (n = 0; n < list2.size(); ++n) {
                if (!((cfl)list2.get(n)).fsk().toLowerCase().contains(ijl)) continue;
                sFAICombatController$SFAIAttackInfo.ijw = ((cfl)list2.get(n)).getGUID();
                break;
            }
            for (n = 0; n < list2.size(); ++n) {
                if (((cfl)list2.get(n)).fsk().toLowerCase().contains(ijl)) continue;
                sFAICombatController$SFAIAttackInfo.ijv = ((cfl)list2.get(n)).getGUID();
                break;
            }
        }
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static SFActiveSkill aaa(bfx bfx2, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        if (sFAICombatController$SpellAttackType == null) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.HEAL_SELF && sFAICombatController$SFAIAttackInfo.ijt != null) {
            for (SFActiveSkill object2 : sFAICombatController$SFAIAttackInfo.ijt) {
                if (object2.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && object2.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SELF || bfx2.asv(object2.aod())) continue;
                arrayList.add(object2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.BUFF_SELF && sFAICombatController$SFAIAttackInfo.ijq != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.ijq) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SELF || bfx2.asv(sFActiveSkill.aod())) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.HEAL_RANGE && sFAICombatController$SFAIAttackInfo.ijt != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.ijt) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || bfx2.asv(sFActiveSkill.aod())) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.BUFF_RANGE && sFAICombatController$SFAIAttackInfo.ijq != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.ijq) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || bfx2.asv(sFActiveSkill.aod())) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE && sFAICombatController$SFAIAttackInfo.iju != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.iju) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || bfx2.asv(sFActiveSkill.aod()) || sFActiveSkill.ioq().toLowerCase().contains(ijl)) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE && sFAICombatController$SFAIAttackInfo.iju != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.iju) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT || bfx2.asv(sFActiveSkill.aod()) || sFActiveSkill.ioq().toLowerCase().contains(ijl)) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_SELF && sFAICombatController$SFAIAttackInfo.iju != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.iju) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF || bfx2.asv(sFActiveSkill.aod()) || sFActiveSkill.ioq().toLowerCase().contains(ijl)) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.ANTITANK && sFAICombatController$SFAIAttackInfo.iju != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.iju) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || bfx2.asv(sFActiveSkill.aod()) || !sFActiveSkill.ioq().toLowerCase().contains(ijl)) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.DEBUFF_RANGE && sFAICombatController$SFAIAttackInfo.ijr != null) {
            for (SFActiveSkill sFActiveSkill : sFAICombatController$SFAIAttackInfo.ijr) {
                if (sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && sFActiveSkill.iot() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || bfx2.asv(sFActiveSkill.aod())) continue;
                arrayList.add(sFActiveSkill);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        Object object = arrayList;
        if (SFAIConstants.cdyk) {
            ArrayList arrayList2 = ner.rzj();
            for (SFActiveSkill sFActiveSkill : arrayList) {
                if (bfx2.ehk(sFActiveSkill.aod())) continue;
                arrayList2.add(sFActiveSkill);
            }
            if (arrayList2.size() > 0) {
                object = arrayList2;
            }
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)object.get(SFAIConstants.asl(object.size()));
        if (SFAIConstants.cdyk) {
            bfx2.ehl(sFActiveSkill.aod());
        }
        return sFActiveSkill;
    }

    public static SFAICombatController$SFAIAttackInfo aag(SFAIInventoryManager sFAIInventoryManager, bdc bdc2) {
        if (!bdc2.czb()) {
            return null;
        }
        List list = SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ugw);
        if (list == null) {
            return null;
        }
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = SFAICombatController.aaa(list, sFAIInventoryManager, bdc2, SFSkillConstants.wav);
        if (sFAICombatController$SFAIAttackInfo == null) {
            return null;
        }
        sFAICombatController$SFAIAttackInfo.ikb = SFAICombatController$SFAIAttackInfo$AttackInfoType.THROW;
        return sFAICombatController$SFAIAttackInfo;
    }

    public static void aab(SFAIInventoryManager sFAIInventoryManager, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return;
        }
        if (sFAIInventoryManager == null) {
            return;
        }
        if (sFAICombatController$SFAIAttackInfo.ikc != null && sFAIInventoryManager.ajj(sFAICombatController$SFAIAttackInfo.ikc)) {
            sFAIInventoryManager.aaa(sFAICombatController$SFAIAttackInfo.ikc, SFAIInventoryManager$SFAIInventoryRequestType.SHEATHE);
        }
    }

    public static void aac(SFAIInventoryManager sFAIInventoryManager, SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return;
        }
        if (sFAIInventoryManager == null) {
            return;
        }
        if (sFAICombatController$SFAIAttackInfo.ikc == null) {
            return;
        }
        if (sFAICombatController$SFAIAttackInfo.ikc != null && sFAIInventoryManager.ajk(sFAICombatController$SFAIAttackInfo.ikc)) {
            sFAIInventoryManager.aaa(sFAICombatController$SFAIAttackInfo.ikc, SFAIInventoryManager$SFAIInventoryRequestType.UNSHEATHE);
        }
    }

    private static List aae(SFAIInventoryManager sFAIInventoryManager) {
        return SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ukq);
    }

    private static SFActiveSkill[] aai(Map map2) {
        if (map2 == null) {
            return null;
        }
        int n = 0;
        for (SortedSet sortedSet : map2.values()) {
            n += sortedSet.size();
        }
        if (n < 1) {
            return null;
        }
        SFActiveSkill[] sFActiveSkillArray = new SFActiveSkill[n];
        int n2 = 0;
        for (SortedSet sortedSet : map2.values()) {
            for (dhf dhf2 : sortedSet) {
                sFActiveSkillArray[n2] = (SFActiveSkill)dhf2;
                ++n2;
            }
        }
        return sFActiveSkillArray;
    }

    private static List aaa(SFAIInventoryManager sFAIInventoryManager, int n) {
        if (sFAIInventoryManager == null) {
            return null;
        }
        return sFAIInventoryManager.ars(n);
    }

    private static List aaf(SFAIInventoryManager sFAIInventoryManager) {
        return SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.uli);
    }

    private static List aag(SFAIInventoryManager sFAIInventoryManager) {
        return SFAICombatController.aaa(sFAIInventoryManager, SFResourceConstants.ulo);
    }

    private static SFAICombatController$SFAIAttackInfo aaa(List list, SFAIInventoryManager sFAIInventoryManager, bdc bdc2, int n) {
        float f = -1.0f;
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = new SFAICombatController$SFAIAttackInfo();
        for (cfl cfl2 : list) {
            float f2;
            int n2 = dho.bza(cfl2.getResourceType());
            int n3 = 0;
            int n4 = 0;
            int n5 = 0;
            if (n2 == SFSkillConstants.war) {
                n3 = SFSkillConstants.vzu;
                n4 = SFSkillConstants.vzv;
                n5 = SFSkillConstants.waq;
            } else if (n2 == SFSkillConstants.was) {
                n3 = bdc2.imu;
                n4 = bdc2.imt;
                n5 = SFSkillConstants.waq;
            } else {
                n3 = dho.aaa(n2, SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL);
                n4 = dho.aaa(n2, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
                n5 = n;
            }
            TreeSet treeSet = (TreeSet)bdc2.aac(n5, n2, n3);
            TreeSet treeSet2 = (TreeSet)bdc2.aac(n5, n2, n4);
            if (treeSet == null || treeSet.isEmpty() || !(f < (f2 = ((dhf)treeSet.first()).cce()))) continue;
            f = f2;
            sFAICombatController$SFAIAttackInfo.ikc = cfl2.getGUID();
            sFAICombatController$SFAIAttackInfo.ijs = (SFActiveSkill)treeSet.first();
            sFAICombatController$SFAIAttackInfo.ijx = null;
            sFAICombatController$SFAIAttackInfo.ijy = null;
            sFAICombatController$SFAIAttackInfo.ijz = null;
            sFAICombatController$SFAIAttackInfo.ika = null;
            sFAICombatController$SFAIAttackInfo.ikd = sFAIInventoryManager.ahg(cfl2.fsk());
            if (treeSet2 == null || treeSet2.isEmpty()) continue;
            Iterator iterator = treeSet2.iterator();
            while (iterator.hasNext()) {
                dhf dhf2 = (dhf)iterator.next();
                if (dhf2.ioq().toLowerCase().contains(ijl)) {
                    sFAICombatController$SFAIAttackInfo.ijy = (SFActiveSkill)dhf2;
                    iterator.remove();
                    continue;
                }
                if (dhf2.ioq().toLowerCase().contains(ijm)) {
                    sFAICombatController$SFAIAttackInfo.ijz = (SFActiveSkill)dhf2;
                    iterator.remove();
                    continue;
                }
                if (!dhf2.ioq().toLowerCase().contains(ijn)) continue;
                sFAICombatController$SFAIAttackInfo.ika = (SFActiveSkill)dhf2;
                iterator.remove();
            }
            if (treeSet2.isEmpty()) continue;
            sFAICombatController$SFAIAttackInfo.ijx = treeSet2.toArray(new SFActiveSkill[treeSet2.size()]);
        }
        if (f < 0.0f) {
            return null;
        }
        return sFAICombatController$SFAIAttackInfo;
    }

    private static SFAICombatController$SFAIAttackInfo aaa(bdc bdc2) {
        SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo = new SFAICombatController$SFAIAttackInfo();
        Map map2 = bdc2.abq(SFSkillConstants.wdl, SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE.ordinal());
        Map map3 = bdc2.abq(SFSkillConstants.wdl, SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF.ordinal());
        Map map4 = bdc2.abq(SFSkillConstants.wdl, SFSkillConstants$MagicSkillModeTypes.MODE_BUFF.ordinal());
        Map map5 = bdc2.abq(SFSkillConstants.wdl, SFSkillConstants$MagicSkillModeTypes.MODE_HEALING.ordinal());
        sFAICombatController$SFAIAttackInfo.iju = SFAICombatController.aai(map2);
        sFAICombatController$SFAIAttackInfo.ijr = SFAICombatController.aai(map3);
        sFAICombatController$SFAIAttackInfo.ijq = SFAICombatController.aai(map4);
        sFAICombatController$SFAIAttackInfo.ijt = SFAICombatController.aai(map5);
        if (map2 == null && map3 == null && map4 == null && map5 == null) {
            return null;
        }
        return sFAICombatController$SFAIAttackInfo;
    }
}

