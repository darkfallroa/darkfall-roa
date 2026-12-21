// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bzz
extends bzs {
    public static final int nwb = 1;
    private SFGUID den = null;
    private boolean cdzh = false;
    private cbi[] nwc = null;
    private List cdzi = ner.rzj();

    public bzz() {
        super(false);
    }

    @Override
    public boolean ffv() {
        return super.ffv();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11783: {
                this.aaa((ful)sFMessageBase);
                break;
            }
            case 11785: {
                this.aaa((fuj)sFMessageBase);
                break;
            }
            case 11788: {
                this.aaa((fui)sFMessageBase);
                break;
            }
            case 12289: {
                this.aaa((geo)sFMessageBase);
                break;
            }
            case 12290: {
                this.aaa((geu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ful ful2) {
        cbi[] cbiArray = null;
        cbiArray = this.nwc;
        fum fum2 = (fum)this.MessageDelegator.aap(11784, this.GUID, ful2.aej());
        fum2.aige = cbiArray;
        this.MessageDelegator.abd(fum2);
    }

    private void aaa(fuj fuj2) {
        assert (this.den != null);
        if (fuj2.aigf == null) {
            return;
        }
        int n = ((cad)this.nuz).fgo();
        assert (n > 0);
        fuj2.aal(this.GUID);
        fuj2.bfa(net.acu(this.GUID, n));
        fuj2.den = this.den;
        fuj2.eeq = net.acu(net.bowd, this.GUID.getNodeID());
        this.MessageDelegator.abd(fuj2);
    }

    private void aaa(fui fui2) {
        if (fui2.aige == null) {
            return;
        }
        if (this.den == null) {
            if (fui2.den == null) {
                return;
            }
            this.den = fui2.den;
        }
        assert (this.den != null);
        cbi[] cbiArray = fui2.aige;
        for (int i = 0; i < cbiArray.length; ++i) {
            Object object;
            cbi cbi2 = cbiArray[i];
            int n = cbi2.fjb();
            if (n > 0) {
                object = (njb)SFGamelogicInfo.sby().dxj(n);
                cbi2.aaa(((njb)object).fja());
            } else {
                cbi2.aaa(nkh.btxu);
            }
            object = cbi2.fjc();
            int[] nArray = cbi2.fjd();
            ArrayList arrayList = ner.rzj();
            for (int j = 0; j < ((Object)object).length; ++j) {
                arrayList.add(new cbl((int)object[j], nArray[j]));
            }
            cbi2.acc(arrayList);
        }
        this.nwc = fui2.aige;
        this.azs(1);
    }

    public boolean uto() {
        return this.nwc != null && this.nwc.length > 0;
    }

    private void aaa(geq geq2) {
        switch (geq2.kor()) {
            case 12289: {
                geo geo2 = (geo)geq2;
                if (geo2.pnz <= 0) {
                    return;
                }
                if (geo2.aiph <= 0) {
                    return;
                }
                if (geo2.aiph != 1) break;
                nhe nhe2 = this.bpq(geo2.aej());
                if (nhe2 != null) {
                    nhe2.pnz = geo2.pnz;
                    return;
                }
                nhe nhe3 = new nhe();
                nhe3.ahsc = geo2.aej();
                nhe3.pnz = geo2.pnz;
                this.cdzi.add(nhe3);
                if (this.nwc == null) break;
                this.abh(nhe3.ahsc, nhe3.pnz);
                break;
            }
            case 12290: {
                geu geu2 = (geu)geq2;
                if (geu2.aiph <= 0) {
                    return;
                }
                if (geu2.aiph != 1) break;
                nhe nhe4 = this.bpq(geu2.aej());
                if (nhe4 == null) {
                    return;
                }
                this.cdzi.remove(nhe4);
                break;
            }
        }
    }

    private nhe bpq(SFGUID sFGUID) {
        for (int i = 0; i < this.cdzi.size(); ++i) {
            nhe nhe2 = (nhe)this.cdzi.get(i);
            if (!nhe2.ahsc.equals(sFGUID)) continue;
            return nhe2;
        }
        return null;
    }

    private void azs(int n) {
        switch (n) {
            case 1: {
                for (int i = 0; i < this.cdzi.size(); ++i) {
                    nhe nhe2 = (nhe)this.cdzi.get(i);
                    this.abh(nhe2.ahsc, nhe2.pnz);
                    nhe2.bthu = this.MessageDelegator.fcs().TickCount;
                }
                break;
            }
        }
    }

    private void abh(SFGUID sFGUID, int n) {
        ges ges2 = (ges)this.MessageDelegator.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.MessageDelegator.abd(ges2);
    }
}

