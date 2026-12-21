// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class sog
extends JInternalFrame {
    private static final long cyqm = 1L;
    static final String[] cyqn = new String[]{"East (+X)", "West (-X)", "North (+Z)", "South (-Z)", "Top (+Y)", "Bottom (-Y)"};
    static sog cyqo = null;
    private nvt bwdk = null;
    SFGUID cyqp = null;
    nem cyqq = null;
    SFGUID cyqr = null;
    nem cyqs = null;
    SFGUID cyqt = null;
    private JLabel cyqu = new JLabel("no anchor set");
    private JLabel cyqv = new JLabel("no second anchor set");
    JComboBox cyqw = new JComboBox<String>(cyqn);
    JComboBox cyqx = new JComboBox<String>(new String[]{"butt against it (stack)", "align flush with it (same face)"});
    private JCheckBox cyqy = new JCheckBox("Align centres on the other two axes", false);
    private JCheckBox cyqz = new JCheckBox("Use the clicked face, not the bounding box", true);
    private SFVector3 cyra = null;
    JCheckBox cyrb = new JCheckBox("Numpad drives this tool (- toggles)", SFWorldbuilderGlobals.cyoi);
    private JLabel cyrc = new JLabel();
    private JTextField cyrd = new JTextField("0", 6);
    private JTextArea cyos = new JTextArea(9, 52);

    public sog() {
        super("Snap Objects", true, true, false, true);
        this.ytd();
        this.pack();
        cyqo = this;
        this.ytr();
    }

    @Override
    public void dispose() {
        if (cyqo == this) {
            cyqo = null;
            SFWorldbuilderGlobals.cyoi = false;
        }
        this.ytr();
        super.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void ytd() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JButton jButton = new JButton("Set anchor A");
        jPanel.add(jButton);
        jPanel.add(this.cyqu);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JButton jButton2 = new JButton("Set anchor B");
        JButton jButton3 = new JButton("Centre between A and B");
        jPanel2.add(jButton2);
        jPanel2.add(this.cyqv);
        jPanel2.add(jButton3);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(new JLabel("Anchor face"));
        jPanel3.add(this.cyqw);
        jPanel3.add(new JLabel("- mover should"));
        jPanel3.add(this.cyqx);
        jPanel3.add(new JLabel("gap"));
        jPanel3.add(this.cyrd);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.add(this.cyqz);
        jPanel4.add(this.cyqy);
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        JButton jButton4 = new JButton("Snap");
        jPanel5.add(jButton4);
        jPanel5.add(this.cyrb);
        jPanel5.add(this.cyrc);
        this.cyos.setEditable(false);
        this.cyos.setLineWrap(true);
        this.cyos.setWrapStyleWord(true);
        this.cyos.setText("Select the object that should stay put, press Set anchor A.\nThen select the object to move and press Snap.\nMinus - either one, main row or numpad - hands the numpad to this tool and back.\nThe title bar and the render window title both say which mode it is in.");
        jButton.addActionListener(new soh(this));
        jButton2.addActionListener(new soo(this));
        jButton3.addActionListener(new sop(this));
        jButton4.addActionListener(new soq(this));
        this.cyrb.addActionListener(new sor(this));
        JPanel jPanel6 = new JPanel(new BorderLayout());
        JPanel jPanel7 = new JPanel();
        jPanel7.setLayout(new GridLayout(5, 1));
        jPanel7.add(jPanel);
        jPanel7.add(jPanel2);
        jPanel7.add(jPanel3);
        jPanel7.add(jPanel4);
        jPanel7.add(jPanel5);
        jPanel6.add((Component)jPanel7, "North");
        jPanel6.add((Component)new JScrollPane(this.cyos), "Center");
        this.getContentPane().add(jPanel6);
        this.setPreferredSize(new Dimension(680, 380));
    }

    void ytn() {
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            this.csf("Nothing selected. Click the object that should stay put, then press Set anchor.");
            return;
        }
        this.cyqp = sFGUID;
        this.cyqq = null;
        this.cyqu.setText("anchor: " + this.byh(sFGUID));
        this.cyra = null;
        if (sFGUID.equals(SFWorldbuilderGlobals.cyok) && SFWorldbuilderGlobals.cyoj != null) {
            this.cyra = new SFVector3(SFWorldbuilderGlobals.cyoj);
        }
        this.csf("Anchor set to " + this.byh(sFGUID) + (this.cyra == null ? " (no clicked point - will use its bounding box)." : " (clicked face recorded).") + "\nNow select the object to move and press Snap.");
        this.aaa(sFGUID, new sos(this));
    }

    void yto() {
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            this.csf("Nothing selected. Click the second object, then press Set anchor B.");
            return;
        }
        this.cyqr = sFGUID;
        this.cyqs = null;
        this.cyqv.setText("B: " + this.byh(sFGUID));
        this.aaa(sFGUID, new sot(this));
    }

    void ytp() {
        if (this.cyqq == null || this.cyqs == null) {
            this.csf("Both anchors are needed. Set anchor A and anchor B first (and give the engine a moment to return their bounds).");
            return;
        }
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            this.csf("Nothing selected to place. Click the object to centre, then press the button.");
            return;
        }
        if (sFGUID.equals(this.cyqp) || sFGUID.equals(this.cyqr)) {
            this.csf("The selected object is one of the anchors. Select the object you want placed between them.");
            return;
        }
        this.cyqt = sFGUID;
        this.aaa(sFGUID, new sou(this));
    }

    void ytq() {
        if (this.cyqp == null) {
            this.csf("No anchor yet. Select the object that should stay put and press Set anchor.");
            return;
        }
        if (this.cyqq == null) {
            this.csf("Still waiting for the anchor's bounds from the engine. Try Snap again in a moment.");
            return;
        }
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            this.csf("Nothing selected to move. Click the object you want to snap, then press Snap.");
            return;
        }
        if (sFGUID.equals(this.cyqp)) {
            this.csf("The selected object IS the anchor. Select a different object to move.");
            return;
        }
        this.cyqt = sFGUID;
        this.aaa(sFGUID, new sov(this));
    }

    void aab(nem nem2) {
        float f;
        boolean bl;
        SFObject sFObject = this.bwdk.aad(this.cyqt);
        if (!(sFObject instanceof duw)) {
            this.csf("The object to move is not a mesh object, so it has no bounds to snap.");
            return;
        }
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat(this.cyrd.getText().trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.csf("Gap must be a number.");
            return;
        }
        int n = this.cyqw.getSelectedIndex();
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        int n2 = n == 0 || n == 1 ? 0 : (n == 4 || n == 5 ? 1 : 2);
        boolean bl2 = n == 0 || n == 2 || n == 4;
        boolean bl3 = this.cyqx.getSelectedIndex() == 1;
        SFVector3 sFVector32 = null;
        if (this.cyqt != null && this.cyqt.equals(SFWorldbuilderGlobals.cyok) && SFWorldbuilderGlobals.cyoj != null) {
            sFVector32 = new SFVector3(SFWorldbuilderGlobals.cyoj);
        }
        boolean bl4 = bl = this.cyqz.isSelected() && this.cyra != null && sFVector32 != null;
        Object object = !this.cyqz.isSelected() ? "bounding box" : (bl ? "clicked faces" : "bounding box - no clicked point on " + (this.cyra == null ? "the anchor" : "the mover"));
        if (bl) {
            var12_13 = sog.aae(this.cyra, n2);
            f = bl3 ? var12_13 - sog.aae(sFVector32, n2) + (bl2 ? f2 : -f2) : (bl2 ? var12_13 + f2 - sog.aae(nem2.bopt, n2) : var12_13 - f2 - sog.aae(nem2.bopu, n2));
            sog.aaa(sFVector3, n2, f);
        } else if (bl2) {
            var12_13 = bl3 ? sog.aae(nem2.bopu, n2) : sog.aae(nem2.bopt, n2);
            sog.aaa(sFVector3, n2, sog.aae(this.cyqq.bopu, n2) + f2 - var12_13);
        } else {
            var12_13 = bl3 ? sog.aae(nem2.bopt, n2) : sog.aae(nem2.bopu, n2);
            sog.aaa(sFVector3, n2, sog.aae(this.cyqq.bopt, n2) - f2 - var12_13);
        }
        if (this.cyqy.isSelected()) {
            for (int i = 0; i < 3; ++i) {
                if (i == n2) continue;
                f = 0.5f * (sog.aae(this.cyqq.bopt, i) + sog.aae(this.cyqq.bopu, i));
                float f3 = 0.5f * (sog.aae(nem2.bopt, i) + sog.aae(nem2.bopu, i));
                sog.aaa(sFVector3, i, f - f3);
            }
        }
        this.aag(sFVector3, "Snapped " + this.byh(this.cyqt) + (bl3 ? " flush with the " : " against the ") + cyqn[n] + " of " + this.byh(this.cyqp) + " using the " + (String)object + ".\n" + sog.aaa("anchor", this.cyqq) + "\n" + sog.aaa("mover ", nem2));
    }

    void aag(SFVector3 sFVector3, String string) {
        SFObject sFObject = this.bwdk.aad(this.cyqt);
        if (!(sFObject instanceof duw)) {
            this.csf("The object to move is not a mesh object.");
            return;
        }
        gda gda2 = (gda)this.bwdk.aac(1025);
        gda2.bfa(this.cyqt);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir());
        gda2.cqj(2);
        this.bwdk.aaa(gda2);
        pyo.uhv().aat(this.cyqt, sFVector3);
        this.csf(string + "\n" + String.format("moved by (%.2f, %.2f, %.2f)", Float.valueOf(sFVector3.x), Float.valueOf(sFVector3.y), Float.valueOf(sFVector3.z)));
    }

    private void aaa(SFGUID sFGUID, hgd hgd2) {
        mja mja2 = (mja)this.bwdk.atj(1027);
        mja2.blaj = 3;
        mja2.ahm(sFGUID);
        mja2.bjk(true);
        SFObject sFObject = this.bwdk.aad(sFGUID);
        this.bwdk.aaa(mja2, new soi(this, sFObject), null);
        miu miu2 = (miu)this.bwdk.atj(1044);
        miu2.ahm(sFGUID);
        miu2.bjk(false);
        this.bwdk.aaa(miu2, new soj(this, hgd2), null);
    }

    nem aab(SFResponseBase sFResponseBase, SFGUID sFGUID) {
        if (sFResponseBase == null || sFResponseBase.roa() != 1032) {
            this.csf("Unexpected response while asking the engine for object bounds.");
            return null;
        }
        nem nem2 = ((mru)sFResponseBase).rom();
        if (nem2 == null || nem2.bopt == null || nem2.bopu == null) {
            this.csf("The engine returned no bounding box for " + this.byh(sFGUID) + ". It may have no mesh loaded.");
            return null;
        }
        SFObject sFObject = this.bwdk.aad(sFGUID);
        if (!(sFObject instanceof duw)) {
            this.csf(this.byh(sFGUID) + " is not a mesh object.");
            return null;
        }
        duw duw2 = (duw)sFObject;
        SFVector3 sFVector3 = duw2.getPosition();
        nir nir2 = duw2.getRotation();
        nem nem3 = new nem();
        nem3.bopt = new SFVector3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
        nem3.bopu = new SFVector3(-3.4028235E38f, -3.4028235E38f, -3.4028235E38f);
        for (int i = 0; i < 8; ++i) {
            float f = (i & 1) == 0 ? nem2.bopt.x : nem2.bopu.x;
            float f2 = (i & 2) == 0 ? nem2.bopt.y : nem2.bopu.y;
            float f3 = (i & 4) == 0 ? nem2.bopt.z : nem2.bopu.z;
            SFVector3 sFVector32 = nir2 == null ? new SFVector3(f, f2, f3) : nir2.akc(new SFVector3(f, f2, f3));
            sog.aaa(nem3, sFVector32.x + sFVector3.x, sFVector32.y + sFVector3.y, sFVector32.z + sFVector3.z);
        }
        return nem3;
    }

    private static void aaa(nem nem2, float f, float f2, float f3) {
        if (f < nem2.bopt.x) {
            nem2.bopt.x = f;
        }
        if (f2 < nem2.bopt.y) {
            nem2.bopt.y = f2;
        }
        if (f3 < nem2.bopt.z) {
            nem2.bopt.z = f3;
        }
        if (f > nem2.bopu.x) {
            nem2.bopu.x = f;
        }
        if (f2 > nem2.bopu.y) {
            nem2.bopu.y = f2;
        }
        if (f3 > nem2.bopu.z) {
            nem2.bopu.z = f3;
        }
    }

    static float aae(SFVector3 sFVector3, int n) {
        return n == 0 ? sFVector3.x : (n == 1 ? sFVector3.y : sFVector3.z);
    }

    static void aaa(SFVector3 sFVector3, int n, float f) {
        if (n == 0) {
            sFVector3.x = f;
        } else if (n == 1) {
            sFVector3.y = f;
        } else {
            sFVector3.z = f;
        }
    }

    String byh(SFGUID sFGUID) {
        SFObject sFObject;
        SFObject sFObject2 = sFObject = this.bwdk != null ? this.bwdk.aad(sFGUID) : null;
        if (sFObject == null) {
            return String.valueOf(sFGUID);
        }
        String string = sFObject.getObjectDescriptionFilename();
        if (string == null || string.length() == 0) {
            return String.valueOf(sFGUID);
        }
        int n = string.lastIndexOf(47);
        return n >= 0 ? string.substring(n + 1) : string;
    }

    static String aaa(String string, nem nem2) {
        return String.format("%s box x %.1f..%.1f  y %.1f..%.1f  z %.1f..%.1f", string, Float.valueOf(nem2.bopt.x), Float.valueOf(nem2.bopu.x), Float.valueOf(nem2.bopt.y), Float.valueOf(nem2.bopu.y), Float.valueOf(nem2.bopt.z), Float.valueOf(nem2.bopu.z));
    }

    void csf(String string) {
        this.cyos.setText(string);
        this.cyos.setCaretPosition(0);
        nhv.aav(2, this.getClass().getSimpleName(), string);
    }

    void caz(boolean bl) {
        SFWorldbuilderGlobals.cyoi = bl;
        this.cyrb.setSelected(bl);
        this.ytr();
        this.csf(bl ? "Numpad drives the snap tool.\n  /  set anchor A        *  set anchor B\n  8 north  2 south  6 east  4 west  5 top  3 bottom   (anchor face)\n  7 align flush   9 butt against\n  0 Snap   1 Centre between A and B\n  - hands the numpad back to the rotation compass." : "Numpad back to the rotation compass - 5 levels, 3 and the rest rotate. - brings it back here.");
    }

    private void ytr() {
        boolean bl = SFWorldbuilderGlobals.cyoi;
        this.cyrc.setText(bl ? "NUMPAD: SNAP TOOL" : "numpad: rotate compass");
        this.cyrc.setForeground(bl ? new Color(0, 128, 0) : Color.GRAY);
        this.setTitle(bl ? "Snap Objects  -  NUMPAD: SNAP TOOL" : "Snap Objects  -  numpad: rotate compass");
    }

    public static void yts() {
        sog sog2 = cyqo;
        if (sog2 == null) {
            SFWorldbuilderGlobals.cyoi = false;
            nvt nvt2 = nvt.ysv();
            if (nvt2 == null) {
                nhv.aav(2, "SFSnapToolDialog", "Numpad stays on the rotation compass - no worldbuilder desktop to open the tool in.");
                return;
            }
            SwingUtilities.invokeLater(new sol(nvt2));
            return;
        }
        boolean bl = !SFWorldbuilderGlobals.cyoi;
        SwingUtilities.invokeLater(new som(sog2, bl));
    }

    public static boolean fsq(int n) {
        int n2;
        int n3;
        sog sog2 = cyqo;
        if (sog2 == null) {
            return false;
        }
        switch (n) {
            case 72: {
                n3 = 2;
                n2 = -1;
                break;
            }
            case 80: {
                n3 = 3;
                n2 = -1;
                break;
            }
            case 77: {
                n3 = 0;
                n2 = -1;
                break;
            }
            case 75: {
                n3 = 1;
                n2 = -1;
                break;
            }
            case 76: {
                n3 = 4;
                n2 = -1;
                break;
            }
            case 81: {
                n3 = 5;
                n2 = -1;
                break;
            }
            case 71: {
                n3 = -1;
                n2 = 1;
                break;
            }
            case 73: {
                n3 = -1;
                n2 = 0;
                break;
            }
            case 82: {
                n3 = -1;
                n2 = -1;
                break;
            }
            case 79: {
                n3 = -1;
                n2 = -1;
                break;
            }
            case 181: {
                n3 = -1;
                n2 = -1;
                break;
            }
            case 55: {
                n3 = -1;
                n2 = -1;
                break;
            }
            default: {
                return false;
            }
        }
        int n4 = n;
        SwingUtilities.invokeLater(new son(n3, sog2, n2, n4));
        return true;
    }
}

