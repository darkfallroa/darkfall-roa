// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class qwm
extends cgf
implements cgj {
    private final List cjoh = ner.rzj();
    private final List cjoi = ner.rzj();
    private final Set cjoj = ner.rzl();
    private long cjok = 0L;
    private long cjol = 0L;
    private boolean tee = false;
    private boolean cjql = false;
    private long cffo = 0L;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!nju.cjmg) {
            return;
        }
        this.cffo = (long)(sFGameTime.TotalTime * 1000.0);
        this.adm(System.currentTimeMillis());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11101: {
                this.aab((gyc)sFMessageBase);
                break;
            }
            case 11098: {
                this.aac((gyh)sFMessageBase);
                break;
            }
            case 28674: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(gyh gyh2) {
        if (gyh2.dbz == null) {
            return;
        }
        if (gyh2.agoz == 1) {
            this.cjoj.add(gyh2.dbz);
        } else if (gyh2.agoz == 2) {
            this.cjoj.remove(gyh2.dbz);
        }
    }

    private void aab(gyc gyc2) {
        this.cjoh.clear();
        this.cjoi.clear();
        if (gyc2.akco != null) {
            for (int i = 0; i < gyc2.akco.length; ++i) {
                SFNodeInfo sFNodeInfo = gyc2.akco[i];
                if (sFNodeInfo == null) continue;
                if ("GameLogic".equals(sFNodeInfo.getNodeType())) {
                    this.cjoh.add(sFNodeInfo);
                    continue;
                }
                if (!"AIGameLogic".equals(sFNodeInfo.getNodeType())) continue;
                this.cjoi.add(sFNodeInfo);
            }
        }
    }

    private void vqu() {
        this.tee = true;
        gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(gyb2);
    }

    private SFGUID vqq() {
        int n;
        int n2 = n = this.cjoh.isEmpty() ? 0 : ((SFNodeInfo)this.cjoh.get((int)0)).NodeID;
        if (n <= 0) {
            n = 300;
        }
        return net.acu(net.tzr, n);
    }

    private void adm(long l) {
        maz[] mazArray;
        String string;
        if (l < this.cjok) {
            return;
        }
        SFGUID sFGUID = this.vqq();
        if (sFGUID == null) {
            return;
        }
        long l2 = nju.cjmr;
        if (l2 < 5000L) {
            l2 = 5000L;
        }
        this.cjok = l + l2;
        if (this.cjol == 0L) {
            this.cjol = l;
        }
        if ((string = nju.cjmo) == null || string.trim().equals("")) {
            nhv.aav(5, "SFInstanceHostManager", "stampInstanceHostRecord() InstanceSatelliteID is empty - this satellite cannot register, so live will never offer its instance.");
            return;
        }
        qwk qwk2 = new qwk();
        qwk2.cjak = string;
        qwk2.cjlp = nju.cjmm != null ? nju.cjmm : "";
        qwk2.eyr = nju.cjmp != null ? nju.cjmp : "";
        qwk2.uac = nju.cjmq != null ? nju.cjmq : "";
        qwk2.cjuu = nju.cjvd;
        boolean bl = qwk2.ilc = !this.cjoi.isEmpty();
        if (qwk2.ilc) {
            this.vtz();
        }
        if (!qwk2.ilc || !this.tee) {
            this.vqu();
        }
        qwk2.cjlv = l;
        qwk2.cjlx = this.cjol;
        qwk2.ckhm = l - this.cffo;
        int n = 0;
        if (qwk2.eyr.equalsIgnoreCase("ff32")) {
            n = this.cjoj.size();
        } else {
            mazArray = (maz[])this.MessageDelegator.kbw().kbs().aad(net.cjmc);
            if (mazArray != null) {
                n = mazArray.vto();
            }
        }
        qwk2.cjly = n;
        qwk2.cjlz = nju.cjmt > 0 ? nju.cjmt : 0;
        mazArray = new maz[]{new maz()};
        mazArray[0].chy(4);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(string);
        mazArray[0].aac(qwk2);
        mazArray[0].blk("instance_hosts");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abc(gbl2);
        nhv.aav(3, "SFInstanceHostManager", "stampInstanceHostRecord() satellite=" + string + " ready=" + qwk2.ilc + " occupancy=" + qwk2.cjly + "/" + qwk2.cjlz + " clockEpoch=" + qwk2.ckhm + " (appTime=" + this.cffo + "ms) address='" + qwk2.cjlp + "' -> persistence manager " + String.valueOf(sFGUID) + " (aiNodes=" + this.cjoi.size() + " glNodes=" + this.cjoh.size() + ")");
    }

    private void vtz() {
        if (this.cjql) {
            return;
        }
        lzn lzn2 = (lzn)this.MessageDelegator.aaq(273, this.GUID, net.bovr);
        lzn2.jqk = "setloginreq";
        lzn2.acme = "";
        lzn2.bitu = "player";
        lzn2.ajnu = true;
        this.MessageDelegator.aab(lzn2);
        this.cjql = true;
        nhv.aav(3, "SFInstanceHostManager", "openSatelliteToPlayers() this satellite is ready (an AI node has registered) - sent setloginreq player so redirected players are not refused with 'Server is not open'.");
    }
}

