// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Rectangle;
import spenefett.util.SFGUID;

class prh
implements Runnable {
    final /* synthetic */ int cyug;
    final /* synthetic */ SFGUID cyuh;
    final /* synthetic */ prf cbdo;

    prh(prf prf2, int n, SFGUID sFGUID) {
        this.cbdo = prf2;
        this.cyug = n;
        this.cyuh = sFGUID;
    }

    @Override
    public void run() {
        this.cbdo.cyuf = true;
        try {
            this.cbdo.cbdi.changeSelection(this.cyug, 0, false, false);
        }
        finally {
            this.cbdo.cyuf = false;
        }
        this.cbdo.cyue.clear();
        this.cbdo.cyue.add(this.cyuh);
        Rectangle rectangle = this.cbdo.cbdi.getCellRect(this.cyug, 0, true);
        if (rectangle != null) {
            this.cbdo.cbdi.scrollRectToVisible(rectangle);
        }
    }
}

