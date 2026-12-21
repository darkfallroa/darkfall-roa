// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGamelogicInfo;

public final class reo {
    private static final String cmde = "SFTutorialCompletionReward";
    public static final int cmdf = 21420;
    public static final int cmdg = 21040;
    public static final String cmdh = "tutorial_graduate";
    private static final String cmdi = "tutorial_graduation_reward";

    private reo() {
    }

    public static boolean aau(aiq aiq2) {
        if (aiq2 == null || !aiq2.awu() || aiq2.axi() == null) {
            return false;
        }
        if (rep.wmp()) {
            return false;
        }
        aqw aqw2 = aiq2.ayo();
        if (aqw2 == null) {
            return false;
        }
        if (aqw2.eva(21040)) {
            return true;
        }
        if (!aqw2.eva(21039) || !aqw2.eva(21420)) {
            return false;
        }
        ddr[] ddrArray = reo.aav(aiq2);
        if (ddrArray == null) {
            return false;
        }
        aqw2.ajl(21040);
        if (SFGamelogicServerStatus.atr().ats()) {
            aiq2.dqj.act(aqw2.btz());
        }
        aiq2.axi().has().aaa(ddrArray);
        aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ON_SCREEN_MEDIUM, new nmc(cmdi));
        nhv.aav(2, cmde, "grantIfDue() Gave the Dawnshore completion kit (" + ddrArray.length + " stacks) to " + aiq2.awb() + " (" + String.valueOf(aiq2.getGUID()) + ")");
        return true;
    }

    private static ddr[] aav(aiq aiq2) {
        int n;
        ddr[] ddrArray;
        String string = reo.afh(aiq2.axu());
        String string2 = "tutorial_graduate_" + string;
        Map map2 = SFGamelogicInfo.sdc();
        ddr[] ddrArray2 = map2 != null ? (ddr[])map2.get(cmdh) : null;
        ddr[] ddrArray3 = ddrArray = map2 != null && string != null ? (ddr[])map2.get(string2) : null;
        if (ddrArray2 == null || ddrArray2.length == 0 || ddrArray == null || ddrArray.length == 0) {
            nhv.aav(5, cmde, "buildKit() 'tutorial_graduate' or '" + string2 + "' is missing from the gamelogic configuration - " + aiq2.awb() + " is due the Dawnshore completion kit and gets nothing until it is there.");
            return null;
        }
        ddr[] ddrArray4 = new ddr[ddrArray2.length + ddrArray.length];
        for (n = 0; n < ddrArray2.length; ++n) {
            ddrArray4[n] = ddrArray2[n].ifo();
        }
        for (n = 0; n < ddrArray.length; ++n) {
            ddrArray4[ddrArray2.length + n] = ddrArray[n].ifo();
        }
        return ddrArray4;
    }

    private static String afh(int n) {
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
}

