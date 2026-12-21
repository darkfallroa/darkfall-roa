// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ak
extends esw
implements lct {
    private final Map aU = kvs.cgz();
    private final Map aV = kvs.cgz();
    private final Map aW = kvs.cgz();
    private boolean aX = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 16645: {
                this.a((gnw)sFMessageBase);
                break;
            }
            case 26626: {
                this.a((fqk)sFMessageBase);
                break;
            }
            case 26628: {
                this.a((lgs)sFMessageBase);
                break;
            }
            case 26630: {
                this.a((ege)sFMessageBase);
                break;
            }
            case 26631: {
                this.a((ict)sFMessageBase);
                break;
            }
            case 26633: {
                this.a((cbz)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.hD(bvd.cXO);
                this.MessageDelegator.w(sFMessageBase);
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

    private final void a(gnw gnw2) {
        if (gnw2.FO == 13) {
            String string = gnw2.cV.trim().toLowerCase();
            fpc fpc2 = (fpc)this.aV.get(string);
            if (fpc2 != null) {
                fpc2.aSA();
            } else {
                gnw2.hD(bvd.my);
                gnw2.l(this.getGUID());
                this.MessageDelegator.d(gnw2);
            }
        } else if (gnw2.FO == 20) {
            gnw2.hD(bvd.my);
            gnw2.l(this.getGUID());
            this.MessageDelegator.d(gnw2);
        } else assert (false);
    }

    protected final void c(String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }

    protected final void d(String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }

    private final void a(cbz cbz2) {
        String string = cbz2.cV.toLowerCase();
        fjd fjd2 = (fjd)this.aW.get(string);
        if (fjd2 == null) {
            fjd2 = new fjd(this, cbz2.cV);
            this.aW.put(string, fjd2);
            if (hip.icS) {
                fjd2.aQm();
            }
        }
        fjd2.a(cbz2);
    }

    public void e(String string) {
        this.aW.remove(string.toLowerCase());
    }

    private final void a(fqk fqk2) {
        if (fqk2.bBy != 0) {
            this.c("Error attaching monitor to player '" + fqk2.cV + "': " + fqk2.bBy);
            return;
        }
        if (this.aU.containsKey(fqk2.cC())) {
            this.c("Already have a monitor with GUID " + fqk2.cC());
            return;
        }
        if (this.aV.containsKey(fqk2.cV.trim().toLowerCase())) {
            this.c("Already have a monitor with name " + fqk2.cV);
            return;
        }
        fpc fpc2 = new fpc(this, fqk2);
        this.aU.put(fpc2.gla, fpc2);
        this.aV.put(fpc2.cV.toLowerCase(), fpc2);
        if (hip.icS) {
            fpc2.aQm();
        }
    }

    private final void a(lgs lgs2) {
        if (lgs2.bBy != 0) {
            this.c("Error detaching monitor: " + lgs2.bBy);
            return;
        }
        fpc fpc2 = (fpc)this.aU.remove(lgs2.cC());
        if (fpc2 == null) {
            return;
        }
        if (hip.icS) {
            fpc2.aSu();
        }
        fpc2.shutdown();
        this.aV.remove(fpc2.cV.toLowerCase());
        fpc2 = null;
    }

    private final void a(ege ege2) {
        fpc fpc2 = (fpc)this.aU.get(ege2.cC());
        if (fpc2 == null) {
            return;
        }
        fpc2.a(ege2);
    }

    private final void a(ict ict2) {
        fpc fpc2 = (fpc)this.aU.get(ict2.cC());
        if (fpc2 == null) {
            return;
        }
        fpc2.a(ict2);
    }

    public final void a(fpc fpc2) {
        leo leo2 = (leo)this.MessageDelegator.a(26627, this.getGUID(), fpc2.gla);
        this.MessageDelegator.d(leo2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aX == hip.icS) {
            if (hip.icS) {
                for (fpc fpc2 : this.aU.values()) {
                    fpc2.az(sFGameTime.TotalTime);
                }
            }
            return;
        }
        this.aX = hip.icS;
        if (this.aX) {
            for (Object object : this.aU.values()) {
                ((fpc)object).aQm();
            }
            for (Object object : this.aW.values()) {
                ((fjd)object).aQm();
            }
        }
    }

    void f(String string) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), bvd.my);
        gnw2.FO = 4;
        gnw2.cV = string;
        gnw2.hwl = true;
        this.MessageDelegator.w(gnw2);
    }

    void g(String string) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), bvd.my);
        gnw2.FO = 22;
        gnw2.cV = string;
        this.MessageDelegator.w(gnw2);
    }

    void h(String string) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), bvd.my);
        gnw2.FO = 20;
        gnw2.cV = string;
        this.MessageDelegator.w(gnw2);
    }
}

