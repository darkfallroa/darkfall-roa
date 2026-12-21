// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JColorChooser;
import javax.swing.colorchooser.ColorSelectionModel;

public class nwe
extends nzd {
    private JColorChooser bwbr;
    private Color bwbs = null;
    private Dimension bwbt = new Dimension(450, 400);

    public nwe(Color color, String string) {
        super(false);
        this.setClosable(true);
        this.setTitle(string);
        this.setResizable(false);
        this.setMaximizable(false);
        this.bwbs = color;
        this.bwbr = new JColorChooser(this.bwbs);
        this.setPreferredSize(this.bwbt);
        this.bwhv.add(this.bwbr);
        this.pack();
    }

    public ColorSelectionModel tel() {
        return this.bwbr.getSelectionModel();
    }

    public Color getColor() {
        return this.bwbr.getColor();
    }
}

