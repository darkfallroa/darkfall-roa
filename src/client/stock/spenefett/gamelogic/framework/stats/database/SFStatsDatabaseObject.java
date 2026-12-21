// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.database;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject$PlayerLoginCharacterStateTable;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject$TileIDsNamesTable;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class SFStatsDatabaseObject {
    private static final SimpleDateFormat aatp = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

    public static String atc(String string) {
        return (String)(string == null ? "" : string + ".") + "GameID = " + SFDarkfallConfig.abkw + " AND " + (String)(string == null ? "" : string + ".") + "WorldID = " + SFDarkfallConfig.abkx;
    }

    public static String aaa(Enum enum_, String string) {
        return enum_ == null ? null : (String)(string == null ? "" : string + ".") + enum_.name();
    }

    public static String aaa(Enum[] enumArray, String string) {
        if (enumArray == null || enumArray.length == 0) {
            return null;
        }
        boolean bl = string != null;
        String string2 = string + ".";
        String string3 = (String)(bl ? string2 : "") + enumArray[0].name();
        for (int i = 1; i < enumArray.length; ++i) {
            string3 = string3 + ", " + (String)(bl ? string2 : "") + enumArray[i].name();
        }
        return string3;
    }

    public static String agw(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "Invalid Position";
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            string = SFStatsDatabaseObject.aoj("Invalid Position");
        }
        return string;
    }

    public static boolean aab(noj noj2) {
        return noj2 == null || noj2.sqi() || !(noj2 instanceof nom) ? false : ((nom)noj2).getValue() != 0;
    }

    public static String aac(noj noj2) {
        return noj2 == null || noj2.sqi() || !(noj2 instanceof noq) ? null : ((noq)noj2).exk();
    }

    public static int aad(noj noj2) {
        return noj2 == null || noj2.sqi() || !(noj2 instanceof nom) ? -1 : ((nom)noj2).getValue();
    }

    public static SFGUID aae(noj noj2) {
        if (noj2 == null || noj2.sqi() || !(noj2 instanceof non)) {
            return null;
        }
        long l = ((non)noj2).sqj();
        return l >= 0L ? SFGUID.fromLong(l) : net.boys;
    }

    public static Timestamp aaf(noj noj2) {
        if (noj2 == null || noj2.sqi() || !(noj2 instanceof noq)) {
            return null;
        }
        try {
            return new Timestamp(aatp.parse(((noq)noj2).exk()).getTime());
        }
        catch (ParseException parseException) {
            return null;
        }
    }

    public static SFVector3 aag(noj noj2) {
        if (noj2 == null || noj2.sqi() || !(noj2 instanceof noq)) {
            return null;
        }
        try {
            return SFVector3.parseVector3(((noq)noj2).exk());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static String khb() {
        return "UPDATE login_character_state SET " + SFStatsDatabaseObject.aaa(SFStatsDatabaseObject$PlayerLoginCharacterStateTable.State, null) + " = " + SFDarkfallConfig.bpjs + " WHERE " + SFStatsDatabaseObject.atc(null);
    }

    public static String khc() {
        return "DELETE FROM tileids_names";
    }

    public static String aaa(String[] stringArray, String[] stringArray2) {
        if (stringArray == null || stringArray2 == null || stringArray.length != stringArray2.length || stringArray.length == 0 || stringArray2.length == 0) {
            return null;
        }
        Object object = "";
        for (int i = 0; i < stringArray.length; ++i) {
            object = (String)object + "(" + SFStatsDatabaseObject.aoj(stringArray[i]) + ", " + SFStatsDatabaseObject.aoj(stringArray2[i]) + ")";
            if (i >= stringArray.length - 1) continue;
            object = (String)object + ", ";
        }
        return "INSERT INTO tileids_names(" + SFStatsDatabaseObject.aaa(SFStatsDatabaseObject$TileIDsNamesTable.values(), null) + ")VALUES " + (String)object;
    }

    public static String khd() {
        return "CALL startHighscoreManagement(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ")";
    }

    protected String aaa(char c, int n) {
        Object object = "";
        for (int i = 0; i < n; ++i) {
            object = (String)object + c;
        }
        return object;
    }

    public static String aoj(String string) {
        if (string == null || string.trim().isEmpty()) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArray = string.trim().toCharArray();
        block3: for (int i = 0; i < cArray.length; ++i) {
            switch (cArray[i]) {
                case '\"': 
                case '\'': 
                case '\\': {
                    stringBuffer.append("\\" + cArray[i]);
                    continue block3;
                }
                default: {
                    stringBuffer.append(cArray[i]);
                }
            }
        }
        return "'" + stringBuffer.toString() + "'";
    }
}

