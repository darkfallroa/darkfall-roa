// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFClientMonitor;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aha
extends cgf
implements cgj {
    private Map dge = ner.rzk();
    private LinkedList dgf = ner.rzo();
    private bsz dgg;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 16645: {
                this.aai((feg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aai(feg feg2) {
        if (feg2.dqb != null) {
            feg2.dqb = feg2.dqb.trim();
        }
        switch (feg2.rjq) {
            case 10: {
                this.aab(feg2.aej(), feg2.dqb, feg2.agzy);
                break;
            }
            case 11: {
                this.aaa(feg2.aej(), feg2.dqb, feg2.agzy);
                break;
            }
            case 12: {
                this.aac(feg2.aej(), feg2.dqb);
                break;
            }
            default: {
                this.aaa(feg2.aej(), "Invalid game master message operationtype " + feg2.rjq);
            }
        }
    }

    private void aaa(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private void aab(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private bsz ash() {
        if (this.dgg == null) {
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpcm);
            if (sFObject == null) {
                return null;
            }
            if (!(sFObject instanceof SFExternalCommandManager)) {
                return null;
            }
            SFExternalCommandManager sFExternalCommandManager = (SFExternalCommandManager)sFObject;
            this.dgg = sFExternalCommandManager.ash();
        }
        return this.dgg;
    }

    private void aac(SFGUID sFGUID, String string) {
        if (string == null) {
            for (SFClientMonitor sFClientMonitor : this.dge.values()) {
                this.aab(sFGUID, "Monitors for " + sFClientMonitor.dfv + ": " + sFClientMonitor.ase());
            }
        } else {
            SFClientMonitor sFClientMonitor = (SFClientMonitor)this.dge.get(string);
            if (sFClientMonitor == null) {
                this.aaa(sFGUID, "There are no monitors for " + string);
                return;
            }
            this.aab(sFGUID, "Monitors for " + string + ": " + sFClientMonitor.ase());
        }
    }

    private void aaa(SFGUID sFGUID, String string, String string2) {
        SFClientMonitor sFClientMonitor = (SFClientMonitor)this.dge.get(string = string.toLowerCase());
        if (sFClientMonitor == null) {
            this.aaa(sFGUID, "There are no monitors for " + string + " - can't disable");
            return;
        }
        int n = 0;
        if (string2 == null) {
            n = 0;
        } else {
            int n2 = SFClientMonitor.acn(string2);
            if (n2 == 0) {
                this.aaa(sFGUID, "Invalid monitor types " + string2);
                return;
            }
            n = sFClientMonitor.asf() & ~n2;
        }
        sFClientMonitor.afi(n);
        if (sFClientMonitor.asf() == 0) {
            this.aaa(sFClientMonitor);
            this.aab(sFGUID, "Removed all monitors on " + string);
        } else {
            this.aab(sFGUID, "New monitor list for " + string + " is " + sFClientMonitor.ase());
        }
    }

    private void aab(SFGUID sFGUID, String string, String string2) {
        int n = SFClientMonitor.acn(string2);
        if (n == 0) {
            this.aaa(sFGUID, "Invalid monitor types " + string2);
            return;
        }
        SFClientMonitor sFClientMonitor = (SFClientMonitor)this.dge.get(string = string.toLowerCase());
        if (sFClientMonitor != null) {
            sFClientMonitor.afi(sFClientMonitor.asf() | n);
            this.aab(sFGUID, "New monitor list for " + string + " is " + sFClientMonitor.ase());
            return;
        }
        if (this.ash() == null) {
            this.aaa(sFGUID, "Player info not yet available");
            return;
        }
        SFGUID sFGUID2 = this.dgg.akp(string);
        if (sFGUID2 == null) {
            this.aaa(sFGUID, "Player " + string + " is not online");
            return;
        }
        int n2 = this.dgg.aow(sFGUID2);
        if (n2 == 0) {
            this.aaa(sFGUID, "Player " + string + " is not online");
            return;
        }
        sFClientMonitor = new SFClientMonitor(string, sFGUID2, n2);
        sFClientMonitor.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(sFClientMonitor);
        this.dge.put(string, sFClientMonitor);
        sFClientMonitor.afi(sFClientMonitor.asf() | n);
        this.dgf.add(sFClientMonitor.dfv);
        this.aab(sFGUID, "New monitor list for " + string + " is " + sFClientMonitor.ase());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dgf.isEmpty() || this.ash() == null) {
            return;
        }
        String string = (String)this.dgf.removeFirst();
        SFClientMonitor sFClientMonitor = (SFClientMonitor)this.dge.get(string);
        if (sFClientMonitor == null) {
            return;
        }
        SFGUID sFGUID = this.dgg.akp(string);
        if (sFGUID == null) {
            this.aaa(sFClientMonitor);
            return;
        }
        int n = this.dgg.aow(sFGUID);
        if (n == 0) {
            this.aaa(sFClientMonitor);
            return;
        }
        this.dgf.add(string);
        sFClientMonitor.tick(sFGameTime);
    }

    private void aaa(SFClientMonitor sFClientMonitor) {
        SFGUID sFGUID = sFClientMonitor.getGUID();
        this.dge.remove(sFClientMonitor.dfv);
        sFClientMonitor = null;
        this.MessageDelegator.aoi(sFGUID);
        this.MessageDelegator.bel(sFGUID);
    }
}

