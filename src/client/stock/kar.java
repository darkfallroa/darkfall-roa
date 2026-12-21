// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;

public class kar
extends kap {
    final kau axfh = new kau(null);
    private final List axfi = new LinkedList();

    public kar(kbr kbr2, nqc nqc2, lay lay2) {
        super(kbr2.axkj, nqc2, lay2);
        this.aai(this.axey);
        this.bal(true);
    }

    @Override
    public void lxh() {
        assert (this.pcg());
        this.bal(false);
        super.lxh();
    }

    @Override
    public void ahj(double d) {
        assert (this.pcg());
        this.axfh.abn(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d));
        super.ahj(d);
    }

    @Override
    protected void aab(boolean bl, SFComponent sFComponent) {
        assert (this.pcg());
        super.aab(bl, sFComponent);
        if (sFComponent instanceof kuo) {
            if (bl) {
                this.aaa((kuo)sFComponent);
            } else {
                for (kas kas2 : this.axfi) {
                    if (kas2.axfk != sFComponent) continue;
                    this.axfi.remove(kas2);
                    kas2.abg();
                    break;
                }
            }
        }
    }

    private void aai(SFComponent sFComponent) {
        if (sFComponent instanceof kuo) {
            this.aaa((kuo)sFComponent);
        } else if (sFComponent instanceof kay) {
            kay kay2 = (kay)sFComponent;
            for (SFComponent sFComponent2 : kay2.oxp()) {
                this.aai(sFComponent2);
            }
        }
    }

    private void aaa(kuo kuo2) {
        this.axfi.add(new kas(this, kuo2));
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

