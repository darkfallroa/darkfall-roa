// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class qom
extends kay {
    final kvo cgke;
    final SFComponentText cgkf;
    SFGUID cgav;
    private boolean hovered;
    private boolean cfyk;
    final /* synthetic */ kvc cgkg;

    qom(kvc kvc2, int n) {
        this.cgkg = kvc2;
        super(kvc2.anzq, "member " + n, new SFPoint(0, 0), new SFSize(176, 28));
        this.hovered = false;
        this.cfyk = false;
        kvc2.atig.aal(this);
        this.cgke = new kvo((kbr)kvc2.anzq, "background sprite", SFPoint.ZERO, new SFSize(176, 28), kvc2.anzq.annr.awhl);
        this.aal(this.cgke);
        this.cgke.abw(sjj.cwcl);
        this.cgke.bew(true);
        this.cgkf = new SFComponentText(kvc2.anzq, "text", new SFPoint(8, 0), new SFSize(164, 28), kvc2.cgju, "");
        this.aal(this.cgkf);
    }

    void aap(boolean bl) {
        this.cfyk = bl;
        this.vcm();
    }

    private void vcm() {
        if (this.cfyk) {
            this.cgke.abw(sjj.cwck);
            this.cgke.bew(false);
        } else if (this.hovered) {
            this.cgke.abw(sjj.cwcl);
            this.cgke.bew(false);
        } else {
            this.cgke.bew(true);
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.hovered = true;
        this.vcm();
    }

    @Override
    public void muh() {
        super.muh();
        this.hovered = false;
        this.vcm();
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.cgav != null) {
            this.cgkg.bql(this.cgav);
        }
    }
}

