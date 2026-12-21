// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class arq
extends cgf {
    private arr ggm;

    public arq(arr arr2) {
        this.ggm = arr2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5634: {
                this.aaa((gdr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void ahy(SFGUID sFGUID) {
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, sFGUID);
        gdq2.aiwd = 2;
        gdq2.nok = new int[]{4065};
        this.MessageDelegator.abd(gdq2);
    }

    private void aaa(gdr gdr2) {
        afm[] afmArray = gdr2.caq;
        if (afmArray == null) {
            nhv.acz("SFObeliskInventoryItemGUIDFetcher", "handleObjectInfoAttributeResponse(OBELISK) Attributes array is null.");
            this.bxo();
            return;
        }
        afm afm2 = this.aaa(afmArray);
        if (afm2 == null) {
            nhv.acz("SFObeliskInventoryItemGUIDFetcher", "Obelisk GUID null");
            this.bxo();
            return;
        }
        SFGUID sFGUID = ((afw)afm2).aoo();
        this.ggm.ahz(sFGUID);
        this.bkz();
    }

    private afm aaa(afm[] afmArray) {
        int n = afmArray.length;
        for (int i = 0; i < n; ++i) {
            if (afmArray[i] == null || afmArray[i].getType() != 4065) continue;
            return afmArray[i];
        }
        return null;
    }

    private void bxo() {
        this.ggm.bxp();
        this.bkz();
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
    }
}

