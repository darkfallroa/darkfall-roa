// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterActionType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class bkt {
    public final bkw ksr;
    public final SFChatFilterActionType kss;
    public final ble kst;
    public final String ksu;
    private Object ksv;
    public final boolean ksw;

    public String toString() {
        return "SFChatFilterActionItem[Type=" + String.valueOf((Object)this.kss) + ", Attribute=" + String.valueOf(this.kst == null ? "null" : this.kst) + ", Parameter=" + String.valueOf(this.ksv == null ? "null" : this.ksv) + "]";
    }

    public bkt(bkw bkw2, SFChatFilterActionType sFChatFilterActionType, SFChatFilterPropertyID sFChatFilterPropertyID) {
        this.ksr = bkw2;
        this.kss = sFChatFilterActionType;
        this.kst = sFChatFilterPropertyID == null ? null : this.ksr.aaa(sFChatFilterPropertyID);
        this.ksu = null;
        this.ksw = this.dwj();
    }

    public bkt(bkw bkw2, SFChatFilterActionType sFChatFilterActionType, SFChatFilterPropertyID sFChatFilterPropertyID, String string) {
        this.ksr = bkw2;
        this.kss = sFChatFilterActionType;
        this.kst = sFChatFilterPropertyID == null ? null : this.ksr.aaa(sFChatFilterPropertyID);
        this.ksu = string;
        this.ksw = this.dwj();
    }

    public bkt(bkw bkw2, String string) {
        this.ksr = bkw2;
        this.kss = SFChatFilterActionType.CallTable;
        this.kst = null;
        this.ksu = string;
        this.ksw = this.dwj();
    }

    public SFChatFilterRuleOption aaa(bla bla2) {
        switch (this.kss) {
            case AddValue: {
                blc blc2;
                if (bla2.aab((SFChatFilterPropertyID)this.kst.kuc).kty.kue || !((blc2 = bla2.aab(this.kst.kuc)) instanceof bli)) break;
                ((bli)blc2).ajf(this.ksu);
                break;
            }
            case SetValue: {
                if (bla2.aab((SFChatFilterPropertyID)this.kst.kuc).kty.kue) break;
                bla2.aab(this.kst.kuc).set(this.ksv);
                break;
            }
            case ClearValue: {
                if (bla2.aab((SFChatFilterPropertyID)this.kst.kuc).kty.kue) break;
                bla2.aab(this.kst.kuc).set(null);
                break;
            }
            case RemoveValue: {
                if (bla2.aab((SFChatFilterPropertyID)this.kst.kuc).kty.kue) break;
                ((bli)bla2.aab(this.kst.kuc)).ajg(this.ksu);
                break;
            }
            case ReplaceText: {
                if (bla2.aab((SFChatFilterPropertyID)this.kst.kuc).kty.kue) break;
                ((blh)bla2.aab(this.kst.kuc)).ajd(this.ksu);
                break;
            }
            case CallTable: {
                return this.ksr.aac(bla2, this.ksu);
            }
        }
        return SFChatFilterRuleOption.Continue;
    }

    private boolean dwj() {
        if (this.kss == null) {
            return false;
        }
        if (this.ksr == null) {
            return false;
        }
        switch (this.kss) {
            case AddValue: {
                if (this.kst == null) {
                    return false;
                }
                if (this.ksu == null) {
                    return false;
                }
                if (this.kst.kud == SFChatFilterPropertyType.StringSet) break;
                return false;
            }
            case SetValue: {
                if (this.kst == null) {
                    return false;
                }
                if (this.ksu != null) break;
                return false;
            }
            case ReplaceText: {
                if (this.kst == null) {
                    return false;
                }
                if (this.ksu != null) break;
                return false;
            }
            case ClearValue: {
                if (this.kst == null) {
                    return false;
                }
                if (this.ksu == null) break;
                return false;
            }
            case RemoveValue: {
                if (this.kst == null) {
                    return false;
                }
                if (this.ksu != null) {
                    return false;
                }
                if (this.kst.kud == SFChatFilterPropertyType.StringSet) break;
                return false;
            }
            case CallTable: {
                if (this.kst != null) {
                    return false;
                }
                if (this.ksu != null) break;
                return false;
            }
        }
        if (this.kst != null && this.ksu != null) {
            switch (this.kst.kud) {
                case Boolean: {
                    if (this.ksu.equalsIgnoreCase("true") || this.ksu.equalsIgnoreCase("yes")) {
                        this.ksv = Boolean.TRUE;
                        break;
                    }
                    if (this.ksu.equalsIgnoreCase("false") || this.ksu.equalsIgnoreCase("no")) {
                        this.ksv = Boolean.FALSE;
                        break;
                    }
                    return false;
                }
                case Integer: {
                    try {
                        int n = Integer.parseInt(this.ksu);
                        this.ksv = new Integer(n);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        return false;
                    }
                }
                default: {
                    this.ksv = this.ksu;
                    break;
                }
            }
        } else {
            this.ksv = null;
        }
        return true;
    }
}

