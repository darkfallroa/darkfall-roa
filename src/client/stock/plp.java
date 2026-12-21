// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class plp
extends JTable
implements pwb {
    private nhv ajf = nhv.sgx();
    private DropTarget bxgq = null;
    private pwj bxgr = null;
    private int bxgs = 1;
    private plu caoj = null;
    private SFGUID caok = null;
    private nvt bwdk = null;

    public plp() {
    }

    public plp(plu plu2) {
        super(plu2);
        this.caoj = plu2;
        this.bxgr = new pwj();
        this.bxgq = new DropTarget(this, this.bxgs, this.bxgr, true);
        this.setTransferHandler(new pwm("[!LogicObject!]"));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    @Override
    public void aaa(SFObject[] sFObjectArray, double d, double d2) {
        assert (this.caok != null) : "CollectionGUID is null!";
        if (sFObjectArray != null) {
            SFObject sFObject = null;
            for (int i = 0; i < sFObjectArray.length; ++i) {
                sFObject = sFObjectArray[i];
                if (sFObject == null) continue;
                if (sFObject.getGUID().equalsObjectSpace(this.caok)) {
                    nhv.aav(0, this.getClass().getName(), "dropObjectArray() : Adding Object [" + String.valueOf(sFObject) + "] to Collection [" + String.valueOf(this.caok) + "]");
                    fdu fdu2 = (fdu)this.bwdk.aac(9475);
                    fdu2.bfa(this.caok);
                    fdu2.aal(net.bowf);
                    fdu2.bgw(sFObject.getGUID());
                    this.bwdk.aaa(fdu2);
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

    public SFObject uaf() {
        nhv.aav(0, this.getClass().getName(), "Getting selected object!");
        return this.caoj.edq(this.getSelectedRow());
    }

    public void bns(SFGUID sFGUID) {
        this.caok = sFGUID;
    }
}

