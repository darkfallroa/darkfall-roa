// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.Map;
import java.util.Vector;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

public class kzz
extends dqj {
    private frh fx = null;
    private final Dimension aks = new Dimension(650, 600);
    private int kRG = 0;
    private JScrollPane akB = new JScrollPane();
    private JTaskPane akC = new JTaskPane();
    private JTaskPaneGroup kRH = new JTaskPaneGroup();
    private Action kRI;
    private Action kRJ;
    private JPanel akt = new JPanel(new BorderLayout());
    private JPanel kRK = new JPanel(new BorderLayout());
    private JPanel kRL = new JPanel(new FlowLayout());
    private JButton kRM = new JButton("Start");
    private static final String aly = "NONE";
    private JPanel kRN = new JPanel(new BorderLayout());
    private JPanel kRO = new JPanel(new BorderLayout());
    private JScrollPane kRP = new JScrollPane();
    private Vector kRQ = new Vector();
    private JList kRR = new JList(this.kRQ);
    private JPanel kRS = new JPanel(new BorderLayout());
    private JScrollPane kRT = new JScrollPane();
    private JTaskPane kRU = new JTaskPane();
    private JTaskPaneGroup kRV = new JTaskPaneGroup();
    private JPanel kRW = new JPanel(new FlowLayout());
    private JButton kRX = new JButton("Add");
    private JButton kRY = new JButton("Remove");
    private JPanel kRZ = new JPanel(new FlowLayout());
    private JButton kSa = new JButton("Save Land Vehicle SFFile");
    private JButton kSb = new JButton("<--");
    private JPanel kSc = new JPanel(new BorderLayout());
    private JPanel kSd = new JPanel(new BorderLayout());
    private JScrollPane kSe = new JScrollPane();
    private Vector kSf = new Vector();
    private JList kSg = new JList(this.kSf);
    private JPanel kSh = new JPanel(new BorderLayout());
    private JScrollPane kSi = new JScrollPane();
    private JTaskPane kSj = new JTaskPane();
    private JTaskPaneGroup kSk = new JTaskPaneGroup();
    private Map alw = hsj.bvM();
    private Vector alx = new Vector();
    private JPanel kSl = new JPanel(new BorderLayout());
    private JLabel kSm = new JLabel("Start Spawning Special Effect");
    private JComboBox kSn = new JComboBox(this.alx);
    private JPanel kSo = new JPanel(new BorderLayout());
    private JLabel kSp = new JLabel("Damage Special Effect");
    private JComboBox kSq = new JComboBox(this.alx);
    private JPanel kSr = new JPanel(new BorderLayout());
    private JLabel kSs = new JLabel("Kill Special Effect");
    private JComboBox kSt = new JComboBox(this.alx);
    private JPanel kSu = new JPanel(new BorderLayout());
    private JLabel kSv = new JLabel("Unspawn Special Effect");
    private JComboBox kSw = new JComboBox(this.alx);
    private JPanel kSx = new JPanel(new FlowLayout());
    private JButton kSy = new JButton("Add");
    private JButton kSz = new JButton("Remove");
    private JPanel kSA = new JPanel(new FlowLayout());
    private JButton kSB = new JButton("Save Water Vessel SFFile");
    private JButton kSC = new JButton("<--");
    private Map ixv = hsj.bwA();
    private ijq kSD = null;
    private JTree alN;
    private DefaultMutableTreeNode alO;
    private lbf kSE = new lbf();
    private boolean kSF = true;

    public kzz(boolean bl2) {
        super(bl2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentY();
    }

    public kzz() {
        super(false);
        this.setTitle("Vehicles Tool");
        this.setClosable(true);
        this.setSize(this.aks);
        this.bX();
    }

    private void bX() {
        this.akB.getViewport().add((Component)this.akC);
        this.akC.add(this.kRH);
        this.kRH.setTitle("Vehicles Types");
        this.cjo();
        this.kRK.add((Component)this.akB, "Center");
        this.kRK.add((Component)this.kRL, "South");
        this.kRL.add(this.kRM);
        this.tX();
        this.cjt();
        this.cju();
        this.akt.add((Component)this.kRK, "West");
        this.ezQ.add(this.akt);
    }

    private void tX() {
        for (Object k2 : this.alw.keySet()) {
            String string;
            if (!(k2 instanceof String) || (string = (String)k2).startsWith(aly)) continue;
            this.alx.add(k2);
        }
    }

    private void cjo() {
        this.kRR.addMouseListener(new ddy(this));
        this.kRR.addKeyListener(new dec(this));
        this.kSg.addMouseListener(new dea(this));
        this.kSg.addKeyListener(new deg(this));
        this.kRI = new def(this, "Create Water Vehicle");
        this.kRJ = new ddu(this, "Create Land Vehicle");
        this.kRH.add(this.kRI);
        this.kRH.add(this.kRJ);
        this.kRM.addActionListener(new dds(this));
    }

    private void cjp() {
        if (this.kSD != null) {
            String string = (String)this.kSn.getSelectedItem();
            this.kSD.mj(string);
            String string2 = (String)this.kSq.getSelectedItem();
            this.kSD.mh(string2);
            String string3 = (String)this.kSt.getSelectedItem();
            this.kSD.mi(string3);
            String string4 = (String)this.kSw.getSelectedItem();
            this.kSD.mt(string4);
        }
    }

    private void cjq() {
        int n2 = this.kSg.getSelectedIndex();
        if (n2 != -1) {
            String string = (String)this.kSg.getSelectedValue();
            int n3 = hsj.bvJ().getType(string);
            if (n3 != -1) {
                this.kSD = (ijq)this.ixv.get(new Integer(n3));
                String string2 = this.kSD.buD();
                String string3 = this.kSD.buB();
                String string4 = this.kSD.buC();
                String string5 = this.kSD.buN();
                this.aI(true);
                this.kSn.setSelectedItem(string2);
                this.kSq.setSelectedItem(string3);
                this.kSt.setSelectedItem(string4);
                this.kSw.setSelectedItem(string5);
            }
        }
    }

    private void cjr() {
    }

    private void cjs() {
        int n2 = this.kRR.getSelectedIndex();
        if (n2 != -1) {
            String string = (String)this.kRR.getSelectedValue();
            int n3 = hsj.bvJ().getType(string);
            if (n3 != -1) {
                // empty if block
            }
        }
    }

    private void IB(int n2) {
        switch (n2) {
            case 1: {
                this.kSf.removeAllElements();
                for (Integer n3 : this.ixv.keySet()) {
                    String string = hsj.bvJ().getName(n3);
                    if (this.kSf.contains(string) || string == null || string.trim().equals("")) continue;
                    this.kSf.add(string);
                }
                this.kSg.setListData(this.kSf);
                this.kSg.revalidate();
                if (this.kSf.size() != 0) break;
                this.aI(false);
                break;
            }
            case 2: {
                this.kRQ.removeAllElements();
            }
        }
    }

    private void aI(boolean bl2) {
        this.kSn.setEnabled(bl2);
        this.kSq.setEnabled(bl2);
        this.kSt.setEnabled(bl2);
        this.kSw.setEnabled(bl2);
    }

    private void cjt() {
        Dimension dimension = new Dimension(180, 25);
        this.kSd.add((Component)this.kSe, "Center");
        this.kSd.add((Component)this.kSx, "South");
        this.kSe.getViewport().add(this.kSg);
        this.kSd.setBorder(BorderFactory.createTitledBorder("Water Vehicles"));
        this.kSi.getViewport().add((Component)this.kSj);
        this.kSj.add(this.kSk);
        this.kSk.setTitle("Water Vehicle Attributes");
        this.kSk.add((Component)this.kSl);
        this.kSk.add((Component)this.kSo);
        this.kSk.add((Component)this.kSr);
        this.kSk.add((Component)this.kSu);
        this.kSl.add((Component)this.kSm, "West");
        this.kSl.setOpaque(false);
        this.kSl.add((Component)this.kSn, "Center");
        this.kSm.setPreferredSize(dimension);
        this.kSm.setOpaque(false);
        this.kSn.addItemListener(new ddw(this));
        this.kSo.add((Component)this.kSp, "West");
        this.kSo.setOpaque(false);
        this.kSo.add((Component)this.kSq, "Center");
        this.kSp.setPreferredSize(dimension);
        this.kSp.setOpaque(false);
        this.kSq.addItemListener(new ddv(this));
        this.kSr.add((Component)this.kSs, "West");
        this.kSr.setOpaque(false);
        this.kSr.add((Component)this.kSt, "Center");
        this.kSt.addItemListener(new fqh(this));
        this.kSs.setPreferredSize(dimension);
        this.kSs.setOpaque(false);
        this.kSu.add((Component)this.kSv, "West");
        this.kSu.setOpaque(false);
        this.kSu.add((Component)this.kSw, "Center");
        this.kSw.addItemListener(new fqf(this));
        this.kSv.setPreferredSize(dimension);
        this.kSv.setOpaque(false);
        this.kSx.add(this.kSy);
        this.kSy.addActionListener(new fqe(this));
        this.kSx.add(this.kSz);
        this.kSz.addActionListener(new fqr(this));
        this.kSB.addActionListener(new fqs(this));
        this.kSh.add((Component)this.kSi, "Center");
        this.kSh.setBorder(BorderFactory.createTitledBorder(""));
        this.kSh.add((Component)this.kSA, "South");
        this.kSc.add((Component)this.kSd, "West");
        this.kSc.add((Component)this.kSh, "Center");
        this.kSA.add(this.kSB);
        this.kSA.add(this.kSC);
        this.kSC.addActionListener(new fqo(this));
    }

    private void IC(int n2) {
        switch (n2) {
            case 1: {
                this.cjw();
                break;
            }
            case 2: {
                this.cjy();
            }
        }
    }

    private void cju() {
        this.kRO.add((Component)this.kRP, "West");
        this.kRO.add((Component)this.kRW, "South");
        this.kRP.getViewport().add(this.kRR);
        this.kRO.setBorder(BorderFactory.createTitledBorder("Land Vehicles"));
        this.kRT.getViewport().add((Component)this.kRU);
        this.kRU.add(this.kRV);
        this.kRV.setTitle("Land Vehicle Attributes");
        this.kRW.add(this.kRX);
        this.kRX.addActionListener(new fqq(this));
        this.kRW.add(this.kRY);
        this.kRY.addActionListener(new fqw(this));
        this.kSa.addActionListener(new fqx(this));
        this.kRS.add((Component)this.kRT, "Center");
        this.kRS.add((Component)this.kRZ, "South");
        this.kRS.setBorder(BorderFactory.createTitledBorder(""));
        this.kRN.add((Component)this.kRO, "West");
        this.kRN.add((Component)this.kRS, "Center");
        this.kRZ.add(this.kSa);
        this.kRZ.add(this.kSb);
        this.kSb.addActionListener(new fqu(this));
    }

    private void G(String string, int n2) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle(string);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add " + string);
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new fra(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.H(string, n2);
        jScrollPane.getViewport().add(this.alN);
        jButton.addActionListener(new fqz(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void H(String string, int n2) {
        this.alO = new DefaultMutableTreeNode(string);
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.a(this.alO, dux2, fcv3, n2);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2, int n2) {
        int n3 = lft.laN;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n3);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.a(defaultMutableTreeNode2, dux2, fcv3, n2);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.alN = new JTree(defaultMutableTreeNode);
        this.alN.getSelectionModel().setSelectionMode(1);
    }

    private void rk(String string) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 != -1) {
            ijq ijq2 = new ijq();
            ijq2.CS(n2);
            this.ixv.put(new Integer(n2), ijq2);
            this.kSf.add(string);
            this.kSg.setListData(this.kSf);
            this.kSg.revalidate();
        } else {
            JOptionPane.showInternalMessageDialog(this.akt, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    private void rl(String string) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 == -1) {
            JOptionPane.showInternalMessageDialog(this.akt, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    private void cjv() {
        String string = (String)this.kSg.getSelectedValue();
        if (string != null && JOptionPane.showInternalConfirmDialog(this, "Are you sure that you\n want to remove " + string) == 0) {
            int n2 = hsj.bvJ().getType(string);
            this.ixv.remove(new Integer(n2));
            this.kSf.remove(string);
            this.kSg.revalidate();
            this.kSD = null;
            this.aI(false);
        }
    }

    private void cjw() {
        if (this.kSD != null) {
            this.cjp();
        }
        this.kSE.cjQ();
        JOptionPane.showInternalMessageDialog(this, "Water Vessel Info SFFile Saved");
    }

    private void cjx() {
    }

    private void cjy() {
    }

    static /* synthetic */ void a(kzz kzz2) {
        kzz2.cjr();
    }

    static /* synthetic */ void b(kzz kzz2) {
        kzz2.cjs();
    }

    static /* synthetic */ void c(kzz kzz2) {
        kzz2.cjp();
    }

    static /* synthetic */ void d(kzz kzz2) {
        kzz2.cjq();
    }

    static /* synthetic */ int a(kzz kzz2, int n2) {
        kzz2.kRG = n2;
        return kzz2.kRG;
    }

    static /* synthetic */ JButton e(kzz kzz2) {
        return kzz2.kRM;
    }

    static /* synthetic */ int f(kzz kzz2) {
        return kzz2.kRG;
    }

    static /* synthetic */ JPanel g(kzz kzz2) {
        return kzz2.kRN;
    }

    static /* synthetic */ JPanel h(kzz kzz2) {
        return kzz2.akt;
    }

    static /* synthetic */ JPanel i(kzz kzz2) {
        return kzz2.kSc;
    }

    static /* synthetic */ void b(kzz kzz2, int n2) {
        kzz2.IB(n2);
    }

    static /* synthetic */ JPanel j(kzz kzz2) {
        return kzz2.kRK;
    }

    static /* synthetic */ boolean a(kzz kzz2, boolean bl2) {
        kzz2.kSF = bl2;
        return kzz2.kSF;
    }

    static /* synthetic */ void a(kzz kzz2, String string, int n2) {
        kzz2.G(string, n2);
    }

    static /* synthetic */ void k(kzz kzz2) {
        kzz2.cjv();
    }

    static /* synthetic */ void c(kzz kzz2, int n2) {
        kzz2.IC(n2);
    }

    static /* synthetic */ boolean l(kzz kzz2) {
        return kzz2.kSF;
    }

    static /* synthetic */ void m(kzz kzz2) {
        kzz2.cjx();
    }

    static /* synthetic */ JTree n(kzz kzz2) {
        return kzz2.alN;
    }

    static /* synthetic */ Vector o(kzz kzz2) {
        return kzz2.kSf;
    }

    static /* synthetic */ void a(kzz kzz2, String string) {
        kzz2.rk(string);
    }

    static /* synthetic */ void b(kzz kzz2, String string) {
        kzz2.rl(string);
    }
}

