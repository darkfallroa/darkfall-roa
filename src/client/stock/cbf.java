// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cbf
extends cbe {
    private SFVector3 mvz = new SFVector3();
    private SFGUID dho = null;
    private SFGUID obi = null;
    public String aah = null;
    private boolean obj = false;
    private boolean obk = false;

    public void abo(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID2 == null) {
            this.isc = true;
            return;
        }
        super.abn(sFGUID, sFGUID2);
        if (!this.obk) {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), sFGUID);
            gdv2.avf(true);
            gdv2.cqr(66);
            this.MessageDelegator.abd(gdv2);
        }
    }

    public void aad(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        if (sFGUID2 == null) {
            this.isc = true;
            return;
        }
        super.aac(sFGUID, sFGUID2, nArray, nArray2, list);
        if (!this.obk) {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), sFGUID);
            gdv2.avf(true);
            gdv2.cqr(66);
            this.MessageDelegator.abd(gdv2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                gdw gdw2 = (gdw)sFMessageBase;
                this.dho = gdw2.dho;
                this.obi = gdw2.aiws;
                this.obk = true;
                if (this.dho == null) {
                    this.isc = true;
                    return;
                }
                gde gde2 = (gde)this.MessageDelegator.aap(1028, this.getGUID(), this.dho);
                gde2.avf(true);
                this.MessageDelegator.abd(gde2);
                break;
            }
            case 1028: {
                gde gde3 = (gde)sFMessageBase;
                this.mvz = gde3.Position;
                this.aah = SFDarkfallConfig.ajk(this.mvz);
                this.obj = true;
                break;
            }
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                this.isc = true;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(cbe cbe2) {
        this.oay = cbe2.oay;
        this.aom = cbe2.aom;
        this.dqz = cbe2.dqz;
        this.dra = cbe2.dra;
        this.fjk = cbe2.fjk;
        this.drl = cbe2.drl;
        this.dak = cbe2.dak;
        this.drm = cbe2.drm;
        this.drn = cbe2.drm;
        this.oaz = cbe2.oaz;
        this.oba = cbe2.oba;
        this.obf = cbe2.obf;
        this.obg = cbe2.obg;
        this.gcy = cbe2.gcy;
        this.gcx = cbe2.gcx;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public boolean fil() {
        return super.fil();
    }

    @Override
    public boolean fim() {
        return super.fim() && this.obj && this.obk;
    }

    public SFVector3 eyr() {
        return this.mvz;
    }

    public void ada(SFVector3 sFVector3) {
        this.mvz = sFVector3;
    }

    public SFGUID cwn() {
        return this.dho;
    }

    public SFGUID fit() {
        return this.obi;
    }
}

