// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.server;

public enum SFQuestTextVariables {
    PLAYER_NAME,
    CHARACTER_RACE,
    CLAN_NAME,
    PLAYER_FIRST_NAME,
    PLAYER_LAST_NAME,
    MAIN_TITLE,
    ALFAR_NEGATIVE,
    ALFAR_POSITIVE,
    ALIGNMENT_EVIL_NEGATIVE,
    ALIGNMENT_EVIL_POSITIVE,
    ALIGNMENT_GOOD_NEGATIVE,
    ALIGNMENT_GOOD_POSITIVE,
    DWARF_NEGATIVE,
    DWARF_POSITIVE,
    ELF_NEGATIVE,
    ELF_POSITIVE,
    HUMAN_NEGATIVE,
    HUMAN_POSITIVE,
    MAHIRIM_NEGATIVE,
    MAHIRIM_POSITIVE,
    ORC_NEGATIVE,
    ORC_POSITIVE,
    FEMALE_NEGATIVE,
    FEMALE_POSITIVE,
    MALE_NEGATIVE,
    MALE_POSITIVE,
    COMPLEX_QUEST_START_TEXT;

    public static final SFQuestTextVariables[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFQuestTextVariables.getValueCount();
    }

    public static final SFQuestTextVariables getValueByOrdinal(int n2) {
        if (n2 < 0 || n2 >= SFQuestTextVariables.getValueCount()) {
            return null;
        }
        return Values[n2];
    }

    public int getRaceType() {
        switch (this) {
            case ALFAR_NEGATIVE: 
            case ALFAR_POSITIVE: {
                return 1;
            }
            case HUMAN_NEGATIVE: 
            case HUMAN_POSITIVE: {
                return 3;
            }
            case ELF_NEGATIVE: 
            case ELF_POSITIVE: {
                return 5;
            }
            case ORC_NEGATIVE: 
            case ORC_POSITIVE: {
                return 6;
            }
            case DWARF_NEGATIVE: 
            case DWARF_POSITIVE: {
                return 2;
            }
            case MAHIRIM_NEGATIVE: 
            case MAHIRIM_POSITIVE: {
                return 4;
            }
        }
        return -1;
    }

    public int getAlignmentType() {
        switch (this) {
            case ALIGNMENT_EVIL_NEGATIVE: 
            case ALIGNMENT_EVIL_POSITIVE: {
                return -1;
            }
            case ALIGNMENT_GOOD_NEGATIVE: 
            case ALIGNMENT_GOOD_POSITIVE: {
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
        switch (sFQuestTextVariables) {
            case PLAYER_NAME: {
                return "PlayerName";
            }
            case CHARACTER_RACE: {
                return "CharacterRace";
            }
            case CLAN_NAME: {
                return "ClanName";
            }
            case PLAYER_FIRST_NAME: {
                return "PlayerFirstName";
            }
            case PLAYER_LAST_NAME: {
                return "PlayerLastName";
            }
            case MAIN_TITLE: {
                return "MainTitle";
            }
            case ALFAR_NEGATIVE: {
                return "AlfarNegative";
            }
            case ALFAR_POSITIVE: {
                return "AlfarPositive";
            }
            case ALIGNMENT_EVIL_NEGATIVE: {
                return "AlignmentEvilNegative";
            }
            case ALIGNMENT_EVIL_POSITIVE: {
                return "AlignmentEvilPositive";
            }
            case ALIGNMENT_GOOD_NEGATIVE: {
                return "AlignmentGoodNegative";
            }
            case ALIGNMENT_GOOD_POSITIVE: {
                return "AlignmentGoodPositive";
            }
            case DWARF_NEGATIVE: {
                return "DwarfNegative";
            }
            case DWARF_POSITIVE: {
                return "DwarfPositive";
            }
            case ELF_NEGATIVE: {
                return "ElfNegative";
            }
            case ELF_POSITIVE: {
                return "ElfPositive";
            }
            case HUMAN_NEGATIVE: {
                return "HumanNegative";
            }
            case HUMAN_POSITIVE: {
                return "HumanPositive";
            }
            case MAHIRIM_NEGATIVE: {
                return "MahirimNegative";
            }
            case MAHIRIM_POSITIVE: {
                return "MahirimPositive";
            }
            case ORC_NEGATIVE: {
                return "OrcNegative";
            }
            case ORC_POSITIVE: {
                return "OrcPositive";
            }
            case FEMALE_NEGATIVE: {
                return "FemaleNegative";
            }
            case FEMALE_POSITIVE: {
                return "FemalePositive";
            }
            case MALE_NEGATIVE: {
                return "MaleNegative";
            }
            case MALE_POSITIVE: {
                return "MalePositive";
            }
            case COMPLEX_QUEST_START_TEXT: {
                return "ComplexQuestStartText";
            }
        }
        return "";
    }

    public String getName() {
        switch (this) {
            case ALFAR_NEGATIVE: {
                return "AlfarNegative";
            }
            case ALFAR_POSITIVE: {
                return "AlfarPositive";
            }
            case ALIGNMENT_EVIL_NEGATIVE: {
                return "AlignmentEvilNegative";
            }
            case ALIGNMENT_EVIL_POSITIVE: {
                return "AlignmentEvilPositive";
            }
            case ALIGNMENT_GOOD_NEGATIVE: {
                return "AlignmentGoodNegative";
            }
            case ALIGNMENT_GOOD_POSITIVE: {
                return "AlignmentGoodPositive";
            }
            case DWARF_NEGATIVE: {
                return "DwarfNegative";
            }
            case DWARF_POSITIVE: {
                return "DwarfPositive";
            }
            case ELF_NEGATIVE: {
                return "ElfNegative";
            }
            case ELF_POSITIVE: {
                return "ElfPositive";
            }
            case HUMAN_NEGATIVE: {
                return "HumanNegative";
            }
            case HUMAN_POSITIVE: {
                return "HumanPositive";
            }
            case MAHIRIM_NEGATIVE: {
                return "MahirimNegative";
            }
            case MAHIRIM_POSITIVE: {
                return "MahirimPositive";
            }
            case ORC_NEGATIVE: {
                return "OrcNegative";
            }
            case ORC_POSITIVE: {
                return "OrcPositive";
            }
            case FEMALE_NEGATIVE: {
                return "FemaleNegative";
            }
            case FEMALE_POSITIVE: {
                return "FemalePositive";
            }
            case MALE_NEGATIVE: {
                return "MaleNegative";
            }
            case MALE_POSITIVE: {
                return "MalePositive";
            }
            case COMPLEX_QUEST_START_TEXT: {
                return "ComplexQuestStartText";
            }
        }
        return "";
    }

    static {
        Values = (SFQuestTextVariables[])SFQuestTextVariables.class.getEnumConstants();
    }
}

