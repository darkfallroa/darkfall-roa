// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class clp
extends esw
implements lct {
    private Map aU = kvs.cgz();
    private LinkedList dJo = kvs.cgD();
    private krk boi;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 16645: {
                this.a((gnw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gnw gnw2) {
        if (gnw2.cV != null) {
            gnw2.cV = gnw2.cV.trim();
        }
        switch (gnw2.FO) {
            case 10: {
                this.b(gnw2.cC(), gnw2.cV, gnw2.hwi);
                break;
            }
            case 11: {
                this.a(gnw2.cC(), gnw2.cV, gnw2.hwi);
                break;
            }
            case 12: {
                this.f(gnw2.cC(), gnw2.cV);
                break;
            }
            default: {
                this.d(gnw2.cC(), "Invalid game master message operationtype " + gnw2.FO);
            }
        }
    }

    private void d(SFGUID sFGUID, String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.d(heu2);
    }

    private void e(SFGUID sFGUID, String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.d(heu2);
    }

    private krk agj() {
        if (this.boi == null) {
            kof kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cXA);
            if (kof2 == null) {
                return null;
            }
            if (!(kof2 instanceof hot)) {
                return null;
            }
            hot hot2 = (hot)kof2;
            this.boi = hot2.agj();
        }
        return this.boi;
    }

    private void f(SFGUID sFGUID, String string) {
        if (string == null) {
            for (bki bki2 : this.aU.values()) {
                this.e(sFGUID, "Monitors for " + bki2.rH + ": " + bki2.Pf());
            }
        } else {
            bki bki3 = (bki)this.aU.get(string);
            if (bki3 == null) {
                this.d(sFGUID, "There are no monitors for " + string);
                return;
            }
            this.e(sFGUID, "Monitors for " + string + ": " + bki3.Pf());
        }
    }

    private void a(SFGUID sFGUID, String string, String string2) {
        bki bki2 = (bki)this.aU.get(string = string.toLowerCase());
        if (bki2 == null) {
            this.d(sFGUID, "There are no monitors for " + string + " - can't disable");
            return;
        }
        int n2 = 0;
        if (string2 == null) {
            n2 = 0;
        } else {
            int n3 = bki.dW(string2);
            if (n3 == 0) {
                this.d(sFGUID, "Invalid monitor types " + string2);
                return;
            }
            n2 = bki2.Pg() & ~n3;
        }
        bki2.ij(n2);
        if (bki2.Pg() == 0) {
            this.a(bki2);
            this.e(sFGUID, "Removed all monitors on " + string);
        } else {
            this.e(sFGUID, "New monitor list for " + string + " is " + bki2.Pf());
        }
    }

    private void b(SFGUID sFGUID, String string, String string2) {
        int n2 = bki.dW(string2);
        if (n2 == 0) {
            this.d(sFGUID, "Invalid monitor types " + string2);
            return;
        }
        bki bki2 = (bki)this.aU.get(string = string.toLowerCase());
        if (bki2 != null) {
            bki2.ij(bki2.Pg() | n2);
            this.e(sFGUID, "New monitor list for " + string + " is " + bki2.Pf());
            return;
        }
        if (this.agj() == null) {
            this.d(sFGUID, "Player info not yet available");
            return;
        }
        SFGUID sFGUID2 = this.boi.qT(string);
        if (sFGUID2 == null) {
            this.d(sFGUID, "Player " + string + " is not online");
            return;
        }
        int n3 = this.boi.mk(sFGUID2);
        if (n3 == 0) {
            this.d(sFGUID, "Player " + string + " is not online");
            return;
        }
        bki2 = new bki(string, sFGUID2, n3);
        bki2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(bki2);
        this.aU.put(string, bki2);
        bki2.ij(bki2.Pg() | n2);
        this.dJo.add(bki2.rH);
        this.e(sFGUID, "New monitor list for " + string + " is " + bki2.Pf());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dJo.isEmpty() || this.agj() == null) {
            return;
        }
        String string = (String)this.dJo.removeFirst();
        bki bki2 = (bki)this.aU.get(string);
        if (bki2 == null) {
            return;
        }
        SFGUID sFGUID = this.boi.qT(string);
        if (sFGUID == null) {
            this.a(bki2);
            return;
        }
        int n2 = this.boi.mk(sFGUID);
        if (n2 == 0) {
            this.a(bki2);
            return;
        }
        this.dJo.add(string);
        bki2.tick(sFGameTime);
    }

    private void a(bki bki2) {
        SFGUID sFGUID = bki2.getGUID();
        this.aU.remove(bki2.rH);
        bki2 = null;
        this.MessageDelegator.bv(sFGUID);
        this.MessageDelegator.gA(sFGUID);
    }
}

