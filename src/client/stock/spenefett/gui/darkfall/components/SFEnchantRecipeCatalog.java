// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoBaneful;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog$School;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class SFEnchantRecipeCatalog {
    private static final Map ateg = new HashMap();
    private static final nkh[] ateh;
    private static final nkh[] atei;
    private static final Map atej;
    private static final Map atek;

    private SFEnchantRecipeCatalog() {
    }

    public static void aaa(nky nky2, String string) {
        Object object;
        Object object2;
        nky2.slr();
        String string2 = string == null ? "" : string.trim().toLowerCase();
        boolean bl = string2.length() > 0;
        LinkedHashMap<Object, izm> linkedHashMap = new LinkedHashMap<Object, izm>();
        for (Object object3 : SFGamelogicInfo.scd().values()) {
            Object object4;
            Object object5 = object4 = ((SFRecipeEnchantment)object3).EnchantmentName != null && ((SFRecipeEnchantment)object3).EnchantmentName.trim().length() > 0 ? ((SFRecipeEnchantment)object3).EnchantmentName : ((SFRecipeEnchantment)object3).Name;
            if (bl && (object4 == null || !((String)object4).toLowerCase().contains(string2))) continue;
            object2 = new izm((String)object4, (dej)object3, false);
            if (bl) {
                nky2.aaa(object2, (Object)null, (Object)null);
                continue;
            }
            object = SFEnchantRecipeCatalog.aaa((SFRecipeEnchantment)object3);
            izm izm2 = (izm)linkedHashMap.get(object);
            if (izm2 == null) {
                izm2 = new izm((String)object, null, false);
                linkedHashMap.put(object, izm2);
                nky2.aaa((Object)izm2, (Object)null, (Object)null);
            }
            nky2.aaa(object2, (Object)izm2, null);
        }
        Object object6 = null;
        for (Object object4 : SFGamelogicInfo.sce().values()) {
            if (!((SFRecipeTransmutation)object4).isGemRecipe()) continue;
            object2 = SFEnchantRecipeCatalog.aab((dej)object4, true);
            if (bl && (object2 == null || !((String)object2).toLowerCase().contains(string2))) continue;
            object = new izm((String)object2, (dej)object4, true);
            if (bl) {
                nky2.aaa(object, (Object)null, (Object)null);
                continue;
            }
            if (object6 == null) {
                object6 = new izm(nfb.cxqo.fjh(), null, false);
                nky2.aaa(object6, (Object)null, (Object)null);
            }
            nky2.aaa(object, object6, null);
        }
    }

    public static String aab(dej dej2, boolean bl) {
        if (bl) {
            if (dej2 instanceof SFRecipeTransmutation && ((SFRecipeTransmutation)dej2).isGemRecipe()) {
                return new nmc(dej2.ResourceGroupName).fjh();
            }
            int n = dej2 instanceof SFRecipeTransmutation ? ((SFRecipeTransmutation)dej2).TargetResourceType : 0;
            nlg nlg2 = n > 0 ? SFResourceConstants.brs(n) : null;
            return nlg2 != null ? nlg2.fjh() : dej2.Name;
        }
        String string = dej2 instanceof SFRecipeEnchantment ? ((SFRecipeEnchantment)dej2).EnchantmentName : null;
        return string != null && string.trim().length() > 0 ? string : dej2.Name;
    }

    public static String aaa(SFRecipeEnchantment sFRecipeEnchantment) {
        String string = sFRecipeEnchantment.getResourceGroupName();
        if (string == null) {
            return "Other";
        }
        String string2 = string.trim().toLowerCase();
        if (string2.equals("weapons")) {
            return "Weapons";
        }
        if (string2.equals("magestaffs")) {
            return "Staves";
        }
        if (string2.equals("general")) {
            return "Attribute Bonuses";
        }
        if (string2.equals("apparel")) {
            String string3;
            String string4 = sFRecipeEnchantment.getEnchantmentName();
            if (string4 != null && ((string3 = string4.toLowerCase()).contains("protection") || string3.contains("resist"))) {
                return "Protection";
            }
            return "Apparel";
        }
        if (string2.length() > 0) {
            return Character.toUpperCase(string.charAt(0)) + string.substring(1);
        }
        return "Other";
    }

    public static String aaa(SFRecipeTransmutation sFRecipeTransmutation) {
        if (sFRecipeTransmutation.TargetResourceType <= 0) {
            return "Other";
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = sFListItemTree.dxi(sFRecipeTransmutation.TargetResourceType);
        if (n <= 0) {
            return "Other";
        }
        String string = SFResourceConstants.brs(n).fjh();
        if (string == null || string.trim().length() == 0) {
            string = sFListItemTree.dww(n);
        }
        return string != null && string.trim().length() > 0 ? string : "Other";
    }

    public static int[] aab(dej dej2) {
        int n;
        if (dej2 == null) {
            return new int[0];
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        if (dej2.Ingredients != null) {
            ddz[] objectArray = dej2.Ingredients;
            n = objectArray.length;
            for (int i = 0; i < n; ++i) {
                ddz ddz2 = objectArray[i];
                if (ddz2 == null || ddz2.ResourceType <= 0) continue;
                arrayList.add(ddz2.ResourceType);
            }
        }
        if (dej2.RareIngredient != null && dej2.RareIngredient.ResourceType > 0) {
            arrayList.add(dej2.RareIngredient.ResourceType);
        }
        int[] nArray = new int[arrayList.size()];
        for (n = 0; n < nArray.length; ++n) {
            nArray[n] = (Integer)arrayList.get(n);
        }
        return nArray;
    }

    public static SFEnchantRecipeCatalog$School aad(izm izm2) {
        if (izm2 == null || !izm2.aswe || izm2.aswd == null || izm2.aswd.Name == null) {
            return null;
        }
        return (SFEnchantRecipeCatalog$School)((Object)ateg.get(izm2.aswd.Name.trim().toLowerCase()));
    }

    public static nkh aaa(SFEnchantRecipeCatalog$School sFEnchantRecipeCatalog$School) {
        if (sFEnchantRecipeCatalog$School == null) {
            return null;
        }
        int n = sFEnchantRecipeCatalog$School.ordinal();
        if (ateh[n] == null) {
            nkh nkh2;
            hsa hsa2 = hsa.cxo(switch (sFEnchantRecipeCatalog$School.ordinal()) {
                case 0 -> SFSkillConstants.wbe;
                case 1 -> SFSkillConstants.wbk;
                case 2 -> SFSkillConstants.wba;
                case 3 -> SFSkillConstants.wbd;
                case 4 -> SFSkillConstants.wbb;
                case 5 -> SFSkillConstants.wbh;
                case 6 -> SFSkillConstants.wbj;
                default -> SFSkillConstants.wbm;
            });
            nkh nkh3 = nkh2 = hsa2 != null ? hsa2.fja() : null;
            if (nkh2 != null) {
                SFEnchantRecipeCatalog.ateh[n] = new nkh(nkh2.btxw, nkh2.btxx, nkh2.btxv, true, true);
            }
        }
        return ateh[n];
    }

    public static SFEnchantRecipeCatalog$School ejp(int n) {
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (sFRecipeTransmutation.TargetResourceType != n || sFRecipeTransmutation.Name == null) continue;
            return (SFEnchantRecipeCatalog$School)((Object)ateg.get(sFRecipeTransmutation.Name.trim().toLowerCase()));
        }
        return null;
    }

    public static nkh ejq(int n) {
        return SFEnchantRecipeCatalog.aaa(SFEnchantRecipeCatalog.ejp(n));
    }

    public static nkh aab(SFRecipeTransmutation sFRecipeTransmutation) {
        if (sFRecipeTransmutation == null || sFRecipeTransmutation.Name == null) {
            return null;
        }
        return SFEnchantRecipeCatalog.aaa((SFEnchantRecipeCatalog$School)((Object)ateg.get(sFRecipeTransmutation.Name.trim().toLowerCase())));
    }

    public static nkh aae(izm izm2) {
        return SFEnchantRecipeCatalog.aaa(SFEnchantRecipeCatalog.aad(izm2));
    }

    public static String aab(SFEnchantRecipeCatalog$School sFEnchantRecipeCatalog$School) {
        if (sFEnchantRecipeCatalog$School == null) {
            return "";
        }
        switch (sFEnchantRecipeCatalog$School.ordinal()) {
            case 0: {
                return "Fire";
            }
            case 1: {
                return "Cold";
            }
            case 2: {
                return "Lightning";
            }
            case 3: {
                return "Acid";
            }
            case 4: {
                return "Arcane";
            }
            case 5: {
                return "Necromancy";
            }
            case 6: {
                return "Spell Chanting";
            }
        }
        return "Witchcraft";
    }

    private static int aaf(izm izm2) {
        if (izm2 == null || izm2.aswe || !(izm2.aswd instanceof SFRecipeEnchantment)) {
            return 0;
        }
        azm azm2 = ((SFRecipeEnchantment)izm2.aswd).getEnchantmentInfo();
        if (!(azm2 instanceof SFEnchantmentInfoBaneful)) {
            return 0;
        }
        int[] nArray = ((SFEnchantmentInfoBaneful)azm2).ResourceTypes;
        if (nArray == null) {
            return 0;
        }
        for (int i = 0; i < nArray.length; ++i) {
            int n = SFEnchantRecipeCatalog.dax(nArray[i]);
            if (n == 0) continue;
            return n;
        }
        return 0;
    }

    private static int dax(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return 0;
        }
        if ((string = string.toLowerCase()).contains("alfar")) {
            return 1;
        }
        if (string.contains("dwarf")) {
            return 2;
        }
        if (string.contains("mahirim")) {
            return 4;
        }
        if (string.contains("mirdain")) {
            return 5;
        }
        if (string.contains("ork")) {
            return 6;
        }
        if (string.contains("human")) {
            return 3;
        }
        return 0;
    }

    private static nkh day(int n) {
        String string;
        if (n <= 0 || n >= atei.length) {
            return null;
        }
        if (atei[n] == null && (string = SFEnchantRecipeCatalog.daz(n)) != null) {
            SFEnchantRecipeCatalog.atei[n] = new nkh(32, 32, "gui/resources/race_" + string + "_male.dds", true, true);
        }
        return atei[n];
    }

    private static String daz(int n) {
        switch (n) {
            case 1: {
                return "alfar";
            }
            case 2: {
                return "dwarf";
            }
            case 3: {
                return "human";
            }
            case 4: {
                return "mahirim";
            }
            case 5: {
                return "mirdain";
            }
            case 6: {
                return "ork";
            }
        }
        return null;
    }

    private static String dba(int n) {
        switch (n) {
            case 1: {
                return "Alfar";
            }
            case 2: {
                return "Dwarf";
            }
            case 3: {
                return "Human";
            }
            case 4: {
                return "Mahirim";
            }
            case 5: {
                return "Mirdain";
            }
            case 6: {
                return "Ork";
            }
        }
        return "";
    }

    private static nkh dbb(int n) {
        nfl nfl2;
        if (n <= 0) {
            return null;
        }
        Integer n2 = n;
        if (atej.containsKey(n2)) {
            return (nkh)atej.get(n2);
        }
        nkh nkh2 = null;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        int n3 = n;
        while (n3 > 0 && (nfl2 = (nfl)sFListItemTree.dxj(n3)) != null) {
            nkh nkh3 = nfl2.fja();
            if (nkh3 != null) {
                nkh2 = new nkh(nkh3.btxw, nkh3.btxx, nkh3.btxv, true, true);
                break;
            }
            n3 = sFListItemTree.dxi(n3);
        }
        atej.put(n2, nkh2);
        return nkh2;
    }

    public static nkh cdn(String string) {
        return SFEnchantRecipeCatalog.dbb(SFGamelogicInfo.sbv().arm(string));
    }

    public static nkh dbc(int n) {
        Object object;
        if (n <= 0) {
            return null;
        }
        Integer n2 = n;
        if (atek.containsKey(n2)) {
            return (nkh)atek.get(n2);
        }
        nkh nkh2 = null;
        ngx ngx2 = SFGamelogicInfo.sbz().dxj(n);
        if (ngx2 instanceof njq) {
            nkh2 = ((njq)ngx2).fja();
        }
        if (nkh2 == null && (object = hsa.cxo(n)) != null) {
            nkh2 = ((hsa)object).fja();
        }
        object = nkh2 != null ? new nkh(nkh2.btxw, nkh2.btxx, nkh2.btxv, true, true) : null;
        atek.put(n2, object);
        return object;
    }

    private static nkh bbo(String string) {
        return SFEnchantRecipeCatalog.dbc(SFSkillConstants.aqr(string));
    }

    private static nkh dbd(int n) {
        if (n == 5808 || n == 2912 || n == 640) {
            return SFEnchantRecipeCatalog.dbc(SFSkillConstants.way);
        }
        if (n == 1184 || n == 784 || n == 1467) {
            return SFEnchantRecipeCatalog.dbc(SFSkillConstants.wdg);
        }
        return null;
    }

    public static nkh aab(azm azm2) {
        try {
            if (azm2 instanceof SFEnchantmentInfoBaneful) {
                return SFEnchantRecipeCatalog.aaa((SFEnchantmentInfoBaneful)azm2);
            }
            return SFEnchantRecipeCatalog.aaa(azm2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFEnchantRecipeCatalog", "getEnchantIcon() failed: " + String.valueOf(throwable));
            return null;
        }
    }

    public static nkh aaa(azm azm2) {
        if (azm2 instanceof SFEnchantmentInfoItemAlteration) {
            nkh nkh2 = SFEnchantRecipeCatalog.dbd(((SFEnchantmentInfoItemAlteration)azm2).AttributeType);
            return nkh2 != null ? nkh2 : SFEnchantRecipeCatalog.dbb(bsb.mpu);
        }
        if (azm2 instanceof SFEnchantmentInfoCreatureAlteration) {
            SFEnchantmentInfoCreatureAlteration sFEnchantmentInfoCreatureAlteration = (SFEnchantmentInfoCreatureAlteration)azm2;
            nkh nkh3 = SFEnchantRecipeCatalog.dbd(sFEnchantmentInfoCreatureAlteration.AttributeType);
            return nkh3 != null ? nkh3 : SFEnchantRecipeCatalog.dbb(sFEnchantmentInfoCreatureAlteration.EffectType);
        }
        if (azm2 instanceof SFEnchantmentInfoAddEffect) {
            return SFEnchantRecipeCatalog.dbb(((SFEnchantmentInfoAddEffect)azm2).EffectType);
        }
        return null;
    }

    public static nkh aag(izm izm2) {
        try {
            return SFEnchantRecipeCatalog.aah(izm2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFEnchantRecipeCatalog", "getNodeIcon() failed for '" + (izm2 != null && izm2.aswd != null ? izm2.aswd.Name : "?") + "': " + String.valueOf(throwable));
            return null;
        }
    }

    private static nkh aah(izm izm2) {
        if (izm2 == null || izm2.nqx()) {
            return null;
        }
        if (izm2.aswe) {
            return SFEnchantRecipeCatalog.aae(izm2);
        }
        if (!(izm2.aswd instanceof SFRecipeEnchantment)) {
            return null;
        }
        azm azm2 = ((SFRecipeEnchantment)izm2.aswd).getEnchantmentInfo();
        if (azm2 instanceof SFEnchantmentInfoBaneful) {
            return SFEnchantRecipeCatalog.aaa((SFEnchantmentInfoBaneful)azm2);
        }
        nkh nkh2 = SFEnchantRecipeCatalog.bbp(izm2.aswd.Name);
        if (nkh2 != null) {
            return nkh2;
        }
        return SFEnchantRecipeCatalog.aaa(azm2);
    }

    private static nkh bbp(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase();
        if (string2.equals("er_magnitude")) {
            return SFEnchantRecipeCatalog.dbc(SFSkillConstants.wdg);
        }
        return null;
    }

    private static nkh aaa(SFEnchantmentInfoBaneful sFEnchantmentInfoBaneful) {
        int n;
        if (sFEnchantmentInfoBaneful.ResourceTypes == null) {
            return null;
        }
        for (int i = 0; i < sFEnchantmentInfoBaneful.ResourceTypes.length; ++i) {
            n = SFEnchantRecipeCatalog.dax(sFEnchantmentInfoBaneful.ResourceTypes[i]);
            if (n == 0) continue;
            return SFEnchantRecipeCatalog.day(n);
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (n = 0; n < sFEnchantmentInfoBaneful.ResourceTypes.length; ++n) {
            String string = sFListItemTree.dww(sFEnchantmentInfoBaneful.ResourceTypes[n]);
            if (string == null) continue;
            if ((string = string.toLowerCase()).contains("undead")) {
                nkh nkh2 = SFEnchantRecipeCatalog.bbo("s_Pestilence");
                return nkh2 != null ? nkh2 : SFEnchantRecipeCatalog.aaa(SFEnchantRecipeCatalog$School.WITCHCRAFT);
            }
            if (string.contains("dragon")) {
                return SFEnchantRecipeCatalog.bbo("s_Summon Mount");
            }
            if (!string.contains("golem")) continue;
            nkh nkh3 = SFEnchantRecipeCatalog.bbo("s_Intensify Earth Magic");
            return nkh3 != null ? nkh3 : SFEnchantRecipeCatalog.aaa(SFEnchantRecipeCatalog$School.EARTH);
        }
        return null;
    }

    public static String aai(izm izm2) {
        if (izm2 == null || izm2.nqx()) {
            return "";
        }
        if (izm2.aswe) {
            return SFEnchantRecipeCatalog.aab(SFEnchantRecipeCatalog.aad(izm2));
        }
        return SFEnchantRecipeCatalog.dba(SFEnchantRecipeCatalog.aaf(izm2));
    }

    static {
        ateg.put("er_vilesword", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_sunblade", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_frostbite", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_infinitus", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_bilethrower", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_dragonfire", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_icestorm", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_thunderbolt", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_cronus", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_firestarter", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_midwinter", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_thunderstorm", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_savage", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_trollbane", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_ironhand", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_baneaxe", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_skull mace", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_heavy spiked mace", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_brutal mace", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_war club", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_blightmaul", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_demons fury", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_ornate warhammer", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_warhymn", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_fleshclaws", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_crossfork daggers", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_death needles", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_stormfang", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_ironroot", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_nightbane", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_balethorn", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_wyvernclaw", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_ravenous", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_flametrail", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_snowfall", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_bolt thrower", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_draunadan", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_staff of legend", SFEnchantRecipeCatalog$School.ARCANE);
        ateg.put("er_sarracenia", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_tyrantsmight", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_bonestaff", SFEnchantRecipeCatalog$School.NECROMANCY);
        ateg.put("er_rod of origins", SFEnchantRecipeCatalog$School.SPELLCHANTING);
        ateg.put("er_snakesight", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_cursecaller", SFEnchantRecipeCatalog$School.WITCHCRAFT);
        ateg.put("er_fire transmutation", SFEnchantRecipeCatalog$School.FIRE);
        ateg.put("er_water transmutation", SFEnchantRecipeCatalog$School.WATER);
        ateg.put("er_earth transmutation", SFEnchantRecipeCatalog$School.EARTH);
        ateg.put("er_lightning transmutation", SFEnchantRecipeCatalog$School.AIR);
        ateg.put("er_arcane transmutation", SFEnchantRecipeCatalog$School.ARCANE);
        ateg.put("er_necromancy transmutation", SFEnchantRecipeCatalog$School.NECROMANCY);
        ateg.put("er_spell chanting transmutation", SFEnchantRecipeCatalog$School.SPELLCHANTING);
        ateg.put("er_witchcraft transmutation", SFEnchantRecipeCatalog$School.WITCHCRAFT);
        ateh = new nkh[SFEnchantRecipeCatalog$School.values().length];
        atei = new nkh[7];
        atej = new HashMap();
        atek = new HashMap();
    }
}

