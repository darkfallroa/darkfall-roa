// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class jyk
implements aps {
    final /* synthetic */ dhn jVG;

    jyk(dhn dhn2) {
        this.jVG = dhn2;
    }

    public void a(jly jly2) {
        switch (jly2.jKl) {
            case CREATE: {
                if (dhn.a(this.jVG).containsKey(jly2.abu)) {
                    dhn.b((dhn)this.jVG).kyU.l(no.a(dhn.b((dhn)this.jVG).kyT, jly2.cC()));
                    return;
                }
                iqm iqm2 = new iqm(jly2.abu, aur.gb(jly2.ResourceType));
                dhn.a(this.jVG).put(jly2.abu, iqm2);
                dhn.b(iqm2, jly2);
                dhn.c(this.jVG).aKM();
                dhn.d(this.jVG).c(IObserverForMarkers$Type.Created, iqm2);
                break;
            }
            case DELETE: {
                iqm iqm3 = (iqm)dhn.a(this.jVG).get(jly2.abu);
                if (iqm3 == null) {
                    dhn.b((dhn)this.jVG).kyU.l(no.a(dhn.b((dhn)this.jVG).kyT, jly2.cC()));
                    return;
                }
                dhn.a(this.jVG).remove(jly2.abu);
                dhn.c(this.jVG).aKM();
                dhn.d(this.jVG).c(IObserverForMarkers$Type.Deleted, iqm3);
                break;
            }
            case MODIFY: {
                iqm iqm4 = (iqm)dhn.a(this.jVG).get(jly2.abu);
                if (iqm4 == null) {
                    dhn.b((dhn)this.jVG).kyU.l(no.a(dhn.b((dhn)this.jVG).kyT, jly2.cC()));
                    return;
                }
                dhn.b(iqm4, jly2);
                dhn.c(this.jVG).aKM();
                dhn.d(this.jVG).c(IObserverForMarkers$Type.Updated, iqm4);
                break;
            }
            default: {
                dhn.b((dhn)this.jVG).kyU.l(no.a(dhn.b((dhn)this.jVG).kyT, jly2.cC()));
                return;
            }
        }
    }
}

