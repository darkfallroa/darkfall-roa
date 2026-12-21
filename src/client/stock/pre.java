// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class pre
extends JTable
implements pwa,
pwb {
    private pwj bxgr = null;
    private int bxgs = 1;
    private prm cbde = null;
    private SFGUID pdx = null;
    private nvt bwdk = null;

    public pre() {
    }

    public pre(prm prm2) {
        super(prm2);
        this.cbde = prm2;
        this.bxgr = new pwj();
        new DropTarget(this, this.bxgs, this.bxgr, true);
        this.setTransferHandler(new pwm("[!LogicObject!]"));
        this.setDragEnabled(true);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    @Override
    public void aaa(cgf cgf2, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropObjet called, with Object: " + String.valueOf(cgf2));
        hgl hgl2 = (hgl)this.bwdk.aac(4111);
        hgl2.bfa(net.bowf);
        hgl2.aal(net.bowf);
        hgl2.bjt(this.pdx);
        hgl2.ahm(cgf2.getGUID());
        this.bwdk.aaa(hgl2);
    }

    @Override
    public void aaa(SFObject[] sFObjectArray, double d, double d2) {
        if (sFObjectArray != null) {
            boolean bl = false;
            SFObject sFObject = null;
            for (int i = 0; i < sFObjectArray.length; ++i) {
                sFObject = sFObjectArray[i];
                if (sFObject == null) continue;
                if (!sFObject.getGUID().equalsObjectSpace(this.pdx)) {
                    hgl hgl2 = (hgl)this.bwdk.aac(4111);
                    hgl2.bfa(net.bowf);
                    hgl2.aal(net.bowf);
                    hgl2.bjt(this.pdx);
                    hgl2.ahm(sFObject.getGUID());
                    this.bwdk.aaa(hgl2);
                    continue;
                }
                bl = true;
            }
            if (bl) {
                nhv.aav(0, this.getClass().getName(), "dropObjectArray() : Cannot copy Objects to same OS!");
                JOptionPane.showMessageDialog(null, "Cannot move Objects within the same os!", "Move Error", 0);
            }
        }
    }

    public SFObject[] ubm() {
        int[] nArray = this.getSelectedRows();
        if (nArray != null) {
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < nArray.length; ++i) {
                SFObject sFObject = this.cbde.edq(i);
                int n = nArray[i];
                arrayList.add(this.cbde.edq(n));
            }
            nhv.aav(0, this.getClass().getName(), "Getting selected object(s). NrOf Objects [" + arrayList.size() + "]");
            SFObject[] sFObjectArray = new SFObject[arrayList.size()];
            return arrayList.toArray(sFObjectArray);
        }
        return null;
    }

    public void bgf(SFGUID sFGUID) {
        this.pdx = sFGUID;
    }
}

