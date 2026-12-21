// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import spenefett.util.SFGUID;

public class hzy
extends JTable
implements hox {
    private dkh Ua = dkh.aqz();
    private DropTarget azi = null;
    private fxe azj = null;
    private int azk = 1;
    private bxq iHD = null;
    private SFGUID iHE = null;
    private frh fx = null;

    public hzy() {
    }

    public hzy(bxq bxq2) {
        super(bxq2);
        this.iHD = bxq2;
        this.azj = new fxe();
        this.azi = new DropTarget(this, this.azk, this.azj, true);
        this.setTransferHandler(new cop("[!LogicObject!]"));
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    @Override
    public void a(kof[] kofArray, double d2, double d3) {
        assert (this.iHE != null) : "CollectionGUID is null!";
        if (kofArray != null) {
            kof kof2 = null;
            for (int i2 = 0; i2 < kofArray.length; ++i2) {
                kof2 = kofArray[i2];
                if (kof2 == null) continue;
                if (kof2.getGUID().equalsObjectSpace(this.iHE)) {
                    dkh.c(0, this.getClass().getName(), "dropObjectArray() : Adding Object [" + kof2 + "] to Collection [" + this.iHE + "]");
                    khn khn2 = (khn)this.fx.g(9475);
                    khn2.hD(this.iHE);
                    khn2.l(bvd.cUO);
                    khn2.lG(kof2.getGUID());
                    this.fx.a(khn2);
                    continue;
                }
                JOptionPane.showMessageDialog(null, "Cannot add Objects from other ObjectSpaces", "Error Add to Collection", 0);
            }
        }
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.updateUI();
    }

    public kof bAd() {
        dkh.c(0, this.getClass().getName(), "Getting selected object!");
        return this.iHD.gy(this.getSelectedRow());
    }

    public void jw(SFGUID sFGUID) {
        this.iHE = sFGUID;
    }
}

