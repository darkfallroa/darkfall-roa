// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class dop
extends cgf
implements cgj {
    private Map xvo = ner.rzk();
    private static final int xvp = 0;
    private static final int xvq = 1;
    private static final int xvr = 0;
    private static final int xvs = 1;
    private static final double xvt = 300.0;
    private double xvu = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.xvo.isEmpty()) {
            return;
        }
        if (this.xvu + 300.0 < sFGameTime.TotalTime) {
            this.xvu = sFGameTime.TotalTime;
            for (doo doo2 : this.xvo.values()) {
                this.aff(doo2.jci(), doo2.jck());
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jcl();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26118: {
                this.aaa((grx)sFMessageBase);
                break;
            }
            case 26122: {
                this.aaa((grv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grv grv2) {
        grw grw2 = (grw)this.MessageDelegator.aap(26123, this.getGUID(), grv2.aej());
        this.MessageDelegator.aab(grv2, grw2);
        doo doo2 = (doo)this.xvo.get(grv2.xvl);
        if (doo2 == null) {
            doo2 = new doo();
            doo2.cbx(grv2.xvl);
            this.xvo.put(doo2.jci(), doo2);
        }
        grw2.ajtd = doo2.jck();
        this.MessageDelegator.abd(grw2);
    }

    private void aaa(grx grx2) {
        gry gry2 = (gry)this.MessageDelegator.aap(26119, this.getGUID(), grx2.aej());
        this.MessageDelegator.aab(grx2, gry2);
        assert (grx2.xvl > 0);
        doo doo2 = (doo)this.xvo.get(grx2.xvl);
        if (doo2 == null) {
            doo2 = new doo();
            doo2.cbx(grx2.xvl);
            this.xvo.put(doo2.jci(), doo2);
        }
        doo2.cbw(grx2.ajtc);
        gry2.ajtd = doo2.jck();
        gry2.ajtf = false;
        if (doo2.jch()) {
            gry2.ajtf = true;
            gry2.ajtd = doo2.jcj();
            this.aff(doo2.jci(), 0);
        }
        this.MessageDelegator.abd(gry2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void jcl() {
        String string = "Select SlotResourceName,JackPot From gambling Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void abi(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Couldn't load Gambling Table.SQL Result Was NULL.");
            assert (false);
            return;
        }
        int n = noo2.lrj();
        if (n != 0) {
            nhv.aav(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Couldn't load Gambling Table.SQL ErrorCode [" + n + "]");
            assert (false);
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nohArray != null && nohArray.length > 0 && nopArray != null && nopArray.length > 0) {
            for (int i = 0; i < nopArray.length; ++i) {
                int n2;
                noj[] nojArray = nopArray[i].sqn();
                assert (nohArray.length == nojArray.length);
                String string = null;
                int n3 = -1;
                for (n2 = 0; n2 < nojArray.length; ++n2) {
                    try {
                        switch (n2) {
                            case 0: {
                                string = nojArray[n2].toString();
                                break;
                            }
                            case 1: {
                                n3 = Integer.parseInt(nojArray[n2].toString());
                            }
                        }
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        nhv.aav(5, "SFSlotMachineGlobalManager", "handleLoadSlotMachineMiddlewareResponseMessage() Number Format Exception For Entry [" + String.valueOf(nojArray[n2]) + "]");
                    }
                }
                n2 = SFGamelogicInfo.sby().arm(string);
                if (n2 != -1) {
                    doo doo2 = (doo)this.xvo.get(n2);
                    if (doo2 == null) {
                        doo2 = new doo();
                        doo2.cbx(n2);
                        this.xvo.put(doo2.jci(), doo2);
                    }
                    doo2.and(n3);
                }
                this.xvu = this.MessageDelegator.fcs().TotalTime;
            }
            return;
        }
    }

    private void aff(int n, int n2) {
        Object object = SFGamelogicInfo.sby().dww(n);
        if (object != null) {
            object = "'" + (String)object + "'";
            String string = "Insert Into gambling Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + (String)object + "," + n2 + ") On Duplicate Key Update JackPot=" + n2;
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            mam2.dmf(0);
            this.MessageDelegator.aab(mam2);
        }
    }

    private void abj(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFSlotMachineGlobalManager", "handleSaveSlotMachineMiddlewareResponse() Couldn't save Slot Machine JackPot.");
            assert (false);
            return;
        }
        int n = noo2.lrj();
        if (n != 0) {
            nhv.aav(5, "SFSlotMachineGlobalManager", "handleSaveSlotMachineMiddlewareResponse() Couldn't save Slot Machine JackPot.SQL ErrorCode [" + n + "]");
            assert (false);
            return;
        }
    }

    private void aak(man man2) {
        int n = man2.qqw();
        switch (n) {
            case 1: {
                this.abi(man2);
                break;
            }
            case 0: {
                this.abj(man2);
                break;
            }
            default: {
                nhv.aav(5, "SFSlotMachineGlobalManager", "handleSqlResultMessage() Unknown Response Type [" + n + "]");
                assert (false);
                break;
            }
        }
    }
}

