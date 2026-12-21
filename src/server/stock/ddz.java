// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ddz
extends esw
implements lct {
    public static final int eoV = 1;
    public static final int eD = 2;
    private SFGUID eoW = null;
    private static fuo eoX = new fuo();
    protected static final gxe eoY = gxe.hMg;
    protected static final hbe[] eoZ = new hbe[0];
    private static final String[] epa = new String[0];
    private final List epb = new LinkedList();
    private lll[] epc;
    private boolean Initialized;
    private boolean epd;
    private ArrayList epe = new ArrayList();
    private int[] epf = new int[10];
    int epg = 0;

    public ddz() {
        for (int i2 = 0; i2 < this.epf.length; ++i2) {
            this.epf[i2] = 0;
        }
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.epc = new lll[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            this.epc[i2] = new lll(null);
        }
        super.initialize();
        this.Initialized = true;
        if (hip.bqz()) {
            bsu bsu2 = (bsu)this.MessageDelegator.b(266, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
            bsu2.awN = 0;
            bsu2.NodeID = 0;
            bsu2.pt = this.MessageDelegator.DT();
            bsu2.ab = SFGUID.RESERVED_GUID;
            bsu2.cOK = 500;
            this.MessageDelegator.b(bsu2);
        }
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        this.epb.clear();
        this.epc = null;
        if (this.eoW != null) {
            bsu bsu2 = (bsu)this.MessageDelegator.b(266, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
            bsu2.awN = 2;
            bsu2.NodeID = 0;
            bsu2.pt = this.MessageDelegator.DT();
            bsu2.ab = this.eoW;
            bsu2.cOK = 500;
            this.MessageDelegator.b(bsu2);
        }
        super.cleanUp();
        this.Initialized = false;
    }

    private void a(hbe hbe2, String string, String string2) {
        double d2 = this.MessageDelegator.yx().TotalTime + 30.0;
        String[] stringArray = new String[]{"OK"};
        String string3 = hbe2.h();
        SFGUID sFGUID = bvd.cXc;
        SFGUID sFGUID2 = bvd.i(bvd.cXc, this.getGUID().getNodeID());
        SFGUID sFGUID3 = this.MessageDelegator.DT();
        aws aws2 = new aws(sFGUID3, d2, string3, stringArray);
        aws2.bnh = -1;
        aws2.bni = string2;
        aws2.Title = string == null ? "No title set" : string;
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.getGUID(), sFGUID2);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
    }

    private void gt(String string) {
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        this.cT(n2);
    }

    private void cT(int n2) {
        assert (n2 > 0);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setTargetObjectGUID(null);
        gmp2.setTargetPosition(new SFVector3());
        this.MessageDelegator.d(gmp2);
    }

    private void a(heu heu2) {
        SFChatEntryConfig sFChatEntryConfig = eoX.a(heu2.Ap(), heu2.aKN);
        hbe hbe2 = null;
        if (sFChatEntryConfig == null || sFChatEntryConfig.Strings == null) {
            hbe2 = eoX.a(heu2.Ap(), heu2.aKN, heu2.aKO);
        } else {
            if (sFChatEntryConfig.Strings.length == 1 && sFChatEntryConfig.Strings[0].Value.equals("")) {
                return;
            }
            hbe2 = eoX.a(sFChatEntryConfig, heu2.aKO);
            if (sFChatEntryConfig.Effect != null && !sFChatEntryConfig.Effect.equals("")) {
                this.gt(sFChatEntryConfig.Effect);
            }
        }
        this.a(heu2.Ap(), heu2.aKN, hbe2, heu2.aKO, heu2.bmb);
    }

    private void a(jgn jgn2) {
        List list = this.ak(jgn2.dG, jgn2.cxD);
        avz[] avzArray = new avz[list.size()];
        list.toArray(avzArray);
        co co2 = (co)this.MessageDelegator.a(2312, this.getGUID(), jgn2.cC());
        co2.dG = jgn2.dG;
        co2.dH = avzArray;
        co2.dI = this.aoT();
        this.MessageDelegator.w(co2);
    }

    private void a(dkk dkk2) {
        for (avz avz2 : this.epb) {
            ayk ayk2 = (ayk)this.MessageDelegator.a(2328, this.getGUID(), dkk2.cC());
            ayk2.bpL = avz2;
            ayk2.bpK = true;
            this.MessageDelegator.w(ayk2);
        }
    }

    private void a(lyp lyp2) {
        this.El();
    }

    private void c(baj baj2) {
        int n2 = baj2.bsq;
        int n3 = baj2.iW;
        SFGUID sFGUID = baj2.cC();
        if (n2 != 1) {
            return;
        }
        this.epc[n2].lnq.put(sFGUID, n3);
        this.epe.add(sFGUID);
    }

    private void b(csd csd2) {
        int n2 = csd2.bsq;
        SFGUID sFGUID = csd2.cC();
        if (n2 != 1) {
            return;
        }
        this.epc[n2].lnq.remove(sFGUID);
        this.epe.remove(sFGUID);
    }

    private void b(jaz jaz2) {
        this.a(jaz2.dNk, jaz2.gcy, jaz2.dNj, SFChatConstants$ChatMessageTarget.getValue(jaz2.dNi), jaz2.dNm, jaz2.dNn, jaz2.dNl);
    }

    void a(dgc dgc2) {
        this.epf[this.epg] = dgc2.eqo;
        ++this.epg;
        if (this.epg >= this.epf.length) {
            this.epg = 0;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.epf.length; ++i2) {
            n2 += this.epf[i2];
        }
        hip.ids = n2 / this.epf.length;
        hip.idt = dgc2.eqm;
        hip.idu = dgc2.eqn;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 267: {
                this.eoW = ((fjm)sFMiddlewareMessage).ab;
                break;
            }
            case 268: {
                this.a((dgc)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.alC().equals(this.GUID));
        switch (sFMessageBase.caC()) {
            case 2305: {
                this.a((heu)sFMessageBase);
                break;
            }
            case 2310: {
                this.a((lyp)sFMessageBase);
                break;
            }
            case 2311: {
                this.a((jgn)sFMessageBase);
                break;
            }
            case 12289: {
                this.c((baj)sFMessageBase);
                break;
            }
            case 12290: {
                this.b((csd)sFMessageBase);
                break;
            }
            case 2315: {
                this.b((jaz)sFMessageBase);
                break;
            }
            case 2327: {
                this.a((dkk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (kax.bz(sFGameTime));
        if (this.epd) {
            this.nC(1);
            this.epd = false;
        }
    }

    private void nC(int n2) {
        for (SFGUID sFGUID : this.epc[n2].lnq.keySet()) {
            Integer n3 = (Integer)this.epc[n2].lnq.get(sFGUID);
            ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.getGUID(), sFGUID);
            ghz2.iW = n3;
            this.MessageDelegator.w(ghz2);
        }
    }

    private void El() {
        this.epb.clear();
        this.epd = true;
    }

    private void b(avz avz2) {
        if (avz.bmf == null) {
            kjn kjn2 = (kjn)this.MessageDelegator.aKm().bkz().bu(bvd.cUM);
            avz.bmf = kjn2.cca();
        }
        if (this.epb.size() >= 1000) {
            this.epb.remove(0);
        }
        this.epb.add(avz2);
        this.epd = true;
        for (SFGUID sFGUID : this.epe) {
            ayk ayk2 = (ayk)this.MessageDelegator.a(2328, this.getGUID(), sFGUID);
            ayk2.bpL = avz2;
            ayk2.bpK = false;
            this.MessageDelegator.w(ayk2);
        }
    }

    private void a(String string, String string2, String string3, SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string4, int n2, SFVector3 sFVector3) {
        int n3 = string.indexOf(10);
        if (n3 >= 0) {
            string = string.substring(0, n3) + "(Linefeed removed)";
        }
        avz avz2 = new avz(System.currentTimeMillis(), string, string2, string3, sFChatConstants$ChatMessageTarget, string4, n2, sFVector3);
        this.b(avz2);
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2, hbe hbe2, hbe[] hbeArray, String string) {
        String string2;
        int n3;
        String[] stringArray = null;
        if (hbeArray != null) {
            stringArray = new String[hbeArray.length];
            for (int i2 = 0; i2 < hbeArray.length; ++i2) {
                stringArray[i2] = hbeArray[i2].h();
            }
        } else {
            stringArray = epa;
        }
        if ((n3 = (string2 = hbe2.h()).indexOf(10)) >= 0) {
            string2 = string2.substring(0, n3) + "(Linefeed removed)";
        }
        avz avz2 = new avz(System.currentTimeMillis(), string2, sFChatConstants$ChatNotificationType, n2, stringArray, string);
        this.b(avz2);
    }

    private List ak(int n2, int n3) {
        int n4;
        if (n2 > this.epb.size()) {
            n2 = this.epb.size();
        }
        if ((n4 = n2 + n3) > this.epb.size()) {
            n4 = this.epb.size();
        }
        return this.epb.subList(n2, n4);
    }

    private int aoT() {
        return this.epb.size();
    }

    private String aoU() {
        return "xml-files/client/chat/chat_log.xml";
    }
}

