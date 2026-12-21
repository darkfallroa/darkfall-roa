// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseListener;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.plaf.metal.MetalFileChooserUI;

public class nxp
extends MetalFileChooserUI {
    private JFileChooser bwez;
    final /* synthetic */ nwx bwfa;

    public nxp(nwx nwx2, JFileChooser jFileChooser) {
        this.bwfa = nwx2;
        super(jFileChooser);
        this.bwez = jFileChooser;
    }

    @Override
    protected MouseListener createDoubleClickListener(JFileChooser jFileChooser, JList jList) {
        return new nxq(this, jList);
    }
}

