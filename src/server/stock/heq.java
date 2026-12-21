// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.util.SFGUID;

public class heq {
    private static final String hWd = "antitank";
    private static final String hWe = "disabling";
    private static final String hWf = "alt special";

    public static void a(awe awe2, dny dny2, boolean bl2) {
        if (dny2 == null) {
            return;
        }
        if (awe2 == null) {
            return;
        }
        if (dny2.exp != null && awe2.cb(dny2.exp)) {
            awe2.a(dny2.exp, SFAIInventoryManager$SFAIInventoryRequestType.ATTACH);
        }
        SFGUID sFGUID = dny2.exi;
        if (bl2) {
            sFGUID = dny2.exj;
        }
        if (sFGUID != null && awe2.cb(sFGUID)) {
            awe2.a(sFGUID, SFAIInventoryManager$SFAIInventoryRequestType.ATTACH);
        }
    }

    public static boolean i(loa loa2) {
        if (loa2 == null) {
            return false;
        }
        return loa2.cnO() != SFActiveSkill$SkillStates.IDLE;
    }

    public static boolean j(loa loa2) {
        if (loa2 == null) {
            return false;
        }
        if (loa2.cnO() == SFActiveSkill$SkillStates.IDLE) {
            return false;
        }
        return loa2.cnO() != SFActiveSkill$SkillStates.CHARGING;
    }

    public static boolean a(cyh cyh2, SFGUID sFGUID, loa loa2, exv exv2, SFGUID sFGUID2) {
        if (loa2 == null) {
            return false;
        }
        switch (loa2.cnO()) {
            case IDLE: {
                return heq.b(cyh2, sFGUID, loa2, exv2, sFGUID2);
            }
            case AWAITING_STOP_MESSAGE: 
            case CHARGING: {
                jvp jvp2 = (jvp)loa2.cnU();
                if (jvp2.jSO || !(loa2.cnY() >= jvp2.jSM)) break;
                heq.c(cyh2, sFGUID, loa2, exv2, sFGUID2);
                break;
            }
        }
        return false;
    }

    public static boolean b(cyh cyh2, SFGUID sFGUID, loa loa2, exv exv2, SFGUID sFGUID2) {
        if (loa2 == null) {
            return false;
        }
        if (!cyh2.lu(loa2.gQ())) {
            return false;
        }
        if (cyh2.lx(loa2.gQ())) {
            return false;
        }
        cgs cgs2 = (cgs)exv2.a(4617, sFGUID2, sFGUID);
        cgs2.SkillType = loa2.gQ();
        exv2.w(cgs2);
        return true;
    }

    public static boolean c(cyh cyh2, SFGUID sFGUID, loa loa2, exv exv2, SFGUID sFGUID2) {
        if (loa2 == null) {
            return false;
        }
        if (!cyh2.lv(loa2.gQ())) {
            return false;
        }
        aow aow2 = (aow)exv2.a(4618, sFGUID2, sFGUID);
        aow2.SkillType = loa2.gQ();
        exv2.w(aow2);
        return true;
    }

    public static boolean a(dny dny2) {
        if (dny2 == null) {
            return false;
        }
        if (!dny2.exf.isEnabled()) {
            return false;
        }
        if (dny2.exk != null) {
            for (int i2 = 0; i2 < dny2.exk.length; ++i2) {
                if (dny2.exk[i2].isEnabled()) continue;
                return false;
            }
        }
        return true;
    }

    public static void a(awe awe2, dny dny2) {
        if (dny2 == null) {
            return;
        }
        if (awe2 == null) {
            return;
        }
        if (dny2.exp != null && awe2.cc(dny2.exp)) {
            awe2.a(dny2.exp, SFAIInventoryManager$SFAIInventoryRequestType.DETACH);
        }
        if (dny2.exi != null && awe2.cc(dny2.exi)) {
            awe2.a(dny2.exi, SFAIInventoryManager$SFAIInventoryRequestType.DETACH);
        }
    }

    public static boolean a(awe awe2, lof[] lofArray) {
        if (awe2 == null) {
            return false;
        }
        if (!awe2.px()) {
            return false;
        }
        if (lofArray == null) {
            return false;
        }
        List list = heq.f(awe2);
        if (list == null) {
            return false;
        }
        for (jnl jnl2 : list) {
            if (jnl2.aLS().toLowerCase().contains("stamina") || jnl2.aLS().toLowerCase().contains("health") || jnl2.aLS().toLowerCase().contains("mana")) continue;
            for (lof lof2 : lofArray) {
                if (!lft.cd(jnl2.br(), lof2.es())) continue;
                return awe2.a(jnl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
            }
        }
        return false;
    }

    public static boolean a(awe awe2) {
        if (awe2 == null) {
            return false;
        }
        if (!awe2.px()) {
            return false;
        }
        List list = heq.f(awe2);
        if (list == null) {
            return false;
        }
        for (jnl jnl2 : list) {
            if (!jnl2.aLS().toLowerCase().contains("health")) continue;
            return awe2.a(jnl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean b(awe awe2) {
        if (awe2 == null) {
            return false;
        }
        if (!awe2.px()) {
            return false;
        }
        List list = heq.f(awe2);
        if (list == null) {
            return false;
        }
        for (jnl jnl2 : list) {
            if (!jnl2.aLS().toLowerCase().contains("mana")) continue;
            return awe2.a(jnl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean c(awe awe2) {
        if (awe2 == null) {
            return false;
        }
        if (!awe2.px()) {
            return false;
        }
        List list = heq.f(awe2);
        if (list == null) {
            return false;
        }
        for (jnl jnl2 : list) {
            if (!jnl2.aLS().toLowerCase().contains("stamina")) continue;
            return awe2.a(jnl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
        }
        return false;
    }

    public static boolean d(awe awe2) {
        if (awe2 == null) {
            return false;
        }
        Iterator iterator = heq.e(awe2).iterator();
        if (iterator.hasNext()) {
            jnl jnl2 = (jnl)iterator.next();
            awe2.a(jnl2.getGUID(), SFAIInventoryManager$SFAIInventoryRequestType.CONSUME);
            return true;
        }
        return false;
    }

    public static loa a(cyh cyh2, dny dny2, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType, SFAICombatController$PhysicalAttackType sFAICombatController$PhysicalAttackType) {
        loa loa2 = null;
        if (dny2 == null) {
            return loa2;
        }
        switch (dny2.exo) {
            case MELEE: 
            case RANGE: {
                if (sFAICombatController$PhysicalAttackType == SFAICombatController$PhysicalAttackType.ANTITANK) {
                    loa2 = dny2.exl;
                    break;
                }
                if (sFAICombatController$PhysicalAttackType != SFAICombatController$PhysicalAttackType.DISARM ? sFAICombatController$PhysicalAttackType == SFAICombatController$PhysicalAttackType.ALTSPECIAL && (loa2 = dny2.exn) != null : (loa2 = dny2.exm) != null) break;
                if (dny2.exk != null && hpf.btR() < 0.3) {
                    loa2 = dny2.exk[hpf.zV(dny2.exk.length)];
                    break;
                }
                loa2 = dny2.exf;
                break;
            }
            case MAGIC: {
                loa2 = heq.a(cyh2, dny2, sFAICombatController$SpellAttackType);
                break;
            }
        }
        return loa2;
    }

    public static dny a(awe awe2, btw btw2) {
        if (!btw2.Wn()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZo);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(btw2);
        if (dny2 == null) {
            return null;
        }
        dny2.exp = ((jnl)list.get(0)).getGUID();
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC;
        dny2.exj = null;
        return dny2;
    }

    public static dny b(awe awe2, btw btw2) {
        if (!btw2.Wo()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZp);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(list, awe2, btw2, arc.aRR);
        if (dny2 == null) {
            return null;
        }
        List list2 = heq.g(awe2);
        if (list2 != null && SFInventoryConstants$WeaponTypes.isOneHandedWeapon(SFInventoryConstants$WeaponTypes.getWeaponType(awe2.cf(dny2.exp).br()))) {
            dny2.exi = ((jnl)list2.get(0)).getGUID();
        }
        dny2.exj = null;
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE;
        return dny2;
    }

    public static dny c(awe awe2, btw btw2) {
        if (!btw2.Wp()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZq);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(list, awe2, btw2, arc.aRR);
        if (dny2 == null) {
            return null;
        }
        List list2 = heq.a(awe2, lft.lay);
        if (list2 != null) {
            int n2;
            for (n2 = 0; n2 < list2.size(); ++n2) {
                if (!((jnl)list2.get(n2)).aLS().toLowerCase().contains(hWd)) continue;
                dny2.exj = ((jnl)list2.get(n2)).getGUID();
                break;
            }
            for (n2 = 0; n2 < list2.size(); ++n2) {
                if (((jnl)list2.get(n2)).aLS().toLowerCase().contains(hWd)) continue;
                dny2.exi = ((jnl)list2.get(n2)).getGUID();
                break;
            }
        }
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE;
        return dny2;
    }

    public static dny d(awe awe2, btw btw2) {
        if (!btw2.Wn()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZm);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(btw2);
        if (dny2 == null) {
            return null;
        }
        dny2.exp = ((jnl)list.get(0)).getGUID();
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC;
        dny2.exj = null;
        return dny2;
    }

    public static dny e(awe awe2, btw btw2) {
        if (!btw2.Wo()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZn);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(list, awe2, btw2, arc.aRQ);
        if (dny2 == null) {
            return null;
        }
        List list2 = heq.g(awe2);
        if (list2 != null && SFInventoryConstants$WeaponTypes.isOneHandedWeapon(SFInventoryConstants$WeaponTypes.getWeaponType(awe2.cf(dny2.exp).br()))) {
            dny2.exi = ((jnl)list2.get(0)).getGUID();
        }
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE;
        dny2.exj = null;
        return dny2;
    }

    public static dny f(awe awe2, btw btw2) {
        if (!btw2.Wp()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZf);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(list, awe2, btw2, arc.aRW);
        if (dny2 == null) {
            return null;
        }
        List list2 = heq.a(awe2, lft.laa);
        if (list2 != null) {
            int n2;
            for (n2 = 0; n2 < list2.size(); ++n2) {
                if (!((jnl)list2.get(n2)).aLS().toLowerCase().contains(hWd)) continue;
                dny2.exj = ((jnl)list2.get(n2)).getGUID();
                break;
            }
            for (n2 = 0; n2 < list2.size(); ++n2) {
                if (((jnl)list2.get(n2)).aLS().toLowerCase().contains(hWd)) continue;
                dny2.exi = ((jnl)list2.get(n2)).getGUID();
                break;
            }
        }
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE;
        return dny2;
    }

    public static loa a(cyh cyh2, dny dny2, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType) {
        if (dny2 == null) {
            return null;
        }
        if (sFAICombatController$SpellAttackType == null) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.HEAL_SELF && dny2.exg != null) {
            for (loa loa2 : dny2.exg) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SELF || cyh2.lx(loa2.gQ())) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.BUFF_SELF && dny2.exd != null) {
            for (loa loa2 : dny2.exd) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SELF || cyh2.lx(loa2.gQ())) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.HEAL_RANGE && dny2.exg != null) {
            for (loa loa2 : dny2.exg) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || cyh2.lx(loa2.gQ())) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.BUFF_RANGE && dny2.exd != null) {
            for (loa loa2 : dny2.exd) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || cyh2.lx(loa2.gQ())) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE && dny2.exh != null) {
            for (loa loa2 : dny2.exh) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || cyh2.lx(loa2.gQ()) || loa2.getName().toLowerCase().contains(hWd)) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE && dny2.exh != null) {
            for (loa loa2 : dny2.exh) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT || cyh2.lx(loa2.gQ()) || loa2.getName().toLowerCase().contains(hWd)) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.OFFENSIVE_SELF && dny2.exh != null) {
            for (loa loa2 : dny2.exh) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF || cyh2.lx(loa2.gQ()) || loa2.getName().toLowerCase().contains(hWd)) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.ANTITANK && dny2.exh != null) {
            for (loa loa2 : dny2.exh) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || cyh2.lx(loa2.gQ()) || !loa2.getName().toLowerCase().contains(hWd)) continue;
                arrayList.add(loa2);
            }
        }
        if (sFAICombatController$SpellAttackType == SFAICombatController$SpellAttackType.DEBUFF_RANGE && dny2.exe != null) {
            for (loa loa2 : dny2.exe) {
                if (loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT && loa2.cdA() != SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT || cyh2.lx(loa2.gQ())) continue;
                arrayList.add(loa2);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (loa)arrayList.get(hpf.zV(arrayList.size()));
    }

    public static dny g(awe awe2, btw btw2) {
        if (!btw2.Wq()) {
            return null;
        }
        List list = heq.a(awe2, lft.kZv);
        if (list == null) {
            return null;
        }
        dny dny2 = heq.a(list, awe2, btw2, arc.aRW);
        if (dny2 == null) {
            return null;
        }
        dny2.exo = SFAICombatController$SFAIAttackInfo$AttackInfoType.THROW;
        return dny2;
    }

    public static void b(awe awe2, dny dny2) {
        if (dny2 == null) {
            return;
        }
        if (awe2 == null) {
            return;
        }
        if (dny2.exp != null && awe2.cd(dny2.exp)) {
            awe2.a(dny2.exp, SFAIInventoryManager$SFAIInventoryRequestType.SHEATHE);
        }
    }

    public static void c(awe awe2, dny dny2) {
        if (dny2 == null) {
            return;
        }
        if (awe2 == null) {
            return;
        }
        if (dny2.exp == null) {
            return;
        }
        if (dny2.exp != null && awe2.ce(dny2.exp)) {
            awe2.a(dny2.exp, SFAIInventoryManager$SFAIInventoryRequestType.UNSHEATHE);
        }
    }

    private static List e(awe awe2) {
        return heq.a(awe2, lft.lar);
    }

    private static loa[] t(Map map2) {
        if (map2 == null) {
            return null;
        }
        int n2 = 0;
        for (SortedSet sortedSet : map2.values()) {
            n2 += sortedSet.size();
        }
        if (n2 < 1) {
            return null;
        }
        loa[] loaArray = new loa[n2];
        int n3 = 0;
        for (SortedSet sortedSet : map2.values()) {
            for (kor kor2 : sortedSet) {
                loaArray[n3] = (loa)kor2;
                ++n3;
            }
        }
        return loaArray;
    }

    private static List a(awe awe2, int n2) {
        if (awe2 == null) {
            return null;
        }
        return awe2.gi(n2);
    }

    private static List f(awe awe2) {
        return heq.a(awe2, lft.laA);
    }

    private static List g(awe awe2) {
        return heq.a(awe2, lft.laG);
    }

    private static dny a(List list, awe awe2, btw btw2, int n2) {
        float f2 = -1.0f;
        dny dny2 = new dny();
        for (jnl jnl2 : list) {
            float f3;
            int n3 = lji.Ln(jnl2.br());
            int n4 = 0;
            int n5 = 0;
            int n6 = 0;
            if (n3 == arc.aRS) {
                n4 = arc.aRv;
                n5 = arc.aRw;
                n6 = arc.aRR;
            } else if (n3 == arc.aRT) {
                n4 = btw2.cQM;
                n5 = btw2.cQL;
                n6 = arc.aRR;
            } else {
                n4 = lji.a(n3, SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL);
                n5 = lji.a(n3, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
                n6 = n2;
            }
            TreeSet treeSet = (TreeSet)btw2.j(n6, n3, n4);
            TreeSet treeSet2 = (TreeSet)btw2.j(n6, n3, n5);
            if (treeSet == null || treeSet.isEmpty() || !(f2 < (f3 = ((kor)treeSet.first()).NM()))) continue;
            f2 = f3;
            dny2.exp = jnl2.getGUID();
            dny2.exf = (loa)treeSet.first();
            dny2.exk = null;
            dny2.exl = null;
            dny2.exm = null;
            dny2.exn = null;
            dny2.exq = awe2.cR(jnl2.aLS());
            if (treeSet2 == null || treeSet2.isEmpty()) continue;
            Iterator iterator = treeSet2.iterator();
            while (iterator.hasNext()) {
                kor kor2 = (kor)iterator.next();
                if (kor2.getName().toLowerCase().contains(hWd)) {
                    dny2.exl = (loa)kor2;
                    iterator.remove();
                    continue;
                }
                if (kor2.getName().toLowerCase().contains(hWe)) {
                    dny2.exm = (loa)kor2;
                    iterator.remove();
                    continue;
                }
                if (!kor2.getName().toLowerCase().contains(hWf)) continue;
                dny2.exn = (loa)kor2;
                iterator.remove();
            }
            if (treeSet2.isEmpty()) continue;
            dny2.exk = treeSet2.toArray(new loa[treeSet2.size()]);
        }
        if (f2 < 0.0f) {
            return null;
        }
        return dny2;
    }

    private static dny a(btw btw2) {
        dny dny2 = new dny();
        Map map2 = btw2.S(arc.aSL, SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE.ordinal());
        Map map3 = btw2.S(arc.aSL, SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF.ordinal());
        Map map4 = btw2.S(arc.aSL, SFSkillConstants$MagicSkillModeTypes.MODE_BUFF.ordinal());
        Map map5 = btw2.S(arc.aSL, SFSkillConstants$MagicSkillModeTypes.MODE_HEALING.ordinal());
        dny2.exh = heq.t(map2);
        dny2.exe = heq.t(map3);
        dny2.exd = heq.t(map4);
        dny2.exg = heq.t(map5);
        if (map2 == null && map3 == null && map4 == null && map5 == null) {
            return null;
        }
        return dny2;
    }
}

