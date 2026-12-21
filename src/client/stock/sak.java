// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sak
extends SFComponentText {
    final /* synthetic */ huc cttd;
    final /* synthetic */ irh ctte;

    sak(irh irh2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, huc huc2) {
        this.ctte = irh2;
        this.cttd = huc2;
        super(kbr2, string, sFPoint, sFSize, kwy2, string2);
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.cttd.mnr() != null) {
            this.ctte.aaj(this.cttd.mnr());
        }
    }

    @Override
    public void lzj() {
        super.lzj();
        SFPoint sFPoint = this.abj(SFPoint.ZERO);
        this.ctte.nhr().aaa(new String[]{nfb.cxuh.fjh(), nfb.brse.aad(new nly(irh.aac(this.cttd))).fjh()}, new ndk[]{new sal(this, sFPoint), new sam(this)});
    }
}

