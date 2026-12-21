// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JColorChooser;
import javax.swing.colorchooser.ColorSelectionModel;

public class lza
extends dqj {
    private JColorChooser lCq;
    private Color lCr = null;
    private Dimension aks = new Dimension(450, 400);

    public lza(Color color, String string) {
        super(false);
        this.setClosable(true);
        this.setTitle(string);
        this.setResizable(false);
        this.setMaximizable(false);
        this.lCr = color;
        this.lCq = new JColorChooser(this.lCr);
        this.setPreferredSize(this.aks);
        this.ezQ.add(this.lCq);
        this.pack();
    }

    public ColorSelectionModel getColorSelectionModel() {
        return this.lCq.getSelectionModel();
    }

    public Color getColor() {
        return this.lCq.getColor();
    }
}

