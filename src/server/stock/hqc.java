// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseListener;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.plaf.metal.MetalFileChooserUI;

public class hqc
extends MetalFileChooserUI {
    private JFileChooser iuH;
    final /* synthetic */ krn aOg;

    public hqc(krn krn2, JFileChooser jFileChooser) {
        this.aOg = krn2;
        super(jFileChooser);
        this.iuH = jFileChooser;
    }

    @Override
    protected MouseListener createDoubleClickListener(JFileChooser jFileChooser, JList jList) {
        return new ajn(this, jList);
    }
}

