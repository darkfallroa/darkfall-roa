// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFColor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ped
extends nzd
implements ActionListener,
nxt {
    private nvt bwdk = null;
    private final Dimension bzqr = new Dimension(850, 800);
    private final JPanel bzqs = new JPanel(new BorderLayout());
    ons bzqt = null;
    private final JScrollPane bzqu = new JScrollPane();
    private JTree bzqv;
    private final JPanel bzqw = new JPanel(new FlowLayout());
    private final JButton bzqx = new JButton("Save");
    private final JButton bzqy = new JButton("Trigger export");
    private final JButton bzqz = new JButton("Get Resource Tree");
    private final JCheckBox bzra = new JCheckBox("Auto Save", false);
    private final JPanel bzrb = new JPanel(new GridLayout(1, 1));
    private final Vector bzrc = new Vector();
    private final Vector bzrd = new Vector();
    JTable bzre;
    peb bzrf;
    private final JPanel bzrg = new JPanel(new BorderLayout());
    private final JTaskPane bzrh = new JTaskPane();
    private final JTaskPaneGroup bzri = new JTaskPaneGroup();
    private final JScrollPane bzrj = new JScrollPane();
    private JTable bzrk = null;
    private DefaultTableModel bzrl = null;
    private final Vector bzrm = new Vector();
    private final Vector bzrn = new Vector();
    private final JPanel bzro = new JPanel(new GridLayout(1, 4));
    private final JButton bzrp = new JButton("   Add   ");
    private final JButton bzrq = new JButton("  Remove ");
    private final JButton bzrr = new JButton("  Change ");
    private final JPanel bzrs = new JPanel(new BorderLayout());
    private final JLabel bzrt = new JLabel("Type");
    private final String[] bzru = new String[]{"None", "Enchantment Template", "Use Ability"};
    final JComboBox bzrv = new JComboBox<String>(this.bzru);
    private final JPanel bzrw = new JPanel(new GridLayout(4, 1));
    private final JPanel bzrx = new JPanel(new BorderLayout());
    private final JLabel bzry = new JLabel("Name");
    private final JComboBox bzrz = new JComboBox<Object>(new Object[0]);
    private final JPanel bzsa = new JPanel(new GridLayout());
    private final JCheckBox bzsb = new JCheckBox("Removable", false);
    private final JPanel bzsc = new JPanel(new BorderLayout());
    private final JLabel bzsd = new JLabel("Function Name");
    private JComboBox bzse = null;
    private final Vector bzsf = new Vector();
    private final JPanel bzsg = new JPanel(new BorderLayout());
    private final JLabel bzsh = new JLabel("Strength");
    private JComboBox bzsi = null;
    private final Vector bzsj = new Vector();
    private final JPanel bzsk = new JPanel(new GridLayout(1, 1));
    private final JScrollPane bzsl = new JScrollPane();
    private final JTaskPane bzsm = new JTaskPane();
    private final JTaskPaneGroup bzsn = new JTaskPaneGroup();
    private final JPanel bzso = new JPanel(new GridLayout(6, 1));
    private final JPanel bzsp = new JPanel(new BorderLayout());
    private final JLabel bzsq = new JLabel("Name ");
    final JTextField bzsr = new JTextField();
    private final JButton bzss = new JButton("Add");
    private final JPanel bzst = new JPanel(new BorderLayout());
    private final JLabel bzsu = new JLabel("Type ");
    private final JTextField bzsv = new JTextField();
    private final JPanel bzsw = new JPanel(new BorderLayout());
    private final JLabel bzsx = new JLabel("Mesh ");
    private final JTextField bzsy = new JTextField();
    private final JButton bzsz = new JButton("...");
    private final JPanel bzta = new JPanel(new BorderLayout());
    private final JLabel bztb = new JLabel("Shader ");
    private final JTextField bztc = new JTextField();
    private final JButton bztd = new JButton("...");
    private final JPanel bzte = new JPanel(new BorderLayout());
    private final JLabel bztf = new JLabel("Size ");
    final JSlider bztg = new JSlider();
    final JFormattedTextField bzth = new JFormattedTextField(new DecimalFormat("#"));
    private final JPanel bzti = new JPanel(new BorderLayout());
    private final JLabel bztj = new JLabel("");
    private final JPanel bztk = new JPanel(new GridLayout(1, 4, 2, 1));
    private final JPanel bztl = new JPanel(new BorderLayout());
    private final JLabel bztm = new JLabel(" R ");
    private final JTextField bztn = new JTextField();
    private final JPanel bzto = new JPanel(new BorderLayout());
    private final JLabel bztp = new JLabel(" G ");
    private final JTextField bztq = new JTextField();
    private final JPanel bztr = new JPanel(new BorderLayout());
    private final JLabel bzts = new JLabel(" B ");
    private final JTextField bztt = new JTextField();
    private final JButton bztu = new JButton("...");
    nwe bztv;
    private final JPanel bztw = new JPanel(new GridLayout(1, 1));
    private final JScrollPane bztx = new JScrollPane();
    private final JTextArea bzty = new JTextArea();
    SFPhysicalObject bztz;
    private lqo bzua;
    private final dep bzub;

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public ped() {
        super(false);
        this.setClosable(true);
        this.setTitle("Item Creator");
        this.bzub = new dep(true);
        this.tge();
        this.setPreferredSize(this.bzqr);
        this.pack();
    }

    private void tge() {
        this.bwhv.setLayout(new GridLayout(2, 2));
        this.txe();
        this.txi();
        this.bzqt = new ons(2, this);
        this.bwhv.add(this.txl());
        this.bwhv.add(this.bzrb);
        this.bzrb.add(this.txn());
        this.bwhv.add(this.bzsk);
        this.bwhv.add(this.bzrg);
    }

    private void txe() {
        Dimension dimension = new Dimension(50, 25);
        this.bzsn.setTitle("General Attributes");
        this.bzsm.add(this.bzsn);
        this.bzsl.getViewport().add((Component)this.bzsm);
        this.bzsk.add(this.bzsl);
        this.bzsk.setOpaque(false);
        this.bzsn.setLayout((LayoutManager)new GridLayout(1, 2));
        this.bzsp.setBorder(BorderFactory.createTitledBorder(""));
        this.bzsp.setOpaque(false);
        this.bzsp.add((Component)this.bzsq, "West");
        this.bzsq.setOpaque(false);
        this.bzsq.setPreferredSize(dimension);
        this.bzsp.add((Component)this.bzsr, "Center");
        this.bzsp.add((Component)this.bzss, "East");
        this.bzss.addActionListener(new pee(this));
        this.bzst.setBorder(BorderFactory.createTitledBorder(""));
        this.bzst.setOpaque(false);
        this.bzst.add((Component)this.bzsu, "West");
        this.bzsu.setOpaque(false);
        this.bzsu.setPreferredSize(dimension);
        this.bzst.add((Component)this.bzsv, "Center");
        this.bzsw.setBorder(BorderFactory.createTitledBorder(""));
        this.bzsw.setOpaque(false);
        this.bzsw.add((Component)this.bzsx, "West");
        this.bzsx.setOpaque(false);
        this.bzsx.setPreferredSize(dimension);
        this.bzsw.add((Component)this.bzsy, "Center");
        this.bzsw.add((Component)this.bzsz, "East");
        this.bzsz.addActionListener(new pel(this));
        this.bzta.setBorder(BorderFactory.createTitledBorder(""));
        this.bzta.setOpaque(false);
        this.bzta.add((Component)this.bztb, "West");
        this.bztb.setOpaque(false);
        this.bztb.setPreferredSize(dimension);
        this.bzta.add((Component)this.bztc, "Center");
        this.bzta.add((Component)this.bztd, "East");
        this.bztd.addActionListener(new pem(this));
        this.bzte.setBorder(BorderFactory.createTitledBorder(""));
        this.bzte.setOpaque(false);
        this.bzte.add((Component)this.bztf, "West");
        this.bztf.setOpaque(false);
        this.bztf.setPreferredSize(dimension);
        this.bzte.add((Component)this.bztg, "Center");
        this.bztg.setMinimum(10);
        this.bztg.setMaximum(200);
        this.bztg.setValue(10);
        this.bztg.setOpaque(false);
        this.bztg.addChangeListener(new pen(this));
        this.bzte.add((Component)this.bzth, "East");
        this.bzth.setPreferredSize(new Dimension(35, 25));
        this.bzth.setText("10");
        this.bzth.addFocusListener(new peo(this));
        this.bzti.setBorder(BorderFactory.createTitledBorder(""));
        this.bzti.add((Component)this.bztj, "West");
        this.bzti.add((Component)this.bztk, "Center");
        this.bzti.setOpaque(false);
        this.bztl.add((Component)this.bztm, "West");
        this.bztl.add((Component)this.bztn, "Center");
        this.bztl.setOpaque(false);
        this.bztr.add((Component)this.bzts, "West");
        this.bztr.add((Component)this.bztt, "Center");
        this.bztr.setOpaque(false);
        this.bzto.add((Component)this.bztp, "West");
        this.bzto.add((Component)this.bztq, "Center");
        this.bzto.setOpaque(false);
        this.bztk.add(this.bztl);
        this.bztk.add(this.bzto);
        this.bztk.add(this.bztr);
        this.bztk.add(this.bztu);
        SFColor sFColor = null;
        Color color = null;
        sFColor = new SFColor(1.0f, 1.0f, 1.0f);
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.bztv = new nwe(color, "Choose Mesh color/tint");
        this.bztv.tel().addChangeListener(new pep(this));
        this.bztu.addActionListener(new peq(this));
        this.bztk.setOpaque(false);
        this.bzsn.add((Component)this.bzso);
        this.bzso.setOpaque(false);
        this.bzso.add(this.bzsp);
        this.bzso.add(this.bzst);
        this.bzso.add(this.bzsw);
        this.bzso.add(this.bzta);
        this.bzso.add(this.bzte);
        this.bzso.add(this.bzti);
        this.bzsn.add((Component)this.bztw);
        this.bztw.setBorder(BorderFactory.createTitledBorder("Description"));
        this.bztw.setOpaque(false);
        this.bztw.add(this.bztx);
        this.bztx.getViewport().add(this.bzty);
        this.bzty.setWrapStyleWord(true);
        this.bzty.setFont(new Font("Arial", 1, 12));
        this.bzty.setLineWrap(true);
        this.bzty.setEditable(false);
    }

    protected void txf() {
        if (this.bztz != null) {
            afm afm2 = this.bztz.gvx().acx(1328);
            if (afm2 == null) {
                agi agi2 = new agi();
                agi2.setType(1328);
                agi2.ach(this.bzsr.getText());
                this.bztz.gvx().aab(agi2);
            } else {
                afm2.aae(this.bzsr.getText());
            }
            this.txq();
            ((pec)this.bzre.getModel()).fireTableDataChanged();
        }
    }

    void aag(Color color) {
        float f = (float)color.getRed() / 255.0f;
        float f2 = (float)color.getGreen() / 255.0f;
        float f3 = (float)color.getBlue() / 255.0f;
        this.bztn.setText(String.valueOf(f));
        this.bztq.setText(String.valueOf(f2));
        this.bztt.setText(String.valueOf(f3));
        this.bztu.setOpaque(false);
        this.bztu.setBackground(new Color(f, f2, f3));
    }

    void edi(int n) {
        switch (n) {
            case 0: {
                this.bzsa.setVisible(false);
                this.bzrx.setVisible(false);
                this.bzsg.setVisible(false);
                this.bzsc.setVisible(false);
                break;
            }
            case 1: {
                this.bzsa.setVisible(true);
                this.bzrx.setVisible(true);
                this.bzsg.setVisible(true);
                this.bzsc.setVisible(false);
                break;
            }
            case 2: {
                this.bzsa.setVisible(false);
                this.bzrx.setVisible(false);
                this.bzsg.setVisible(false);
                this.bzsc.setVisible(true);
                break;
            }
            default: {
                nhv.aav(5, "SFItemCreator", "ExtraAbilitiesAttribsSetVisibled() Unknown Template Type [" + n + "]");
            }
        }
    }

    void txg() {
        lqo lqo2 = this.aaa(new pxa("xml", "Mesh Files (*.xml)"), SFDarkfallConfig.bprh + "xml/");
        if (lqo2 != null) {
            String string = lqo2.getAbsolutePath();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            nhv.aav(0, this.getClass().getName(), "fileInfoMeshFilenameButtonPressed() : MeshDir = " + string2);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                string = string.substring(string2.length() + "xml/".length());
                if (this.bztz != null && string != null && string.length() > 0) {
                    nhv.aav(0, this.getClass().getName(), "fileInfoMeshFilenameButtonPressed() : Meshfile = ->" + string);
                    string = string.replace(File.separator, "//");
                    string = string.toLowerCase();
                    this.bzsy.setText(string);
                    njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.bztz.getResourceType());
                    njb2.ata(string);
                    this.ace(this.bztz.getResourceType(), string);
                }
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot choose a file outside of the Install directory!", "Error", 0);
            }
        }
    }

    private void ace(int n, String string) {
        nhv.aav(0, this.getClass().getSimpleName(), "updateMeshFilenameInDatabase() : ResourceType = " + n + ", MeshFilename= " + string);
        mwn mwn2 = new mwn();
        if (mwn2.ruf()) {
            mwn2.abx(n, string);
        } else {
            JOptionPane.showInternalMessageDialog(this, "Failed To Connect To Database");
        }
    }

    void txh() {
        lqo lqo2 = this.aaa(new pxa("xml", "shader Files (*.xml)"), SFDarkfallConfig.bprh + "xml/shader/");
        if (lqo2 != null) {
            this.bztc.setText(lqo2.getName());
        }
    }

    private void txi() {
        this.bzrg.setOpaque(false);
        JScrollPane jScrollPane = new JScrollPane();
        jScrollPane.getViewport().add((Component)this.bzrh);
        this.bzrg.add((Component)jScrollPane, "Center");
        this.bzrh.add(this.bzri);
        this.bzri.setTitle("Extra Abilities");
        this.bzri.setLayout((LayoutManager)new BorderLayout());
        this.bzri.add((Component)this.bzrj, (Object)"Center");
        this.bzrj.setOpaque(false);
        this.bzrj.setBorder(BorderFactory.createTitledBorder("Extra Abilities"));
        this.bzrm.add("Type Class");
        this.bzrm.add("Type Name");
        this.bzrl = new per(this, this.bzrn, this.bzrm);
        this.bzrk = new JTable(this.bzrl);
        this.bzrj.getViewport().add(this.bzrk);
        this.bzrj.setPreferredSize(new Dimension(500, 150));
        this.bzri.add((Component)this.bzro, (Object)"South");
        this.bzro.setOpaque(false);
        this.bzro.setBorder(BorderFactory.createTitledBorder("Action"));
        this.bzro.add(this.bzrp);
        this.bzrp.addActionListener(new pes(this));
        this.bzro.add(this.bzrr);
        this.bzrr.addActionListener(new pef(this));
        this.bzro.add(this.bzrq);
        this.bzro.add(this.bzrs);
        this.bzrs.setOpaque(false);
        this.bzrs.add((Component)this.bzrt, "West");
        this.bzrs.add((Component)this.bzrv, "Center");
        this.bzrv.addActionListener(new peg(this));
        Dimension dimension = new Dimension(80, 30);
        this.bzri.add((Component)this.bzrw, (Object)"East");
        this.bzrw.setOpaque(false);
        this.bzrw.setPreferredSize(new Dimension(200, 150));
        this.bzrx.setBorder(BorderFactory.createTitledBorder(""));
        this.bzrx.setVisible(false);
        this.bzrx.setOpaque(false);
        this.bzrx.add((Component)this.bzry, "West");
        this.bzry.setPreferredSize(dimension);
        this.bzrx.add((Component)this.bzrz, "Center");
        this.bzrw.add(this.bzrx);
        this.bzrw.add(this.bzsg);
        this.bzsg.setVisible(false);
        this.bzsg.setOpaque(false);
        this.bzsg.setBorder(BorderFactory.createTitledBorder(""));
        this.bzsg.add((Component)this.bzsh, "West");
        this.bzsh.setPreferredSize(dimension);
        this.bzsh.setOpaque(false);
        for (int i = 10; i <= 100; i += 10) {
            this.bzsj.add(String.valueOf(i));
        }
        this.bzsi = new JComboBox(this.bzsj);
        this.bzsg.add((Component)this.bzsi, "Center");
        this.bzrw.add(this.bzsa);
        this.bzsa.setVisible(false);
        this.bzsa.setBorder(BorderFactory.createTitledBorder(""));
        this.bzsa.setOpaque(false);
        this.bzsa.add(this.bzsb);
        this.bzsb.setOpaque(false);
        this.bzsb.setHorizontalTextPosition(2);
        this.bzrw.add(this.bzsc);
        this.bzsc.setVisible(false);
        this.bzsc.setOpaque(false);
        this.bzsc.setBorder(BorderFactory.createTitledBorder(""));
        this.bzsc.add((Component)this.bzsd, "West");
        this.bzsd.setPreferredSize(dimension);
        this.bzsd.setOpaque(false);
        this.bzsf.add("N/A");
        String[] stringArray = SFFunctionConstants.fcx();
        for (int i = 0; i < stringArray.length; ++i) {
            this.bzsf.add(stringArray[i]);
        }
        this.bzse = new JComboBox(this.bzsf);
        this.bzsc.add((Component)this.bzse, "Center");
    }

    void txj() {
    }

    void txk() {
    }

    private JPanel txl() {
        this.bzqv = this.bzqt.tod();
        this.bzqu.getViewport().add(this.bzqv);
        this.bzqs.add((Component)this.bzqu, "Center");
        this.bzqs.setBorder(BorderFactory.createTitledBorder("Items"));
        this.bzqs.add((Component)this.bzqw, "South");
        this.bzqw.add(this.bzqx);
        this.bzqx.addActionListener(new peh(this));
        this.bzqy.setToolTipText("Triggers an export of the Resource Tree to a server location. Use Get ResourceTree when the browser page has finished loading.");
        this.bzqw.add(this.bzqy);
        this.bzqy.addActionListener(new pei(this));
        this.bzqz.setToolTipText("Copies the Resource Tree from the server to your local machine, and reloads the tree.");
        this.bzqw.add(this.bzqz);
        this.bzqz.addActionListener(new pej(this));
        this.bzqw.add(this.bzra);
        return this.bzqs;
    }

    void txm() {
        try {
            lqo lqo2 = new lqo(SFWorldbuilderGlobals.bvxl);
            String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/resourcetree.xml";
            lqo lqo3 = new lqo(string.toLowerCase());
            lqq.aaa(lqo3, lqo2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.txp();
        this.bzqt.nco();
    }

    public void tpf() {
        this.bzsr.setText("");
        this.bzsv.setText("");
        this.bzsy.setText("");
        this.bztc.setText("");
        this.bztn.setText("1.0");
        this.bztq.setText("1.0");
        this.bztt.setText("1.0");
        this.bzty.setText("");
        this.bzrn.clear();
        this.bzrl.fireTableDataChanged();
        this.bzsb.setSelected(false);
        this.bzse.setSelectedIndex(0);
        this.bzrd.clear();
        this.bzre.revalidate();
    }

    private JPanel txn() {
        Object object;
        this.bzrf = new peb(this);
        this.bzrc.add("Name");
        this.bzrc.add("Value");
        this.bzrc.add("Type");
        this.bzrc.add("DataType");
        this.bzrc.add("DataTypeName");
        if (this.bztz != null) {
            object = this.bztz.gvx().anq().values().iterator();
            while (object.hasNext()) {
                this.bzrd.add(object.next());
            }
        }
        object = new pec(this.bzrd, this.bzrc);
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Attributes"));
        this.bzre = new JTable((TableModel)object);
        this.bzre.addMouseListener(new peu(this));
        this.bzre.addKeyListener(new pek(this));
        JTableHeader jTableHeader = this.bzre.getTableHeader();
        this.bzre.setShowVerticalLines(true);
        this.bzre.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bzre.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        tableColumnModel.getColumn(1).setCellEditor(new pet(this, new JTextField()));
        JScrollPane jScrollPane = new JScrollPane(this.bzre);
        jScrollPane.addMouseListener(new peu(this));
        jPanel.add(jScrollPane);
        return jPanel;
    }

    private lqo aaa(pxa pxa2, String string) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return null;
        }
        lqo lqo2 = null;
        if (n == 0) {
            lqo2 = nwx2.tfa();
        }
        return lqo2;
    }

    public void abr(lqo lqo2) {
        String string;
        int n;
        if (this.bztz != null && this.bzra.isSelected()) {
            this.txo();
        }
        if (lqo2 != null && lqo2.exists() && (n = (string = lqo2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n);
            nhv.aav(0, this.getClass().getName(), "loadResourceFile() : SourceNoExtension = " + string);
            int n2 = SFGamelogicInfo.sby().arm(string);
            nhv.aav(0, this.getClass().getName(), "loadResourceFile() : ResourceType returned =" + n2);
            if (n2 > 0) {
                this.bztz = this.bzub.aas(n2, true);
                this.bzua = lqo2;
                nhv.aav(0, this.getClass().getName(), "loadResourceFile() : The Resource is =" + String.valueOf(this.bztz));
                if (this.bztz != null) {
                    afm afm2;
                    this.bzsy.setText(this.bztz.gvw().getFileName());
                    this.bzsv.setText(SFGamelogicInfo.sby().dxj(this.bztz.getResourceType()).getName());
                    njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.bztz.getResourceType());
                    if (njb2 != null) {
                        this.bzty.setText(njb2.getDescription());
                    }
                    if ((afm2 = this.bztz.gvx().acx(1328)) != null) {
                        this.bzss.setEnabled(true);
                        this.bzss.setText("Change");
                        this.bzsr.setEnabled(true);
                        this.bzsr.setText(((agi)afm2).aqc());
                    } else {
                        this.bzsr.setText("");
                        this.bzss.setEnabled(true);
                        this.bzss.setText("Add");
                        this.bzsr.setEnabled(true);
                        List list = this.edj(1328);
                        if (!list.isEmpty()) {
                            for (afm afm3 : list) {
                                this.bztz.gvx().aab(afm3);
                            }
                        }
                        if (!(list = this.edj(1104)).isEmpty()) {
                            for (afm afm3 : list) {
                                this.bztz.gvx().aab(afm3);
                            }
                        }
                        this.txq();
                    }
                    this.txq();
                }
            } else {
                nhv.aav(5, this.getClass().getName(), "loadResourceFile() : ResourceType returned was less than 0 !");
            }
        }
    }

    void txo() {
        if (this.bztz != null && this.bzua != null) {
            Object object;
            agi agi2;
            String string = this.bzsr.getText();
            if (string == null) {
                string = "";
            }
            if ((agi2 = (agi)this.bztz.gvx().acx(1328)) != null) {
                agi2.ach(string);
            } else {
                object = new agi();
                ((agi)object).ach(this.bzsr.getText());
                ((afm)object).setType(1328);
                this.bztz.gvx().aab((afm)object);
            }
            object = new lxy();
            String string2 = this.bzua.getName();
            int n = string2.lastIndexOf(".");
            if (n != -1) {
                string2 = string2.substring(0, n);
                ((lxy)object).aaa(this.bztz, "xml-files/server/resource/", string2);
            }
            nhv.aav(0, this.getClass().getName(), "saveResourceFile() : Saved Resource: " + string2);
        }
    }

    private void txp() {
        lsm lsm2 = new lsm();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        lsm2.aaa("xml-files/gamelogicinfo/resourcetree.xml", sFListItemTree);
        this.bzqv.invalidate();
    }

    @Override
    public void aaa(nwx nwx2, lqo lqo2) {
    }

    private void txq() {
        this.bzrd.clear();
        if (this.bztz != null) {
            Iterator iterator = this.bztz.gvx().anq().values().iterator();
            nhv.aav(0, this.getClass().getName(), "setupAttributesTable() : Adding Data. Itercontains = " + String.valueOf(iterator));
            while (iterator.hasNext()) {
                this.bzrd.add(iterator.next());
            }
        }
        ((pec)this.bzre.getModel()).acc(0, true);
        this.bzre.revalidate();
    }

    private void txr() {
        if (this.bztz != null) {
            int n;
            List list;
            nhv.aav(0, this.getClass().getName(), "addAttribute() : Adding attribute");
            Map map2 = SFAttributeTypes.anx();
            Collection collection = map2.values();
            afr[] afrArray = collection.toArray(new afr[collection.size()]);
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < afrArray.length; ++i) {
                if (!SFAttributeTypes.adq(afrArray[i].cbf)) continue;
                arrayList.add(afrArray[i].cbg);
            }
            Collections.sort(arrayList);
            Object[] objectArray = arrayList.toArray(new String[arrayList.size()]);
            String string = (String)JOptionPane.showInternalInputDialog(this, "Select AttribType", "Add Attribute", 3, null, objectArray, objectArray[0]);
            if (string != null && !(list = this.edj(n = SFAttributeTypes.ace(string))).isEmpty()) {
                for (afm afm2 : list) {
                    this.bztz.gvx().aab(afm2);
                }
                this.txq();
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "addAttribute() : Active resource is null. Nothing done.");
        }
        ((pec)this.bzre.getModel()).fireTableDataChanged();
        this.bzre.revalidate();
    }

    private void acy(int n) {
        nhv.aav(0, this.getClass().getName(), "removeAttribute() : Removing attribute");
        if (this.bztz != null && n != -1) {
            afm afm2 = ((pec)this.bzre.getModel()).edh(n);
            if (afm2 != null) {
                this.bztz.gvx().acy(afm2.getType());
                this.txq();
            }
            ((pec)this.bzre.getModel()).fireTableDataChanged();
            this.bzre.revalidate();
        }
    }

    private List edj(int n) {
        ArrayList arrayList = ner.rzj();
        afm afm2 = null;
        int n2 = SFAttributeTypes.adw(n);
        boolean bl = SFAttributeTypes.aec(n);
        switch (n2) {
            case 0: {
                afm2 = new afs();
                afm2.setType(n);
                arrayList.add(afm2);
                break;
            }
            case 2: {
                if (!bl) {
                    afm2 = new afu();
                    afm2.setType(n);
                    arrayList.add(afm2);
                    break;
                }
                afm2 = new aga();
                afm2.setType(n);
                arrayList.add(afm2);
                afm2 = new afu();
                afm2.setType(SFAttributeTypes.aan(n, 4));
                arrayList.add(afm2);
                afm2 = new aga();
                afm2.setType(SFAttributeTypes.aan(n, 2));
                arrayList.add(afm2);
                afm2 = new afu();
                afm2.setType(SFAttributeTypes.aan(n, 1));
                arrayList.add(afm2);
                break;
            }
            case 4: {
                afm2 = new afw();
                afm2.setType(n);
                arrayList.add(afm2);
                break;
            }
            case 5: {
                nhv.aav(4, this.getClass().getName(), "createAttribute() : AttributeType [" + SFAttributeTypes.ady(n2) + "] not supported!");
                break;
            }
            case 7: {
                afm2 = new agi();
                afm2.setType(n);
                arrayList.add(afm2);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createAttribute() : No attrib for U !");
            }
        }
        return arrayList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n;
        if (actionEvent.getActionCommand().equals("Update Table")) {
            ((pec)this.bzre.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Properties")) {
            int n2 = this.bzre.getSelectedRow();
            if (n2 != -1) {
                this.edk(n2);
            }
        } else if (actionEvent.getActionCommand().equals("Add Attribute")) {
            this.txr();
        } else if (actionEvent.getActionCommand().equals("Remove Attribute") && (n = this.bzre.getSelectedRow()) != -1) {
            this.acy(n);
        }
    }

    private void edk(int n) {
        afm afm2 = ((pec)this.bzre.getModel()).edh(n);
        if (afm2 != null && this.bztz != null) {
            if (afm2 instanceof afu) {
                int n2 = afm2.getType();
                int n3 = 0;
                if (SFAttributeTypes.aec(n2) && n2 != (n3 = SFAttributeTypes.aan(n2, 0))) {
                    nhv.aav(0, this.getClass().getName(), "actionPerformed() : Plain Attrib type was different. Using Plain Attrib!");
                    afm2 = this.bztz.gvx().acx(n3);
                }
            }
            pdt pdt2 = new pdt(afm2, this.bztz);
            this.bwdk.tdt().add(pdt2);
            pdt2.setVisible(true);
        }
    }
}

