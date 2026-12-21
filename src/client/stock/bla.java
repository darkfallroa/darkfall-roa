// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class bla {
    private final Map ktu;
    public final bkw ktv;
    public final biz ktw;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChatFilterMessage[");
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String ajc(String object) {
        if (object == null) {
            return null;
        }
        int n = ((String)object).indexOf("$(");
        while (n >= 0) {
            int n2 = ((String)object).indexOf(41, n);
            if (n2 < 0) {
                nhv.aav(5, "SFChatFilterMessage", "expandVariables(): Error expanding '" + (String)object + "'");
            } else {
                String string = ((String)object).substring(n + 2, n2);
                try {
                    SFChatFilterPropertyID sFChatFilterPropertyID = SFChatFilterPropertyID.valueOf(string);
                    object = ((String)object).substring(0, n) + this.aab(sFChatFilterPropertyID).dwt().toString() + ((String)object).substring(n2 + 1);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            n = ((String)object).indexOf("$(", n + 1);
        }
        return object;
    }

    public bla(bkw bkw2, biz biz2) {
        this.ktv = bkw2;
        this.ktw = biz2;
        this.ktu = this.ktv.dwn();
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.FromName)).set(this.ktw.jtk);
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.FromFirstName)).set(bkw.aja(this.ktw.jtk));
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.FromLastName)).set(bkw.ajb(this.ktw.jtk));
        if (this.ktw.jti != null) {
            if (this.ktw.jti.length >= 1) {
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.NotificationParam1)).set(this.ktw.jti[0]);
            }
            if (this.ktw.jti.length >= 2) {
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.NotificationParam2)).set(this.ktw.jti[1]);
            }
            if (this.ktw.jti.length >= 3) {
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.NotificationParam3)).set(this.ktw.jti[2]);
            }
        }
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.NotificationSubType)).set(this.ktw.jth);
        if (this.ktw.jtg != null) {
            ((blc)this.ktu.get((Object)SFChatFilterPropertyID.SystemNotificationType)).set(this.ktw.jtg.toString());
            if (SFGamelogicInfo.sdi().getChild((Object)this.ktw.jtg) != null) {
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.ChatBucket)).set(SFGamelogicInfo.sdi().getChild((Object)((Object)this.ktw.jtg)).ChatBucket);
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.Market)).set(SFGamelogicInfo.sdi().getChild((Object)((Object)this.ktw.jtg)).Market);
            }
        }
        if (this.ktw.jtm != null) {
            ((blc)this.ktu.get((Object)SFChatFilterPropertyID.ChatTarget)).set(this.ktw.jtm.toString());
        }
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.Text)).set(this.ktw.gnq);
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.TimeStamp)).set((int)(this.ktw.jte / 1000L));
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.ToName)).set(this.ktw.jtl);
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.ToFirstName)).set(bkw.aja(this.ktw.jtl));
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.ToLastName)).set(bkw.ajb(this.ktw.jtl));
        ((blc)this.ktu.get((Object)SFChatFilterPropertyID.OriginTabName)).set(this.ktw.jtj);
        if (this.ktw.Position != null) {
            ngk ngk2 = SFDarkfallConfig.ajg(this.ktw.Position);
            if (ngk2 != null) {
                String string = SFGamelogicInfo.aai(ngk2).getDisplayName();
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.SenderLocationName)).set(string);
            }
            if (this.ktv.ktd != null && this.ktv.ktd.gdz() != null && this.ktv.ktd.gdz().gav() != null) {
                int n = (int)this.ktw.Position.distanceLength(this.ktv.ktd.gdz().gav());
                ((blc)this.ktu.get((Object)SFChatFilterPropertyID.DistanceToSender)).set(n);
            }
            this.ktv.ktd.gdz().gav();
        }
        if (this.ktw.fjk != null) {
            ((blc)this.ktu.get((Object)SFChatFilterPropertyID.SenderClanRank)).set(String.valueOf((Object)SFClanAccessLevelType.getValueByOrdinal(this.ktw.jtn)));
            ((blc)this.ktu.get((Object)SFChatFilterPropertyID.SenderClanAccessLevel)).set(this.ktw.jtn);
            ((blc)this.ktu.get((Object)SFChatFilterPropertyID.SenderClanName)).set(this.ktw.fjk);
        }
    }

    public blc aab(SFChatFilterPropertyID sFChatFilterPropertyID) {
        return (blc)this.ktu.get((Object)sFChatFilterPropertyID);
    }

    public bla dwp() {
        bla bla2 = new bla(this.ktv, this.ktw);
        block3: for (blc blc2 : this.ktu.values()) {
            switch (blc2.kty.kud) {
                case StringSet: {
                    bli bli2 = (bli)blc2;
                    bli bli3 = (bli)bla2.aab(blc2.kty.kuc);
                    bli3.clear();
                    for (String string : bli2.dwv()) {
                        bli3.ajf(string);
                    }
                    continue block3;
                }
                default: {
                    bla2.aab(blc2.kty.kuc).set(blc2.dwt());
                }
            }
        }
        return bla2;
    }

    public void dwq() {
        block4: for (blc blc2 : this.ktu.values()) {
            if (blc2.kty.kue) continue;
            switch (blc2.kty.kud) {
                case String: {
                    if (blc2.dwt() == null) break;
                    blc2.set(this.ajc(blc2.dwt().toString()));
                    break;
                }
                case StringSet: {
                    if (blc2.dwt() == null) break;
                    bli bli2 = (bli)blc2;
                    Set set2 = bli2.dwv();
                    bli2.clear();
                    for (String string : set2) {
                        string = this.ajc(string);
                        bli2.ajf(string);
                    }
                    continue block4;
                }
            }
        }
    }

    public void dwr() {
        for (blc blc2 : this.ktu.values()) {
            if (blc2.kty.kuf || blc2.dwt() != null) continue;
            blc2.set(blc2.kty.kug);
        }
    }
}

