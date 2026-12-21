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
import java.util.Timer;
import java.util.TimerTask;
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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class oac
extends nzd {
    nvt bwdk = null;
    oaw bwki = null;
    ResultSet bwkj = null;
    JTextField bwkk = null;
    JTextField bwkl = null;
    Point bwkm = null;
    HashSet bwkn = new HashSet();
    Connection bwko = null;
    Map bwkp = new HashMap();
    JCheckBox bwkq = null;
    JCheckBox bwkr = null;
    JCheckBox bwks = null;
    JCheckBox bwkt = null;
    JCheckBox bwku = null;
    JCheckBox bwkv = null;
    JCheckBox bwkw = null;
    Map bwkx = new HashMap();
    static Vector bwky = null;
    JTextField bwkz = null;
    JTextField bwla = null;
    Vector bwlb = new Vector();
    SFAISpawnpoint bwlc = null;
    JList bwld = null;
    JTable bwle = null;
    Vector bwlf = new Vector();
    public static Image bwlg = null;
    oas bwlh = null;
    private JMenuBar bwli = null;
    private JMenu bwlj = null;
    JMenuItem bwlk = null;
    JMenuItem bwll = null;
    JMenuItem bwlm = null;
    nzz bwln = null;
    public static final int bwlo = 1;
    public static final int bwlp = 2;
    public static final int bwlq = 4;
    public static final int bwlr = 8;
    public static final int bwls = 16;
    public static final int bwlt = 32;
    public static final int bwlu = 64;
    public static final int bwlv = 128;
    public static final int bwlw = 256;
    public static final int bwlx = 512;
    public static final int bwly = 1024;
    public static final int bwlz = 2048;
    public static final int bwma = 4096;
    public static final int bwmb = 8192;
    public static final int bwmc = 16384;
    public static final int bwmd = 32768;
    public static final int bwme = 65536;
    public static boolean bwmf = false;
    Map bwmg = new HashMap();
    int bwmh = 2;
    private final pki bwmi = new pki();
    private static final String bwmj = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
    int bwmk = 0;
    static SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    static float Scale = 1.0f;

    public oac(nvt nvt2, oas oas2, int n) {
        super(false);
        this.bwmh = n | 0x8000;
        this.bwlh = oas2;
        this.aab(nvt2);
    }

    public oac(nvt nvt2) {
        super(false);
        this.aab(nvt2);
    }

    public void aab(nvt nvt2) {
        this.bwdk = nvt2;
        this.setPreferredSize(new Dimension(1400, 1300));
        this.setSize(new Dimension(1235, 1290));
        this.setMinimumSize(new Dimension(900, 900));
        this.tgq();
        this.setTitle("Interactive Map");
        this.setLocation(760, 0);
        this.setClosable(true);
        try {
            this.bwkx.put(2, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.bwkx.put(4, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.bwkx.put(64, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/ruby.gif")));
            this.bwkx.put(128, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/map/controlpoint.png")));
            this.bwkx.put(256, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/lightning.gif")));
            this.bwkx.put(512, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/chart_pie.gif")));
            this.bwkx.put(1024, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/ai/mothership.png")));
            this.bwkx.put(2048, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/palette.gif")));
            this.bwkx.put(4096, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/bomb.gif")));
            this.bwkx.put(32768, ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/icons/silk/user_edit.gif")));
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.addInternalFrameListener(new oad(this));
        this.setLayer(JLayeredPane.MODAL_LAYER);
    }

    public void tgo() {
        this.bwmg.remove(32768);
        this.repaint();
    }

    Vector ebx(int n) {
        if (!this.bwmg.containsKey(n)) {
            Vector vector = this.eby(n);
            this.bwmg.put(n, vector);
            return vector;
        }
        return (Vector)this.bwmg.get(n);
    }

    private Vector eby(int n) {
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
                                                        if (n != 16 && n != 32) break block19;
                                                        lts lts2 = new lts();
                                                        Map map2 = lts2.qor();
                                                        for (List list : map2.values()) {
                                                            for (bml bml2 : list) {
                                                                if (bml2.dxb() >= 100.0f ? n == 16 : n == 32) continue;
                                                                oba oba2 = new oba(this);
                                                                oba2.bwns = bml2.dxc();
                                                                oba2.bwnr = bml2.dxa();
                                                                oba2.Radius = bml2.dxb();
                                                                oba2.DisplayName = bml2.dxa() + "(" + oba2.Radius + ")";
                                                                vector.add(oba2);
                                                            }
                                                        }
                                                        break block20;
                                                    }
                                                    if (n != 2 && n != 4) break block21;
                                                    for (List list : ahe.dgx.values()) {
                                                        for (SFLevelObject sFLevelObject : list) {
                                                            cfs cfs2 = (cfs)sFLevelObject;
                                                            if (cfs2.getResourceName().toLowerCase().contains("chaos") ? n == 2 : n == 4) continue;
                                                            oba oba3 = new oba(this);
                                                            oba3.bwns = cfs2.getPosition();
                                                            oba3.DisplayName = cfs2.getName();
                                                            oba3.bwnr = cfs2.getResourceName();
                                                            vector.add(oba3);
                                                        }
                                                    }
                                                    break block20;
                                                }
                                                if (n != 1) break block22;
                                                this.aaa(vector, this.bwkk.getText());
                                                break block20;
                                            }
                                            if (n != 64) break block23;
                                            for (List list : ahe.dha.values()) {
                                                for (SFLevelObject sFLevelObject : list) {
                                                    cfx cfx2 = (cfx)sFLevelObject;
                                                    nhv.aav(0, this.getClass().getName(), "loadObjects() : portal:" + cfx2.DisplayName);
                                                    if (cfx2.oun.length == 0 || !(cfx2.Position.getY() > -500.0f) || !(cfx2.oun[0].getY() > -500.0f)) continue;
                                                    oba oba4 = new oba(this);
                                                    oba4.bwns = cfx2.Position;
                                                    oba4.oun = cfx2.oun;
                                                    oba4.DisplayName = cfx2.DisplayName;
                                                    oba4.bwnr = cfx2.DisplayName;
                                                    vector.add(oba4);
                                                }
                                            }
                                            break block20;
                                        }
                                        if (n != 128) break block24;
                                        this.aaa(vector, "playerhouse_village");
                                        break block20;
                                    }
                                    if (n != 256) break block25;
                                    this.aaa(vector, "trading_route");
                                    break block20;
                                }
                                if (n != 512) break block26;
                                this.aaa(vector, "sea_fortress_new_la");
                                break block20;
                            }
                            if (n != 1024) break block27;
                            SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
                            TreeMap treeMap = sFQuestTarget.getChildren();
                            for (SFQuestTarget sFQuestTarget2 : treeMap.values()) {
                                oba oba5 = new oba(this);
                                oba5.DisplayName = sFQuestTarget2.DisplayName;
                                oba5.bwnr = sFQuestTarget2.FileName;
                                oba5.bwns = sFQuestTarget2.Position;
                                vector.add(oba5);
                            }
                            break block20;
                        }
                        if (n != 2048) break block28;
                        this.aaa(vector, "chest");
                        break block20;
                    }
                    if (n != 4096) break block29;
                    for (List list : ahe.dgw.values()) {
                        for (SFLevelObject sFLevelObject : list) {
                            cfv cfv2 = (cfv)sFLevelObject;
                            oba oba6 = new oba(this);
                            oba6.bwns = cfv2.getPosition();
                            this.bwmi.abv(new lqo(bwmj + cfv2.fum()));
                            oba6.bwnr = this.bwmi.fge();
                            oba6.DisplayName = this.bwmi.fge();
                            vector.add(oba6);
                        }
                    }
                    break block20;
                }
                if (n != 8192) break block30;
                if (bwky == null) {
                    object2 = new luy();
                    bwky = new Vector();
                    for (Object object3 : ahe.dgv.values()) {
                        Object object4 = object3.iterator();
                        while (object4.hasNext()) {
                            SFLevelObject sFLevelObject = (SFLevelObject)object4.next();
                            object = (cfz)sFLevelObject;
                            SFAISpawnpoint sFAISpawnpoint = ((luy)object2).bis(((cfz)object).fum());
                            sFAISpawnpoint.acf(((cfz)object).getPosition());
                            bwky.add(sFAISpawnpoint);
                            sFAISpawnpoint.setObjectDescriptionFilename(((cfz)object).fum());
                        }
                    }
                }
                object2 = this.bwkz.getText().toLowerCase();
                String string = this.bwla.getText().toLowerCase();
                for (Object object4 : bwky) {
                    boolean bl = false;
                    for (String string2 : ((SFAISpawnpoint)object4).dia().keySet()) {
                        if (string.length() > 0) {
                            int n2 = SFGamelogicInfo.sby().arm(string2);
                            if (n2 != -1) {
                                deb deb2 = (deb)SFGamelogicInfo.sdk().get(n2);
                                oak oak2 = new oak(this, string);
                                this.aaa(deb2, oak2);
                                if (!oak2.bwna) continue;
                                bl = true;
                                break;
                            }
                            nhv.aav(5, this.getClass().getName(), "loadObjects() : failed to find monster " + string2 + " in the resource tree.");
                            continue;
                        }
                        if (!string2.contains((CharSequence)object2) && ((String)object2).length() != 0) continue;
                        bl = true;
                        break;
                    }
                    if (!bl) continue;
                    object = new oba(this);
                    ((oba)object).bwns = ((SFAISpawnpoint)object4).getPosition();
                    ((oba)object).DisplayName = "";
                    Iterator iterator = ((SFAISpawnpoint)object4).dia().keySet().iterator();
                    if (iterator.hasNext()) {
                        String string3 = (String)iterator.next();
                        ((oba)object).DisplayName = ((oba)object).DisplayName + string3;
                    }
                    ((oba)object).Radius = ((SFAISpawnpoint)object4).dij();
                    ((oba)object).bwnr = ((SFObject)object4).getObjectDescriptionFilename();
                    ((oba)object).bwnt = new String[((SFAISpawnpoint)object4).dia().size()];
                    ((oba)object).bwnu = object4;
                    int n3 = 0;
                    for (Map.Entry entry : ((SFAISpawnpoint)object4).dia().entrySet()) {
                        ((oba)object).bwnt[n3++] = (String)entry.getKey() + ":" + String.valueOf(entry.getValue()) + "%";
                    }
                    vector.add(object);
                }
                break block20;
            }
            if (n != 32768 || this.bwlh == null) break block20;
            for (int i = 0; i < this.bwlh.tgy(); ++i) {
                oba oba7 = new oba(this);
                oba7.DisplayName = this.bwlh.ebz(i);
                oba7.bwns = this.bwlh.eca(i);
                vector.add(oba7);
            }
        }
        return vector;
    }

    void aaa(deb deb2, oat oat2) {
        for (int i = 0; i < 2; ++i) {
            List list = null;
            boolean bl = false;
            if (i == 0) {
                list = deb2.uat;
                bl = false;
            } else {
                list = deb2.uau;
                bl = true;
            }
            int n = 0;
            for (Object e : list) {
                ++n;
                if (e instanceof dea) {
                    oat2.aaa((dea)e, bl, n);
                    continue;
                }
                if (e instanceof List) {
                    for (Object e2 : (List)e) {
                        oat2.aaa((dea)e2, bl, n);
                    }
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "forAllInventoryItems() : Inventory object not valid!!");
            }
        }
    }

    void tgp() {
        Object object = "";
        for (Point point : this.bwkn) {
            if (((String)object).length() > 0) {
                object = (String)object + ",";
            }
            object = (String)object + this.bwki.aad(point);
        }
        this.bwkl.setText((String)object);
    }

    private void tgq() {
        JComponent jComponent2;
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.add(new JLabel("Selected Tiles:"));
        this.bwkl = new JTextField();
        jPanel2.add(this.bwkl);
        this.bwkl.setPreferredSize(new Dimension(200, 18));
        this.bwkl.setEditable(false);
        JButton jButton = new JButton("Clear");
        jButton.addActionListener(new oal(this));
        jPanel2.add(jButton);
        JButton jButton2 = new JButton("Load");
        jButton2.addActionListener(new oam(this));
        jPanel2.add(jButton2);
        jPanel2.add(new JLabel("Prop Filter"));
        this.bwkk = new JTextField();
        this.bwkk.setPreferredSize(new Dimension(150, 18));
        jPanel2.add(this.bwkk);
        jPanel2.setPreferredSize(new Dimension(500, 30));
        JButton jButton3 = new JButton("Filter");
        jPanel2.add(jButton3);
        JButton jButton4 = new JButton("TilesByName");
        jButton4.addActionListener(new oan(this));
        jPanel2.add(jButton4);
        this.bwks = new JCheckBox("Only Selected");
        jPanel2.add(this.bwks);
        this.bwkt = new JCheckBox("Out Of Bounds");
        jPanel2.add(this.bwkt);
        oao oao2 = new oao(this);
        jButton3.addActionListener(oao2);
        this.bwkk.addActionListener(oao2);
        Timer timer = new Timer();
        oap oap2 = new oap(this);
        timer.schedule((TimerTask)oap2, 5000L, 5000L);
        jPanel.add((Component)jPanel2, "North");
        this.bwki = new oaw(this);
        this.bwki.setPreferredSize(new Dimension(700, 700));
        this.bwki.setSize(new Dimension(700, 700));
        this.bwki.setMinimumSize(new Dimension(700, 700));
        jPanel.add((Component)this.bwki, "Center");
        JPanel jPanel3 = new JPanel();
        jPanel3.add(new JLabel("Middle Button To Move , Mouse Wheel to Zoom In/Out, Left button to select tile, Right button to deselect tile , Double Click on an icon to load corresponding tile and teleport there."));
        jPanel.add((Component)jPanel3, "South");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setPreferredSize(new Dimension(250, 350));
        this.bwkp.put(new JCheckBox("1.Props"), 1);
        JCheckBox jCheckBox = new JCheckBox("2.Large Clan Cities");
        this.bwkp.put(jCheckBox, 32);
        JCheckBox jCheckBox2 = new JCheckBox("3.Small Clan Cities<100");
        this.bwkp.put(jCheckBox2, 16);
        JCheckBox jCheckBox3 = new JCheckBox("4.Bindstones");
        this.bwkp.put(jCheckBox3, 2);
        JCheckBox jCheckBox4 = new JCheckBox("5.Bindstones Chaos");
        this.bwkp.put(jCheckBox4, 4);
        JCheckBox jCheckBox5 = new JCheckBox("6.Portals");
        this.bwkp.put(jCheckBox5, 64);
        this.bwkp.put(new JCheckBox("7.Villages"), 128);
        this.bwkp.put(new JCheckBox("8.Trade Routes"), 256);
        this.bwkp.put(new JCheckBox("9.Sea Fortress"), 512);
        this.bwkp.put(new JCheckBox("10.Quest Targets"), 1024);
        this.bwkp.put(new JCheckBox("11.Chests"), 2048);
        this.bwkp.put(new JCheckBox("12.Vendors"), 4096);
        this.bwkp.put(new JCheckBox("13.Monster Spawns"), 8192);
        HashMap<Integer, JCheckBox> hashMap = new HashMap<Integer, JCheckBox>();
        for (Map.Entry object2 : this.bwkp.entrySet()) {
            hashMap.put((Integer)object2.getValue(), (JCheckBox)object2.getKey());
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
        for (JComponent jComponent2 : this.bwkp.keySet()) {
            ((AbstractButton)jComponent2).addActionListener(new oaq(this));
        }
        jCheckBox.doClick();
        jCheckBox2.doClick();
        jCheckBox3.doClick();
        jCheckBox4.doClick();
        jCheckBox5.doClick();
        jPanel.add((Component)jPanel4, "East");
        JPanel jPanel6 = new JPanel(new GridLayout(2, 1));
        jPanel4.add((Component)jPanel6, "Center");
        jComponent2 = new JPanel(new GridLayout(2, 1));
        JPanel jPanel7 = new JPanel(new GridLayout(3, 2));
        jPanel7.setBorder(BorderFactory.createTitledBorder("Loaded Tiles:"));
        this.bwkq = new JCheckBox("World");
        this.bwkr = new JCheckBox("Dungeon");
        this.bwkq.setSelected(true);
        jPanel7.add(this.bwkq);
        jPanel7.add(this.bwkr);
        jComponent2.add(jPanel7);
        this.bwku = new JCheckBox("Display Grid");
        this.bwku.setSelected(true);
        this.bwku.addActionListener(new oar(this));
        this.bwkv = new JCheckBox("Display Names");
        this.bwkv.setSelected(true);
        this.bwkv.addActionListener(new oae(this));
        this.bwkv.doClick();
        this.bwku.doClick();
        this.bwkw = new JCheckBox("JustTerrain");
        jPanel7.add(this.bwku);
        jPanel7.add(this.bwkv);
        jPanel7.add(this.bwkw);
        JPanel jPanel8 = new JPanel();
        jPanel8.setLayout(new BoxLayout(jPanel8, 1));
        jPanel8.setBorder(BorderFactory.createTitledBorder("SpawnPoint Filters"));
        JPanel jPanel9 = new JPanel(new FlowLayout(0));
        JLabel jLabel = new JLabel("Monster:");
        jLabel.setPreferredSize(new Dimension(80, 18));
        jLabel.setSize(new Dimension(80, 18));
        jPanel9.add(jLabel);
        this.bwkz = new JTextField();
        this.bwkz.setMinimumSize(new Dimension(100, 18));
        this.bwkz.setSize(new Dimension(100, 18));
        this.bwkz.setPreferredSize(new Dimension(100, 18));
        oaf oaf2 = new oaf(this);
        this.bwkz.addActionListener(oaf2);
        oag oag2 = new oag(this);
        this.bwkz.addFocusListener(oag2);
        jPanel9.add(this.bwkz);
        JPanel jPanel10 = new JPanel(new FlowLayout(0));
        JLabel jLabel2 = new JLabel("Resource:");
        jLabel2.setPreferredSize(new Dimension(80, 18));
        jLabel2.setSize(new Dimension(80, 18));
        jPanel10.add(jLabel2);
        this.bwla = new JTextField();
        this.bwla.setSize(new Dimension(100, 18));
        this.bwla.setPreferredSize(new Dimension(100, 18));
        this.bwla.setMinimumSize(new Dimension(100, 18));
        this.bwla.addActionListener(oaf2);
        this.bwla.addFocusListener(oag2);
        jPanel10.add(this.bwla);
        jPanel8.add(jPanel9);
        jPanel8.add(jPanel10);
        jComponent2.add(jPanel8);
        jPanel6.add(jComponent2);
        JPanel jPanel11 = new JPanel(new GridLayout(2, 1));
        jPanel11.setBorder(BorderFactory.createTitledBorder("SpawnPoint monsters..."));
        this.bwld = new JList(this.bwlb);
        this.bwld.setPreferredSize(new Dimension(230, 80));
        this.bwld.setSize(new Dimension(230, 80));
        this.bwld.setMinimumSize(new Dimension(230, 80));
        jPanel11.add(this.bwld);
        this.bwle = new JTable();
        this.bwle.setModel(new oah(this));
        this.bwle.getColumnModel().getColumn(0).setHeaderValue("#");
        this.bwle.getColumnModel().getColumn(1).setHeaderValue("Resource");
        this.bwle.getColumnModel().getColumn(2).setHeaderValue("Quantity");
        this.bwle.getColumnModel().getColumn(3).setHeaderValue("Probability");
        this.bwle.getColumnModel().getColumn(4).setHeaderValue("Type");
        this.bwle.getColumnModel().getColumn(0).setPreferredWidth(10);
        this.bwle.getColumnModel().getColumn(1).setPreferredWidth(120);
        this.bwle.getColumnModel().getColumn(2).setPreferredWidth(30);
        this.bwle.getColumnModel().getColumn(3).setPreferredWidth(20);
        this.bwle.getColumnModel().getColumn(4).setPreferredWidth(20);
        JScrollPane jScrollPane = new JScrollPane(this.bwle);
        jPanel11.add(jScrollPane);
        jPanel6.add(jPanel11);
        this.bwld.addListSelectionListener(new oai(this));
        this.bwhv.add(jPanel);
        this.bwhv.setSize(new Dimension(700, 700));
        if (this.bwlh != null) {
            for (Map.Entry entry : this.bwkp.entrySet()) {
                if (((Integer)entry.getValue() & this.bwmh) != 0) {
                    ((JCheckBox)entry.getKey()).setSelected(true);
                    continue;
                }
                ((JCheckBox)entry.getKey()).setEnabled(false);
            }
        }
        this.tgr();
    }

    private void tgr() {
        oau oau2 = new oau(this);
        this.bwli = new JMenuBar();
        this.setJMenuBar(this.bwli);
        this.bwlj = new JMenu("Additional Actions");
        this.bwli.add(this.bwlj);
        this.bwlk = new JMenuItem("Export Law Less Tiles.");
        this.bwll = new JMenuItem("Export Fishing Tiles.");
        this.bwlm = new JMenuItem("Export Newbie Tiles.");
        this.bwlj.add(this.bwlk);
        this.bwlj.add(this.bwll);
        this.bwlj.add(this.bwlm);
        this.bwlk.addActionListener(oau2);
        this.bwll.addActionListener(oau2);
        this.bwlm.addActionListener(oau2);
    }

    void tgs() {
        this.bwln = new nyv(this.bwdk, 0, this);
        this.bwln.tfz();
    }

    void tgt() {
        this.bwln = new nyw(this.bwdk, 1, this);
        this.bwln.tfz();
    }

    private void tgu() {
        Properties properties = new Properties();
        properties.put("user", System.getProperty("dev.jdbc.user", ""));
        properties.put("password", System.getProperty("dev.jdbc.password", ""));
        String string = "com.mysql.jdbc.Driver";
        try {
            Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            nhv.aav(5, this.getClass().getName(), "loadObjects() : failed to load database driver " + classNotFoundException.getMessage());
            return;
        }
        String string2 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
        try {
            this.bwko = DriverManager.getConnection(string2, properties);
        }
        catch (SQLException sQLException) {
            nhv.aav(5, this.getClass().getName(), "loadObjects() : Failed to connect to darkfall database on devsql" + sQLException.getMessage());
            return;
        }
    }

    private void aaa(Vector vector, String string) {
        if (this.bwko == null) {
            this.tgu();
        }
        try {
            vector.clear();
            Statement statement = this.bwko.createStatement();
            String string2 = "SELECT WP.Name, WO.PosX , WO.PosY , WO.PosZ, F.TileId  FROM wb_objects  WO INNER JOIN wb_props WP ON WO.PropId = WP.Id  AND WP.NAME LIKE '" + string + "%'";
            string2 = string2 + " INNER JOIN wb_files F ON WO.FileId = F.Id ";
            if (this.bwkt.isSelected()) {
                string2 = string2 + " AND WO.ExpectedTile <> F.TileId ";
            }
            if (this.bwks.isSelected()) {
                Object object = "";
                for (Point point : this.bwkn) {
                    if (((String)object).length() != 0) {
                        object = (String)object + " OR ";
                    }
                    object = (String)object + " F.Name LIKE '%" + this.bwki.aad(point) + "%' ";
                }
                String string3 = " AND (" + (String)object + ")";
                string2 = string2 + (String)string3;
            }
            if (statement.execute(string2)) {
                this.bwkj = statement.getResultSet();
                while (this.bwkj.next()) {
                    vector.add(new oba(this, this.bwkj.getString(1), new SFVector3(this.bwkj.getFloat(2), this.bwkj.getFloat(3), this.bwkj.getFloat(4)), this.bwkj.getString(5)));
                }
            }
        }
        catch (SQLException sQLException) {
            nhv.aav(5, this.getClass().getName(), "loadObjects() : Exception thrown while working with jdbc driver:" + sQLException.getMessage());
        }
    }

    public void tgv() {
        SFGUID sFGUID;
        String string;
        lqo[] lqoArray;
        Object object2;
        ArrayList arrayList = ner.rzj();
        for (Object object2 : this.bwkn) {
            lqo lqo2;
            Object object3;
            if (this.bwkq.isSelected() && ((File)(object3 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + SFDarkfallConfig.aag(new ngk(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists()) {
                arrayList.add(object3);
            }
            if (this.bwkr.isSelected() && (lqo2 = new lqo((String)(object3 = SFDarkfallConfig.bprh + "xml-files/objectspace/dungeons/" + SFDarkfallConfig.aag(new ngk(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists() && (lqoArray = lqo2.qlt()) != null) {
                for (lqo lqo3 : lqoArray) {
                    if (lqo3.getName().toLowerCase().equals(".svn")) continue;
                    arrayList.add(lqo3);
                }
            }
            if (!((File)(object3 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/sea_tiles/" + SFDarkfallConfig.aag(new ngk(((Point)object2).x, 31 - ((Point)object2).y)).toLowerCase()))).exists()) continue;
            arrayList.add(object3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        luo luo2 = new luo();
        object2 = ner.rzk();
        for (lqo lqo2 : arrayList) {
            lqoArray = lqo2.qlt();
            if (lqoArray == null || lqoArray.length == 0) {
                return;
            }
            for (lqo lqo3 : lqoArray) {
                if (lqo3.isDirectory() || !(string = lqo3.getAbsolutePath().toLowerCase()).endsWith(".xml")) continue;
                sFGUID = luo2.aba(lqo3);
                if (sFGUID == null) {
                    nhv.aav(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + String.valueOf(lqo3));
                    return;
                }
                if (object2.containsKey(sFGUID)) {
                    String string2 = "[" + lqo3.getName() + "] has the same GUID [" + String.valueOf(sFGUID) + "] as file [" + (String)object2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    nhv.aav(5, this.getClass().getSimpleName(), "loadLevels() : " + string2);
                    JOptionPane.showMessageDialog(this, string2, "Error loading tile", 0);
                    return;
                }
                object2.put(sFGUID, lqo3.getName());
            }
        }
        object2.clear();
        nhv.aav(0, this.getClass().getSimpleName(), "loadLevels() : GUIDs are ok. Lets actually load stuff.");
        for (lqo lqo2 : arrayList) {
            lqoArray = lqo2.qlt();
            if (lqoArray == null || lqoArray.length == 0) {
                return;
            }
            for (lqo lqo3 : lqoArray) {
                Object object4;
                if (lqo3.isDirectory() || !(string = lqo3.getAbsolutePath().toLowerCase()).endsWith(".xml") || this.bwkw.isSelected() && !Pattern.matches(".*[a-zA-Z][a-fA-F]{0,1}[0-9]{2}.xml", string.toLowerCase())) continue;
                sFGUID = luo2.aba(lqo3);
                if (sFGUID == null) {
                    nhv.aav(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + String.valueOf(lqo3));
                    return;
                }
                if (object2.containsKey(sFGUID)) {
                    object4 = "[" + lqo3.getName() + "] has the same GUID [" + String.valueOf(sFGUID) + "] as file [" + (String)object2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    nhv.aav(5, this.getClass().getSimpleName(), "loadLevels() : " + (String)object4);
                    JOptionPane.showMessageDialog(this, object4, "Error loading tile", 0);
                    return;
                }
                object2.put(sFGUID, lqo3.getName());
                object4 = (hge)this.bwdk.aac(4097);
                ((SFMessageBase)object4).bfa(net.boyu);
                ((SFMessageBase)object4).aal(net.bowf);
                ((hge)object4).cvj(1);
                ((hge)object4).setFileName(string);
                this.bwdk.aaa((SFMessageBase)object4);
            }
        }
    }

    public void aaa(HashSet hashSet) {
        this.bwkn = hashSet;
        this.bwki.repaint();
        this.tgp();
    }

    public void tgw() {
        this.bwkn.clear();
        this.bwki.repaint();
        this.tgp();
    }

    public HashSet tgx() {
        return this.bwkn;
    }
}

