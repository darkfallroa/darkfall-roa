// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class clg
extends cgf
implements cgj {
    private final Map pyp = ner.rzk();
    private final Map pyq = ner.rzk();
    private final Map pyr = ner.rzk();
    private boolean pys = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 16645: {
                this.aal((feg)sFMessageBase);
                break;
            }
            case 26626: {
                this.aaa((gbo)sFMessageBase);
                break;
            }
            case 26628: {
                this.aaa((gbq)sFMessageBase);
                break;
            }
            case 26630: {
                this.aab((gbw)sFMessageBase);
                break;
            }
            case 26631: {
                this.aab((gca)sFMessageBase);
                break;
            }
            case 26633: {
                this.aab((gbs)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.bfa(net.bpdb);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    private final void aal(feg feg2) {
        if (feg2.rjq == 13) {
            String string = feg2.dqb.trim().toLowerCase();
            cle cle2 = (cle)this.pyq.get(string);
            if (cle2 != null) {
                cle2.giq();
            } else {
                feg2.bfa(net.dgh);
                feg2.aal(this.getGUID());
                this.MessageDelegator.abc(feg2);
            }
        } else if (feg2.rjq == 20) {
            feg2.bfa(net.dgh);
            feg2.aal(this.getGUID());
            this.MessageDelegator.abc(feg2);
        } else assert (false);
    }

    protected final void ang(String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    protected final void anh(String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private final void aab(gbs gbs2) {
        String string = gbs2.dqb.toLowerCase();
        clc clc2 = (clc)this.pyr.get(string);
        if (clc2 == null) {
            clc2 = new clc(this, gbs2.dqb);
            this.pyr.put(string, clc2);
            if (SFDarkfallConfig.bpii) {
                clc2.gij();
            }
        }
        clc2.aaa(gbs2);
    }

    public void ani(String string) {
        this.pyr.remove(string.toLowerCase());
    }

    private final void aaa(gbo gbo2) {
        if (gbo2.aifg != 0) {
            this.ang("Error attaching monitor to player '" + gbo2.dqb + "': " + gbo2.aifg);
            return;
        }
        if (this.pyp.containsKey(gbo2.aej())) {
            this.ang("Already have a monitor with GUID " + String.valueOf(gbo2.aej()));
            return;
        }
        if (this.pyq.containsKey(gbo2.dqb.trim().toLowerCase())) {
            this.ang("Already have a monitor with name " + gbo2.dqb);
            return;
        }
        cle cle2 = new cle(this, gbo2);
        this.pyp.put(cle2.pxy, cle2);
        this.pyq.put(cle2.pyc.toLowerCase(), cle2);
        if (SFDarkfallConfig.bpii) {
            cle2.gij();
        }
    }

    private final void aaa(gbq gbq2) {
        if (gbq2.aifg != 0) {
            this.ang("Error detaching monitor: " + gbq2.aifg);
            return;
        }
        cle cle2 = (cle)this.pyp.remove(gbq2.aej());
        if (cle2 == null) {
            return;
        }
        if (SFDarkfallConfig.bpii) {
            cle2.gik();
        }
        cle2.shutdown();
        this.pyq.remove(cle2.pyc.toLowerCase());
        cle2 = null;
    }

    private final void aab(gbw gbw2) {
        cle cle2 = (cle)this.pyp.get(gbw2.aej());
        if (cle2 == null) {
            return;
        }
        cle2.aaa(gbw2);
    }

    private final void aab(gca gca2) {
        cle cle2 = (cle)this.pyp.get(gca2.aej());
        if (cle2 == null) {
            return;
        }
        cle2.aaa(gca2);
    }

    public final void aaa(cle cle2) {
        gbp gbp2 = (gbp)this.MessageDelegator.aap(26627, this.getGUID(), cle2.pxy);
        this.MessageDelegator.abc(gbp2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pys == SFDarkfallConfig.bpii) {
            if (SFDarkfallConfig.bpii) {
                for (cle cle2 : this.pyp.values()) {
                    cle2.aej(sFGameTime.TotalTime);
                }
            }
            return;
        }
        this.pys = SFDarkfallConfig.bpii;
        if (this.pys) {
            for (Object object : this.pyp.values()) {
                ((cle)object).gij();
            }
            for (Object object : this.pyr.values()) {
                ((clc)object).gij();
            }
        }
    }

    void anj(String string) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), net.dgh);
        feg2.rjq = 4;
        feg2.dqb = string;
        feg2.ahab = true;
        this.MessageDelegator.abd(feg2);
    }

    void ank(String string) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), net.dgh);
        feg2.rjq = 22;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }

    void anl(String string) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), net.dgh);
        feg2.rjq = 20;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }
}

