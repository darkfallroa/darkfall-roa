// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lmy
extends fuq {
    public static final int lol = 1;
    private SFGUID mu = null;
    private ffu[] lom = null;
    private dsi lon = null;

    public lmy() {
        super(false);
    }

    @Override
    public boolean aOg() {
        return super.aOg();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11783: {
                this.a((eou)sFMessageBase);
                break;
            }
            case 11785: {
                this.c((ho)sFMessageBase);
                break;
            }
            case 11788: {
                this.a((bif)sFMessageBase);
                break;
            }
            case 12289: {
                this.a((baj)sFMessageBase);
                break;
            }
            case 12290: {
                this.a((csd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(eou eou2) {
        ffu[] ffuArray = null;
        ffuArray = this.lom;
        ljx ljx2 = (ljx)this.MessageDelegator.a(11784, this.GUID, eou2.cC());
        ljx2.ctV = ffuArray;
        this.MessageDelegator.w(ljx2);
    }

    private void c(ho ho2) {
        assert (this.mu != null);
        if (ho2.mt == null) {
            return;
        }
        int n2 = ((lht)this.fZT).asv();
        assert (n2 > 0);
        ho2.l(this.GUID);
        ho2.hD(bvd.i(this.GUID, n2));
        ho2.mu = this.mu;
        ho2.mv = bvd.i(bvd.cUM, this.GUID.getNodeID());
        this.MessageDelegator.w(ho2);
    }

    private void a(bif bif2) {
        if (bif2.ctV == null) {
            return;
        }
        if (this.mu == null) {
            if (bif2.mu == null) {
                return;
            }
            this.mu = bif2.mu;
        }
        assert (this.mu != null);
        ffu[] ffuArray = bif2.ctV;
        for (int i2 = 0; i2 < ffuArray.length; ++i2) {
            Object object;
            ffu ffu2 = ffuArray[i2];
            int n2 = ffu2.aOz();
            if (n2 > 0) {
                object = (cex)hsj.bvJ().pi(n2);
                ffu2.b(((cex)object).kS());
            } else {
                ffu2.b(lzk.lEn);
            }
            object = ffu2.aOA();
            int[] nArray = ffu2.aOB();
            ArrayList arrayList = kvs.cgy();
            for (int i3 = 0; i3 < ((Object)object).length; ++i3) {
                arrayList.add(new bdy((int)object[i3], nArray[i3]));
            }
            ffu2.am(arrayList);
        }
        this.lom = bif2.ctV;
        this.cS(1);
    }

    private void a(cwg cwg2) {
        switch (cwg2.caC()) {
            case 12289: {
                baj baj2 = (baj)cwg2;
                if (baj2.iW <= 0) {
                    return;
                }
                if (baj2.bsq <= 0) {
                    return;
                }
                if (baj2.bsq != 1) break;
                if (this.lon != null) {
                    return;
                }
                this.lon = new dsi();
                this.lon.NP = baj2.cC();
                this.lon.iW = baj2.iW;
                break;
            }
            case 12290: {
                csd csd2 = (csd)cwg2;
                if (csd2.bsq <= 0) {
                    return;
                }
                if (csd2.bsq != 1) break;
                if (this.lon == null) {
                    return;
                }
                this.lon = null;
                break;
            }
        }
    }

    private void cS(int n2) {
        switch (n2) {
            case 1: {
                if (this.lon == null || this.lon.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.e(this.lon.NP, this.lon.iW);
                this.lon.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
        }
    }

    private void e(SFGUID sFGUID, int n2) {
        ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.GUID, sFGUID);
        ghz2.iW = n2;
        this.MessageDelegator.w(ghz2);
    }
}

