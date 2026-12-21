// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFGUID;

public class dad
extends esw {
    private kkz[] ekn = null;
    private acv[] eko = null;
    private kkz ekp = null;
    private acv ekq = null;
    private List ekr = kvs.cgy();
    private fxx eks = null;
    private String ekt = null;
    private SFGUID eku = null;
    private boolean ekv = false;

    @Override
    public void initialize() {
        super.initialize();
        this.amM();
        this.amN();
        this.amK();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.amL();
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        switch (sFRenderResponseBase.TQ) {
            case 5: {
                this.a((kqs)sFRenderResponseBase);
                break;
            }
            case 6: {
                this.a((jpi)sFRenderResponseBase);
                break;
            }
            case 7: {
                this.a((khu)sFRenderResponseBase);
            }
        }
        super.receiveRenderResponse(sFRenderResponseBase);
    }

    private void amK() {
        kos kos2 = (kos)this.MessageDelegator.eg(15);
        kos2.i(this.getGUID());
        kos2.ab = this.eku = this.MessageDelegator.DT();
        kos2.kFE = 1;
        this.MessageDelegator.a(kos2);
    }

    private void amL() {
        if (this.eku == null) {
            return;
        }
        kos kos2 = (kos)this.MessageDelegator.eg(15);
        kos2.i(this.getGUID());
        kos2.ab = this.eku;
        kos2.kFE = 2;
        this.MessageDelegator.a(kos2);
        this.eku = null;
    }

    private void amM() {
        brf brf2 = (brf)this.MessageDelegator.eg(16);
        brf2.i(this.getGUID());
        this.MessageDelegator.a(brf2);
    }

    private void amN() {
        hlz hlz2 = (hlz)this.MessageDelegator.eg(17);
        hlz2.i(this.getGUID());
        this.MessageDelegator.a(hlz2);
    }

    private void a(kqs kqs2) {
        assert (kqs2.ab != null);
        assert (kqs2.ab.equals(this.eku));
        this.eks.aYy().io(kqs2.hWF);
        hip.idl = kqs2.hWz;
        hip.idk = kqs2.hWy;
        this.eks.aYB().iX(fip.n(kqs2.hWy, kqs2.hWz, kqs2.kHy));
        this.eks.aYB().iH(!kqs2.kHz);
        this.eks.aYw().dA(kqs2.hWB);
        this.eks.aYw().dB(kqs2.cPT);
        this.eks.aYw().dC(kqs2.cPV);
        this.eks.aYw().jg(kqs2.cPX);
        this.eks.aYD().dp(kqs2.hWC | kqs2.hWD);
        this.eks.aYx().jr(kqs2.hWE);
        this.eks.aYA().Ep(kqs2.kHA);
        this.eks.jo(true);
    }

    private void a(jpi jpi2) {
        this.ekn = jpi2.ekn;
        this.amO();
    }

    private void a(khu khu2) {
        this.eko = khu2.eko;
        this.amO();
    }

    private void amO() {
        Iterator<Object> iterator;
        int n2;
        if (this.ekn == null) {
            return;
        }
        if (this.eko == null) {
            return;
        }
        for (n2 = 0; n2 < this.ekn.length; ++n2) {
            if (!this.ekn[n2].ahP) continue;
            assert (this.ekp == null);
            this.ekp = this.ekn[n2];
        }
        for (n2 = 0; n2 < this.eko.length; ++n2) {
            iterator = this.eko[n2];
            if (!((acv)((Object)iterator)).ahP || ((acv)((Object)iterator)).ahN != 1) continue;
            assert (this.ekq == null);
            this.ekq = iterator;
        }
        assert (this.ekp != null);
        assert (this.ekq != null);
        assert (this.ekq.ahQ != null);
        dkh.c(0, "SFRenderOptionsSensorManager", "checkDeviceAdapters() Number of DMODES: " + this.ekq.ahQ.length);
        for (n2 = 0; n2 < this.ekq.ahQ.length; ++n2) {
            iterator = this.ekq.ahQ[n2];
            if (((ivd)((Object)iterator)).jiC != 22 && ((ivd)((Object)iterator)).jiC != 21) continue;
            this.ekr.add(iterator);
        }
        dkh.c(0, "SFRenderOptionsSensorManager", "checkDeviceAdapters() NUMBER OF DISPLAYMODES: " + this.ekr.size());
        SortedMap sortedMap = kvs.cgG();
        for (ivd object : this.ekr) {
            assert (object != null);
            sortedMap.put(new Integer(object.bE * object.hFm), object);
        }
        this.ekr.clear();
        for (Map.Entry entry : sortedMap.entrySet()) {
            assert (entry.getValue() != null);
            this.ekr.add(entry.getValue());
        }
        this.ekt = fip.an(this.ekr);
        this.amP();
    }

    void amP() {
        fip fip2 = this.eks.aYB();
        fip2.iY(this.ekt);
        this.eks.jo(true);
    }

    public void a(fxx fxx2) {
        this.eks = fxx2;
    }
}

