// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class ehz {
    public static final int fmX = 20;
    public static final int fmY = 3;
    public static final int fmZ = 2;
    public static final String fna = "^[a-zA-Z0-9]+$";
    public static List fnb;

    private ehz() {
    }

    private static int hY(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (!Character.isDigit(string.charAt(i2))) continue;
            ++n2;
        }
        return n2;
    }

    public static SFCharacterCreatorUtility$SFNameCheckResult a(String string, String string2, SFPlayerAccessLevelType sFPlayerAccessLevelType, Collection collection) {
        String string3;
        if (string == null || string2 == null) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        if (!(sFPlayerAccessLevelType != null && sFPlayerAccessLevelType.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal() || string.length() >= 3 && string2.length() >= 3)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        if (!Pattern.matches(fna, string) || !Pattern.matches(fna, string2)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters;
        }
        if (string.length() > 20 || string2.length() > 20) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooLong;
        }
        int n2 = ehz.hY(string);
        if (n2 > 2) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits;
        }
        n2 = ehz.hY(string2);
        if (n2 > 2) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits;
        }
        if (sFPlayerAccessLevelType == null || sFPlayerAccessLevelType.ordinal() < SFPlayerAccessLevelType.ADMIN.ordinal()) {
            if (fnb == null || fnb.isEmpty()) {
                ehz.aDb();
            }
            string3 = string.toLowerCase();
            String string4 = string2.toLowerCase();
            for (String string5 : fnb) {
                if (!string3.contains(string5) && !string4.contains(string5)) continue;
                return SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord;
            }
        }
        if (collection != null && collection.contains((string3 = string + " " + string2).toLowerCase())) {
            return SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse;
        }
        return SFCharacterCreatorUtility$SFNameCheckResult.NameOK;
    }

    private static boolean s(String string, String string2) {
        if (string == null || string2 == null) {
            return false;
        }
        String string3 = string.trim();
        String string4 = string2.trim();
        if (!string3.equals(string) || !string4.equals(string2)) {
            return false;
        }
        string = string.trim().toLowerCase();
        string2 = string2.trim().toLowerCase();
        if (string.isEmpty() || string2.isEmpty()) {
            return false;
        }
        return Pattern.matches(fna, string) && Pattern.matches(fna, string2);
    }

    private static boolean t(String string, String string2) {
        if (!ehz.s(string, string2)) {
            return false;
        }
        if (fnb == null || fnb.isEmpty()) {
            ehz.aDb();
        }
        string = string.trim().toLowerCase();
        string2 = string2.trim().toLowerCase();
        for (String string3 : fnb) {
            if (!string.contains(string3) && !string2.contains(string3)) continue;
            return false;
        }
        return true;
    }

    private static void aDb() {
        lb lb2 = new lb();
        List list = lb2.hm();
        if (list == null) {
            return;
        }
        fnb = list;
    }
}

