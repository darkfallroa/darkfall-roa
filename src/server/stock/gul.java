// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;

public class gul {
    private final Map hIo;
    public final hbw fX;
    public final avz bpL;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChatFilterMessage[");
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String kX(String string) {
        if (string == null) {
            return null;
        }
        int n2 = string.indexOf("$(");
        while (n2 >= 0) {
            int n3 = string.indexOf(41, n2);
            if (n3 < 0) {
                dkh.c(5, "SFChatFilterMessage", "expandVariables(): Error expanding '" + string + "'");
            } else {
                String string2 = string.substring(n2 + 2, n3);
                try {
                    SFChatFilterPropertyID sFChatFilterPropertyID = SFChatFilterPropertyID.valueOf(string2);
                    string = string.substring(0, n2) + this.a(sFChatFilterPropertyID).get().toString() + string.substring(n3 + 1);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            n2 = string.indexOf("$(", n2 + 1);
        }
        return string;
    }

    public gul(hbw hbw2, avz avz2) {
        this.fX = hbw2;
        this.bpL = avz2;
        this.hIo = this.fX.bnT();
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.FromName)).set(this.bpL.bmc);
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.FromFirstName)).set(hbw.ln(this.bpL.bmc));
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.FromLastName)).set(hbw.lo(this.bpL.bmc));
        if (this.bpL.bma != null) {
            if (this.bpL.bma.length >= 1) {
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.NotificationParam1)).set(this.bpL.bma[0]);
            }
            if (this.bpL.bma.length >= 2) {
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.NotificationParam2)).set(this.bpL.bma[1]);
            }
            if (this.bpL.bma.length >= 3) {
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.NotificationParam3)).set(this.bpL.bma[2]);
            }
        }
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.NotificationSubType)).set(this.bpL.aKN);
        if (this.bpL.blZ != null) {
            ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.SystemNotificationType)).set(this.bpL.blZ.toString());
            if (hsj.bwt().getChild((Object)this.bpL.blZ) != null) {
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.ChatBucket)).set(hsj.bwt().getChild((Object)((Object)this.bpL.blZ)).ChatBucket);
            }
        }
        if (this.bpL.bme != null) {
            ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.ChatTarget)).set(this.bpL.bme.toString());
        }
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.Text)).set(this.bpL.bD);
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.TimeStamp)).set((int)(this.bpL.blX / 1000L));
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.ToName)).set(this.bpL.bmd);
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.ToFirstName)).set(hbw.ln(this.bpL.bmd));
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.ToLastName)).set(hbw.lo(this.bpL.bmd));
        ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.OriginTabName)).set(this.bpL.bmb);
        if (this.bpL.Position != null) {
            o o2 = hip.bX(this.bpL.Position);
            if (o2 != null) {
                String string = hsj.k(o2).getDisplayName();
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.SenderLocationName)).set(string);
            }
            if (this.fX.hRJ != null && this.fX.hRJ.bu() != null && this.fX.hRJ.bu().getPosition() != null) {
                int n2 = (int)this.bpL.Position.distanceLength(this.fX.hRJ.bu().getPosition());
                ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.DistanceToSender)).set(n2);
            }
            this.fX.hRJ.bu().getPosition();
        }
        if (this.bpL.K != null) {
            ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.SenderClanRank)).set("" + (Object)((Object)SFClanAccessLevelType.getValueByOrdinal(this.bpL.ani)));
            ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.SenderClanAccessLevel)).set(this.bpL.ani);
            ((hxy)this.hIo.get((Object)SFChatFilterPropertyID.SenderClanName)).set(this.bpL.K);
        }
    }

    public hxy a(SFChatFilterPropertyID sFChatFilterPropertyID) {
        return (hxy)this.hIo.get((Object)sFChatFilterPropertyID);
    }

    public gul bjQ() {
        gul gul2 = new gul(this.fX, this.bpL);
        block3: for (hxy hxy2 : this.hIo.values()) {
            switch (hxy2.iFz.fZ) {
                case StringSet: {
                    mo mo2 = (mo)hxy2;
                    mo mo3 = (mo)gul2.a(hxy2.iFz.fY);
                    mo3.clear();
                    for (String string : mo2.iB()) {
                        mo3.af(string);
                    }
                    continue block3;
                }
                default: {
                    gul2.a(hxy2.iFz.fY).set(hxy2.get());
                }
            }
        }
        return gul2;
    }

    public void bjR() {
        block4: for (hxy hxy2 : this.hIo.values()) {
            if (hxy2.iFz.ga) continue;
            switch (hxy2.iFz.fZ) {
                case String: {
                    if (hxy2.get() == null) break;
                    hxy2.set(this.kX(hxy2.get().toString()));
                    break;
                }
                case StringSet: {
                    if (hxy2.get() == null) break;
                    mo mo2 = (mo)hxy2;
                    Set set = mo2.iB();
                    mo2.clear();
                    for (String string : set) {
                        string = this.kX(string);
                        mo2.af(string);
                    }
                    continue block4;
                }
            }
        }
    }

    public void bjS() {
        for (hxy hxy2 : this.hIo.values()) {
            if (hxy2.iFz.gb || hxy2.get() != null) continue;
            hxy2.set(hxy2.iFz.gc);
        }
    }
}

