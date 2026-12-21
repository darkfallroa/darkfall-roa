// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Point;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class jyb
extends dqj {
    frh fx = null;
    ikq jUm = null;
    ResultSet jUn = null;
    JTextField bmC = null;
    JTextField jUo = null;
    Point jUp = null;
    HashSet jUq = new HashSet();
    Connection jUr = null;
    Map jUs = new HashMap();
    JCheckBox jUt = null;
    JCheckBox jUu = null;
    JCheckBox jUv = null;
    JCheckBox jUw = null;
    JCheckBox jUx = null;
    JCheckBox jUy = null;
    JCheckBox jUz = null;
    Map jUA = new HashMap();
    static Vector jUB = null;
    JTextField jUC = null;
    JTextField jUD = null;
    Vector jUE = new Vector();
    eal jUF = null;
    JList jUG = null;
    JTable jUH = null;
    Vector jUI = new Vector();
    public static Image jUJ = null;
    igk jUK = null;
    private JMenuBar lLn = null;
    private JMenu lLo = null;
    private JMenuItem lLp = null;
    private JMenuItem lLq = null;
    private JMenuItem lLr = null;
    private mcm lLs = null;
    public static final int jUL = 1;
    public static final int jUM = 2;
    public static final int jUN = 4;
    public static final int jUO = 8;
    public static final int jUP = 16;
    public static final int jUQ = 32;
    public static final int jUR = 64;
    public static final int jUS = 128;
    public static final int jUT = 256;
    public static final int jUU = 512;
    public static final int jUV = 1024;
    public static final int jUW = 2048;
    public static final int jUX = 4096;
    public static final int jUY = 8192;
    public static final int jUZ = 16384;
    public static final int jVa = 32768;
    public static final int jVb = 65536;
    Map jVc = new HashMap();
    int jVd = 2;
    private final jq tz = new jq();
    private static final String tv = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
    static SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    static float Scale = 1.0f;

    public jyb(frh frh2, igk igk2, int n2) {
        super(false);
        this.jVd = n2 | 0x8000;
        this.jUK = igk2;
        this.l(frh2);
    }

    public jyb(frh frh2) {
        super(false);
        this.l(frh2);
    }

    public void l(frh frh2) {
        this.fx = frh2;
        this.setPreferredSize(new Dimension(900, 900));
        this.setSize(new Dimension(900, 900));
        this.setMinimumSize(new Dimension(900, 900));
        this.aWF();
        this.setTitle("Interactive Map");
        this.setClosable(true);
        try {
            this.jUA.put(2, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.jUA.put(4, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.jUA.put(64, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/ruby.gif")));
            this.jUA.put(128, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.jUA.put(256, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/lightning.gif")));
            this.jUA.put(512, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/chart_pie.gif")));
            this.jUA.put(1024, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/ai/mothership.png")));
            this.jUA.put(2048, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/palette.gif")));
            this.jUA.put(4096, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/bomb.gif")));
            this.jUA.put(32768, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/user_edit.gif")));
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.addInternalFrameListener(new jyp(this));
        this.setLayer(JLayeredPane.MODAL_LAYER);
    }

    public void bVN() {
        this.jVc.remove(32768);
        this.repaint();
    }

    private Vector Ga(int n2) {
        if (!this.jVc.containsKey(n2)) {
            Vector vector = this.Gb(n2);
            this.jVc.put(n2, vector);
            return vector;
        }
        return (Vector)this.jVc.get(n2);
    }

    private Vector Gb(int n2) {
        Vector<Object> vector;
        block20: {
            block30: {
                Object object;
                Object object2;
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                block25: {
                                    block24: {
                                        block23: {
                                            block22: {
                                                block21: {
                                                    block19: {
                                                        vector = new Vector<Object>();
                                                        if (n2 != 16 && n2 != 32) break block19;
                                                        jkb jkb2 = new jkb();
                                                        Map map2 = jkb2.bRS();
                                                        for (List list : map2.values()) {
                                                            for (alr alr2 : list) {
                                                                if (alr2.zn() >= 100.0f ? n2 == 16 : n2 == 32) continue;
                                                                czz czz2 = new czz(this);
                                                                czz2.eiZ = alr2.zl();
                                                                czz2.eiY = alr2.pe();
                                                                czz2.Radius = alr2.zn();
                                                                czz2.DisplayName = alr2.pe() + "(" + czz2.Radius + ")";
                                                                vector.add(czz2);
                                                            }
                                                        }
                                                        break block20;
                                                    }
                                                    if (n2 != 2 && n2 != 4) break block21;
                                                    for (List list : krb.kHU.values()) {
                                                        for (ckm ckm2 : list) {
                                                            dzy dzy2 = (dzy)ckm2;
                                                            if (dzy2.getResourceName().toLowerCase().contains("chaos") ? n2 == 2 : n2 == 4) continue;
                                                            czz czz3 = new czz(this);
                                                            czz3.eiZ = dzy2.getPosition();
                                                            czz3.DisplayName = dzy2.getName();
                                                            czz3.eiY = dzy2.getResourceName();
                                                            vector.add(czz3);
                                                        }
                                                    }
                                                    break block20;
                                                }
                                                if (n2 != 1) break block22;
                                                this.a(vector, this.bmC.getText());
                                                break block20;
                                            }
                                            if (n2 != 64) break block23;
                                            for (List list : krb.kHW.values()) {
                                                for (ckm ckm3 : list) {
                                                    kjx kjx2 = (kjx)ckm3;
                                                    czz czz4 = new czz(this);
                                                    czz4.eiZ = kjx2.Position;
                                                    czz4.DisplayName = kjx2.DisplayName;
                                                    czz4.eiY = kjx2.DisplayName;
                                                    vector.add(czz4);
                                                }
                                            }
                                            break block20;
                                        }
                                        if (n2 != 128) break block24;
                                        this.a(vector, "playerhouse_village");
                                        break block20;
                                    }
                                    if (n2 != 256) break block25;
                                    this.a(vector, "trading_route");
                                    break block20;
                                }
                                if (n2 != 512) break block26;
                                this.a(vector, "sea_fortress_new_la");
                                break block20;
                            }
                            if (n2 != 1024) break block27;
                            SFQuestTarget sFQuestTarget = hsj.bwR();
                            TreeMap treeMap = sFQuestTarget.getChildren();
                            for (SFQuestTarget sFQuestTarget2 : treeMap.values()) {
                                czz czz5 = new czz(this);
                                czz5.DisplayName = sFQuestTarget2.DisplayName;
                                czz5.eiY = sFQuestTarget2.FileName;
                                czz5.eiZ = sFQuestTarget2.Position;
                                vector.add(czz5);
                            }
                            break block20;
                        }
                        if (n2 != 2048) break block28;
                        this.a(vector, "chest");
                        break block20;
                    }
                    if (n2 != 4096) break block29;
                    for (List list : krb.kHT.values()) {
                        for (ckm ckm4 : list) {
                            git git2 = (git)ckm4;
                            czz czz6 = new czz(this);
                            czz6.eiZ = git2.getPosition();
                            this.tz.j(new jtz(tv + git2.bi()));
                            czz6.eiY = this.tz.getVendorName();
                            czz6.DisplayName = this.tz.getVendorName();
                            vector.add(czz6);
                        }
                    }
                    break block20;
                }
                if (n2 != 8192) break block30;
                if (jUB == null) {
                    object2 = new auy();
                    jUB = new Vector();
                    for (Object object3 : krb.kHS.values()) {
                        Object object4 = object3.iterator();
                        while (object4.hasNext()) {
                            ckm ckm5 = (ckm)object4.next();
                            object = (dhi)ckm5;
                            eal eal2 = ((auy)object2).cN(((dhi)object).bi());
                            eal2.setPosition(((dhi)object).getPosition());
                            jUB.add(eal2);
                            eal2.setObjectDescriptionFilename(((dhi)object).bi());
                        }
                    }
                }
                object2 = this.jUC.getText().toLowerCase();
                String string = this.jUD.getText().toLowerCase();
                for (Object object4 : jUB) {
                    boolean bl2 = false;
                    for (String string2 : ((eal)object4).ayG().keySet()) {
                        if (string.length() > 0) {
                            int n3 = hsj.bvJ().getType(string2);
                            if (n3 != -1) {
                                csg csg2 = (csg)hsj.bwv().get(n3);
                                jys jys2 = new jys(this, string);
                                this.a(csg2, jys2);
                                if (!jys2.jOE) continue;
                                bl2 = true;
                                break;
                            }
                            dkh.c(5, this.getClass().getName(), "loadObjects() : failed to find monster " + string2 + " in the resource tree.");
                            continue;
                        }
                        if (!string2.contains((CharSequence)object2) && ((String)object2).length() != 0) continue;
                        bl2 = true;
                        break;
                    }
                    if (!bl2) continue;
                    object = new czz(this);
                    ((czz)object).eiZ = ((eal)object4).getPosition();
                    ((czz)object).DisplayName = "";
                    Iterator iterator = ((eal)object4).ayG().keySet().iterator();
                    if (iterator.hasNext()) {
                        String string3 = (String)iterator.next();
                        ((czz)object).DisplayName = ((czz)object).DisplayName + string3;
                    }
                    ((czz)object).Radius = ((eal)object4).getRadius();
                    ((czz)object).eiY = ((kof)object4).getObjectDescriptionFilename();
                    ((czz)object).eja = new String[((eal)object4).ayG().size()];
                    ((czz)object).ejb = object4;
                    int n4 = 0;
                    for (Map.Entry entry : ((eal)object4).ayG().entrySet()) {
                        ((czz)object).eja[n4++] = (String)entry.getKey() + ":" + entry.getValue() + "%";
                    }
                    vector.add(object);
                }
                break block20;
            }
            if (n2 != 32768 || this.jUK == null) break block20;
            for (int i2 = 0; i2 < this.jUK.bEo(); ++i2) {
                czz czz7 = new czz(this);
                czz7.DisplayName = this.jUK.Ck(i2);
                czz7.eiZ = this.jUK.Cl(i2);
                vector.add(czz7);
            }
        }
        return vector;
    }

    private void a(csg csg2, jrq jrq2) {
        for (int i2 = 0; i2 < 2; ++i2) {
            List list = null;
            boolean bl2 = false;
            if (i2 == 0) {
                list = csg2.dYz;
                bl2 = false;
            } else {
                list = csg2.dYA;
                bl2 = true;
            }
            int n2 = 0;
            for (Object e2 : list) {
                ++n2;
                if (e2 instanceof imr) {
                    jrq2.a((imr)e2, bl2, n2);
                    continue;
                }
                if (e2 instanceof List) {
                    for (Object e3 : (List)e2) {
                        jrq2.a((imr)e3, bl2, n2);
                    }
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "forAllInventoryItems() : Inventory object not valid!!");
            }
        }
    }

    private void bVO() {
        String string = "";
        for (Point point : this.jUq) {
            if (string.length() > 0) {
                string = string + ",";
            }
            string = string + ikq.a(this.jUm, point);
        }
        this.jUo.setText(string);
    }

    private void aWF() {
        JComponent jComponent2;
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.add(new JLabel("Selected Tiles:"));
        this.jUo = new JTextField();
        jPanel2.add(this.jUo);
        this.jUo.setPreferredSize(new Dimension(200, 18));
        this.jUo.setEditable(false);
        JButton jButton = new JButton("Clear");
        jButton.addActionListener(new jyt(this));
        jPanel2.add(jButton);
        JButton jButton2 = new JButton("Load");
        jButton2.addActionListener(new jyu(this));
        jPanel2.add(jButton2);
        jPanel2.add(new JLabel("Prop Filter"));
        this.bmC = new JTextField();
        this.bmC.setPreferredSize(new Dimension(150, 18));
        jPanel2.add(this.bmC);
        jPanel2.setPreferredSize(new Dimension(500, 30));
        JButton jButton3 = new JButton("Filter");
        jPanel2.add(jButton3);
        JButton jButton4 = new JButton("TilesByName");
        jButton4.addActionListener(new jyw(this));
        jPanel2.add(jButton4);
        this.jUv = new JCheckBox("Only Selected");
        jPanel2.add(this.jUv);
        this.jUw = new JCheckBox("Out Of Bounds");
        jPanel2.add(this.jUw);
        jyx jyx2 = new jyx(this);
        jButton3.addActionListener(jyx2);
        this.bmC.addActionListener(jyx2);
        jPanel.add((Component)jPanel2, "North");
        this.jUm = new ikq(this);
        this.jUm.setPreferredSize(new Dimension(700, 700));
        this.jUm.setSize(new Dimension(700, 700));
        this.jUm.setMinimumSize(new Dimension(700, 700));
        jPanel.add((Component)this.jUm, "Center");
        JPanel jPanel3 = new JPanel();
        jPanel3.add(new JLabel("Middle Button To Move , Mouse Wheel to Zoom In/Out, Left button to select tile, Right button to deselect tile , Double Click on an icon to load corresponding tile and teleport there."));
        jPanel.add((Component)jPanel3, "South");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setPreferredSize(new Dimension(250, 350));
        this.jUs.put(new JCheckBox("1.Props"), 1);
        this.jUs.put(new JCheckBox("2.Large Clan Cities"), 32);
        this.jUs.put(new JCheckBox("3.Small Clan Cities<100"), 16);
        JCheckBox jCheckBox = new JCheckBox("4.Bindstones");
        jCheckBox.setSelected(true);
        this.jUs.put(jCheckBox, 2);
        this.jUs.put(new JCheckBox("5.Bindstones Chaos"), 4);
        this.jUs.put(new JCheckBox("6.Portals"), 64);
        this.jUs.put(new JCheckBox("7.Villages"), 128);
        this.jUs.put(new JCheckBox("8.Trade Routes"), 256);
        this.jUs.put(new JCheckBox("9.Sea Fortress"), 512);
        this.jUs.put(new JCheckBox("10.Quest Targets"), 1024);
        this.jUs.put(new JCheckBox("11.Chests"), 2048);
        this.jUs.put(new JCheckBox("12.Vendors"), 4096);
        this.jUs.put(new JCheckBox("13.Monster Spawns"), 8192);
        HashMap hashMap = new HashMap();
        for (Map.Entry object2 : this.jUs.entrySet()) {
            hashMap.put(object2.getValue(), object2.getKey());
        }
        JPanel jPanel5 = new JPanel(new GridLayout(13, 1));
        jPanel5.setPreferredSize(new Dimension(250, 400));
        jPanel5.setSize(new Dimension(250, 400));
        jPanel5.add((Component)hashMap.get(1));
        jPanel5.add((Component)hashMap.get(32));
        jPanel5.add((Component)hashMap.get(16));
        jPanel5.add((Component)hashMap.get(2));
        jPanel5.add((Component)hashMap.get(4));
        jPanel5.add((Component)hashMap.get(64));
        jPanel5.add((Component)hashMap.get(128));
        jPanel5.add((Component)hashMap.get(256));
        jPanel5.add((Component)hashMap.get(512));
        jPanel5.add((Component)hashMap.get(1024));
        jPanel5.add((Component)hashMap.get(2048));
        jPanel5.add((Component)hashMap.get(4096));
        jPanel5.add((Component)hashMap.get(8192));
        jPanel5.setBorder(BorderFactory.createTitledBorder("Object Filters"));
        jPanel4.add((Component)jPanel5, "North");
        for (JComponent jComponent2 : this.jUs.keySet()) {
            ((AbstractButton)jComponent2).addActionListener(new jyy(this));
        }
        jPanel.add((Component)jPanel4, "East");
        JPanel jPanel6 = new JPanel(new GridLayout(2, 1));
        jPanel4.add((Component)jPanel6, "Center");
        jComponent2 = new JPanel(new GridLayout(2, 1));
        JPanel jPanel7 = new JPanel(new GridLayout(3, 2));
        jPanel7.setBorder(BorderFactory.createTitledBorder("Loaded Tiles:"));
        this.jUt = new JCheckBox("World");
        this.jUu = new JCheckBox("Dungeon");
        this.jUt.setSelected(true);
        jPanel7.add(this.jUt);
        jPanel7.add(this.jUu);
        jComponent2.add(jPanel7);
        this.jUx = new JCheckBox("Display Grid");
        this.jUx.setSelected(true);
        this.jUx.addActionListener(new jyz(this));
        this.jUy = new JCheckBox("Display Names");
        this.jUy.setSelected(true);
        this.jUy.addActionListener(new jzb(this));
        this.jUz = new JCheckBox("JustTerrain");
        jPanel7.add(this.jUx);
        jPanel7.add(this.jUy);
        jPanel7.add(this.jUz);
        JPanel jPanel8 = new JPanel();
        jPanel8.setLayout(new BoxLayout(jPanel8, 1));
        jPanel8.setBorder(BorderFactory.createTitledBorder("SpawnPoint Filters"));
        JPanel jPanel9 = new JPanel(new FlowLayout(0));
        JLabel jLabel = new JLabel("Monster:");
        jLabel.setPreferredSize(new Dimension(80, 18));
        jLabel.setSize(new Dimension(80, 18));
        jPanel9.add(jLabel);
        this.jUC = new JTextField();
        this.jUC.setMinimumSize(new Dimension(100, 18));
        this.jUC.setSize(new Dimension(100, 18));
        this.jUC.setPreferredSize(new Dimension(100, 18));
        hmi hmi2 = new hmi(this);
        this.jUC.addActionListener(hmi2);
        hml hml2 = new hml(this);
        this.jUC.addFocusListener(hml2);
        jPanel9.add(this.jUC);
        JPanel jPanel10 = new JPanel(new FlowLayout(0));
        JLabel jLabel2 = new JLabel("Resource:");
        jLabel2.setPreferredSize(new Dimension(80, 18));
        jLabel2.setSize(new Dimension(80, 18));
        jPanel10.add(jLabel2);
        this.jUD = new JTextField();
        this.jUD.setSize(new Dimension(100, 18));
        this.jUD.setPreferredSize(new Dimension(100, 18));
        this.jUD.setMinimumSize(new Dimension(100, 18));
        this.jUD.addActionListener(hmi2);
        this.jUD.addFocusListener(hml2);
        jPanel10.add(this.jUD);
        jPanel8.add(jPanel9);
        jPanel8.add(jPanel10);
        jComponent2.add(jPanel8);
        jPanel6.add(jComponent2);
        JPanel jPanel11 = new JPanel(new GridLayout(2, 1));
        jPanel11.setBorder(BorderFactory.createTitledBorder("SpawnPoint monsters..."));
        this.jUG = new JList(this.jUE);
        this.jUG.setPreferredSize(new Dimension(230, 80));
        this.jUG.setSize(new Dimension(230, 80));
        this.jUG.setMinimumSize(new Dimension(230, 80));
        jPanel11.add(this.jUG);
        this.jUH = new JTable();
        this.jUH.setModel(new hmm(this));
        this.jUH.getColumnModel().getColumn(0).setHeaderValue("#");
        this.jUH.getColumnModel().getColumn(1).setHeaderValue("Resource");
        this.jUH.getColumnModel().getColumn(2).setHeaderValue("Quantity");
        this.jUH.getColumnModel().getColumn(3).setHeaderValue("Probability");
        this.jUH.getColumnModel().getColumn(4).setHeaderValue("Type");
        this.jUH.getColumnModel().getColumn(0).setPreferredWidth(10);
        this.jUH.getColumnModel().getColumn(1).setPreferredWidth(120);
        this.jUH.getColumnModel().getColumn(2).setPreferredWidth(30);
        this.jUH.getColumnModel().getColumn(3).setPreferredWidth(20);
        this.jUH.getColumnModel().getColumn(4).setPreferredWidth(20);
        JScrollPane jScrollPane = new JScrollPane(this.jUH);
        jPanel11.add(jScrollPane);
        jPanel6.add(jPanel11);
        this.jUG.addListSelectionListener(new hmj(this));
        this.ezQ.add(jPanel);
        this.ezQ.setSize(new Dimension(700, 700));
        if (this.jUK != null) {
            for (Map.Entry entry : this.jUs.entrySet()) {
                if (((Integer)entry.getValue() & this.jVd) != 0) {
                    ((JCheckBox)entry.getKey()).setSelected(true);
                    continue;
                }
                ((JCheckBox)entry.getKey()).setEnabled(false);
            }
        }
        this.cwH();
    }

    private void cwH() {
        mcn mcn2 = new mcn(this);
        this.lLn = new JMenuBar();
        this.setJMenuBar(this.lLn);
        this.lLo = new JMenu("Additional Actions");
        this.lLn.add(this.lLo);
        this.lLp = new JMenuItem("Export Law Less Tiles.");
        this.lLq = new JMenuItem("Export Fishing Tiles.");
        this.lLr = new JMenuItem("Export Newbie Tiles.");
        this.lLo.add(this.lLp);
        this.lLo.add(this.lLq);
        this.lLo.add(this.lLr);
        this.lLp.addActionListener(mcn2);
        this.lLq.addActionListener(mcn2);
        this.lLr.addActionListener(mcn2);
    }

    private void cwI() {
        this.lLs = new mcl(this.fx, 0, this);
        this.lLs.cwB();
    }

    private void bVP() {
        Properties properties = new Properties();
        properties.put("user", System.getProperty("dev.jdbc.user", ""));
        properties.put("password", System.getProperty("dev.jdbc.password", ""));
        String string = "com.mysql.jdbc.Driver";
        try {
            Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            dkh.c(5, this.getClass().getName(), "loadObjects() : failed to load database driver " + classNotFoundException.getMessage());
            return;
        }
        String string2 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
        try {
            this.jUr = DriverManager.getConnection(string2, properties);
        }
        catch (SQLException sQLException) {
            dkh.c(5, this.getClass().getName(), "loadObjects() : Failed to connect to darkfall database on devsql" + sQLException.getMessage());
            return;
        }
    }

    private void a(Vector vector, String string) {
        if (this.jUr == null) {
            this.bVP();
        }
        try {
            vector.clear();
            Statement statement = this.jUr.createStatement();
            String string2 = "SELECT WP.Name, WO.PosX , WO.PosY , WO.PosZ, F.TileId  FROM wb_objects  WO INNER JOIN wb_props WP ON WO.PropId = WP.Id  AND WP.NAME LIKE '" + string + "%'";
            string2 = string2 + " INNER JOIN wb_files F ON WO.FileId = F.Id ";
            if (this.jUw.isSelected()) {
                string2 = string2 + " AND WO.ExpectedTile <> F.TileId ";
            }
            if (this.jUv.isSelected()) {
                String string3 = "";
                for (Point point : this.jUq) {
                    if (string3.length() != 0) {
                        string3 = string3 + " OR ";
                    }
                    string3 = string3 + " F.Name LIKE '%" + ikq.a(this.jUm, point) + "%' ";
                }
                String string4 = " AND (" + string3 + ")";
                string2 = string2 + (String)string4;
            }
            if (statement.execute(string2)) {
                this.jUn = statement.getResultSet();
                while (this.jUn.next()) {
                    vector.add(new czz(this, this.jUn.getString(1), new SFVector3(this.jUn.getFloat(2), this.jUn.getFloat(3), this.jUn.getFloat(4)), this.jUn.getString(5)));
                }
            }
        }
        catch (SQLException sQLException) {
            dkh.c(5, this.getClass().getName(), "loadObjects() : Exception thrown while working with jdbc driver:" + sQLException.getMessage());
        }
    }

    public void bVQ() {
        SFGUID sFGUID;
        String string;
        jtz[] jtzArray;
        Object object2;
        ArrayList arrayList = kvs.cgy();
        for (Object object2 : this.jUq) {
            jtz jtz2;
            Object object3;
            if (this.jUt.isSelected() && ((File)(object3 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + hip.i(new o(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists()) {
                arrayList.add(object3);
            }
            if (this.jUu.isSelected() && (jtz2 = new jtz((String)(object3 = hip.igT + "xml-files/objectspace/dungeons/" + hip.i(new o(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists() && (jtzArray = jtz2.bUB()) != null) {
                for (jtz jtz3 : jtzArray) {
                    if (jtz3.getName().toLowerCase().equals(".svn")) continue;
                    arrayList.add(jtz3);
                }
            }
            if (!((File)(object3 = new jtz(hip.igT + "xml-files/objectspace/sea_tiles/" + hip.i(new o(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists()) continue;
            arrayList.add(object3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ktd ktd2 = new ktd();
        object2 = kvs.cgz();
        for (jtz jtz2 : arrayList) {
            jtzArray = jtz2.bUB();
            if (jtzArray == null || jtzArray.length == 0) {
                return;
            }
            for (jtz jtz3 : jtzArray) {
                if (jtz3.isDirectory() || !(string = jtz3.getAbsolutePath().toLowerCase()).endsWith(".xml")) continue;
                sFGUID = ktd2.au(jtz3);
                if (sFGUID == null) {
                    dkh.c(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + jtz3);
                    return;
                }
                if (object2.containsKey(sFGUID)) {
                    String string2 = "[" + jtz3.getName() + "] has the same GUID [" + sFGUID + "] as file [" + (String)object2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    dkh.c(5, this.getClass().getSimpleName(), "loadLevels() : " + string2);
                    JOptionPane.showMessageDialog(this, string2, "Error loading tile", 0);
                    return;
                }
                object2.put(sFGUID, jtz3.getName());
            }
        }
        object2.clear();
        dkh.c(0, this.getClass().getSimpleName(), "loadLevels() : GUIDs are ok. Lets actually load stuff.");
        for (jtz jtz2 : arrayList) {
            jtzArray = jtz2.bUB();
            if (jtzArray == null || jtzArray.length == 0) {
                return;
            }
            for (jtz jtz3 : jtzArray) {
                Object object4;
                if (jtz3.isDirectory() || !(string = jtz3.getAbsolutePath().toLowerCase()).endsWith(".xml") || this.jUz.isSelected() && !Pattern.matches(".*[a-zA-Z][a-fA-F]{0,1}[0-9]{2}.xml", string.toLowerCase())) continue;
                sFGUID = ktd2.au(jtz3);
                if (sFGUID == null) {
                    dkh.c(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + jtz3);
                    return;
                }
                if (object2.containsKey(sFGUID)) {
                    object4 = "[" + jtz3.getName() + "] has the same GUID [" + sFGUID + "] as file [" + (String)object2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    dkh.c(5, this.getClass().getSimpleName(), "loadLevels() : " + (String)object4);
                    JOptionPane.showMessageDialog(this, object4, "Error loading tile", 0);
                    return;
                }
                object2.put(sFGUID, jtz3.getName());
                object4 = (gky)this.fx.g(4097);
                ((SFMessageBase)object4).hD(bvd.cVT);
                ((SFMessageBase)object4).l(bvd.cUO);
                ((gky)object4).wu(1);
                ((gky)object4).setFileName(string);
                this.fx.a((SFMessageBase)object4);
            }
        }
    }

    public void a(HashSet hashSet) {
        this.jUq = hashSet;
        this.jUm.repaint();
        this.bVO();
    }

    public void clearSelection() {
        this.jUq.clear();
        this.jUm.repaint();
        this.bVO();
    }

    public HashSet cwJ() {
        return this.jUq;
    }

    static /* synthetic */ void a(jyb jyb2) {
        jyb2.bVO();
    }

    static /* synthetic */ mcm b(jyb jyb2) {
        return jyb2.lLs;
    }

    static /* synthetic */ void a(jyb jyb2, csg csg2, jrq jrq2) {
        jyb2.a(csg2, jrq2);
    }

    static /* synthetic */ JMenuItem c(jyb jyb2) {
        return jyb2.lLp;
    }

    static /* synthetic */ void d(jyb jyb2) {
        jyb2.cwI();
    }

    static /* synthetic */ JMenuItem e(jyb jyb2) {
        return jyb2.lLq;
    }

    static /* synthetic */ JMenuItem f(jyb jyb2) {
        return jyb2.lLr;
    }

    static /* synthetic */ Vector a(jyb jyb2, int n2) {
        return jyb2.Ga(n2);
    }
}

