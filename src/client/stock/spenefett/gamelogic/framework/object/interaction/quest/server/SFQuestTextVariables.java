// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.server;

public final class SFQuestTextVariables
extends Enum {
    public static final /* enum */ SFQuestTextVariables PLAYER_NAME = new SFQuestTextVariables("PLAYER_NAME", 0);
    public static final /* enum */ SFQuestTextVariables CHARACTER_RACE = new SFQuestTextVariables("CHARACTER_RACE", 1);
    public static final /* enum */ SFQuestTextVariables CLAN_NAME = new SFQuestTextVariables("CLAN_NAME", 2);
    public static final /* enum */ SFQuestTextVariables PLAYER_FIRST_NAME = new SFQuestTextVariables("PLAYER_FIRST_NAME", 3);
    public static final /* enum */ SFQuestTextVariables PLAYER_LAST_NAME = new SFQuestTextVariables("PLAYER_LAST_NAME", 4);
    public static final /* enum */ SFQuestTextVariables MAIN_TITLE = new SFQuestTextVariables("MAIN_TITLE", 5);
    public static final /* enum */ SFQuestTextVariables ALFAR_NEGATIVE = new SFQuestTextVariables("ALFAR_NEGATIVE", 6);
    public static final /* enum */ SFQuestTextVariables ALFAR_POSITIVE = new SFQuestTextVariables("ALFAR_POSITIVE", 7);
    public static final /* enum */ SFQuestTextVariables ALIGNMENT_EVIL_NEGATIVE = new SFQuestTextVariables("ALIGNMENT_EVIL_NEGATIVE", 8);
    public static final /* enum */ SFQuestTextVariables ALIGNMENT_EVIL_POSITIVE = new SFQuestTextVariables("ALIGNMENT_EVIL_POSITIVE", 9);
    public static final /* enum */ SFQuestTextVariables ALIGNMENT_GOOD_NEGATIVE = new SFQuestTextVariables("ALIGNMENT_GOOD_NEGATIVE", 10);
    public static final /* enum */ SFQuestTextVariables ALIGNMENT_GOOD_POSITIVE = new SFQuestTextVariables("ALIGNMENT_GOOD_POSITIVE", 11);
    public static final /* enum */ SFQuestTextVariables DWARF_NEGATIVE = new SFQuestTextVariables("DWARF_NEGATIVE", 12);
    public static final /* enum */ SFQuestTextVariables DWARF_POSITIVE = new SFQuestTextVariables("DWARF_POSITIVE", 13);
    public static final /* enum */ SFQuestTextVariables ELF_NEGATIVE = new SFQuestTextVariables("ELF_NEGATIVE", 14);
    public static final /* enum */ SFQuestTextVariables ELF_POSITIVE = new SFQuestTextVariables("ELF_POSITIVE", 15);
    public static final /* enum */ SFQuestTextVariables HUMAN_NEGATIVE = new SFQuestTextVariables("HUMAN_NEGATIVE", 16);
    public static final /* enum */ SFQuestTextVariables HUMAN_POSITIVE = new SFQuestTextVariables("HUMAN_POSITIVE", 17);
    public static final /* enum */ SFQuestTextVariables MAHIRIM_NEGATIVE = new SFQuestTextVariables("MAHIRIM_NEGATIVE", 18);
    public static final /* enum */ SFQuestTextVariables MAHIRIM_POSITIVE = new SFQuestTextVariables("MAHIRIM_POSITIVE", 19);
    public static final /* enum */ SFQuestTextVariables ORC_NEGATIVE = new SFQuestTextVariables("ORC_NEGATIVE", 20);
    public static final /* enum */ SFQuestTextVariables ORC_POSITIVE = new SFQuestTextVariables("ORC_POSITIVE", 21);
    public static final /* enum */ SFQuestTextVariables FEMALE_NEGATIVE = new SFQuestTextVariables("FEMALE_NEGATIVE", 22);
    public static final /* enum */ SFQuestTextVariables FEMALE_POSITIVE = new SFQuestTextVariables("FEMALE_POSITIVE", 23);
    public static final /* enum */ SFQuestTextVariables MALE_NEGATIVE = new SFQuestTextVariables("MALE_NEGATIVE", 24);
    public static final /* enum */ SFQuestTextVariables MALE_POSITIVE = new SFQuestTextVariables("MALE_POSITIVE", 25);
    public static final /* enum */ SFQuestTextVariables COMPLEX_QUEST_START_TEXT = new SFQuestTextVariables("COMPLEX_QUEST_START_TEXT", 26);
    public static final SFQuestTextVariables[] Values;
    private static final /* synthetic */ SFQuestTextVariables[] nzx;

    public static SFQuestTextVariables[] values() {
        return (SFQuestTextVariables[])nzx.clone();
    }

    public static SFQuestTextVariables valueOf(String string) {
        return Enum.valueOf(SFQuestTextVariables.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFQuestTextVariables() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFQuestTextVariables.getValueCount();
    }

    public static final SFQuestTextVariables getValueByOrdinal(int n) {
        if (n < 0 || n >= SFQuestTextVariables.getValueCount()) {
            return null;
        }
        return Values[n];
    }

    public int getRaceType() {
        switch (this.ordinal()) {
            case 6: 
            case 7: {
                return 1;
            }
            case 16: 
            case 17: {
                return 3;
            }
            case 14: 
            case 15: {
                return 5;
            }
            case 20: 
            case 21: {
                return 6;
            }
            case 12: 
            case 13: {
                return 2;
            }
            case 18: 
            case 19: {
                return 4;
            }
        }
        return -1;
    }

    public int getAlignmentType() {
        switch (this.ordinal()) {
            case 8: 
            case 9: {
                return -1;
            }
            case 10: 
            case 11: {
                return 0;
            }
        }
        return Integer.MAX_VALUE;
    }

    public static final SFQuestTextVariables getValueByString(String string) {
        if (string.equals(SFQuestTextVariables.getName(PLAYER_NAME))) {
            return PLAYER_NAME;
        }
        if (string.equals(SFQuestTextVariables.getName(CHARACTER_RACE))) {
            return CHARACTER_RACE;
        }
        if (string.equals(SFQuestTextVariables.getName(CLAN_NAME))) {
            return CLAN_NAME;
        }
        if (string.equals(SFQuestTextVariables.getName(PLAYER_FIRST_NAME))) {
            return PLAYER_FIRST_NAME;
        }
        if (string.equals(SFQuestTextVariables.getName(PLAYER_LAST_NAME))) {
            return PLAYER_LAST_NAME;
        }
        if (string.equals(SFQuestTextVariables.getName(MAIN_TITLE))) {
            return MAIN_TITLE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALFAR_NEGATIVE))) {
            return ALFAR_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALFAR_POSITIVE))) {
            return ALFAR_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALIGNMENT_EVIL_NEGATIVE))) {
            return ALIGNMENT_EVIL_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALIGNMENT_EVIL_POSITIVE))) {
            return ALIGNMENT_EVIL_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALIGNMENT_GOOD_NEGATIVE))) {
            return ALIGNMENT_GOOD_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ALIGNMENT_GOOD_POSITIVE))) {
            return ALIGNMENT_GOOD_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(DWARF_NEGATIVE))) {
            return DWARF_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(DWARF_POSITIVE))) {
            return DWARF_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(HUMAN_NEGATIVE))) {
            return HUMAN_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(HUMAN_POSITIVE))) {
            return HUMAN_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ORC_NEGATIVE))) {
            return ORC_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ORC_POSITIVE))) {
            return ORC_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ELF_NEGATIVE))) {
            return ELF_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(ELF_POSITIVE))) {
            return ELF_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(MAHIRIM_NEGATIVE))) {
            return MAHIRIM_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(MAHIRIM_POSITIVE))) {
            return MAHIRIM_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(FEMALE_NEGATIVE))) {
            return FEMALE_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(FEMALE_POSITIVE))) {
            return FEMALE_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(MALE_NEGATIVE))) {
            return MALE_NEGATIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(MALE_POSITIVE))) {
            return MALE_POSITIVE;
        }
        if (string.equals(SFQuestTextVariables.getName(COMPLEX_QUEST_START_TEXT))) {
            return COMPLEX_QUEST_START_TEXT;
        }
        return null;
    }

    public static final String getName(SFQuestTextVariables sFQuestTextVariables) {
        switch (sFQuestTextVariables.ordinal()) {
            case 0: {
                return "PlayerName";
            }
            case 1: {
                return "CharacterRace";
            }
            case 2: {
                return "ClanName";
            }
            case 3: {
                return "PlayerFirstName";
            }
            case 4: {
                return "PlayerLastName";
            }
            case 5: {
                return "MainTitle";
            }
            case 6: {
                return "AlfarNegative";
            }
            case 7: {
                return "AlfarPositive";
            }
            case 8: {
                return "AlignmentEvilNegative";
            }
            case 9: {
                return "AlignmentEvilPositive";
            }
            case 10: {
                return "AlignmentGoodNegative";
            }
            case 11: {
                return "AlignmentGoodPositive";
            }
            case 12: {
                return "DwarfNegative";
            }
            case 13: {
                return "DwarfPositive";
            }
            case 14: {
                return "ElfNegative";
            }
            case 15: {
                return "ElfPositive";
            }
            case 16: {
                return "HumanNegative";
            }
            case 17: {
                return "HumanPositive";
            }
            case 18: {
                return "MahirimNegative";
            }
            case 19: {
                return "MahirimPositive";
            }
            case 20: {
                return "OrcNegative";
            }
            case 21: {
                return "OrcPositive";
            }
            case 22: {
                return "FemaleNegative";
            }
            case 23: {
                return "FemalePositive";
            }
            case 24: {
                return "MaleNegative";
            }
            case 25: {
                return "MalePositive";
            }
            case 26: {
                return "ComplexQuestStartText";
            }
        }
        return "";
    }

    public String getName() {
        switch (this.ordinal()) {
            case 6: {
                return "AlfarNegative";
            }
            case 7: {
                return "AlfarPositive";
            }
            case 8: {
                return "AlignmentEvilNegative";
            }
            case 9: {
                return "AlignmentEvilPositive";
            }
            case 10: {
                return "AlignmentGoodNegative";
            }
            case 11: {
                return "AlignmentGoodPositive";
            }
            case 12: {
                return "DwarfNegative";
            }
            case 13: {
                return "DwarfPositive";
            }
            case 14: {
                return "ElfNegative";
            }
            case 15: {
                return "ElfPositive";
            }
            case 16: {
                return "HumanNegative";
            }
            case 17: {
                return "HumanPositive";
            }
            case 18: {
                return "MahirimNegative";
            }
            case 19: {
                return "MahirimPositive";
            }
            case 20: {
                return "OrcNegative";
            }
            case 21: {
                return "OrcPositive";
            }
            case 22: {
                return "FemaleNegative";
            }
            case 23: {
                return "FemalePositive";
            }
            case 24: {
                return "MaleNegative";
            }
            case 25: {
                return "MalePositive";
            }
            case 26: {
                return "ComplexQuestStartText";
            }
        }
        return "";
    }

    private static /* synthetic */ SFQuestTextVariables[] fig() {
        return new SFQuestTextVariables[]{PLAYER_NAME, CHARACTER_RACE, CLAN_NAME, PLAYER_FIRST_NAME, PLAYER_LAST_NAME, MAIN_TITLE, ALFAR_NEGATIVE, ALFAR_POSITIVE, ALIGNMENT_EVIL_NEGATIVE, ALIGNMENT_EVIL_POSITIVE, ALIGNMENT_GOOD_NEGATIVE, ALIGNMENT_GOOD_POSITIVE, DWARF_NEGATIVE, DWARF_POSITIVE, ELF_NEGATIVE, ELF_POSITIVE, HUMAN_NEGATIVE, HUMAN_POSITIVE, MAHIRIM_NEGATIVE, MAHIRIM_POSITIVE, ORC_NEGATIVE, ORC_POSITIVE, FEMALE_NEGATIVE, FEMALE_POSITIVE, MALE_NEGATIVE, MALE_POSITIVE, COMPLEX_QUEST_START_TEXT};
    }

    static {
        nzx = SFQuestTextVariables.fig();
        Values = (SFQuestTextVariables[])SFQuestTextVariables.class.getEnumConstants();
    }
}

