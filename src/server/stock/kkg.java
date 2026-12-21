// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public abstract class kkg
extends lfn {
    private int JK = 0;

    public final int ll() {
        return this.JK;
    }

    public final void bC(int n2) {
        this.JK = n2;
    }

    protected final boolean a(keb keb2, int n2) {
        assert (keb2 != null);
        assert (this.JK > 0);
        assert (n2 > 0);
        boolean bl2 = false;
        switch (this.JK) {
            case 1: {
                bl2 = n2 != keb2.bXH();
                break;
            }
            case 2: {
                bl2 = n2 != keb2.bXI();
                break;
            }
            case 3: {
                bl2 = n2 != keb2.bBF();
                break;
            }
            case 4: {
                bl2 = n2 != keb2.aYG();
                break;
            }
            case 5: {
                bl2 = n2 != keb2.aYH();
                break;
            }
            case 6: {
                bl2 = n2 != keb2.bXJ();
                break;
            }
            case 7: {
                bl2 = n2 != keb2.bXK();
                break;
            }
            default: {
                dkh.c(5, "SFObjectStateConstraint", "checkInvertedModeValue() ModeType is invalid: " + this.JK);
                return false;
            }
        }
        return bl2;
    }

    protected final boolean b(keb keb2, int n2) {
        assert (keb2 != null);
        assert (this.JK > 0);
        assert (n2 > 0);
        boolean bl2 = false;
        switch (this.JK) {
            case 1: {
                bl2 = n2 == keb2.bXH();
                break;
            }
            case 2: {
                bl2 = n2 == keb2.bXI();
                break;
            }
            case 3: {
                bl2 = n2 == keb2.bBF();
                break;
            }
            case 4: {
                bl2 = n2 == keb2.aYG();
                break;
            }
            case 5: {
                bl2 = n2 == keb2.aYH();
                break;
            }
            case 6: {
                bl2 = n2 == keb2.bXJ();
                break;
            }
            case 7: {
                bl2 = n2 == keb2.bXK();
                break;
            }
            default: {
                dkh.c(5, "SFObjectStateConstraint", "checkModeValue() ModeType is invalid: " + this.JK);
                return false;
            }
        }
        return bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        kkg kkg2 = (kkg)lfn2;
        kkg2.bC(this.JK);
    }

    protected void sk(int n2) {
        block0 : switch (this.JK) {
            case 1: {
                switch (n2) {
                    case 3: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_GROUNDED;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + bwm.jM(n2) + "'");
                return;
            }
            case 4: {
                switch (n2) {
                    case 1: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_IDLE;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + bwm.jP(n2) + "'");
                return;
            }
            case 5: {
                switch (n2) {
                    case 6: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_STAND_STRAIGHT;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + bwm.jQ(n2) + "'");
                return;
            }
            case 7: {
                switch (n2) {
                    case 1: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_UNARMED;
                        break block0;
                    }
                    case 2: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_HOLDING_WEAPON;
                        break block0;
                    }
                    case 4: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_HOLDING_TOOL;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + bwm.jU(n2) + "'");
                return;
            }
            default: {
                dkh.c(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + bwm.N(this.JK, n2) + "'");
                return;
            }
        }
    }

    protected void Hr(int n2) {
        block0 : switch (this.JK) {
            case 5: {
                switch (n2) {
                    case 1: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_ATTACHED;
                        break block0;
                    }
                    case 3: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_CROUCHING;
                        break block0;
                    }
                    case 4: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_MOUNTED;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + bwm.jQ(n2) + "'");
                return;
            }
            case 6: {
                switch (n2) {
                    case 4: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_SUBMERGED;
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + bwm.jR(n2) + "'");
                return;
            }
            default: {
                dkh.c(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + bwm.N(this.JK, n2) + "'");
                return;
            }
        }
    }
}

