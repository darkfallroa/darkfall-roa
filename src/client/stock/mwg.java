// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;

class mwg
extends JPanel {
    private int bnuq = 0;
    private int[] bnur = null;
    private String[] bnus = null;
    private boolean bnut = false;
    boolean[] bnuu = null;
    JComboBox bnuv = null;
    private JComboBox bnuw = null;
    private JButton bnux = null;
    Color bnuy = new Color(204, 204, 255);
    Color bnuz = new Color(255, 153, 153);

    public mwg(int n, int[] nArray, String[] stringArray, boolean bl) {
        assert (n >= 0);
        assert (nArray != null);
        assert (stringArray != null);
        assert (nArray.length == stringArray.length);
        this.bnuq = n;
        this.bnur = nArray;
        this.bnus = stringArray;
        this.bnut = bl;
        this.ack();
    }

    public int rue() {
        if (this.bnut) {
            return this.bnuq;
        }
        return this.bnuv.getSelectedIndex();
    }

    public void dvk(int n) {
        assert (n >= 0);
        this.bnuq = n;
        if (this.bnut) {
            for (int i = 0; i < this.bnur.length; ++i) {
                if ((n & i) <= 0) continue;
                this.bnuu[i] = true;
                return;
            }
        } else {
            this.bnuv.setSelectedIndex(n);
        }
    }

    public void dvl(int n) {
        assert (this.bnut);
        boolean bl = this.bnuu[n] = !this.bnuu[n];
        this.bnuq = this.bnuu[n] ? (this.bnuq |= 1 << n) : (this.bnuq &= ~(1 << n));
    }

    private void ack() {
        this.bnuv = new JComboBox<String>(this.bnus);
        this.bnuv.setBackground(Color.white);
        this.bnuv.setEditable(false);
        this.setLayout(new FlowLayout());
        this.add(this.bnuv);
        if (this.bnut) {
            this.bnuu = new boolean[this.bnur.length];
            this.bnuv.setRenderer(new mwi(this));
            this.bnux = new JButton("Toggle Bit");
            this.bnux.addActionListener(new mwh(this));
            this.add(this.bnux);
        }
    }
}

