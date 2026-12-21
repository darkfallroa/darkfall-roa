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

class mwk
extends JPanel {
    SFColorRGBA bnvd = null;
    Color bnve = null;
    JTextField bnvf = null;
    private JButton bnvg = null;

    public mwk(SFColorRGBA sFColorRGBA) {
        assert (sFColorRGBA != null);
        this.bnvd = sFColorRGBA;
        this.bnve = sFColorRGBA.getColor();
        this.ack();
    }

    public SFColorRGBA getColor() {
        return this.bnvd;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        assert (sFColorRGBA != null);
        this.bnvd = sFColorRGBA;
        this.bnve = sFColorRGBA.getColor();
        this.bnvf.setText(sFColorRGBA.toString());
    }

    void boc(String string) {
        if (string == null || string.trim().equals("")) {
            this.bnvf.setText(this.bnvd.toString());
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
            this.bnvd = sFColorRGBA;
            this.bnve = this.bnvd.getColor();
        }
        catch (Exception exception) {
            this.bnvf.setText(this.bnvd.toString());
        }
    }

    private void ack() {
        this.bnvf = new JTextField(13);
        this.bnvf.setBackground(this.bnve);
        this.bnvf.setEditable(true);
        this.bnvf.setText(this.bnvd.toString());
        this.bnvf.addKeyListener(new mwl(this));
        this.bnvg = new JButton("Change Color");
        this.bnvg.addActionListener(new mwm(this));
        this.setLayout(new FlowLayout());
        this.add(this.bnvf);
        this.add(this.bnvg);
    }
}

