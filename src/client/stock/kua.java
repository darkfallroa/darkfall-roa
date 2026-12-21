// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentOptionsMap$MarkerDisplayStyle;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kua
extends lez {
    private nqk baef;
    private SFDocumentOptionsMap$MarkerDisplayStyle ckkt;
    private List cwys;
    private String Name;
    final /* synthetic */ ktr cwyt;

    public kua(ktr ktr2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfa lfa2, String string2, nqk nqk2) {
        this.cwyt = ktr2;
        super(kbr2, string, sFPoint, sFSize, lfa2, string2);
        this.ckkt = SFDocumentOptionsMap$MarkerDisplayStyle.IconAndLabel;
        this.cwys = Collections.emptyList();
        this.baef = nqk2;
        if (!this.aaa((SFDocumentOptionsMap$MarkerDisplayStyle)nqk2.sss())) {
            this.ckkt = (SFDocumentOptionsMap$MarkerDisplayStyle)nqk2.sss();
        }
        this.bgn(!this.aaa((SFDocumentOptionsMap$MarkerDisplayStyle)nqk2.sss()));
    }

    private boolean aaa(SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle) {
        return sFDocumentOptionsMap$MarkerDisplayStyle == null || sFDocumentOptionsMap$MarkerDisplayStyle.equals(SFDocumentOptionsMap$MarkerDisplayStyle.None);
    }

    void pnb() {
        if (!this.aaa((SFDocumentOptionsMap$MarkerDisplayStyle)this.baef.sss())) {
            this.ckkt = (SFDocumentOptionsMap$MarkerDisplayStyle)this.baef.sss();
            this.baef.aaa(SFDocumentOptionsMap$MarkerDisplayStyle.None);
        } else {
            this.baef.aaa(this.ckkt);
        }
        this.bgn(!this.aaa((SFDocumentOptionsMap$MarkerDisplayStyle)this.baef.sss()));
    }

    void aal(List list, String string) {
        this.cwys = list;
        this.Name = string;
    }

    @Override
    public void lzu() {
        if (!this.cwyt.aak(this.cwys, this.Name)) {
            super.lzu();
        }
    }
}

