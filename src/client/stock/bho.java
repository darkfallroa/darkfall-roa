// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;

public class bho
extends cgf {
    private int jnj = -1;
    private int jnk = -1;
    private Map jnl = new TreeMap();
    private Map jnm = new TreeMap();
    private int jnn = 1;

    @Override
    public void initialize() {
        super.initialize();
    }

    int drs() {
        return this.jnj;
    }

    bhn ahp(String string) {
        return (bhn)this.jnl.get(string);
    }

    bhn ahq(String string) {
        bhn bhn2 = this.ahp(string);
        if (bhn2 == null) {
            bhn2 = new bhn();
            this.jnl.put(string, bhn2);
        }
        return bhn2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 21508: {
                this.aaa((epp)sFMessageBase);
                break;
            }
            case 21505: {
                this.aaa((epm)sFMessageBase);
                break;
            }
            case 21507: {
                this.aaa((epo)sFMessageBase);
                break;
            }
            case 21510: {
                this.aaa((epk)sFMessageBase);
                break;
            }
            case 21511: {
                this.aaa((epv)sFMessageBase);
                break;
            }
            case 21512: {
                this.aaa((epl)sFMessageBase);
                break;
            }
            case 21514: {
                this.aaa((eps)sFMessageBase);
                break;
            }
            case 21513: {
                this.aaa((epr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aaa((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(man man2) {
        if (man2.qrc().lrj() != 0) {
            // empty if block
        }
        if (this.jnm.containsKey(man2.qqw())) {
            bhr bhr2 = (bhr)this.jnm.get(man2.qqw());
            this.jnm.remove(man2.qqw());
            bhr2.aaa(man2.qqw(), man2.qrc());
        }
    }

    private void aaa(epp epp2) {
        if (!SFDarkfallConfig.bpln) {
            epq epq2 = (epq)this.MessageDelegator.aap(21509, epp2.ess(), epp2.aej());
            epq2.jni = new int[SFClanForumType.values().length];
            for (int i = 0; i < epq2.jni.length; ++i) {
                epq2.jni[i] = 1;
            }
            epq2.bgi(epp2.kqv());
            this.MessageDelegator.abc(epq2);
            return;
        }
        bhw bhw2 = new bhw(this, epp2.awc(), epp2.kqv());
        bhw2.jny = epp2.aej();
        bhw2.bmb();
    }

    private void aaa(epm epm2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bhv bhv2 = new bhv(this, epm2.dfe, epm2.FirstName, epm2.LastName, epm2.aon, epm2.Gender, epm2.Race);
        bhv2.jny = epm2.aej();
        bhv2.bmb();
    }

    private void aaa(epo epo2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bia bia2 = new bia(this, epo2.dfe);
        bia2.jny = epo2.aej();
        bia2.bmb();
    }

    private void aaa(epk epk2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bhu bhu2 = new bhu(this, epk2.dfe, epk2.fjk, epk2.esz, SFClanAccessLevelType.values()[epk2.fne]);
        bhu2.jny = epk2.aej();
        bhu2.bmb();
    }

    private void aaa(epv epv2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bib bib2 = new bib(this, epv2.dfe, epv2.fjk);
        bib2.jny = epv2.aej();
        bib2.bmb();
    }

    private void aaa(epl epl2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bhu bhu2 = new bhu(this, epl2.dfe, epl2.fjk, epl2.esz, SFClanAccessLevelType.values()[epl2.afsx]);
        bhu2.jny = epl2.aej();
        bhu2.bmb();
    }

    private void aaa(eps eps2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bhz bhz2 = new bhz(this, eps2.esz, eps2.dfe, eps2.jph, eps2.LastName, eps2.FirstName, eps2.Race, eps2.Gender, eps2.dfh);
        bhz2.jny = eps2.aej();
        bhz2.bmb();
    }

    private void aaa(epr epr2) {
        if (!SFDarkfallConfig.bpln) {
            return;
        }
        bhy bhy2 = new bhy(this, epr2.aej());
        bhy2.jny = epr2.aej();
        bhy2.bmb();
    }

    void aaa(bhr bhr2) {
        switch (bhr2.getType()) {
            case 4: {
                break;
            }
            case 2: {
                break;
            }
            case 1: {
                bhw bhw2 = (bhw)bhr2;
                epq epq2 = (epq)this.MessageDelegator.aap(21509, this.getGUID(), bhw2.jny);
                epq2.bgi(bhw2.dsc());
                bhn bhn2 = this.ahp(bhw2.awc());
                if (bhn2 != null) {
                    this.jnl.remove(bhw2.awc());
                }
                epq2.jni = null;
                this.MessageDelegator.abd(epq2);
                break;
            }
            case 5: {
                bhy bhy2 = (bhy)bhr2;
                nhv.aav(5, "taskFailed", "Could disable clan with guid " + String.valueOf(bhy2.jpf));
                break;
            }
            case 6: {
                break;
            }
            case 3: {
                break;
            }
        }
    }

    void aab(bhr bhr2) {
        switch (bhr2.getType()) {
            case 4: {
                break;
            }
            case 2: {
                break;
            }
            case 1: {
                bhw bhw2 = (bhw)bhr2;
                epq epq2 = (epq)this.MessageDelegator.aap(21509, this.getGUID(), bhw2.jny);
                epq2.bgi(bhw2.dsc());
                bhn bhn2 = this.ahp(bhw2.awc());
                assert (bhn2 != null);
                assert (bhn2.jni != null);
                if (bhn2 == null) {
                    nhv.aav(5, "SFBoardManager", "taskCompleted() Creation Of Clan Forum Failed. Clan Data are NULL.");
                    bhn2 = new bhn();
                } else if (bhn2.jni == null) {
                    nhv.aav(5, "SFBoardManager", "taskCompleted() Creation Of Clan Forum Failed. Forum IDS are NULL.");
                }
                epq2.jni = bhn2.jni;
                this.MessageDelegator.abd(epq2);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                break;
            }
            case 3: {
                break;
            }
        }
    }

    int aaa(bhr bhr2, String string, String string2) {
        int n = this.jnn++;
        this.jnm.put(n, bhr2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.blg(string);
        mam2.dmf(n);
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
        return n;
    }

    public int drt() {
        return this.jnk;
    }
}

