// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public final class qkj {
    private qkj() {
    }

    public static void aaa(aiq aiq2, azo[] azoArray, int n) {
        if (aiq2 == null || azoArray == null || SFSkillConstants.wdp <= 0 || !aiq2.awu() || aiq2.ayo() == null || aiq2.aek() == null) {
            return;
        }
        try {
            azl azl2 = (azl)SFEnchantmentConstants.chi().get(n);
            int n2 = azl2 != null && azl2.chg() > 0 ? azl2.chg() : n;
            aqw aqw2 = aiq2.ayo();
            int[] nArray = aqw2.btx();
            for (int i = 0; nArray != null && i < nArray.length; ++i) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(nArray[i]);
                int n3 = aqw2.euz(nArray[i]);
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew != null && n3 >= 0 ? sFComplexQuestDefinitionNew.getQuestDefinition(n3) : null;
                if (!qkj.aaa(sFSimpleQuestDefinitionNew, azoArray)) continue;
                SFGUID sFGUID = aqw2.aji(nArray[i]);
                SFGUID sFGUID2 = aqw2.ajj(nArray[i]);
                if (sFGUID == null || sFGUID2 == null) continue;
                gms gms2 = (gms)aiq2.getMessageDelegator().aap(10253, aiq2.getGUID(), sFGUID2);
                gms2.arp(sFGUID);
                gms2.bai(SFSkillConstants.wdp);
                gms2.baj(n2);
                gms2.aam(aiq2.aek());
                aiq2.getMessageDelegator().abd(gms2);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFQuestEnchantCredit", "notifyEnchantmentMade() " + String.valueOf(runtimeException));
        }
    }

    private static boolean aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, azo[] azoArray) {
        if (sFSimpleQuestDefinitionNew == null || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFSimpleQuestDefinitionNew.SkillName == null) {
            return false;
        }
        int n = SFSkillConstants.aqr(sFSimpleQuestDefinitionNew.SkillName);
        if (n <= 0 || !SFGamelogicInfo.sbz().adz(SFSkillConstants.wdp, n)) {
            return false;
        }
        String string = sFSimpleQuestDefinitionNew.RequiredEnchantment != null ? sFSimpleQuestDefinitionNew.RequiredEnchantment.trim() : "";
        for (int i = 0; i < azoArray.length; ++i) {
            if (i == 0 || azoArray[i] == null || azoArray[i].hgy <= 0) continue;
            if (string.length() == 0) {
                return true;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(azoArray[i].hgy);
            if (sFRecipeEnchantment == null || !string.equalsIgnoreCase(sFRecipeEnchantment.Name)) continue;
            return true;
        }
        return false;
    }
}

