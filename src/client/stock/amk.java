// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class amk
extends cgf
implements cxb {
    private SFGUID dbz;
    private SFGUID ezz;
    private SFVector3 faa;
    private Integer fab;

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

    public void aaa(SFGUID sFGUID, cdi cdi2) {
        this.dbz = sFGUID;
        this.fab = cdi2.getResourceType();
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, cdi2.getGUID());
        gdq2.aiwd = 2;
        gdq2.nok = new int[]{4065};
        this.MessageDelegator.abd(gdq2);
    }

    private void aaa(gdr gdr2) {
        afm[] afmArray = gdr2.caq;
        if (afmArray == null) {
            return;
        }
        afm afm2 = this.aaa(afmArray);
        if (afm2 == null) {
            nhv.acz("SFObeliskItemDroppedNotifier", "Obelisk GUID null");
            return;
        }
        this.ezz = ((afw)afm2).aoo();
        this.bkx();
    }

    private afm aaa(afm[] afmArray) {
        int n = afmArray.length;
        for (int i = 0; i < n; ++i) {
            if (afmArray[i] == null || afmArray[i].getType() != 4065) continue;
            return afmArray[i];
        }
        return null;
    }

    private void bkx() {
        if (this.fab == null) {
            return;
        }
        if (this.faa == null) {
            return;
        }
        if (this.ezz == null) {
            return;
        }
        if (this.dbz == null) {
            return;
        }
        this.bky();
        this.bkz();
    }

    private void bky() {
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(1);
        gcs2.avr(this.ezz);
        gcs2.avt(this.dbz);
        gcs2.aeg(this.faa);
        gcs2.aai(this.fab);
        this.MessageDelegator.abd(gcs2);
    }

    @Override
    public void abf(SFVector3 sFVector3) {
        this.faa = sFVector3;
        if (sFVector3 == null) {
            nhv.acz("SFObeliskItemDroppedNotifier", "onPositionFound: Position null, retiring myself.");
            this.bkz();
            return;
        }
        this.bkx();
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
    }
}

