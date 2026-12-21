// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class jxv
implements ndk {
    final /* synthetic */ jxu awed;

    jxv(jxu jxu2) {
        this.awed = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (jxu.aaa((jxu)this.awed).anuw.otu()) {
            SFComponent sFComponent;
            if (!this.awed.oso() && (sFComponent = jxu.aab((jxu)this.awed).anuw.otn()) instanceof ipi) {
                this.awed.osn();
            }
        } else if (this.awed.oso()) {
            this.awed.osm();
        }
    }
}

