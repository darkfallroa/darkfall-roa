// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gay
extends esw
implements lct {
    private Map hch = kvs.cgz();
    private dll iL = null;
    private double Xe = -1.0;
    private iqf hci = null;
    private double hcj = -1.0;
    private static final double hck = 0.1;

    public dll dy() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.iL == null) {
            return;
        }
        if (this.iL.bu() == null) {
            return;
        }
        if (sFGameTime.TotalTime < this.Xe) {
            return;
        }
        this.Xe = sFGameTime.TotalTime + 0.1;
        iqf iqf2 = this.bam();
        if (this.hci == null) {
            if (iqf2 != null) {
                this.hci = iqf2;
                this.hcj = this.hci.jdO.cix();
                this.ban();
            }
        } else if (iqf2 == null) {
            this.bao();
            this.hci = null;
            this.hcj = -1.0;
        } else if (iqf2 != this.hci) {
            this.hci = iqf2;
            this.hcj = this.hci.jdO.cix();
            this.ban();
        } else if (this.hcj != this.hci.jdO.cix()) {
            this.hcj = this.hci.jdO.cix();
            this.bap();
        }
    }

    public void a(kyt kyt2) {
        assert (kyt2 != null);
        iqf iqf2 = (iqf)this.hch.get(kyt2.getGUID());
        if (iqf2 != null) {
            dkh.c(5, "SFClanStoneManagement", "notifyClanStoneCreated() ClanStoneInfo for clanstone " + kyt2.getGUID() + " already exists.");
            return;
        }
        iqf2 = new iqf();
        iqf2.jdO = kyt2;
        this.hch.put(iqf2.jdO.getGUID(), iqf2);
        dkh.c(0, "SFClanStoneManagement", "notifyClanStoneCreated() Created " + iqf2);
    }

    public void hE(SFGUID sFGUID) {
        assert (sFGUID != null);
        iqf iqf2 = (iqf)this.hch.remove(sFGUID);
        if (iqf2 == null) {
            dkh.c(5, "SFClanStoneManagement", "notifyClanStoneRemoved() Could not find clanstoneinfo for clanstone " + sFGUID);
            return;
        }
        if (iqf2 == this.hci) {
            this.hci = null;
        }
        dkh.c(0, "SFClanStoneManagement", "notifyClanStoneRemoved() Removed " + iqf2);
    }

    public void t(buk buk2) {
        iqf iqf2 = this.bam();
        if (iqf2 == null) {
            dkh.c(0, "SFClanStoneManagement", "activateConquest() Could not find a suitable clanstone");
            return;
        }
        dkh.c(0, "SFClanStoneManagement", "activateConquest() FOUND THIS: " + iqf2);
        erh erh2 = (erh)this.MessageDelegator.a(19975, this.getGUID(), bvd.my);
        erh2.aNd = iqf2.jdO.getGUID();
        erh2.cJL = buk2.getGUID();
        this.MessageDelegator.d(erh2);
    }

    private iqf bam() {
        float f2 = Float.MAX_VALUE;
        iqf iqf2 = null;
        Collection collection = this.hch.values();
        for (iqf iqf3 : collection) {
            if (iqf3.jdO.zl() == null) continue;
            SFVector3 sFVector3 = this.iL.bu().getPosition();
            sFVector3.subtract(iqf3.jdO.zl());
            float f3 = sFVector3.length();
            if (!(f3 <= iqf3.jdO.zn()) || !(f3 < f2)) continue;
            f2 = f3;
            iqf2 = iqf3;
        }
        return iqf2;
    }

    private void ban() {
        fsj fsj2 = new fsj(this.hci.jdO.pe());
        if (this.hci.jdO.bAH() == null || this.hci.jdO.bAH().equals("")) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_ENTERED_FREE_CITY;
            this.a(sFChatConstants$ChatNotificationType, fsj2);
        }
    }

    private void bao() {
        fsj fsj2 = new fsj(this.hci.jdO.pe());
        if (this.hci.jdO.bAH() == null || this.hci.jdO.bAH().equals("")) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_LEFT_FREE_CITY;
            this.a(sFChatConstants$ChatNotificationType, fsj2);
        }
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void bap() {
        fsj fsj2 = new fsj(this.hci.jdO.pe());
        if (this.hci.jdO.bAH() != null && this.hci.jdO.bAH() != "") {
            fsj fsj3 = new fsj(this.hci.jdO.bAH());
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OWNER_NEW_CLAN;
            this.a(sFChatConstants$ChatNotificationType, fsj2, fsj3);
        } else {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OWNER_NO_CLAN;
            this.a(sFChatConstants$ChatNotificationType, fsj2);
        }
    }
}

