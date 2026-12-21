// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import spenefett.util.SFGUID;

public class jni
extends JTable
implements amo,
hox {
    private fxe azj = null;
    private int azk = 1;
    private ayh cLa = null;
    private SFGUID cKV = null;
    private frh fx = null;

    public jni() {
    }

    public jni(ayh ayh2) {
        super(ayh2);
        this.cLa = ayh2;
        this.azj = new fxe();
        new DropTarget(this, this.azk, this.azj, true);
        this.setTransferHandler(new cop("[!LogicObject!]"));
        this.setDragEnabled(true);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    @Override
    public void a(esw esw2, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropObjet called, with Object: " + esw2);
        cxr cxr2 = (cxr)this.fx.g(4111);
        cxr2.hD(bvd.cUO);
        cxr2.l(bvd.cUO);
        cxr2.eU(this.cKV);
        cxr2.c(esw2.getGUID());
        this.fx.a(cxr2);
    }

    @Override
    public void a(kof[] kofArray, double d2, double d3) {
        if (kofArray != null) {
            boolean bl2 = false;
            kof kof2 = null;
            for (int i2 = 0; i2 < kofArray.length; ++i2) {
                kof2 = kofArray[i2];
                if (kof2 == null) continue;
                if (!kof2.getGUID().equalsObjectSpace(this.cKV)) {
                    cxr cxr2 = (cxr)this.fx.g(4111);
                    cxr2.hD(bvd.cUO);
                    cxr2.l(bvd.cUO);
                    cxr2.eU(this.cKV);
                    cxr2.c(kof2.getGUID());
                    this.fx.a(cxr2);
                    continue;
                }
                bl2 = true;
            }
            if (bl2) {
                dkh.c(0, this.getClass().getName(), "dropObjectArray() : Cannot copy Objects to same OS!");
                JOptionPane.showMessageDialog(null, "Cannot move Objects within the same os!", "Move Error", 0);
            }
        }
    }

    public kof[] bSG() {
        int[] nArray = this.getSelectedRows();
        if (nArray != null) {
            ArrayList arrayList = kvs.cgy();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                kof kof2 = this.cLa.gy(i2);
                int n2 = nArray[i2];
                arrayList.add(this.cLa.gy(n2));
            }
            dkh.c(0, this.getClass().getName(), "Getting selected object(s). NrOf Objects [" + arrayList.size() + "]");
            kof[] kofArray = new kof[arrayList.size()];
            return arrayList.toArray(kofArray);
        }
        return null;
    }

    public void kZ(SFGUID sFGUID) {
        this.cKV = sFGUID;
    }
}

