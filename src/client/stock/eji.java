// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eji
extends ehi {
    public static final int ackm = 0;
    public static final int ackn = 1;
    private int[] abuu = null;
    private List abuq = ner.rzj();
    private int dpu = 0;
    private SFGUID acko = null;

    public eji(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        frc frc2 = (frc)this.MessageDelegator.aap(23839, this.getGUID(), this.knu().abob.kle());
        frc2.acom = true;
        this.MessageDelegator.abd(frc2);
    }

    private void aaa(frd frd2) {
        this.acko = frd2.acko;
        if (this.acko == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE, new String[0]));
            this.kjz();
            return;
        }
        int n = this.knv().kkn();
        switch (n) {
            case 1: {
                if (!frd2.eux) {
                    this.kok();
                    return;
                }
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_THE_HOUSE, new String[0]));
                this.kjz();
                return;
            }
            case 0: {
                if (!frd2.eux) {
                    this.koi();
                    return;
                }
                this.koj();
                return;
            }
        }
        assert (false) : "Invalid operation type : " + n;
        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
        this.kjz();
    }

    private void koi() {
        this.abuu = this.knv().kkq();
        if (this.abuu == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        for (int i = 0; i < this.abuu.length; ++i) {
            frv frv2 = (frv)this.MessageDelegator.aap(23843, this.getGUID(), this.acko);
            frv2.aias = net.dwn(this.abuu[i]);
            frv2.aiat = this.knu().abob.kle();
            frv2.acom = true;
            this.MessageDelegator.abd(frv2);
            ++this.dpu;
        }
    }

    private void koj() {
        fsb fsb2 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), this.knu().abob.kle());
        fsb2.aias = this.knu().abob.kle();
        fsb2.acom = true;
        this.MessageDelegator.abd(fsb2);
    }

    private void kok() {
        this.abuu = this.knv().kkq();
        if (this.abuu == null) {
            this.abuu = new int[0];
        }
        boolean[] blArray = new boolean[this.abuu.length];
        SFGUID[] sFGUIDArray = new SFGUID[this.abuu.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            sFGUIDArray[i] = net.dwn(this.abuu[i]);
            blArray[i] = true;
        }
        frr frr2 = (frr)this.MessageDelegator.aap(23847, this.getGUID(), this.acko);
        frr2.aav(sFGUIDArray);
        frr2.bhr(this.knu().abob.kle());
        this.MessageDelegator.abd(frr2);
    }

    private void aaa(frw frw2) {
        this.abuq.add(frw2);
        --this.dpu;
        if (this.dpu == 0) {
            this.kmz();
            this.kjz();
        }
    }

    private void aaa(frs frs2) {
        if (frs2.ldp() == 1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGES_SAVED, new String[0]));
        } else if (frs2.ldp() == 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_THE_HOUSE, new String[0]));
        } else if (frs2.ldp() == 3) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_TENANTS, new String[0]));
        } else {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
        }
        this.kjz();
    }

    private void aaa(fsc fsc2) {
        int n = fsc2.agn;
        switch (n) {
            case 3: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_BEING_REMOVED, new String[0]));
                break;
            }
            case 0: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
                break;
            }
            case 1: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_NOT_A_TENANT, new String[0]));
                break;
            }
            case 2: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TENANT_REMOVED_SUCCESS, new String[0]));
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            }
        }
        this.kjz();
    }

    private void kmz() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (int i = 0; i < this.abuq.size(); ++i) {
            frw frw2 = (frw)this.abuq.get(i);
            int n = frw2.agn;
            Element element2 = this.kka().aal("Result", false);
            switch (n) {
                case 0: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTION_FAILED, new String[0]), "Message", false));
                    break;
                }
                case 1: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_A_TENANT, new String[0]), "Message", false));
                    break;
                }
                case 2: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_THE_HOUSE, new String[0]), "Message", false));
                    break;
                }
                case 3: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TENANT_KICKED_SUCCESS, new String[0]), "Message", false));
                }
            }
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 23840: {
                this.aaa((frd)sFMessageBase);
                break;
            }
            case 23844: {
                this.aaa((frw)sFMessageBase);
                break;
            }
            case 23836: {
                this.aaa((fsc)sFMessageBase);
                break;
            }
            case 23848: {
                this.aaa((frs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abuq = null;
        this.abuu = null;
        this.acko = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

