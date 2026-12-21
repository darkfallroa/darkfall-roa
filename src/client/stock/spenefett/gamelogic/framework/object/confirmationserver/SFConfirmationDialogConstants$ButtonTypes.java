// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.confirmationserver;

import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;

public final class SFConfirmationDialogConstants$ButtonTypes
extends Enum {
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Accept;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Decline;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Ignore;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Forgive;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Punish;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Bindstone;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes House;
    public static final /* enum */ SFConfirmationDialogConstants$ButtonTypes Closest;
    private static final /* synthetic */ SFConfirmationDialogConstants$ButtonTypes[] met;
    static final /* synthetic */ boolean meu;

    public static SFConfirmationDialogConstants$ButtonTypes[] values() {
        return (SFConfirmationDialogConstants$ButtonTypes[])met.clone();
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

    public static SFConfirmationDialogConstants$ButtonTypes getForgivenessButtonType(int n) {
        if (n < 0) {
            return Punish;
        }
        if (n >= SFConfirmationDialogConstants.mec.length) {
            nhv.aav(5, "ButtonTypes", "getForgivenessButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Punish;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mec[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPartyInviteButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.med.length) {
            nhv.aav(5, "ButtonTypes", "getPartyInviteButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.med[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPartyOfferQuestButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mef.length) {
            nhv.aav(5, "ButtonTypes", "getPartyOfferQuestButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mef[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getRecallButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.meh.length) {
            nhv.aav(5, "ButtonTypes", "getRecallButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.meh[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getLootCorpseButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.meg.length) {
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.meg[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getReviveButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mei.length) {
            nhv.aav(5, "ButtonTypes", "getReviveButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mei[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getTradingInviteButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mej.length) {
            nhv.aav(5, "ButtonTypes", "getTradingInviteButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mej[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getHouseUpgradeButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mek.length) {
            nhv.aav(5, "ButtonTypes", "getHouseUpgradeButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mek[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getTenantAcceptanceButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mel.length) {
            nhv.aav(5, "ButtonTypes", "getTenantAcceptanceButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mel[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getHouseTransferButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mem.length) {
            nhv.aav(5, "ButtonTypes", "getHouseTransferButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mem[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getClanApplicationButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.men.length) {
            nhv.aav(5, "ButtonTypes", "getClanApplicationButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.men[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getPersonalTradeRouteButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.meo.length) {
            nhv.aav(5, "ButtonTypes", "getPersonalTradeRouteButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.meo[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getClanInviteButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mee.length) {
            nhv.aav(5, "ButtonTypes", "getClanInviteButtonType() Ordinal is invalid.");
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mee[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getClanConquestCostConfirmationButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mep.length) {
            nhv.aav(5, "ButtonTypes", "getClanConquestCostConfirmationButtonType() : Ordinal is invalid! Ordinal = " + n);
            if (!meu) {
                throw new AssertionError();
            }
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mep[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getSpawnSelectionButtonType(int n) {
        if (n < 0) {
            return Bindstone;
        }
        if (n > 2) {
            nhv.aav(5, "ButtonTypes", "getSpawnSelectionButtonType() : Ordinal is invalid! Ordinal = " + n);
            if (!meu) {
                throw new AssertionError();
            }
            return Bindstone;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.meq[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getDuelInviteButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n >= SFConfirmationDialogConstants.mer.length) {
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mer[n]);
    }

    public static SFConfirmationDialogConstants$ButtonTypes getGenericAcceptDeclineButtonType(int n) {
        if (n < 0) {
            return Decline;
        }
        if (n > SFConfirmationDialogConstants.mes.length - 1) {
            nhv.aav(5, "ButtonTypes", "getGenericAcceptDeclineButtonType() : Ordinal is invalid! Ordinal = " + n);
            return Decline;
        }
        return SFConfirmationDialogConstants$ButtonTypes.akh(SFConfirmationDialogConstants.mes[n]);
    }

    private static SFConfirmationDialogConstants$ButtonTypes akh(String string) {
        SFConfirmationDialogConstants$ButtonTypes[] sFConfirmationDialogConstants$ButtonTypesArray = SFConfirmationDialogConstants$ButtonTypes.values();
        int n = sFConfirmationDialogConstants$ButtonTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFConfirmationDialogConstants$ButtonTypesArray[i].name().equals(string)) continue;
            return sFConfirmationDialogConstants$ButtonTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFConfirmationDialogConstants$ButtonTypes[] etc() {
        return new SFConfirmationDialogConstants$ButtonTypes[]{Accept, Decline, Ignore, Forgive, Punish, Bindstone, House, Closest};
    }

    static {
        meu = !SFConfirmationDialogConstants.class.desiredAssertionStatus();
        Accept = new SFConfirmationDialogConstants$ButtonTypes("Accept", 0);
        Decline = new SFConfirmationDialogConstants$ButtonTypes("Decline", 1);
        Ignore = new SFConfirmationDialogConstants$ButtonTypes("Ignore", 2);
        Forgive = new SFConfirmationDialogConstants$ButtonTypes("Forgive", 3);
        Punish = new SFConfirmationDialogConstants$ButtonTypes("Punish", 4);
        Bindstone = new SFConfirmationDialogConstants$ButtonTypes("Bindstone", 5);
        House = new SFConfirmationDialogConstants$ButtonTypes("House", 6);
        Closest = new SFConfirmationDialogConstants$ButtonTypes("Closest", 7);
        met = SFConfirmationDialogConstants$ButtonTypes.etc();
    }
}

