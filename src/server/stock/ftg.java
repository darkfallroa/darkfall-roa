// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.util.SFColorRGBA;

class ftg
extends JPanel {
    private SFColorRGBA gRH = null;
    private Color gRI = null;
    private JTextField gRJ = null;
    private JButton gRK = null;

    public ftg(SFColorRGBA sFColorRGBA) {
        assert (sFColorRGBA != null);
        this.gRH = sFColorRGBA;
        this.gRI = sFColorRGBA.getColor();
        this.init();
    }

    public SFColorRGBA getColor() {
        return this.gRH;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        assert (sFColorRGBA != null);
        this.gRH = sFColorRGBA;
        this.gRI = sFColorRGBA.getColor();
        this.gRJ.setText(sFColorRGBA.toString());
    }

    private void jE(String string) {
        if (string == null || string.trim().equals("")) {
            this.gRJ.setText(this.gRH.toString());
            return;
        }
        try {
            SFColorRGBA sFColorRGBA = SFColorRGBA.fromString(string);
            if (sFColorRGBA.r < 0.0f || sFColorRGBA.r > 1.0f) {
                return;
            }
            if (sFColorRGBA.g < 0.0f || sFColorRGBA.g > 1.0f) {
                return;
            }
            if (sFColorRGBA.b < 0.0f || sFColorRGBA.b > 1.0f) {
                return;
            }
            if (sFColorRGBA.a < 0.0f || sFColorRGBA.a > 1.0f) {
                return;
            }
            this.gRH = sFColorRGBA;
            this.gRI = this.gRH.getColor();
        }
        catch (Exception exception) {
            this.gRJ.setText(this.gRH.toString());
        }
    }

    private void init() {
        this.gRJ = new JTextField(13);
        this.gRJ.setBackground(this.gRI);
        this.gRJ.setEditable(true);
        this.gRJ.setText(this.gRH.toString());
        this.gRJ.addKeyListener(new dhy(this));
        this.gRK = new JButton("Change Color");
        this.gRK.addActionListener(new dhz(this));
        this.setLayout(new FlowLayout());
        this.add(this.gRJ);
        this.add(this.gRK);
    }

    static /* synthetic */ JTextField a(ftg ftg2) {
        return ftg2.gRJ;
    }

    static /* synthetic */ void a(ftg ftg2, String string) {
        ftg2.jE(string);
    }

    static /* synthetic */ Color b(ftg ftg2) {
        return ftg2.gRI;
    }

    static /* synthetic */ Color a(ftg ftg2, Color color) {
        ftg2.gRI = color;
        return ftg2.gRI;
    }

    static /* synthetic */ SFColorRGBA a(ftg ftg2, SFColorRGBA sFColorRGBA) {
        ftg2.gRH = sFColorRGBA;
        return ftg2.gRH;
    }

    static /* synthetic */ SFColorRGBA c(ftg ftg2) {
        return ftg2.gRH;
    }
}

