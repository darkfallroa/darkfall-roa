// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fot
extends jxq {
    private SFGUID abX;
    private String abW;
    private boolean gki;

    public fot() {
        super(true);
        this.ObjectType = 139;
    }

    @Override
    public int ta() {
        return 4;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void a(ld ld2) {
        super.a(ld2);
        boolean bl2 = false;
        hjo hjo2 = ld2.aD(9824);
        if (hjo2 == null) {
            assert (false);
        } else {
            this.dc((int)hjo2.getValue());
        }
    }

    public final SFGUID aRN() {
        return this.abX;
    }

    public final void hh(SFGUID sFGUID) {
        this.abX = sFGUID;
    }

    public void aG(boolean bl2) {
        this.gki = !bl2;
        bka bka2 = (bka)this.aup().js(352);
        assert (bka2 != null);
        if (bl2) {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void ty() {
        this.tz();
        ((bka)this.baZ().jt(352)).abq();
    }

    @Override
    public void tW(int n2) {
        for (SFGUID sFGUID : this.Rs.keySet()) {
            kle kle2 = (kle)this.MessageDelegator.a(17422, this.getGUID(), sFGUID);
            kle2.cmm = n2;
            kle2.qo = this.wC();
            kle2.abW = this.aRO();
            kle2.kzw = null;
            kle2.aNd = this.aRN();
            kle2.azg = this.ta();
            this.MessageDelegator.w(kle2);
        }
        this.Rs.clear();
    }

    @Override
    public int w(SFGUID sFGUID, int n2) {
        kle kle2 = (kle)this.MessageDelegator.a(17422, this.getGUID(), sFGUID);
        kle2.cmm = n2;
        kle2.qo = this.wC();
        kle2.abW = this.aRO();
        kle2.kzw = null;
        kle2.aNd = this.aRN();
        kle2.azg = this.ta();
        this.MessageDelegator.w(kle2);
        return this.aR(sFGUID);
    }

    protected void tz() {
        dsy dsy2 = this.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFSiegeStoneServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFSiegeStoneServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    public final String aRO() {
        return this.abW;
    }

    public final void jp(String string) {
        this.abW = string;
    }
}

