// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class crp
extends cra {
    private SFGUID ngk;
    private String ngj;
    private boolean dlx;

    public crp() {
        super(true);
        this.ObjectType = 139;
    }

    @Override
    public int bvu() {
        return 4;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void aaa(bbl bbl2) {
        super.aaa(bbl2);
        boolean bl = false;
        bbk bbk2 = bbl2.aqx(9824);
        if (bbk2 == null) {
            assert (false);
        } else {
            this.bhs((int)bbk2.cod());
        }
    }

    public final SFGUID gxt() {
        return this.ngk;
    }

    public final void awl(SFGUID sFGUID) {
        this.ngk = sFGUID;
    }

    public void ajp(boolean bl) {
        this.dlx = !bl;
        aga aga2 = (aga)this.gvx().acx(352);
        assert (aga2 != null);
        if (bl) {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void fbo() {
        this.fbp();
        ((aga)this.gvz().adb(352)).aoy();
    }

    @Override
    public void bhy(int n) {
        for (SFGUID sFGUID : this.qvl.keySet()) {
            epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
            epd2.afsp = n;
            epd2.gao = this.bvv();
            epd2.ngj = this.gxu();
            epd2.afsq = null;
            epd2.jmw = this.gxt();
            epd2.gan = this.bvu();
            this.MessageDelegator.abd(epd2);
        }
        this.qvl.clear();
    }

    @Override
    public int abt(SFGUID sFGUID, int n) {
        epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
        epd2.afsp = n;
        epd2.gao = this.bvv();
        epd2.ngj = this.gxu();
        epd2.afsq = null;
        epd2.jmw = this.gxt();
        epd2.gan = this.bvu();
        this.MessageDelegator.abd(epd2);
        return this.awf(sFGUID);
    }

    protected void fbp() {
        afm afm2 = this.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFSiegeStoneServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFSiegeStoneServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    public final String gxu() {
        return this.ngj;
    }

    public final void aoi(String string) {
        this.ngj = string;
    }

    @Override
    public void aeo(String string) {
        this.gao = string;
        this.gvx().adl(1328).ach(string);
    }
}

