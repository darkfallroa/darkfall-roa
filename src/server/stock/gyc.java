// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class gyc
extends esw
implements lct {
    private Map hNm = kvs.cgz();
    private static final int hNn = 0;
    private static final int hNo = 1;
    private static final int hNp = 0;
    private static final int hNq = 1;
    private static final double hNr = 300.0;
    private double hNs = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hNm.isEmpty()) {
            return;
        }
        if (this.hNs + 300.0 < sFGameTime.TotalTime) {
            this.hNs = sFGameTime.TotalTime;
            for (kkq kkq2 : this.hNm.values()) {
                this.bq(kkq2.cco(), kkq2.ccq());
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.blJ();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26118: {
                this.a((dla)sFMessageBase);
                break;
            }
            case 26122: {
                this.a((lyd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lyd lyd2) {
        jll jll2 = (jll)this.MessageDelegator.a(26123, this.getGUID(), lyd2.cC());
        this.MessageDelegator.a(lyd2, jll2);
        kkq kkq2 = (kkq)this.hNm.get(lyd2.eug);
        if (kkq2 == null) {
            kkq2 = new kkq();
            kkq2.Ht(lyd2.eug);
            this.hNm.put(kkq2.cco(), kkq2);
        }
        jll2.gUg = kkq2.ccq();
        this.MessageDelegator.w(jll2);
    }

    private void a(dla dla2) {
        ftl ftl2 = (ftl)this.MessageDelegator.a(26119, this.getGUID(), dla2.cC());
        this.MessageDelegator.a(dla2, ftl2);
        assert (dla2.eug > 0);
        kkq kkq2 = (kkq)this.hNm.get(dla2.eug);
        if (kkq2 == null) {
            kkq2 = new kkq();
            kkq2.Ht(dla2.eug);
            this.hNm.put(kkq2.cco(), kkq2);
        }
        kkq2.Hs(dla2.esG);
        ftl2.gUg = kkq2.ccq();
        ftl2.gUf = false;
        if (kkq2.ccn()) {
            ftl2.gUf = true;
            ftl2.gUg = kkq2.ccp();
            this.bq(kkq2.cco(), 0);
        }
        this.MessageDelegator.w(ftl2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void blJ() {
        String string = "Select SlotResourceName,JackPot From gambling Where GameID=" + hip.bba + " And WorldID=" + hip.bbb;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void q(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Couldn't load Gambling Table.SQL Result Was NULL.");
            assert (false);
            return;
        }
        int n2 = hsy2.getErrorCode();
        if (n2 != 0) {
            dkh.c(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Couldn't load Gambling Table.SQL ErrorCode [" + n2 + "]");
            assert (false);
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (lpsArray != null && lpsArray.length > 0 && hiuArray != null && hiuArray.length > 0) {
            for (int i2 = 0; i2 < hiuArray.length; ++i2) {
                int n3;
                czn[] cznArray = hiuArray[i2].bqM();
                assert (lpsArray.length == cznArray.length);
                String string = null;
                int n4 = -1;
                for (n3 = 0; n3 < cznArray.length; ++n3) {
                    try {
                        switch (n3) {
                            case 0: {
                                string = cznArray[n3].toString();
                                break;
                            }
                            case 1: {
                                n4 = Integer.parseInt(cznArray[n3].toString());
                            }
                        }
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        dkh.c(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Number Format Exception For Entry [" + cznArray[n3] + "]");
                    }
                }
                n3 = hsj.bvJ().getType(string);
                if (n3 != -1) {
                    kkq kkq2 = (kkq)this.hNm.get(n3);
                    if (kkq2 == null) {
                        kkq2 = new kkq();
                        kkq2.Ht(n3);
                        this.hNm.put(kkq2.cco(), kkq2);
                    }
                    kkq2.jv(n4);
                }
                this.hNs = this.MessageDelegator.yx().TotalTime;
            }
            return;
        }
    }

    private void bq(int n2, int n3) {
        String string = hsj.bvJ().getName(n2);
        if (string != null) {
            string = "'" + string + "'";
            String string2 = "Insert Into gambling Values(" + hip.bba + "," + hip.bbb + "," + string + "," + n3 + ")" + " On Duplicate Key Update JackPot=" + n3;
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx(string2);
            bck2.setContext(0);
            this.MessageDelegator.b(bck2);
        }
    }

    private void r(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFSlotMachineGlobalManager", "handleSaveSlotMachineMiddlewareResponse() Couldn't save Slot Machine JackPot.");
            assert (false);
            return;
        }
        int n2 = hsy2.getErrorCode();
        if (n2 != 0) {
            dkh.c(5, "SFSlotMachineGlobalManager", "handleSaveSlotMachineMiddlewareResponse() Couldn't save Slot Machine JackPot.SQL ErrorCode [" + n2 + "]");
            assert (false);
            return;
        }
    }

    private void a(ekn ekn2) {
        int n2 = ekn2.getContext();
        switch (n2) {
            case 1: {
                this.q(ekn2);
                break;
            }
            case 0: {
                this.r(ekn2);
                break;
            }
            default: {
                dkh.c(5, "SFSlotMachineGlobalManager", "handleSqlResultMessage() Unknown Response Type [" + n2 + "]");
                assert (false);
                break;
            }
        }
    }
}

