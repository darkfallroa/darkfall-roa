// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;

class cbt
extends JPanel {
    private int dwD = 0;
    private int[] dwE = null;
    private String[] dwF = null;
    private boolean dwG = false;
    private boolean[] dwH = null;
    private JComboBox dwI = null;
    private JComboBox dwJ = null;
    private JButton dwK = null;
    private Color dwL = new Color(204, 204, 255);
    private Color dwM = new Color(255, 153, 153);

    public cbt(int n2, int[] nArray, String[] stringArray, boolean bl2) {
        assert (n2 >= 0);
        assert (nArray != null);
        assert (stringArray != null);
        assert (nArray.length == stringArray.length);
        this.dwD = n2;
        this.dwE = nArray;
        this.dwF = stringArray;
        this.dwG = bl2;
        this.init();
    }

    public int abh() {
        if (this.dwG) {
            return this.dwD;
        }
        return this.dwI.getSelectedIndex();
    }

    public void kN(int n2) {
        assert (n2 >= 0);
        this.dwD = n2;
        if (this.dwG) {
            for (int i2 = 0; i2 < this.dwE.length; ++i2) {
                if ((n2 & i2) <= 0) continue;
                this.dwH[i2] = true;
                return;
            }
        } else {
            this.dwI.setSelectedIndex(n2);
        }
    }

    public void kO(int n2) {
        assert (this.dwG);
        boolean bl2 = this.dwH[n2] = !this.dwH[n2];
        this.dwD = this.dwH[n2] ? (this.dwD |= 1 << n2) : (this.dwD &= ~(1 << n2));
    }

    private void init() {
        this.dwI = new JComboBox<String>(this.dwF);
        this.dwI.setBackground(Color.white);
        this.dwI.setEditable(false);
        this.setLayout(new FlowLayout());
        this.add(this.dwI);
        if (this.dwG) {
            this.dwH = new boolean[this.dwE.length];
            this.dwI.setRenderer(new gqx(this));
            this.dwK = new JButton("Toggle Bit");
            this.dwK.addActionListener(new krj(this));
            this.add(this.dwK);
        }
    }

    static /* synthetic */ JComboBox a(cbt cbt2) {
        return cbt2.dwI;
    }

    static /* synthetic */ Color b(cbt cbt2) {
        return cbt2.dwM;
    }

    static /* synthetic */ boolean[] c(cbt cbt2) {
        return cbt2.dwH;
    }

    static /* synthetic */ Color d(cbt cbt2) {
        return cbt2.dwL;
    }
}

