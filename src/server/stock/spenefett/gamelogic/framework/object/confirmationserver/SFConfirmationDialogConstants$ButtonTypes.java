// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.confirmationserver;

public final class SFConfirmationDialogConstants$ButtonTypes
extends Enum {
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes ACCEPT;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes DECLINE;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes IGNORE;
    private static final /* synthetic */ SFConfirmationDialogConstants$ButtonTypes[] kju;
    static final /* synthetic */ boolean s;

    public static SFConfirmationDialogConstants$ButtonTypes[] values() {
        return (SFConfirmationDialogConstants$ButtonTypes[])kju.clone();
    }

    public static SFConfirmationDialogConstants$ButtonTypes valueOf(String string) {
        return Enum.valueOf(SFConfirmationDialogConstants$ButtonTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFConfirmationDialogConstants$ButtonTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFConfirmationDialogConstants$ButtonTypes getForgivenessButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irq.length) {
            dkh.c(5, "ButtonTypes", "getForgivenessButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irq[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPartyInviteButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irr.length) {
            dkh.c(5, "ButtonTypes", "getPartyInviteButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irr[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPartyOfferQuestButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irt.length) {
            dkh.c(5, "ButtonTypes", "getPartyOfferQuestButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irt[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getRecallButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.iru.length) {
            dkh.c(5, "ButtonTypes", "getRecallButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.iru[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getReviveButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irv.length) {
            dkh.c(5, "ButtonTypes", "getReviveButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irv[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getTradingInviteButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irw.length) {
            dkh.c(5, "ButtonTypes", "getTradingInviteButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irw[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getHouseUpgradeButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irx.length) {
            dkh.c(5, "ButtonTypes", "getHouseUpgradeButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irx[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getTenantAcceptanceButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.iry.length) {
            dkh.c(5, "ButtonTypes", "getTenantAcceptanceButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.iry[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getHouseTransferButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irz.length) {
            dkh.c(5, "ButtonTypes", "getHouseTransferButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irz[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getClanApplicationButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irA.length) {
            dkh.c(5, "ButtonTypes", "getClanApplicationButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irA[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPersonalTradeRouteButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irB.length) {
            dkh.c(5, "ButtonTypes", "getPersonalTradeRouteButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irB[n2]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getClanInviteButtonType(int n2) {
        if (n2 < 0) {
            return DECLINE;
        }
        if (n2 >= hnm.irs.length) {
            dkh.c(5, "ButtonTypes", "getClanInviteButtonType() Ordinal is invalid.");
            if (!s) {
                throw new AssertionError();
            }
            return DECLINE;
        }
        return SFConfirmationDialogConstants$ButtonTypes.pZ(hnm.irs[n2]);
    }

    private static SFConfirmationDialogConstants$ButtonTypes pZ(String string) {
        SFConfirmationDialogConstants$ButtonTypes[] sFConfirmationDialogConstants$ButtonTypesArray = SFConfirmationDialogConstants$ButtonTypes.values();
        int n2 = sFConfirmationDialogConstants$ButtonTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFConfirmationDialogConstants$ButtonTypesArray[i2].name().equals(string)) continue;
            return sFConfirmationDialogConstants$ButtonTypesArray[i2];
        }
        return null;
    }

    static {
        s = !hnm.class.desiredAssertionStatus();
        ACCEPT = new SFConfirmationDialogConstants$ButtonTypes("ACCEPT", 0);
        DECLINE = new SFConfirmationDialogConstants$ButtonTypes("DECLINE", 1);
        IGNORE = new SFConfirmationDialogConstants$ButtonTypes("IGNORE", 2);
        kju = new SFConfirmationDialogConstants$ButtonTypes[]{ACCEPT, DECLINE, IGNORE};
    }
}

