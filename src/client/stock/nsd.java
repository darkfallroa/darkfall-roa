// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class nsd
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18725: {
                this.aaa((evi)sFMessageBase);
                break;
            }
            case 16659: {
                this.aaa((feh)sFMessageBase);
                break;
            }
            case 34569: {
                this.aac((qaj)sFMessageBase);
                break;
            }
            case 13908: {
                this.aaa((fcz)sFMessageBase);
                break;
            }
            case 13910: {
                this.aaa((fdb)sFMessageBase);
                break;
            }
            case 13912: {
                this.aaa((fdd)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 11108: {
                this.aaa((gwu)sFMessageBase);
                break;
            }
            case 34817: {
                this.aaa((qco)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(evi evi2) {
        evi2.bfa(net.bpcc);
        this.MessageDelegator.abd(evi2);
    }

    private void aaa(feh feh2) {
        feh2.bfa(net.bpcc);
        this.MessageDelegator.abd(feh2);
    }

    private void aac(qaj qaj2) {
        qaj2.bfa(net.cday);
        this.MessageDelegator.abd(qaj2);
    }

    private void aaa(fcz fcz2) {
        fcz2.bfa(net.bpfz);
        this.MessageDelegator.abd(fcz2);
    }

    private void aaa(fdb fdb2) {
        fdb2.bfa(net.bpfz);
        this.MessageDelegator.abd(fdb2);
    }

    private void aaa(fdd fdd2) {
        fdd2.bfa(net.bpfz);
        this.MessageDelegator.abd(fdd2);
    }

    private void aaa(fhj fhj2) {
        fhj2.bfa(net.bpfz);
        this.MessageDelegator.abd(fhj2);
    }

    private void aaa(qco qco2) {
        qbx.aac(qco2);
    }

    private void aaa(gwu gwu2) {
        gwu gwu3 = (gwu)this.MessageDelegator.aap(11108, this.getGUID(), gwu2.aej());
        gwu3.ahae = true;
        gwu3.akac = gwu2.akac;
        gwu3.nhn = gwu2.nhn;
        switch (gwu2.akac) {
            case 0: {
                cud.rky = gwu2.akad;
                gwu3.agf = true;
                break;
            }
            case 1: {
                cud.rkx = gwu2.akae;
                gwu3.agf = true;
                break;
            }
            default: {
                gwu3.agf = false;
                nhv.aav(5, "SFGamelogicNodeMessageForwarder", "handleSystemConfigureGlobalSettingMessage(): Unhandled setting " + gwu2.akac);
            }
        }
        this.MessageDelegator.abc(gwu3);
    }
}

