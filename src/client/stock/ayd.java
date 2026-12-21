// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public abstract class ayd
extends axn {
    private int hdp = 0;

    public final int cfp() {
        return this.hdp;
    }

    public final void anu(int n) {
        this.hdp = n;
    }

    protected final boolean aaa(cnw cnw2, int n) {
        assert (cnw2 != null);
        assert (this.hdp > 0);
        assert (n > 0);
        boolean bl = false;
        switch (this.hdp) {
            case 1: {
                bl = n != cnw2.gni();
                break;
            }
            case 2: {
                bl = n != cnw2.gnj();
                break;
            }
            case 3: {
                bl = n != cnw2.gnk();
                break;
            }
            case 4: {
                bl = n != cnw2.gnl();
                break;
            }
            case 5: {
                bl = n != cnw2.gnm();
                break;
            }
            case 6: {
                bl = n != cnw2.gnn();
                break;
            }
            case 7: {
                bl = n != cnw2.gno();
                break;
            }
            default: {
                nhv.aav(5, "SFObjectStateConstraint", "checkInvertedModeValue() ModeType is invalid: " + this.hdp);
                return false;
            }
        }
        return bl;
    }

    protected final boolean aab(cnw cnw2, int n) {
        assert (cnw2 != null);
        assert (this.hdp > 0);
        assert (n > 0);
        boolean bl = false;
        switch (this.hdp) {
            case 1: {
                bl = n == cnw2.gni();
                break;
            }
            case 2: {
                bl = n == cnw2.gnj();
                break;
            }
            case 3: {
                bl = n == cnw2.gnk();
                break;
            }
            case 4: {
                bl = n == cnw2.gnl();
                break;
            }
            case 5: {
                bl = n == cnw2.gnm();
                break;
            }
            case 6: {
                bl = n == cnw2.gnn();
                break;
            }
            case 7: {
                bl = n == cnw2.gno();
                break;
            }
            default: {
                nhv.aav(5, "SFObjectStateConstraint", "checkModeValue() ModeType is invalid: " + this.hdp);
                return false;
            }
        }
        return bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayd ayd2 = (ayd)axn2;
        ayd2.anu(this.hdp);
    }

    protected void anv(int n) {
        block0 : switch (this.hdp) {
            case 1: {
                switch (n) {
                    case 3: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_GROUNDED;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bfy(n) + "'");
                return;
            }
            case 4: {
                switch (n) {
                    case 1: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_IDLE;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bgb(n) + "'");
                return;
            }
            case 5: {
                switch (n) {
                    case 6: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_STAND_STRAIGHT;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bgc(n) + "'");
                return;
            }
            case 7: {
                switch (n) {
                    case 1: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_UNARMED;
                        break block0;
                    }
                    case 2: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_HOLDING_WEAPON;
                        break block0;
                    }
                    case 4: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_HOLDING_TOOL;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bgg(n) + "'");
                return;
            }
            default: {
                nhv.aav(5, "SFObjectStateConstraint", "setErrorData() Missing setting of errordata for '" + SFObjectStateConstants.add(this.hdp, n) + "'");
                return;
            }
        }
    }

    protected void anw(int n) {
        block0 : switch (this.hdp) {
            case 5: {
                switch (n) {
                    case 1: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_ATTACHED;
                        break block0;
                    }
                    case 3: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_CROUCHING;
                        break block0;
                    }
                    case 4: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_MOUNTED;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bgc(n) + "'");
                return;
            }
            case 6: {
                switch (n) {
                    case 4: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NOT_SUBMERGED;
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + SFObjectStateConstants.bgd(n) + "'");
                return;
            }
            default: {
                nhv.aav(5, "SFObjectStateConstraint", "setInvertedErrorData() Missing setting of errordata for '" + SFObjectStateConstants.add(this.hdp, n) + "'");
                return;
            }
        }
    }
}

