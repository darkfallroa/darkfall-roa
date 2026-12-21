// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public final class roc {
    public static final int cozr = 1;

    private roc() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, fun fun2) {
        if (sFGUID2 == null) {
            nhv.aav(5, "SFSlayerNpcRoute", "forwardToServerLogic() no server logic for " + String.valueOf(sFGUID) + " - transaction " + fun2.yzq + " not sent.");
            return;
        }
        fun2.aal(sFGUID);
        fun2.bfa(sFGUID2);
        ekm2.abc(fun2);
    }

    public static boolean aaa(ccb ccb2, ekm ekm2, SFGUID sFGUID, fun fun2, int[] nArray, String string) {
        if (!roc.aaj(nArray, fun2.yzq)) {
            nhv.aav(5, "SFSlayerNpcRoute", string + " refused transaction " + fun2.yzq + " from " + String.valueOf(fun2.aej()) + " - not something this NPC does.");
            return false;
        }
        cbm cbm2 = ccb2.bba(fun2.aej().getNodeID());
        if (cbm2 == null || cbm2.och == null) {
            nhv.aav(3, "SFSlayerNpcRoute", string + " refused transaction " + fun2.yzq + " from node " + fun2.aej().getNodeID() + " - no open session with this NPC.");
            return false;
        }
        fun2.aal(sFGUID);
        fun2.bfa(cbm2.och);
        ekm2.abd(fun2);
        return true;
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, cbm cbm2, int n, int n2) {
        if (cbm2 == null || cbm2.och == null) {
            return;
        }
        fun fun2 = (fun)ekm2.aap(11781, sFGUID, cbm2.och);
        fun2.yzq = n;
        fun2.SkillType = n2;
        ekm2.abd(fun2);
    }

    public static void aaa(aiq aiq2, fun fun2) {
        if (aiq2 == null) {
            nhv.aav(5, "SFSlayerNpcRoute", "execute() no PSO for transaction " + fun2.yzq);
            return;
        }
        if (fun2.aej() == null || !roc.fgr(fun2.aej().getNodeID())) {
            nhv.aav(5, "SFSlayerNpcRoute", "execute() refused transaction " + fun2.yzq + " for " + aiq2.awb() + " - it did not come from a server node (" + String.valueOf(fun2.aej()) + ").");
            return;
        }
        switch (fun2.yzq) {
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 12: 
            case 14: {
                rny rny2 = aiq2.uvx();
                if (rny2 == null) {
                    nhv.aav(5, "SFSlayerNpcRoute", "execute() no slayer manager for " + aiq2.awb());
                    return;
                }
                if (fun2.yzq == 6) {
                    if (!rny2.ffy(fun2.SkillType)) {
                        nhv.aav(3, "SFSlayerNpcRoute", "execute() " + aiq2.awb() + " asked for contract " + fun2.SkillType + ", which was not dealt to them - refused");
                        aiq2.aaa("[Slayer] That contract is not posted for you here any more.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
                        return;
                    }
                    rny2.ffr(fun2.SkillType);
                } else if (fun2.yzq == 11) {
                    rny2.ffx(fun2.SkillType);
                } else if (fun2.yzq == 12) {
                    rny2.xhu();
                } else if (fun2.yzq == 14) {
                    rny2.ffq(fun2.SkillType);
                } else if (fun2.yzq == 7) {
                    rny2.bxp(false);
                    if (fun2.SkillType != 1) {
                        rny2.xhy();
                    }
                } else {
                    rny2.apa(fun2.SkillType, fun2.aigp);
                }
                return;
            }
            case 13: {
                aiq2.uvz().abe(fun2.SkillType, fun2.yzx, fun2.aigp, fun2.ork);
                return;
            }
            case 9: 
            case 10: {
                qta qta2 = aiq2.vin();
                if (qta2 == null) {
                    nhv.aav(5, "SFSlayerNpcRoute", "execute() no mastery manager for " + aiq2.awb());
                    return;
                }
                if (fun2.yzq == 9) {
                    qta2.xdo();
                } else {
                    qta2.xdp();
                }
                return;
            }
        }
        nhv.aav(5, "SFSlayerNpcRoute", "execute() unknown transaction " + fun2.yzq + " for " + aiq2.awb());
    }

    public static boolean fgr(int n) {
        return n >= 0 && n <= 1023;
    }

    public static boolean fgs(int n) {
        if (n == 14) {
            return true;
        }
        return n >= 6 && n <= 13;
    }

    private static boolean aaj(int[] nArray, int n) {
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n) continue;
            return true;
        }
        return false;
    }
}

