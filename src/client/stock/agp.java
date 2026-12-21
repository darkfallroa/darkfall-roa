// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class agp
extends cgf {
    private SFGUID aps;

    @Override
    public void initialize() {
        this.aps = net.dwm(this.GUID.getNodeID());
        if (SFDarkfallConfig.aom != null) {
            gvx gvx2 = (gvx)this.MessageDelegator.aap(11043, this.GUID, this.GUID);
            this.MessageDelegator.abd(gvx2);
        }
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11043: {
                this.aaa((gvx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gvx gvx2) {
        if (SFDarkfallConfig.aom == null) {
            nhv.aav(5, this.getClass().getName(), "handleCharacterSelectMessage() : PSOGUID is null!!!");
            assert (false);
            return;
        }
        nhv.aav(0, this.getClass().getName(), "handleCharacterSelectMessage() : CharGUID = " + String.valueOf(SFDarkfallConfig.aom));
        lzr lzr2 = (lzr)this.MessageDelegator.aaq(264, this.GUID, this.aps);
        lzr2.aam(SFDarkfallConfig.aom);
        this.MessageDelegator.aab(lzr2);
    }
}

