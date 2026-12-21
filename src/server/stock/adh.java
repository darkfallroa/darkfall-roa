// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterActionType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class adh {
    public final hbw fX;
    public final SFChatFilterActionType ajx;
    public final dq ajy;
    public final String ajz;
    private Object ajA;
    public final boolean ajB;

    public String toString() {
        return "SFChatFilterActionItem[Type=" + (Object)((Object)this.ajx) + ", Attribute=" + (this.ajy == null ? "null" : this.ajy) + ", Parameter=" + (this.ajA == null ? "null" : this.ajA) + "]";
    }

    public adh(hbw hbw2, SFChatFilterActionType sFChatFilterActionType, SFChatFilterPropertyID sFChatFilterPropertyID) {
        this.fX = hbw2;
        this.ajx = sFChatFilterActionType;
        this.ajy = sFChatFilterPropertyID == null ? null : this.fX.b(sFChatFilterPropertyID);
        this.ajz = null;
        this.ajB = this.validate();
    }

    public adh(hbw hbw2, SFChatFilterActionType sFChatFilterActionType, SFChatFilterPropertyID sFChatFilterPropertyID, String string) {
        this.fX = hbw2;
        this.ajx = sFChatFilterActionType;
        this.ajy = sFChatFilterPropertyID == null ? null : this.fX.b(sFChatFilterPropertyID);
        this.ajz = string;
        this.ajB = this.validate();
    }

    public adh(hbw hbw2, String string) {
        this.fX = hbw2;
        this.ajx = SFChatFilterActionType.CallTable;
        this.ajy = null;
        this.ajz = string;
        this.ajB = this.validate();
    }

    public SFChatFilterRuleOption c(gul gul2) {
        switch (this.ajx) {
            case AddValue: {
                if (gul2.a((SFChatFilterPropertyID)this.ajy.fY).iFz.ga) break;
                ((mo)gul2.a(this.ajy.fY)).af(this.ajz);
                break;
            }
            case SetValue: {
                if (gul2.a((SFChatFilterPropertyID)this.ajy.fY).iFz.ga) break;
                gul2.a(this.ajy.fY).set(this.ajA);
                break;
            }
            case ClearValue: {
                if (gul2.a((SFChatFilterPropertyID)this.ajy.fY).iFz.ga) break;
                gul2.a(this.ajy.fY).set(null);
                break;
            }
            case RemoveValue: {
                if (gul2.a((SFChatFilterPropertyID)this.ajy.fY).iFz.ga) break;
                ((mo)gul2.a(this.ajy.fY)).ag(this.ajz);
                break;
            }
            case ReplaceText: {
                if (gul2.a((SFChatFilterPropertyID)this.ajy.fY).iFz.ga) break;
                ((hmz)gul2.a(this.ajy.fY)).lX(this.ajz);
                break;
            }
            case CallTable: {
                return this.fX.c(gul2, this.ajz);
            }
        }
        return SFChatFilterRuleOption.Continue;
    }

    private boolean validate() {
        if (this.ajx == null) {
            return false;
        }
        if (this.fX == null) {
            return false;
        }
        switch (this.ajx) {
            case AddValue: {
                if (this.ajy == null) {
                    return false;
                }
                if (this.ajz == null) {
                    return false;
                }
                if (this.ajy.fZ == SFChatFilterPropertyType.StringSet) break;
                return false;
            }
            case SetValue: {
                if (this.ajy == null) {
                    return false;
                }
                if (this.ajz != null) break;
                return false;
            }
            case ReplaceText: {
                if (this.ajy == null) {
                    return false;
                }
                if (this.ajz != null) break;
                return false;
            }
            case ClearValue: {
                if (this.ajy == null) {
                    return false;
                }
                if (this.ajz == null) break;
                return false;
            }
            case RemoveValue: {
                if (this.ajy == null) {
                    return false;
                }
                if (this.ajz != null) {
                    return false;
                }
                if (this.ajy.fZ == SFChatFilterPropertyType.StringSet) break;
                return false;
            }
            case CallTable: {
                if (this.ajy != null) {
                    return false;
                }
                if (this.ajz != null) break;
                return false;
            }
        }
        if (this.ajy != null && this.ajz != null) {
            switch (this.ajy.fZ) {
                case Boolean: {
                    if (this.ajz.equalsIgnoreCase("true") || this.ajz.equalsIgnoreCase("yes")) {
                        this.ajA = Boolean.TRUE;
                        break;
                    }
                    if (this.ajz.equalsIgnoreCase("false") || this.ajz.equalsIgnoreCase("no")) {
                        this.ajA = Boolean.FALSE;
                        break;
                    }
                    return false;
                }
                case Integer: {
                    try {
                        int n2 = Integer.parseInt(this.ajz);
                        this.ajA = new Integer(n2);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        return false;
                    }
                }
                default: {
                    this.ajA = this.ajz;
                    break;
                }
            }
        } else {
            this.ajA = null;
        }
        return true;
    }
}

