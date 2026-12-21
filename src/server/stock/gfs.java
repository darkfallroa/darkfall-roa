// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gfs
extends jsc {
    private int[] mT = null;
    private List gXJ = kvs.cgy();
    private int qD = 0;

    public gfs(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        ixz ixz2 = (ixz)this.MessageDelegator.a(23839, this.getGUID(), this.bId().eNN.EC());
        ixz2.jse = true;
        this.MessageDelegator.w(ixz2);
    }

    private void a(bik bik2) {
        SFGUID sFGUID = bik2.bso;
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE, new String[0]));
            this.Dt();
            return;
        }
        if (!bik2.cui) {
            this.mT = this.bIe().bxO();
            if (this.mT == null) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                return;
            }
            for (int i2 = 0; i2 < this.mT.length; ++i2) {
                kfo kfo2 = (kfo)this.MessageDelegator.a(23843, this.getGUID(), sFGUID);
                kfo2.gkX = bvd.jH(this.mT[i2]);
                kfo2.koW = this.bId().eNN.EC();
                kfo2.jse = true;
                this.MessageDelegator.w(kfo2);
                ++this.qD;
            }
        } else {
            ifw ifw2 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), this.bId().eNN.EC());
            ifw2.gkX = this.bId().eNN.EC();
            ifw2.jse = true;
            this.MessageDelegator.w(ifw2);
        }
    }

    private void a(ayf ayf2) {
        this.gXJ.add(ayf2);
        --this.qD;
        if (this.qD == 0) {
            this.fz();
            this.Dt();
        }
    }

    private void a(ffw ffw2) {
        int n2 = ffw2.cW;
        switch (n2) {
            case 3: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_BEING_REMOVED, new String[0]));
                break;
            }
            case 0: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
                break;
            }
            case 1: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_NOT_A_TENANT, new String[0]));
                break;
            }
            case 2: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TENANT_REMOVED_SUCCESS, new String[0]));
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            }
        }
        this.Dt();
    }

    private void fz() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (int i2 = 0; i2 < this.gXJ.size(); ++i2) {
            ayf ayf2 = (ayf)this.gXJ.get(i2);
            int n2 = ayf2.cW;
            Element element2 = this.Dv().b("Result", false);
            switch (n2) {
                case 0: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTION_FAILED, new String[0]), "Message", false));
                    break;
                }
                case 1: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_A_TENANT, new String[0]), "Message", false));
                    break;
                }
                case 2: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_THE_HOUSE, new String[0]), "Message", false));
                    break;
                }
                case 3: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TENANT_KICKED_SUCCESS, new String[0]), "Message", false));
                }
            }
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 23840: {
                this.a((bik)sFMessageBase);
                break;
            }
            case 23844: {
                this.a((ayf)sFMessageBase);
                break;
            }
            case 23836: {
                this.a((ffw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.gXJ = null;
        this.mT = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

