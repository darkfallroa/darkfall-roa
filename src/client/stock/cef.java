// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cef
extends cec {
    public cef() {
        this(72);
    }

    public cef(int n) {
        super(n);
        this.setObjectType(95);
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7973: {
                this.aaa((fwf)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    @Override
    protected void fmp() {
        assert (this.oid != null);
        assert (this.oid.getResourceType() > 0);
        super.fmp();
        this.bcl(1);
        cem cem2 = this.oie.fri();
        this.oie.fqu();
        this.aaa(cem2, this.oie.fri());
    }

    private void aaa(cem cem2, cem cem3) {
        assert (cem2 != null);
        assert (cem3 != null);
        if (!cem2.frx()) {
            return;
        }
        List list = cem2.frv();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            cem cem4 = (cem)list.get(i);
            if (cem4.frw() instanceof cco) continue;
            if (cem4.frw() instanceof cdi) {
                cdi cdi2 = (cdi)cem4.frw();
                this.aaa(cdi2, cem3, false);
                if (!cdi2.fnx()) continue;
                cem cem5 = this.oie.atn(cdi2.getGUID());
                this.aaa(cem4, cem5);
                continue;
            }
            this.aab(cem4.frw(), cem3);
        }
    }

    private void aaa(fwf fwf2) {
        assert (this.Initialized);
        boolean bl = true;
        if (fwf2.zbe == null) {
            bl = false;
        } else if (fwf2.zbf == null) {
            bl = false;
        } else if (fwf2.ili == null) {
            bl = false;
        } else if (!this.arx(fwf2.zbe)) {
            bl = false;
        } else if (!this.arx(fwf2.zbf)) {
            bl = false;
        } else if (!this.arx(fwf2.ili)) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        cem cem2 = this.oie.atn(fwf2.zbe);
        assert (cem2 != null);
        cem cem3 = this.oie.atn(fwf2.zbf);
        assert (cem3 != null);
        cdi cdi2 = this.ase(fwf2.ili);
        assert (cdi2 != null);
        if (!cdi2.fqo().fru().equals(cem2)) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        if (!cem2.equals(cdi2.fqo().fru())) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        this.aab(cdi2, cem3);
        this.aaa(fwf2.aej(), 12, true, fwf2.hqo());
    }
}

