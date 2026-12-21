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
import spenefett.util.SFColor;

public class kea
extends dqj
implements cfj,
ActionListener {
    private frh fx = null;
    private final Dimension dP = new Dimension(850, 800);
    private final JPanel klc = new JPanel(new BorderLayout());
    private hqk kld = null;
    private final JScrollPane kle = new JScrollPane();
    private JTree epq;
    private final JPanel cHz = new JPanel(new FlowLayout());
    private final JButton alM = new JButton("Save");
    private final JButton klf = new JButton("Trigger export");
    private final JButton klg = new JButton("Get Resource Tree");
    private final JCheckBox klh = new JCheckBox("Auto Save", false);
    private final JPanel kli = new JPanel(new GridLayout(1, 1));
    private final Vector klj = new Vector();
    private final Vector klk = new Vector();
    private JTable kll;
    private jy klm;
    private final JPanel kln = new JPanel(new BorderLayout());
    private final JTaskPane klo = new JTaskPane();
    private final JTaskPaneGroup klp = new JTaskPaneGroup();
    private final JScrollPane klq = new JScrollPane();
    private JTable klr = null;
    private DefaultTableModel kls = null;
    private final Vector klt = new Vector();
    private final Vector klu = new Vector();
    private final JPanel aky = new JPanel(new GridLayout(1, 4));
    private final JButton akz = new JButton("   Add   ");
    private final JButton akA = new JButton("  Remove ");
    private final JButton klv = new JButton("  Change ");
    private final JPanel klw = new JPanel(new BorderLayout());
    private final JLabel klx = new JLabel("Type");
    private final String[] Types = new String[]{"None", "Enchantment Template", "Use Ability"};
    private final JComboBox kly = new JComboBox<String>(this.Types);
    private final JPanel klz = new JPanel(new GridLayout(4, 1));
    private final JPanel klA = new JPanel(new BorderLayout());
    private final JLabel klB = new JLabel("Name");
    private final JComboBox klC = new JComboBox<Object>(new Object[0]);
    private final JPanel klD = new JPanel(new GridLayout());
    private final JCheckBox klE = new JCheckBox("Removable", false);
    private final JPanel klF = new JPanel(new BorderLayout());
    private final JLabel klG = new JLabel("Function Name");
    private JComboBox klH = null;
    private final Vector klI = new Vector();
    private final JPanel klJ = new JPanel(new BorderLayout());
    private final JLabel klK = new JLabel("Strength");
    private JComboBox klL = null;
    private final Vector klM = new Vector();
    private final JPanel klN = new JPanel(new GridLayout(1, 1));
    private final JScrollPane klO = new JScrollPane();
    private final JTaskPane klP = new JTaskPane();
    private final JTaskPaneGroup klQ = new JTaskPaneGroup();
    private final JPanel klR = new JPanel(new GridLayout(6, 1));
    private final JPanel fkv = new JPanel(new BorderLayout());
    private final JLabel fkw = new JLabel("Name ");
    private final JTextField eCK = new JTextField();
    private final JButton klS = new JButton("Add");
    private final JPanel klT = new JPanel(new BorderLayout());
    private final JLabel klU = new JLabel("Type ");
    private final JTextField eCL = new JTextField();
    private final JPanel klV = new JPanel(new BorderLayout());
    private final JLabel klW = new JLabel("Mesh ");
    private final JTextField klX = new JTextField();
    private final JButton klY = new JButton("...");
    private final JPanel klZ = new JPanel(new BorderLayout());
    private final JLabel kma = new JLabel("Shader ");
    private final JTextField kmb = new JTextField();
    private final JButton kmc = new JButton("...");
    private final JPanel kmd = new JPanel(new BorderLayout());
    private final JLabel kme = new JLabel("Size ");
    private final JSlider kmf = new JSlider();
    private final JFormattedTextField kmg = new JFormattedTextField(new DecimalFormat("#"));
    private final JPanel kmh = new JPanel(new BorderLayout());
    private final JLabel kmi = new JLabel("");
    private final JPanel bvr = new JPanel(new GridLayout(1, 4, 2, 1));
    private final JPanel kmj = new JPanel(new BorderLayout());
    private final JLabel kmk = new JLabel(" R ");
    private final JTextField kml = new JTextField();
    private final JPanel kmm = new JPanel(new BorderLayout());
    private final JLabel kmn = new JLabel(" G ");
    private final JTextField kmo = new JTextField();
    private final JPanel kmp = new JPanel(new BorderLayout());
    private final JLabel kmq = new JLabel(" B ");
    private final JTextField kmr = new JTextField();
    private final JButton cpi = new JButton("...");
    private lza kms;
    private final JPanel kmt = new JPanel(new GridLayout(1, 1));
    private final JScrollPane kmu = new JScrollPane();
    private final JTextArea kmv = new JTextArea();
    private gcu kmw;
    private jtz kmx;
    private final hdl hqc;

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public kea() {
        super(false);
        this.setClosable(true);
        this.setTitle("Item Creator");
        this.hqc = new hdl(true);
        this.bX();
        this.setPreferredSize(this.dP);
        this.pack();
    }

    private void bX() {
        this.ezQ.setLayout(new GridLayout(2, 2));
        this.bXu();
        this.bXy();
        this.kld = new hqk(2, this);
        this.ezQ.add(this.bXB());
        this.ezQ.add(this.kli);
        this.kli.add(this.bXD());
        this.ezQ.add(this.klN);
        this.ezQ.add(this.kln);
    }

    private void bXu() {
        Dimension dimension = new Dimension(50, 25);
        this.klQ.setTitle("General Attributes");
        this.klP.add(this.klQ);
        this.klO.getViewport().add((Component)this.klP);
        this.klN.add(this.klO);
        this.klN.setOpaque(false);
        this.klQ.setLayout((LayoutManager)new GridLayout(1, 2));
        this.fkv.setBorder(BorderFactory.createTitledBorder(""));
        this.fkv.setOpaque(false);
        this.fkv.add((Component)this.fkw, "West");
        this.fkw.setOpaque(false);
        this.fkw.setPreferredSize(dimension);
        this.fkv.add((Component)this.eCK, "Center");
        this.fkv.add((Component)this.klS, "East");
        this.klS.addActionListener(new kxo(this));
        this.klT.setBorder(BorderFactory.createTitledBorder(""));
        this.klT.setOpaque(false);
        this.klT.add((Component)this.klU, "West");
        this.klU.setOpaque(false);
        this.klU.setPreferredSize(dimension);
        this.klT.add((Component)this.eCL, "Center");
        this.klV.setBorder(BorderFactory.createTitledBorder(""));
        this.klV.setOpaque(false);
        this.klV.add((Component)this.klW, "West");
        this.klW.setOpaque(false);
        this.klW.setPreferredSize(dimension);
        this.klV.add((Component)this.klX, "Center");
        this.klV.add((Component)this.klY, "East");
        this.klY.addActionListener(new kxq(this));
        this.klZ.setBorder(BorderFactory.createTitledBorder(""));
        this.klZ.setOpaque(false);
        this.klZ.add((Component)this.kma, "West");
        this.kma.setOpaque(false);
        this.kma.setPreferredSize(dimension);
        this.klZ.add((Component)this.kmb, "Center");
        this.klZ.add((Component)this.kmc, "East");
        this.kmc.addActionListener(new kxr(this));
        this.kmd.setBorder(BorderFactory.createTitledBorder(""));
        this.kmd.setOpaque(false);
        this.kmd.add((Component)this.kme, "West");
        this.kme.setOpaque(false);
        this.kme.setPreferredSize(dimension);
        this.kmd.add((Component)this.kmf, "Center");
        this.kmf.setMinimum(10);
        this.kmf.setMaximum(200);
        this.kmf.setValue(10);
        this.kmf.setOpaque(false);
        this.kmf.addChangeListener(new kxt(this));
        this.kmd.add((Component)this.kmg, "East");
        this.kmg.setPreferredSize(new Dimension(35, 25));
        this.kmg.setText("10");
        this.kmg.addFocusListener(new kxv(this));
        this.kmh.setBorder(BorderFactory.createTitledBorder(""));
        this.kmh.add((Component)this.kmi, "West");
        this.kmh.add((Component)this.bvr, "Center");
        this.kmh.setOpaque(false);
        this.kmj.add((Component)this.kmk, "West");
        this.kmj.add((Component)this.kml, "Center");
        this.kmj.setOpaque(false);
        this.kmp.add((Component)this.kmq, "West");
        this.kmp.add((Component)this.kmr, "Center");
        this.kmp.setOpaque(false);
        this.kmm.add((Component)this.kmn, "West");
        this.kmm.add((Component)this.kmo, "Center");
        this.kmm.setOpaque(false);
        this.bvr.add(this.kmj);
        this.bvr.add(this.kmm);
        this.bvr.add(this.kmp);
        this.bvr.add(this.cpi);
        SFColor sFColor = null;
        Color color = null;
        sFColor = new SFColor(1.0f, 1.0f, 1.0f);
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.kms = new lza(color, "Choose Mesh color/tint");
        this.kms.getColorSelectionModel().addChangeListener(new kxw(this));
        this.cpi.addActionListener(new kxx(this));
        this.bvr.setOpaque(false);
        this.klQ.add((Component)this.klR);
        this.klR.setOpaque(false);
        this.klR.add(this.fkv);
        this.klR.add(this.klT);
        this.klR.add(this.klV);
        this.klR.add(this.klZ);
        this.klR.add(this.kmd);
        this.klR.add(this.kmh);
        this.klQ.add((Component)this.kmt);
        this.kmt.setBorder(BorderFactory.createTitledBorder("Description"));
        this.kmt.setOpaque(false);
        this.kmt.add(this.kmu);
        this.kmu.getViewport().add(this.kmv);
        this.kmv.setWrapStyleWord(true);
        this.kmv.setFont(new Font("Arial", 1, 12));
        this.kmv.setLineWrap(true);
        this.kmv.setEditable(false);
    }

    protected void bXv() {
        if (this.kmw != null) {
            dsy dsy2 = this.kmw.aup().js(1328);
            if (dsy2 == null) {
                eme eme2 = new eme();
                eme2.setType(1328);
                eme2.ib(this.eCK.getText());
                this.kmw.aup().d(eme2);
            } else {
                dsy2.setValue(this.eCK.getText());
            }
            this.bXG();
            ((px)this.kll.getModel()).fireTableDataChanged();
        }
    }

    private void f(Color color) {
        float f2 = (float)color.getRed() / 255.0f;
        float f3 = (float)color.getGreen() / 255.0f;
        float f4 = (float)color.getBlue() / 255.0f;
        this.kml.setText(String.valueOf(f2));
        this.kmo.setText(String.valueOf(f3));
        this.kmr.setText(String.valueOf(f4));
        this.cpi.setOpaque(false);
        this.cpi.setBackground(new Color(f2, f3, f4));
    }

    private void GH(int n2) {
        switch (n2) {
            case 0: {
                this.klD.setVisible(false);
                this.klA.setVisible(false);
                this.klJ.setVisible(false);
                this.klF.setVisible(false);
                break;
            }
            case 1: {
                this.klD.setVisible(true);
                this.klA.setVisible(true);
                this.klJ.setVisible(true);
                this.klF.setVisible(false);
                break;
            }
            case 2: {
                this.klD.setVisible(false);
                this.klA.setVisible(false);
                this.klJ.setVisible(false);
                this.klF.setVisible(true);
                break;
            }
            default: {
                dkh.c(5, "SFItemCreator", "ExtraAbilitiesAttribsSetVisibled() Unknown Template Type [" + n2 + "]");
            }
        }
    }

    private void bXw() {
        jtz jtz2 = this.a(new fez("xml", "Mesh Files (*.xml)"), hip.igT + "xml/");
        if (jtz2 != null) {
            String string = jtz2.getAbsolutePath();
            String string2 = string.substring(0, hip.igT.length());
            dkh.c(0, this.getClass().getName(), "fileInfoMeshFilenameButtonPressed() : MeshDir = " + string2);
            if (string2.equalsIgnoreCase(hip.igT)) {
                string = string.substring(string2.length() + "xml/".length());
                if (this.kmw != null && string != null && string.length() > 0) {
                    dkh.c(0, this.getClass().getName(), "fileInfoMeshFilenameButtonPressed() : Meshfile = ->" + string);
                    string = string.replace(File.separator, "//");
                    string = string.toLowerCase();
                    this.klX.setText(string);
                    cex cex2 = (cex)hsj.bvJ().pi(this.kmw.br());
                    cex2.o(string);
                    this.R(this.kmw.br(), string);
                }
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot choose a file outside of the Install directory!", "Error", 0);
            }
        }
    }

    private void R(int n2, String string) {
        dkh.c(0, this.getClass().getSimpleName(), "updateMeshFilenameInDatabase() : ResourceType = " + n2 + ", MeshFilename= " + string);
        lav lav2 = new lav();
        if (lav2.cjN()) {
            lav2.T(n2, string);
        } else {
            JOptionPane.showInternalMessageDialog(this, "Failed To Connect To Database");
        }
    }

    private void bXx() {
        jtz jtz2 = this.a(new fez("xml", "shader Files (*.xml)"), hip.igT + "xml/shader/");
        if (jtz2 != null) {
            this.kmb.setText(jtz2.getName());
        }
    }

    private void bXy() {
        this.kln.setOpaque(false);
        JScrollPane jScrollPane = new JScrollPane();
        jScrollPane.getViewport().add((Component)this.klo);
        this.kln.add((Component)jScrollPane, "Center");
        this.klo.add(this.klp);
        this.klp.setTitle("Extra Abilities");
        this.klp.setLayout((LayoutManager)new BorderLayout());
        this.klp.add((Component)this.klq, (Object)"Center");
        this.klq.setOpaque(false);
        this.klq.setBorder(BorderFactory.createTitledBorder("Extra Abilities"));
        this.klt.add("Type Class");
        this.klt.add("Type Name");
        this.kls = new kxy(this, this.klu, this.klt);
        this.klr = new JTable(this.kls);
        this.klq.getViewport().add(this.klr);
        this.klq.setPreferredSize(new Dimension(500, 150));
        this.klp.add((Component)this.aky, (Object)"South");
        this.aky.setOpaque(false);
        this.aky.setBorder(BorderFactory.createTitledBorder("Action"));
        this.aky.add(this.akz);
        this.akz.addActionListener(new kwx(this));
        this.aky.add(this.klv);
        this.klv.addActionListener(new jqy(this));
        this.aky.add(this.akA);
        this.aky.add(this.klw);
        this.klw.setOpaque(false);
        this.klw.add((Component)this.klx, "West");
        this.klw.add((Component)this.kly, "Center");
        this.kly.addActionListener(new jrb(this));
        Dimension dimension = new Dimension(80, 30);
        this.klp.add((Component)this.klz, (Object)"East");
        this.klz.setOpaque(false);
        this.klz.setPreferredSize(new Dimension(200, 150));
        this.klA.setBorder(BorderFactory.createTitledBorder(""));
        this.klA.setVisible(false);
        this.klA.setOpaque(false);
        this.klA.add((Component)this.klB, "West");
        this.klB.setPreferredSize(dimension);
        this.klA.add((Component)this.klC, "Center");
        this.klz.add(this.klA);
        this.klz.add(this.klJ);
        this.klJ.setVisible(false);
        this.klJ.setOpaque(false);
        this.klJ.setBorder(BorderFactory.createTitledBorder(""));
        this.klJ.add((Component)this.klK, "West");
        this.klK.setPreferredSize(dimension);
        this.klK.setOpaque(false);
        for (int i2 = 10; i2 <= 100; i2 += 10) {
            this.klM.add(String.valueOf(i2));
        }
        this.klL = new JComboBox(this.klM);
        this.klJ.add((Component)this.klL, "Center");
        this.klz.add(this.klD);
        this.klD.setVisible(false);
        this.klD.setBorder(BorderFactory.createTitledBorder(""));
        this.klD.setOpaque(false);
        this.klD.add(this.klE);
        this.klE.setOpaque(false);
        this.klE.setHorizontalTextPosition(2);
        this.klz.add(this.klF);
        this.klF.setVisible(false);
        this.klF.setOpaque(false);
        this.klF.setBorder(BorderFactory.createTitledBorder(""));
        this.klF.add((Component)this.klG, "West");
        this.klG.setPreferredSize(dimension);
        this.klG.setOpaque(false);
        this.klI.add("N/A");
        String[] stringArray = lmr.cnB();
        for (int i3 = 0; i3 < stringArray.length; ++i3) {
            this.klI.add(stringArray[i3]);
        }
        this.klH = new JComboBox(this.klI);
        this.klF.add((Component)this.klH, "Center");
    }

    private void bXz() {
    }

    private void bXA() {
    }

    private JPanel bXB() {
        this.epq = this.kld.buf();
        this.kle.getViewport().add(this.epq);
        this.klc.add((Component)this.kle, "Center");
        this.klc.setBorder(BorderFactory.createTitledBorder("Items"));
        this.klc.add((Component)this.cHz, "South");
        this.cHz.add(this.alM);
        this.alM.addActionListener(new jre(this));
        this.klf.setToolTipText("Triggers an export of the Resource Tree to a server location. Use Get ResourceTree when the browser page has finished loading.");
        this.cHz.add(this.klf);
        this.klf.addActionListener(new jrg(this));
        this.klg.setToolTipText("Copies the Resource Tree from the server to your local machine, and reloads the tree.");
        this.cHz.add(this.klg);
        this.klg.addActionListener(new jrh(this));
        this.cHz.add(this.klh);
        return this.klc;
    }

    private void bXC() {
        try {
            jtz jtz2 = new jtz(act.agR);
            String string = hip.igT + "xml-files/gamelogicinfo/" + "resourcetree.xml";
            jtz jtz3 = new jtz(string.toLowerCase());
            kqo.c(jtz3, jtz2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.bXF();
        this.kld.Gw();
    }

    public void aCy() {
        this.eCK.setText("");
        this.eCL.setText("");
        this.klX.setText("");
        this.kmb.setText("");
        this.kml.setText("1.0");
        this.kmo.setText("1.0");
        this.kmr.setText("1.0");
        this.kmv.setText("");
        this.klu.clear();
        this.kls.fireTableDataChanged();
        this.klE.setSelected(false);
        this.klH.setSelectedIndex(0);
        this.klk.clear();
        this.kll.revalidate();
    }

    private JPanel bXD() {
        Object object;
        this.klm = new jy(this);
        this.klj.add("Name");
        this.klj.add("Value");
        this.klj.add("Type");
        this.klj.add("DataType");
        this.klj.add("DataTypeName");
        if (this.kmw != null) {
            object = this.kmw.aup().getAttributeMap().values().iterator();
            while (object.hasNext()) {
                this.klk.add(object.next());
            }
        }
        object = new px(this.klk, this.klj);
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder("Attributes"));
        this.kll = new JTable((TableModel)object);
        this.kll.addMouseListener(new fkg(this));
        this.kll.addKeyListener(new jrj(this));
        JTableHeader jTableHeader = this.kll.getTableHeader();
        this.kll.setShowVerticalLines(true);
        this.kll.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.kll.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        tableColumnModel.getColumn(1).setCellEditor(new chd(this, new JTextField()));
        JScrollPane jScrollPane = new JScrollPane(this.kll);
        jScrollPane.addMouseListener(new fkg(this));
        jPanel.add(jScrollPane);
        return jPanel;
    }

    private jtz a(fez fez2, String string) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return null;
        }
        jtz jtz2 = null;
        if (n2 == 0) {
            jtz2 = krn2.lR();
        }
        return jtz2;
    }

    public void ab(jtz jtz2) {
        String string;
        int n2;
        if (this.kmw != null && this.klh.isSelected()) {
            this.bXE();
        }
        if (jtz2 != null && jtz2.exists() && (n2 = (string = jtz2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n2);
            dkh.c(0, this.getClass().getName(), "loadResourceFile() : SourceNoExtension = " + string);
            int n3 = hsj.bvJ().getType(string);
            dkh.c(0, this.getClass().getName(), "loadResourceFile() : ResourceType returned =" + n3);
            if (n3 > 0) {
                this.kmw = this.hqc.E(n3, true);
                this.kmx = jtz2;
                dkh.c(0, this.getClass().getName(), "loadResourceFile() : The Resource is =" + this.kmw);
                if (this.kmw != null) {
                    dsy dsy2;
                    this.klX.setText(this.kmw.baX().getFileName());
                    this.eCL.setText(hsj.bvJ().pi(this.kmw.br()).getName());
                    cex cex2 = (cex)hsj.bvJ().pi(this.kmw.br());
                    if (cex2 != null) {
                        this.kmv.setText(cex2.getDescription());
                    }
                    if ((dsy2 = this.kmw.aup().js(1328)) != null) {
                        this.klS.setEnabled(true);
                        this.klS.setText("Change");
                        this.eCK.setEnabled(true);
                        this.eCK.setText(((eme)dsy2).getStringValue());
                    } else {
                        this.eCK.setText("");
                        this.klS.setEnabled(true);
                        this.klS.setText("Add");
                        this.eCK.setEnabled(true);
                        List list = this.GI(1328);
                        if (!list.isEmpty()) {
                            for (dsy dsy3 : list) {
                                this.kmw.aup().d(dsy3);
                            }
                        }
                        if (!(list = this.GI(1104)).isEmpty()) {
                            for (dsy dsy3 : list) {
                                this.kmw.aup().d(dsy3);
                            }
                        }
                        this.bXG();
                    }
                    this.bXG();
                }
            } else {
                dkh.c(5, this.getClass().getName(), "loadResourceFile() : ResourceType returned was less than 0 !");
            }
        }
    }

    private void bXE() {
        if (this.kmw != null && this.kmx != null) {
            Object object;
            eme eme2;
            String string = this.eCK.getText();
            if (string == null) {
                string = "";
            }
            if ((eme2 = (eme)this.kmw.aup().js(1328)) != null) {
                eme2.ib(string);
            } else {
                object = new eme();
                ((eme)object).ib(this.eCK.getText());
                ((dsy)object).setType(1328);
                this.kmw.aup().d((dsy)object);
            }
            object = new bpk();
            String string2 = this.kmx.getName();
            int n2 = string2.lastIndexOf(".");
            if (n2 != -1) {
                string2 = string2.substring(0, n2);
                ((bpk)object).a(this.kmw, "xml-files/server/resource/", string2);
            }
            dkh.c(0, this.getClass().getName(), "saveResourceFile() : Saved Resource: " + string2);
        }
    }

    private void bXF() {
        gwt gwt2 = new gwt();
        dux dux2 = hsj.bvJ();
        gwt2.a("xml-files/gamelogicinfo/resourcetree.xml", dux2);
        this.epq.invalidate();
    }

    @Override
    public void a(krn krn2, jtz jtz2) {
    }

    private void bXG() {
        this.klk.clear();
        if (this.kmw != null) {
            Iterator iterator = this.kmw.aup().getAttributeMap().values().iterator();
            dkh.c(0, this.getClass().getName(), "setupAttributesTable() : Adding Data. Itercontains = " + iterator);
            while (iterator.hasNext()) {
                this.klk.add(iterator.next());
            }
        }
        ((px)this.kll.getModel()).c(0, true);
        this.kll.revalidate();
    }

    private void vY() {
        if (this.kmw != null) {
            int n2;
            List list;
            dkh.c(0, this.getClass().getName(), "addAttribute() : Adding attribute");
            Map map2 = nc.jX();
            Collection collection = map2.values();
            emx[] emxArray = collection.toArray(new emx[collection.size()]);
            ArrayList arrayList = kvs.cgy();
            for (int i2 = 0; i2 < emxArray.length; ++i2) {
                if (!nc.aZ(emxArray[i2].Type)) continue;
                arrayList.add(emxArray[i2].Name);
            }
            Collections.sort(arrayList);
            Object[] objectArray = arrayList.toArray(new String[arrayList.size()]);
            String string = (String)JOptionPane.showInternalInputDialog(this, "Select AttribType", "Add Attribute", 3, null, objectArray, objectArray[0]);
            if (string != null && !(list = this.GI(n2 = nc.ai(string))).isEmpty()) {
                for (dsy dsy2 : list) {
                    this.kmw.aup().d(dsy2);
                }
                this.bXG();
            }
        } else {
            dkh.c(4, this.getClass().getName(), "addAttribute() : Active resource is null. Nothing done.");
        }
        ((px)this.kll.getModel()).fireTableDataChanged();
        this.kll.revalidate();
    }

    private void removeAttribute(int n2) {
        dkh.c(0, this.getClass().getName(), "removeAttribute() : Removing attribute");
        if (this.kmw != null && n2 != -1) {
            dsy dsy2 = ((px)this.kll.getModel()).bK(n2);
            if (dsy2 != null) {
                this.kmw.aup().removeAttribute(dsy2.getType());
                this.bXG();
            }
            ((px)this.kll.getModel()).fireTableDataChanged();
            this.kll.revalidate();
        }
    }

    private List GI(int n2) {
        ArrayList arrayList = kvs.cgy();
        dsy dsy2 = null;
        int n3 = nc.bf(n2);
        boolean bl2 = nc.bl(n2);
        switch (n3) {
            case 0: {
                dsy2 = new exf();
                dsy2.setType(n2);
                arrayList.add(dsy2);
                break;
            }
            case 2: {
                if (!bl2) {
                    dsy2 = new efr();
                    dsy2.setType(n2);
                    arrayList.add(dsy2);
                    break;
                }
                dsy2 = new bka();
                dsy2.setType(n2);
                arrayList.add(dsy2);
                dsy2 = new efr();
                dsy2.setType(nc.k(n2, 4));
                arrayList.add(dsy2);
                dsy2 = new bka();
                dsy2.setType(nc.k(n2, 2));
                arrayList.add(dsy2);
                dsy2 = new efr();
                dsy2.setType(nc.k(n2, 1));
                arrayList.add(dsy2);
                break;
            }
            case 4: {
                dsy2 = new jeh();
                dsy2.setType(n2);
                arrayList.add(dsy2);
                break;
            }
            case 5: {
                dkh.c(4, this.getClass().getName(), "createAttribute() : AttributeType [" + nc.bh(n3) + "] not supported!");
                break;
            }
            case 7: {
                dsy2 = new eme();
                dsy2.setType(n2);
                arrayList.add(dsy2);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "createAttribute() : No attrib for U !");
            }
        }
        return arrayList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2;
        if (actionEvent.getActionCommand().equals("Update Table")) {
            ((px)this.kll.getModel()).fireTableDataChanged();
        } else if (actionEvent.getActionCommand().equals("Properties")) {
            int n3 = this.kll.getSelectedRow();
            if (n3 != -1) {
                this.GJ(n3);
            }
        } else if (actionEvent.getActionCommand().equals("Add Attribute")) {
            this.vY();
        } else if (actionEvent.getActionCommand().equals("Remove Attribute") && (n2 = this.kll.getSelectedRow()) != -1) {
            this.removeAttribute(n2);
        }
    }

    private void GJ(int n2) {
        dsy dsy2 = ((px)this.kll.getModel()).bK(n2);
        if (dsy2 != null && this.kmw != null) {
            if (dsy2 instanceof efr) {
                int n3 = dsy2.getType();
                int n4 = 0;
                if (nc.bl(n3) && n3 != (n4 = nc.k(n3, 0))) {
                    dkh.c(0, this.getClass().getName(), "actionPerformed() : Plain Attrib type was different. Using Plain Attrib!");
                    dsy2 = this.kmw.aup().js(n4);
                }
            }
            gdp gdp2 = new gdp(dsy2, this.kmw);
            this.fx.aVC().add(gdp2);
            gdp2.setVisible(true);
        }
    }

    static /* synthetic */ void a(kea kea2) {
        kea2.bXw();
    }

    static /* synthetic */ void b(kea kea2) {
        kea2.bXx();
    }

    static /* synthetic */ JSlider c(kea kea2) {
        return kea2.kmf;
    }

    static /* synthetic */ JFormattedTextField d(kea kea2) {
        return kea2.kmg;
    }

    static /* synthetic */ lza e(kea kea2) {
        return kea2.kms;
    }

    static /* synthetic */ void a(kea kea2, Color color) {
        kea2.f(color);
    }

    static /* synthetic */ void f(kea kea2) {
        kea2.bXz();
    }

    static /* synthetic */ void g(kea kea2) {
        kea2.bXA();
    }

    static /* synthetic */ JComboBox h(kea kea2) {
        return kea2.kly;
    }

    static /* synthetic */ void a(kea kea2, int n2) {
        kea2.GH(n2);
    }

    static /* synthetic */ void i(kea kea2) {
        kea2.bXE();
    }

    static /* synthetic */ hqk j(kea kea2) {
        return kea2.kld;
    }

    static /* synthetic */ void k(kea kea2) {
        kea2.bXC();
    }

    static /* synthetic */ JTable l(kea kea2) {
        return kea2.kll;
    }

    static /* synthetic */ gcu m(kea kea2) {
        return kea2.kmw;
    }

    static /* synthetic */ JTextField n(kea kea2) {
        return kea2.eCK;
    }

    static /* synthetic */ jy o(kea kea2) {
        return kea2.klm;
    }
}

