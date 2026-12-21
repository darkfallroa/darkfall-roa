// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import org.w3c.dom.Document;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ing
extends JDialog {
    private JTextField iYI;
    private JComboBox iYJ;
    private JPanel daL;
    private JPanel iYK;
    private JButton iYL;
    private JButton hde;
    private JButton iYM;
    private JTextField iYN;
    private JTextField iYO;
    private JButton iYP;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajK;
    private JPanel tV;
    private JPanel tW;
    private Vector iYQ = new Vector();
    private String av = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}$";
    private exw iYR;
    private Map iYS;
    private lfw hdh;
    private String iYT;
    private cqg iYU;

    public ing(Frame frame, boolean bl2, Map map2) {
        super(frame, bl2);
        this.iYS = map2;
        this.hf();
        this.it();
    }

    public ing(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.ajK = new JLabel();
        this.iYN = new JTextField();
        this.iYI = new JTextField();
        this.Nx = new JLabel();
        this.iYO = new JTextField();
        this.daL = new JPanel();
        this.tW = new JPanel();
        this.iYJ = new JComboBox();
        this.iYP = new JButton();
        this.iYL = new JButton();
        this.hde = new JButton();
        this.iYM = new JButton();
        this.iYK = new JPanel();
        this.setDefaultCloseOperation(2);
        this.setTitle("Darkfall Launcher World Map");
        this.setResizable(false);
        this.addWindowListener(new fym(this));
        this.tV.setBorder(BorderFactory.createTitledBorder("Tile Info"));
        this.dv.setText("Current:");
        this.ajK.setText("Selected Tiles:");
        this.iYN.setEditable(false);
        this.iYI.setEditable(false);
        this.Nx.setText("Selected ZONE:");
        this.iYO.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.Nx).add((Component)this.dv).add((Component)this.ajK)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.iYI, -1, 429, Short.MAX_VALUE).add((Component)this.iYN, -1, 429, Short.MAX_VALUE).add((Component)this.iYO, -1, 429, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.iYI, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajK).add((Component)this.iYN, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.iYO, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.daL.setBorder(BorderFactory.createTitledBorder("World Map"));
        this.daL.setFocusable(false);
        this.daL.setOpaque(false);
        this.daL.setLayout(new BorderLayout());
        this.tW.setBorder(BorderFactory.createTitledBorder("Custom Zones"));
        this.iYJ.setModel(new DefaultComboBoxModel<String>(new String[]{"no extra zones"}));
        this.iYJ.addActionListener(new fyn(this));
        this.iYP.setText("Create Zone From Selected Levels");
        this.iYP.addActionListener(new fyo(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.iYJ, 0, 508, Short.MAX_VALUE).add((Component)this.iYP)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.iYJ, -2, -1, -2).addPreferredGap(0, 10, Short.MAX_VALUE).add((Component)this.iYP).addContainerGap()));
        this.iYL.setText("OK");
        this.iYL.addActionListener(new fyq(this));
        this.hde.setText("Select All");
        this.hde.addActionListener(new fyt(this));
        this.iYM.setText("Clear Selection");
        this.iYM.addActionListener(new fyu(this));
        this.iYK.setBorder(BorderFactory.createTitledBorder(BorderFactory.createTitledBorder("Tile minimap")));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.iYK);
        this.iYK.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(0, 329, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(0, 327, Short.MAX_VALUE));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.hde).addPreferredGap(0).add((Component)this.iYM).addPreferredGap(0, 738, Short.MAX_VALUE).add((Component)this.iYL)).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((GroupLayout.Group)groupLayout4.createParallelGroup(2, false).add(1, (Component)this.tV, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tW, -1, -1, Short.MAX_VALUE).add(1, (Component)this.daL, -1, 540, Short.MAX_VALUE)).add(18, 18, 18).add((Component)this.iYK, -2, -1, -2))).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.iYK, -2, -1, -2).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.daL, -2, 546, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.hde).add((Component)this.iYM).add((Component)this.iYL)))).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void bX(ActionEvent actionEvent) {
        this.hdh.selectAll();
    }

    private void cy(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void cz(ActionEvent actionEvent) {
        this.zX();
    }

    private void cA(ActionEvent actionEvent) {
        this.bGW();
    }

    private void cB(ActionEvent actionEvent) {
        this.bGV();
    }

    private void a(WindowEvent windowEvent) {
        cqg.a(this.iYU, false);
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new fyv());
    }

    private void it() {
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        this.zV();
        this.iYU = new cqg(this, null);
        new Thread(this.iYU).start();
    }

    private void zV() {
        Set set = this.iYS.entrySet();
        for (Map.Entry entry : set) {
            if (Pattern.matches(this.av, (CharSequence)entry.getKey()) || ((String)entry.getKey()).endsWith("_empty")) continue;
            this.iYQ.add(entry.getKey());
        }
        if (!this.iYQ.isEmpty()) {
            this.iYJ.removeAllItems();
            Collections.sort(this.iYQ);
            for (Map.Entry entry : this.iYQ) {
                this.iYJ.addItem(entry);
            }
        }
    }

    private void bGV() {
        String string = (String)this.iYJ.getSelectedItem();
        if (string == null || this.iYR == null) {
            return;
        }
        this.hdh.clo();
        this.iYO.setText(string.toLowerCase());
        this.iYN.setText("ExtraZone");
        this.iYI.setText(string.toLowerCase());
        this.iYT = string.toLowerCase();
        this.iYR.aCn = this.iYN.getText();
        this.iYR.TileLocation = this.iYI.getText();
        this.bGX();
    }

    private void bGW() {
        int n2;
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                if (nArray[i2][i3] == 0) continue;
                String string = hip.i(new o(i2, i3)).toLowerCase();
                arrayList.add(string);
            }
        }
        if (arrayList.size() < 2) {
            JOptionPane.showMessageDialog(this, "Only one Tile selected. Use existing Zone for Tile", "Error", 0);
            return;
        }
        ArrayList arrayList2 = kvs.cgy();
        for (String string : arrayList) {
            int n3 = 0;
            if (Pattern.matches(this.av, string)) {
                n3 = hip.j(hip.lH(string));
            }
            kic kic2 = new kic(string + ".lvl", n3);
            arrayList2.add(kic2);
            SFVector3 sFVector3 = null;
            if (Pattern.matches(this.av, string) && (sFVector3 = hip.lI(string)) != null) {
                sFVector3.x += 512.0f;
                sFVector3.z += 512.0f;
            }
            if (sFVector3 == null) {
                sFVector3 = new SFVector3();
            }
            jra jra2 = new jra();
            float f2 = hip.idN.x / 2.0f;
            jra2.jOm = sFVector3.x - f2;
            jra2.jOn = sFVector3.y - 2000.0f;
            jra2.jOo = sFVector3.z - f2;
            jra2.jOp = sFVector3.x + f2;
            jra2.jOq = sFVector3.y + 2000.0f;
            jra2.jOr = sFVector3.z + f2;
            kic2.a(jra2);
        }
        Object object = JOptionPane.showInputDialog(this, (Object)"Enter Name of new Zone: ");
        assert (this.iYS != null);
        if (this.iYS.containsKey(object = ((String)object).toLowerCase()) && (n2 = JOptionPane.showConfirmDialog(this, "Zone already exists. Overwrite?", "Zone exists", 0)) != 0) {
            return;
        }
        fzs fzs2 = new fzs();
        fzs2.kd((String)object);
        fzs2.ax(arrayList2);
        this.iYS.put(object, fzs2);
        aah aah2 = new aah();
        aah2.a(this.iYS);
        this.zV();
        this.iYJ.setSelectedItem(object);
    }

    private int a(String string, ktd ktd2) {
        int n2 = 0;
        String string2 = hip.igT + "xml-files/objectspace/" + "built_tiles/";
        String string3 = string2 + string + "/" + string + ".xml";
        Document document = null;
        try {
            document = jqv.al(new jtz(string3));
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        if (document != null) {
            SFGUID sFGUID = ktd2.n(document);
            n2 = sFGUID.getObjectSpaceGUID();
        }
        return n2;
    }

    private void zX() {
        int n2;
        cqg.a(this.iYU, false);
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (n2 = 0; n2 < nArray.length; ++n2) {
            for (int i2 = 0; i2 < nArray[n2].length; ++i2) {
                if (nArray[n2][i2] == 0) continue;
                String string = hip.i(new o(n2, i2)).toLowerCase();
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            if (this.iYT == null || this.iYT.equals("")) {
                this.dispose();
                return;
            }
            this.dispose();
            return;
        }
        if (arrayList.size() == 1) {
            if (this.iYT == null || this.iYT.equals("")) {
                this.iYT = (String)arrayList.get(0);
                this.iYR.aCn = this.iYN.getText();
                this.iYR.TileLocation = this.iYT;
                this.dispose();
                return;
            }
            n2 = JOptionPane.showConfirmDialog(this, "1 Tile Selected and Zone selected. Click YES to choose Tile, NO to choose Zone, or CANCEL to cancel.", "Choose Tile or Zone?", 1);
            if (n2 == 0) {
                this.iYT = (String)arrayList.get(0);
                this.dispose();
                return;
            }
            if (n2 == 1) {
                this.dispose();
                return;
            }
            return;
        }
        if (this.iYT == null || this.iYT.equals("")) {
            n2 = JOptionPane.showConfirmDialog(this, "No Zone selected, but multiple Tiles Selected. Generate a Zone for the tiles?", "Create new Zone?", 0);
            if (n2 != 0) {
                this.iYT = null;
                this.dispose();
                return;
            }
            this.bGW();
            this.dispose();
            return;
        }
        if (this.iYT != null && !this.iYT.equals("")) {
            n2 = JOptionPane.showConfirmDialog(this, "Zone selected, and multiple Tiles Selected. Use Zone?", "Use Chosen Zone?", 0);
            if (n2 != 0) {
                return;
            }
            this.dispose();
            return;
        }
    }

    public void bGX() {
        String string = this.iYR.TileLocation;
        if (string == null || string.equals("")) {
            return;
        }
        fzs fzs2 = (fzs)this.iYS.get(string);
        if (fzs2 == null) {
            return;
        }
        assert (this.hdh != null);
        int[][] nArray = this.hdh.clp();
        try {
            for (kic kic2 : fzs2.aZL()) {
                int n2 = kic2.cbi().lastIndexOf(".lvl");
                if (n2 == -1) {
                    return;
                }
                SFVector3 sFVector3 = hip.lI(kic2.cbi().substring(0, n2));
                if (sFVector3 == null) continue;
                o o2 = hip.bX(sFVector3);
                nArray[o2.getX()][o2.getY() - 1] = 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    public void b(exw exw2) {
        this.iYR = exw2;
    }

    public void u(Map map2) {
        this.iYS = map2;
    }

    static /* synthetic */ void a(ing ing2, WindowEvent windowEvent) {
        ing2.a(windowEvent);
    }

    static /* synthetic */ void a(ing ing2, ActionEvent actionEvent) {
        ing2.cB(actionEvent);
    }

    static /* synthetic */ void b(ing ing2, ActionEvent actionEvent) {
        ing2.cA(actionEvent);
    }

    static /* synthetic */ void c(ing ing2, ActionEvent actionEvent) {
        ing2.cz(actionEvent);
    }

    static /* synthetic */ void d(ing ing2, ActionEvent actionEvent) {
        ing2.bX(actionEvent);
    }

    static /* synthetic */ void e(ing ing2, ActionEvent actionEvent) {
        ing2.cy(actionEvent);
    }

    static /* synthetic */ lfw a(ing ing2) {
        return ing2.hdh;
    }

    static /* synthetic */ JTextField b(ing ing2) {
        return ing2.iYI;
    }

    static /* synthetic */ JTextField c(ing ing2) {
        return ing2.iYN;
    }

    static /* synthetic */ JTextField d(ing ing2) {
        return ing2.iYO;
    }
}

