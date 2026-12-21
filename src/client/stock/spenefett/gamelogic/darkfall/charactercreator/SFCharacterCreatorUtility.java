// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class SFCharacterCreatorUtility {
    public static final int aua = 15;
    public static final int aub = 3;
    public static final int auc = 0;
    public static final String aud = "^[A-Za-z][a-z0-9]+$";
    public static final int atqb = 15;
    public static final int atqc = 3;
    public static final String cdwf = "^[A-Za-z]+(?:[' ][A-Za-z]+)*$";
    public static List aue;

    private SFCharacterCreatorUtility() {
    }

    private static int abk(String string) {
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            if (!Character.isDigit(string.charAt(i))) continue;
            ++n;
        }
        return n;
    }

    public static SFCharacterCreatorUtility$SFNameCheckResult aaa(String string, String string2, SFPlayerAccessLevelType sFPlayerAccessLevelType, Collection collection) {
        Object object;
        if (string == null || string2 == null) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        if ((string + " " + string2).equalsIgnoreCase("Game Master")) {
            return SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord;
        }
        if (!(sFPlayerAccessLevelType != null && sFPlayerAccessLevelType.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal() || string.length() >= 3 && string2.length() >= 3)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        if (!Pattern.matches(aud, string) || !Pattern.matches(aud, string2)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters;
        }
        if (string.length() > 15 || string2.length() > 15) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooLong;
        }
        int n = SFCharacterCreatorUtility.abk(string);
        if (n > 0) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits;
        }
        n = SFCharacterCreatorUtility.abk(string2);
        if (n > 0) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits;
        }
        if (sFPlayerAccessLevelType == null || sFPlayerAccessLevelType.ordinal() < SFPlayerAccessLevelType.ADMIN.ordinal()) {
            if (aue == null || aue.isEmpty()) {
                SFCharacterCreatorUtility.ahh();
            }
            object = string.toLowerCase();
            String string3 = string2.toLowerCase();
            for (String string4 : aue) {
                if (!((String)object).contains(string4) && !string3.contains(string4)) continue;
                return SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord;
            }
        }
        if (collection != null && collection.contains(((String)(object = string + " " + string2)).toLowerCase())) {
            return SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse;
        }
        return SFCharacterCreatorUtility$SFNameCheckResult.NameOK;
    }

    public static SFCharacterCreatorUtility$SFNameCheckResult aaa(String string, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        if (string == null) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        String string2 = string.trim();
        if (string2.length() < 3) {
            return SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough;
        }
        if (string2.length() > 15) {
            return SFCharacterCreatorUtility$SFNameCheckResult.TooLong;
        }
        if (!Pattern.matches(cdwf, string2)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters;
        }
        if (string2.equalsIgnoreCase("Game Master")) {
            return SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord;
        }
        if (sFPlayerAccessLevelType == null || sFPlayerAccessLevelType.ordinal() < SFPlayerAccessLevelType.ADMIN.ordinal()) {
            if (aue == null || aue.isEmpty()) {
                SFCharacterCreatorUtility.ahh();
            }
            String string3 = string2.toLowerCase();
            for (String string4 : aue) {
                if (!string3.contains(string4)) continue;
                return SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord;
            }
        }
        return SFCharacterCreatorUtility$SFNameCheckResult.NameOK;
    }

    private static boolean aad(String string, String string2) {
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
        return Pattern.matches(aud, string) && Pattern.matches(aud, string2);
    }

    private static boolean aae(String string, String string2) {
        if (!SFCharacterCreatorUtility.aad(string, string2)) {
            return false;
        }
        if (aue == null || aue.isEmpty()) {
            SFCharacterCreatorUtility.ahh();
        }
        string = string.trim().toLowerCase();
        string2 = string2.trim().toLowerCase();
        for (String string3 : aue) {
            if (!string.contains(string3) && !string2.contains(string3)) continue;
            return false;
        }
        return true;
    }

    private static void ahh() {
        luw luw2 = new luw();
        List list = luw2.qoq();
        if (list == null) {
            return;
        }
        aue = list;
    }

    private static String aaa(String string, char[] cArray) {
        int n;
        int n2 = n = cArray == null ? -1 : cArray.length;
        if (string == null || string.length() == 0 || n == 0) {
            return string;
        }
        int n3 = string.length();
        StringBuffer stringBuffer = new StringBuffer(n3);
        boolean bl = true;
        for (int i = 0; i < n3; ++i) {
            char c = string.charAt(i);
            if (SFCharacterCreatorUtility.aaa(c, cArray)) {
                stringBuffer.append(c);
                bl = true;
                continue;
            }
            if (bl) {
                stringBuffer.append(Character.toTitleCase(c));
                bl = false;
                continue;
            }
            stringBuffer.append(c);
        }
        return stringBuffer.toString();
    }

    private static boolean aaa(char c, char[] cArray) {
        if (cArray == null) {
            return Character.isWhitespace(c);
        }
        int n = cArray.length;
        for (int i = 0; i < n; ++i) {
            if (c != cArray[i]) continue;
            return true;
        }
        return false;
    }

    public static String abl(String string) {
        return SFCharacterCreatorUtility.aab(string, null);
    }

    private static String aab(String string, char[] cArray) {
        int n;
        int n2 = n = cArray == null ? -1 : cArray.length;
        if (string == null || string.length() == 0 || n == 0) {
            return string;
        }
        string = string.toLowerCase();
        return SFCharacterCreatorUtility.aaa(string, cArray);
    }
}

