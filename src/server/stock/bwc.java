// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class bwc
extends JInternalFrame
implements cba {
    private JTextField daG;
    private JTextField daH;
    private JTextField daI;
    private JTextField daJ;
    private JList daK;
    private JPanel daL;
    private JList daM;
    private JButton daN;
    private JButton daO;
    private JTextField daP;
    private JButton daQ;
    private JCheckBox daR;
    private JCheckBox daS;
    private JCheckBox daT;
    private JCheckBox daU;
    private JCheckBox daV;
    private JCheckBox daW;
    private JList daX;
    private JButton daY;
    private JTextField daZ;
    private JLabel dv;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JPanel avD;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JScrollPane cGG;
    private frh fx;
    private BufferedImage dba = null;
    private boolean dbb = false;
    private Point dbc = null;
    private bvq dbd = null;
    private Rectangle dbe = new Rectangle(0, 0, 768, 768);
    private Map JN = null;
    private Color dK = new Color(1, 0, 0);
    private Color dbf = new Color(1.0f, 0.0f, 0.0f, 0.3f);
    private int[][] dbg = new int[32][32];
    private boolean dbh = true;
    private static final int dbi = 24;
    private boolean dbj;
    private String aCn = "";
    private Map dbk = kvs.cgz();
    private Map dbl = kvs.cgz();
    private Map dbm = kvs.cgz();
    private final Map dbn = kvs.cgz();
    private lob dbo;
    private Vector dbp = new Vector();
    private Vector dbq = new Vector();
    private static final String tv = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
    private final jq tz = new jq();
    private kom dbr = null;
    private boolean dbs = true;
    private boolean dbt = true;
    private boolean dbu = true;
    private boolean dbv = true;
    private boolean dbw = false;

    public bwc(frh frh2) {
        this.fx = frh2;
        this.hf();
        this.it();
    }

    private void hf() {
        this.daZ = new JTextField();
        this.daL = new JPanel();
        this.tW = new JPanel();
        this.avD = new JPanel();
        this.daO = new JButton();
        this.daN = new JButton();
        this.avC = new JPanel();
        this.daQ = new JButton();
        this.ajK = new JLabel();
        this.daP = new JTextField();
        this.tV = new JPanel();
        this.daW = new JCheckBox();
        this.daS = new JCheckBox();
        this.daR = new JCheckBox();
        this.daU = new JCheckBox();
        this.daV = new JCheckBox();
        this.daT = new JCheckBox();
        this.daY = new JButton();
        this.tX = new JPanel();
        this.dv = new JLabel();
        this.daG = new JTextField();
        this.ajJ = new JLabel();
        this.daJ = new JTextField();
        this.cGA = new JLabel();
        this.daI = new JTextField();
        this.cGB = new JLabel();
        this.daH = new JTextField();
        this.tZ = new JScrollPane();
        this.daM = new JList();
        this.ua = new JScrollPane();
        this.daK = new JList();
        this.cGG = new JScrollPane();
        this.daX = new JList();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("World overview");
        this.setMaximumSize(new Dimension(1038, 851));
        this.setMinimumSize(new Dimension(1038, 851));
        this.daZ.setEditable(false);
        this.daZ.setText("Status..");
        this.daZ.setToolTipText("Statusbar will give info about current status of the dialog");
        this.daL.setBorder(BorderFactory.createEtchedBorder());
        this.daL.setMaximumSize(new Dimension(768, 768));
        this.daL.setMinimumSize(new Dimension(768, 768));
        this.daL.setPreferredSize(new Dimension(768, 768));
        this.daL.setRequestFocusEnabled(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.daL);
        this.daL.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 764, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 764, Short.MAX_VALUE));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 0, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 804, Short.MAX_VALUE));
        this.avD.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 51), new Color(0, 0, 0)), "Search for Resource", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.daO.setText("Scan Tiles");
        this.daO.setToolTipText("This needs to be done before the map can show resources on tiles");
        this.daO.setEnabled(false);
        this.daO.addActionListener(new kid(this));
        this.daN.setText("Scan Meshes for Resource mapping");
        this.daN.setEnabled(false);
        this.daN.addActionListener(new kia(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.daN).addPreferredGap(0).add((Component)this.daO).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.daN).add((Component)this.daO)));
        this.avC.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 51), new Color(0, 0, 0)), "Search for Resource", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.daQ.setText("Select");
        this.daQ.setEnabled(false);
        this.daQ.addActionListener(new khy(this));
        this.ajK.setText("Resource:");
        this.ajK.setEnabled(false);
        this.daP.setEnabled(false);
        GroupLayout groupLayout4 = new GroupLayout((Container)this.avC);
        this.avC.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.ajK).addPreferredGap(0).add((Component)this.daP, -1, 158, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.daQ).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.daP, -2, -1, -2).add((Component)this.ajK).add((Component)this.daQ)));
        this.tV.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 0), new Color(0, 0, 0)), "Display options", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.daW.setText("Vendors");
        this.daW.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daW.setMargin(new Insets(0, 0, 0, 0));
        this.daW.addActionListener(new khx(this));
        this.daS.setText("Monster Spawn points");
        this.daS.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daS.setMargin(new Insets(0, 0, 0, 0));
        this.daS.addActionListener(new kih(this));
        this.daR.setText("Cities");
        this.daR.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daR.setEnabled(false);
        this.daR.setMargin(new Insets(0, 0, 0, 0));
        this.daR.addActionListener(new kig(this));
        this.daU.setText("Selected Resources");
        this.daU.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daU.setEnabled(false);
        this.daU.setMargin(new Insets(0, 0, 0, 0));
        this.daU.addActionListener(new kif(this));
        this.daV.setText("Target Quest Items");
        this.daV.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daV.setMargin(new Insets(0, 0, 0, 0));
        this.daV.addActionListener(new kie(this));
        this.daT.setText("Dungeon Portals");
        this.daT.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.daT.setMargin(new Insets(0, 0, 0, 0));
        this.daT.addActionListener(new kin(this));
        this.daY.setText("Configure");
        this.daY.addActionListener(new kgv(this));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.daS).addPreferredGap(0).add((Component)this.daY, -1, 91, Short.MAX_VALUE)).add((Component)this.daV).add((Component)this.daT).add((Component)this.daR).add((Component)this.daU).add((Component)this.daW, -2, 150, -2)).addContainerGap()));
        groupLayout5.linkSize(new Component[]{this.daR, this.daS, this.daT, this.daU, this.daV}, 1);
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.daW).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.daS).add((Component)this.daY)).addPreferredGap(0).add((Component)this.daV).addPreferredGap(0, 8, Short.MAX_VALUE).add((Component)this.daT).addPreferredGap(0).add((Component)this.daR).addPreferredGap(0).add((Component)this.daU).addContainerGap()));
        groupLayout5.linkSize(new Component[]{this.daR, this.daS, this.daT, this.daU, this.daV, this.daW}, 2);
        this.tX.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Dynamic Object properties", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.dv.setText("Filename:");
        this.daG.setEditable(false);
        this.ajJ.setText("Type:");
        this.daJ.setEditable(false);
        this.cGA.setText("Position:");
        this.daI.setEditable(false);
        this.cGB.setText("Name:");
        this.daH.setEditable(false);
        this.tZ.setBorder(BorderFactory.createTitledBorder("Monsters"));
        this.tZ.setViewportView(this.daM);
        this.ua.setBorder(BorderFactory.createTitledBorder("Loot"));
        this.ua.setViewportView(this.daK);
        this.cGG.setBorder(BorderFactory.createTitledBorder("Skinning Items"));
        this.cGG.setViewportView(this.daX);
        GroupLayout groupLayout6 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(2).add(1, (Component)this.ua, -1, 288, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.ajJ).add((Component)this.cGA, -2, 56, -2).add((Component)this.dv).add(2, (Component)this.cGB, -1, 70, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(1, false).add((Component)this.daG).add((Component)this.daJ, -1, 213, Short.MAX_VALUE).add((Component)this.daH).add((Component)this.daI, -1, 214, Short.MAX_VALUE))).add((Component)this.tZ, -1, 288, Short.MAX_VALUE).add((Component)this.cGG, -1, 288, Short.MAX_VALUE)).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.daJ, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.dv).add((Component)this.daG, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.cGA).add((Component)this.daI, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.cGB).add((Component)this.daH, -2, -1, -2)).addPreferredGap(0).add((Component)this.tZ, -2, 78, -2).addPreferredGap(0).add((Component)this.ua, -2, 115, -2).addPreferredGap(0).add((Component)this.cGG, -1, 130, Short.MAX_VALUE)));
        groupLayout6.linkSize(new Component[]{this.daG, this.daH, this.daI, this.daJ}, 2);
        GroupLayout groupLayout7 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((GroupLayout.Group)groupLayout7.createParallelGroup(2).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.daL, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((Component)this.tX, 0, -1, Short.MAX_VALUE).add((Component)this.avC, -1, -1, Short.MAX_VALUE).add((Component)this.tV, -1, 310, Short.MAX_VALUE).add(2, (Component)this.avD, -1, -1, Short.MAX_VALUE))).add((Component)this.daZ, -1, 1084, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.tW, -1, -1, Short.MAX_VALUE)));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((Component)this.tW, -2, -1, -2).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((GroupLayout.Group)groupLayout7.createParallelGroup(1, false).add((Component)this.daL, -2, -1, -2).add(2, (GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.tX, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.avC, -2, -1, -2).add(10, 10, 10).add((Component)this.avD, -2, -1, -2))).addPreferredGap(0).add((Component)this.daZ, -2, -1, -2)));
        this.pack();
    }

    private void al(ActionEvent actionEvent) {
        this.XS();
    }

    private void am(ActionEvent actionEvent) {
        this.XX();
    }

    private void an(ActionEvent actionEvent) {
        this.XR();
    }

    private void ao(ActionEvent actionEvent) {
        this.XQ();
    }

    private void ap(ActionEvent actionEvent) {
        this.XX();
    }

    private void aq(ActionEvent actionEvent) {
        this.XX();
    }

    private void ar(ActionEvent actionEvent) {
        this.XX();
    }

    private void as(ActionEvent actionEvent) {
        this.XX();
    }

    private void at(ActionEvent actionEvent) {
        this.XY();
    }

    private void au(ActionEvent actionEvent) {
        this.XX();
    }

    private void it() {
        this.XW();
        this.XL();
        this.daW.setEnabled(this.dbs);
        this.daS.setEnabled(this.dbt);
        this.daV.setEnabled(this.dbu);
        this.daT.setEnabled(this.dbv);
        this.daW.setSelected(this.dbs);
        this.daS.setSelected(this.dbt);
        this.daV.setSelected(this.dbu);
        this.daT.setSelected(this.dbv);
        try {
            this.dba = ImageIO.read(new jtz(hip.igT + "worldbuilder/" + "worldmap_vendor.jpg"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.JN = hsj.bwC();
        this.XN();
        jkb jkb2 = new jkb();
        this.dbk = jkb2.bRS();
        this.daL.add(this.dbd);
        ahx ahx2 = new ahx(this, null);
        new Thread(ahx2).start();
        this.XO();
        jkn jkn2 = new jkn();
        this.dbm = jkn2.asN();
        eqv eqv2 = new eqv();
        this.dbl = eqv2.asN();
        this.daM.addMouseListener(new kgu(this));
    }

    private void XL() {
        Map map2 = krb.iYS;
        for (fzs fzs2 : map2.values()) {
            List list = fzs2.aZL();
            for (kic kic2 : list) {
                this.dbn.put(kic2.cbi(), kic2.cbj());
            }
        }
    }

    private void d(Point point) {
        int n2 = point.x / 24;
        int n3 = point.y / 24;
        if (n2 > 31 || n3 > 31) {
            return;
        }
        this.aCn = hip.i(new o(n2, n3)).toLowerCase();
        this.dbc = new Point(n2, n3);
        this.daZ.setText(this.aCn.toLowerCase() + " :: " + this.JN.get(this.aCn.toLowerCase()));
    }

    private void XM() {
        int n2;
        int n3;
        this.daL.removeAll();
        String[][] stringArray = this.XP();
        ArrayList[][] arrayListArray = new ArrayList[1][1];
        for (n3 = 0; n3 < 1; ++n3) {
            for (n2 = 0; n2 < 1; ++n2) {
                String string = this.ev(stringArray[n3][n2]);
                arrayListArray[n3][n2] = this.ew(string);
            }
        }
        n3 = 0;
        n2 = 0;
        for (int i2 = 0; i2 < 1; ++i2) {
            for (int i3 = 0; i3 < 1; ++i3) {
                n3 = i2 * 768;
                n2 = i3 * 768;
                Rectangle rectangle = new Rectangle(n3, n2, 768, 768);
                Rectangle rectangle2 = new Rectangle(n3, n2, 256, 256);
                jtz jtz2 = new jtz(this.ey(stringArray[i2][i3]));
                String string = this.ev(stringArray[i2][i3]);
                eyt eyt2 = new eyt(stringArray[i2][i3], this, rectangle2, jtz2, this.daW.isSelected(), this.daV.isSelected(), this.daS.isSelected(), this.daT.isSelected());
                eyt2.iC(stringArray[i2][i3] + " (" + this.JN.get(string.toLowerCase()) + ")");
                eyt2.setBounds(rectangle);
                if (arrayListArray[i2][i3] != null) {
                    eyt2.ak(arrayListArray[i2][i3]);
                }
                eyt2.setSize(768, 768);
                this.daL.add(eyt2);
            }
        }
        this.daL.revalidate();
        this.daL.repaint();
        this.dbj = false;
    }

    private String ev(String string) {
        String string2 = "";
        String string3 = "";
        for (int i2 = 0; i2 < string.toCharArray().length; ++i2) {
            boolean bl2 = Character.isLetter(string.toCharArray()[i2]);
            if (bl2) {
                string2 = string2 + string.toCharArray()[i2];
                continue;
            }
            string3 = string3 + string.toCharArray()[i2];
        }
        if (Integer.parseInt(string3) < 10) {
            string = string2 + "0" + string3;
        }
        return string;
    }

    protected void XN() {
        this.daL.removeAll();
        if (this.dbd == null) {
            hen hen2 = new hen(this, null);
            ezx ezx2 = new ezx(this, null);
            this.dbd = new bvq(this, null);
            this.dbd.setBounds(this.dbe.x, this.dbe.y, this.dbe.width, this.dbe.height);
            this.dbd.addMouseListener(hen2);
            this.dbd.addMouseMotionListener(ezx2);
            this.dbd.setSize(this.dbe.width, this.dbe.height);
        }
        this.daL.add(this.dbd);
        this.dbj = true;
    }

    private List ew(String string) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Map.Entry entry;
        Iterator iterator;
        Object object6;
        ArrayList arrayList = kvs.cgy();
        String string2 = (string = string.toLowerCase()) + ".lvl";
        Integer n2 = (Integer)this.dbn.get(string2);
        if (n2 == null) {
            return arrayList;
        }
        if (this.daW.isSelected() && (object6 = (List)krb.kHT.get(n2)) != null) {
            iterator = object6.iterator();
            while (iterator.hasNext()) {
                entry = (ckm)iterator.next();
                object5 = new jtz(tv + ((git)((Object)entry)).bi());
                this.tz.j((jtz)object5);
                object4 = new cq();
                ((cq)object4).c(Color.red);
                ((cq)object4).a(Color.red);
                ((cq)object4).a(SFMinimapMarker$MarkerTypes.VENDOR);
                ((cq)object4).m(((git)((Object)entry)).bi());
                object3 = new SFVector3(((git)((Object)entry)).getPosition());
                ((cq)object4).a(this.b((SFVector3)object3, string));
                ((cq)object4).b(((git)((Object)entry)).getPosition());
                ((cq)object4).n(this.tz.getVendorName());
                ((cq)object4).setRadius(10.0f);
                arrayList.add(object4);
            }
        }
        if (this.daS.isSelected() && (object6 = (List)krb.kHS.get(n2)) != null) {
            iterator = object6.iterator();
            while (iterator.hasNext()) {
                entry = (ckm)iterator.next();
                object5 = (dhi)((Object)entry);
                object4 = new auy();
                object3 = ((auy)object4).cN(((dhi)object5).bi());
                object2 = ((eal)object3).ayG();
                object = this.dbr.cdt();
                boolean bl2 = ((ArrayList)object).isEmpty();
                if (!bl2) {
                    for (Map.Entry entry2 : object2.entrySet()) {
                        String string3 = (String)entry2.getKey();
                        int n3 = hsj.bvJ().getType(string3);
                        for (int i2 = 0; i2 < ((ArrayList)object).size(); ++i2) {
                            int n4 = (Integer)((ArrayList)object).get(i2);
                            if (!hsj.bvJ().isDescendant(n3, n4)) continue;
                            bl2 = true;
                        }
                    }
                    if (!bl2) continue;
                }
                cq cq2 = new cq();
                cq2.c(Color.blue);
                cq2.a(Color.blue);
                cq2.a(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
                cq2.m(((dhi)object5).bi());
                SFVector3 sFVector3 = new SFVector3(((dhi)object5).getPosition());
                cq2.a(this.b(sFVector3, string));
                float f2 = this.dn(100.0f);
                f2 = this.dn(((eal)object3).getRadius());
                cq2.a(((eal)object3).ayG().keySet());
                cq2.setRadius(f2);
                cq2.b(((dhi)((Object)entry)).getPosition());
                cq2.n("SpawnPoint");
                arrayList.add(cq2);
            }
        }
        if (this.daV.isSelected() && (object6 = hsj.bwR()) != null && ((SFQuestTarget)object6).getChildren() != null && !((SFQuestTarget)object6).getChildren().isEmpty()) {
            iterator = ((SFQuestTarget)object6).getChildren().entrySet().iterator();
            while (iterator.hasNext()) {
                entry = iterator.next();
                object5 = (String)entry.getKey();
                object4 = (SFQuestTarget)entry.getValue();
                object3 = new cq();
                ((cq)object3).c(Color.YELLOW);
                ((cq)object3).a(Color.YELLOW);
                ((cq)object3).a(SFMinimapMarker$MarkerTypes.QUEST_ITEMS);
                ((cq)object3).m(((SFQuestTarget)object4).FileName);
                object2 = this.b(((SFQuestTarget)object4).Position.createCopy(), string);
                ((cq)object3).a((Point)object2);
                ((cq)object3).b(((SFQuestTarget)object4).Position);
                ((cq)object3).setRadius(10.0f);
                ((cq)object3).n(((SFQuestTarget)object4).DisplayName);
                arrayList.add(object3);
            }
        }
        if (this.daT.isSelected() && (iterator = (List)(object6 = krb.kHW).get(n2)) != null) {
            entry = iterator.iterator();
            while (entry.hasNext()) {
                object5 = (ckm)entry.next();
                object4 = (kjx)object5;
                object3 = ((kjx)object4).DisplayName;
                object2 = ((kjx)object4).Position;
                object = new cq();
                ((cq)object).c(Color.red);
                ((cq)object).a(Color.red);
                ((cq)object).a(SFMinimapMarker$MarkerTypes.PORTALS);
                ((cq)object).m(((kjx)object4).ResourceName);
                Point point = this.b(((SFVector3)object2).createCopy(), string);
                ((cq)object).a(point);
                ((cq)object).b((SFVector3)object2);
                ((cq)object).setRadius(10.0f);
                ((cq)object).n((String)object3);
                arrayList.add(object);
            }
        }
        return arrayList;
    }

    private void XO() {
        if (this.daU.isSelected() && this.daP.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "You need to select a resource to look for!");
            return;
        }
        o o2 = new o();
        for (int i2 = 0; i2 < this.dbg.length; ++i2) {
            for (int i3 = 0; i3 < this.dbg.length; ++i3) {
                o2.a(i2);
                o2.b(i3);
                String string = hip.i(o2);
                boolean bl2 = this.ex(string.toLowerCase());
                this.dbg[i2][i3] = !bl2 ? 1 : 0;
            }
        }
    }

    private boolean ex(String string) {
        Object object;
        Object object2;
        Iterator iterator22;
        List list;
        Object object3;
        string = string.toLowerCase();
        if (this.dbo == null) {
            this.dbo = (lob)this.fx.br(bvd.cZo);
        }
        assert (this.dbo != null);
        String string2 = string + ".lvl";
        if (this.daR.isSelected() && (object3 = (List)this.dbk.get(string)) != null && !object3.isEmpty()) {
            return true;
        }
        object3 = (Integer)this.dbn.get(string2);
        if (object3 == null) {
            return false;
        }
        List list2 = (List)krb.kHS.get(object3);
        if (this.daS.isSelected() && list2 != null && !list2.isEmpty()) {
            list = this.dbr.cdt();
            if (((ArrayList)list).isEmpty()) {
                return true;
            }
            for (Iterator iterator22 : list2) {
                dhi object4 = (dhi)((Object)iterator22);
                object2 = new auy();
                object = ((auy)object2).cN(object4.bi());
                Map map2 = ((eal)object).ayG();
                for (Map.Entry entry : map2.entrySet()) {
                    String string3 = (String)entry.getKey();
                    int n2 = hsj.bvJ().getType(string3);
                    for (int i2 = 0; i2 < ((ArrayList)list).size(); ++i2) {
                        int n3 = (Integer)((ArrayList)list).get(i2);
                        if (!hsj.bvJ().isDescendant(n2, n3)) continue;
                        return true;
                    }
                }
            }
        }
        list = (List)krb.kHT.get(object3);
        if (this.daW.isSelected() && list != null && !list.isEmpty()) {
            return true;
        }
        SFQuestTarget sFQuestTarget = hsj.bwR();
        if (this.daV.isSelected() && sFQuestTarget != null && sFQuestTarget.getChildren() != null && !sFQuestTarget.getChildren().isEmpty()) {
            for (Map.Entry entry : sFQuestTarget.getChildren().entrySet()) {
                object2 = ((SFQuestTarget)entry.getValue()).Tile;
                object = (Integer)this.dbn.get((String)object2 + ".lvl");
                if (object != null) {
                    int n4 = (Integer)object;
                    if (n4 != (Integer)object3) continue;
                    return true;
                }
                JOptionPane.showMessageDialog(this, "QTTileID :" + (String)object2 + " Filename :" + ((SFQuestTarget)entry.getValue()).FileName);
            }
        }
        iterator22 = (List)krb.kHW.get(object3);
        return this.daT.isSelected() && iterator22 != null && !iterator22.isEmpty();
    }

    private float dn(float f2) {
        return f2 / (hip.idN.getX() / 768.0f);
    }

    private Point b(SFVector3 sFVector3, String string) {
        SFVector3 sFVector32 = hip.lI(string);
        SFVector3 sFVector33 = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
        sFVector3.subtract(sFVector32);
        int n2 = (int)(sFVector3.getX() / (hip.idN.getX() / 768.0f));
        int n3 = 768 - (int)(sFVector3.getZ() / (hip.idN.getZ() / 768.0f));
        sFVector3 = sFVector33;
        return new Point(n2, n3);
    }

    private String[][] XP() {
        String string = "[a-f]{1}";
        String string2 = this.aCn.substring(0, 1);
        String string3 = this.aCn.substring(1, 2);
        int n2 = 2;
        if (!Pattern.matches("[a-f]{1}", string3)) {
            string3 = null;
            n2 = 1;
        }
        String string4 = this.aCn.substring(0, n2).toUpperCase();
        int n3 = 0;
        int n4 = Integer.parseInt(this.aCn.substring(n2, this.aCn.length()));
        String[] stringArray = hip.ilr;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!string4.equalsIgnoreCase(stringArray[i2])) continue;
            n3 = i2;
            break;
        }
        String[][] stringArray2 = new String[1][1];
        for (int i3 = 0; i3 < 1; ++i3) {
            for (int i4 = 0; i4 < 1; ++i4) {
                stringArray2[i3][i4] = stringArray[n3 + i3] + (n4 + i4);
            }
        }
        return stringArray2;
    }

    private String ey(String string) {
        String string2 = hip.igT + "worldbuilder/" + "minimap-bmps" + "/" + "gui_minimap_tile_";
        string = this.ev(string);
        return string2 + string + ".jpg";
    }

    public void a(cq cq2) {
        this.daJ.setText(cq2.bg().name());
        this.daG.setText(cq2.bi());
        this.daI.setText(cq2.bm().toString());
        this.daH.setText(cq2.getObjectName());
        this.daM.setListData(cq2.bn().toArray());
        this.dbp.clear();
        this.daK.setListData(this.dbp);
        this.dbq.clear();
        this.daX.setListData(this.dbq);
    }

    public void b(cq cq2) {
        cwp cwp2 = new cwp();
        cwp2.setGUID(new SFGUID(0, 0, 0));
        cwp2.setPosition(new SFVector3());
        cwp2.setRotation(new jei());
        cwp2.gf(cq2.bi());
        jak jak2 = new jak(cwp2);
        jak2.a(this.fx);
        this.fx.aVC().add(jak2);
        jak2.setVisible(true);
    }

    public void c(cq cq2) {
        egm egm2 = new egm(cq2.bi());
        egm2.a(this.fx);
        this.fx.aVC().add(egm2);
        egm2.setVisible(true);
    }

    private void XQ() {
        hok hok2 = new hok((Frame)this.fx, false, this);
        hok2.dq(true);
        hok2.setLocationRelativeTo(this);
        hok2.setVisible(true);
    }

    private void XR() {
        int n2;
        if (this.dbm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Resource To Mesh mapping is empty. You need to rebuild it!");
            return;
        }
        if (!this.dbl.isEmpty() && (n2 = JOptionPane.showConfirmDialog(this, "Resouroce information already build. Are you sure you want to redo it?")) != 0) {
            return;
        }
        this.XU();
    }

    private void XS() {
        int n2;
        if (!this.dbm.isEmpty() && (n2 = JOptionPane.showConfirmDialog(this, "Resouroce to Mesh Map exists. Are you sure you want to rescan the files?")) != 0) {
            return;
        }
        this.dbm.clear();
        kgx kgx2 = new kgx(this);
        kgx2.start();
    }

    private void XT() {
        mi mi2 = new mi(null, false);
        mi2.setLocationRelativeTo(this.fx);
        mi2.ac("Building ResourceToMeshMap");
        mi2.setVisible(true);
        jtz jtz2 = new jtz(hip.igT + "xml/");
        ArrayList arrayList = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList, true);
        mi2.b(0, arrayList.size(), "Got Files..");
        int n2 = 0;
        for (jtz jtz3 : arrayList) {
            ++n2;
            rq rq2 = new rq();
            if (jtz3.isDirectory()) {
                mi2.b(n2, arrayList.size(), "File is Directory: " + jtz3.getAbsolutePath());
                continue;
            }
            String string = rq2.s(jtz3);
            if (string == null) {
                dkh.c(5, this.getClass().getSimpleName(), "buildResourceToMeshMap() : NULL resource for file -> " + jtz3.getName());
                mi2.b(n2, arrayList.size(), "File has no resource node: " + jtz3.getAbsolutePath());
                continue;
            }
            String string2 = jtz3.getAbsolutePath().toLowerCase();
            Set set = (Set)this.dbm.get(string);
            if (set == null) {
                set = kvs.cgA();
                this.dbm.put(string, set);
            }
            string2 = string2.substring(jtz2.getAbsolutePath().length());
            set.add(string2);
            mi2.b(n2, arrayList.size(), "Got: " + string2);
        }
        mi2.b(n2, arrayList.size(), "FINISHED!");
        mi2.ac("Building ResourceToMeshMap\n\nFINISHED!");
        cyq cyq2 = new cyq();
        cyq2.a(this.dbm);
    }

    private void XU() {
        this.dbl.clear();
        jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/");
        ArrayList arrayList = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new cv(), arrayList, false);
        ktd ktd2 = new ktd();
        for (jtz jtz3 : arrayList) {
            String string = jtz3.getName().toLowerCase();
            Set set = kvs.cgA();
            this.dbl.put(string, set);
            ArrayList arrayList2 = kvs.cgy();
            kqo.a(jtz3, (FileFilter)new fyp("xml"), arrayList2, false);
            for (jtz jtz4 : arrayList2) {
                Map map2;
                if (!jtz4.isFile() || !jtz4.exists() || (map2 = ktd2.f(jtz4, false)) == null) continue;
                for (kof kof2 : map2.values()) {
                    String string2 = kof2.getObjectDescriptionFilename();
                    if (string2 == null || string2.equals("") || string2.equals("n/a")) continue;
                    set.add(string2.toLowerCase());
                }
            }
        }
        cpm cpm2 = new cpm();
        cpm2.a(this.dbl);
    }

    public void a(boolean[] blArray, boolean bl2) {
        this.daN.setEnabled(false);
        this.daO.setEnabled(false);
        this.dbs = blArray[0];
        this.dbt = blArray[1];
        this.dbu = blArray[2];
        this.dbv = blArray[3];
        this.daW.setSelected(this.dbs);
        this.daW.setEnabled(this.dbs);
        this.daS.setSelected(this.dbt);
        this.daS.setEnabled(this.dbt);
        this.daV.setSelected(this.dbu);
        this.daV.setEnabled(this.dbu);
        this.daT.setSelected(this.dbv);
        this.daT.setEnabled(this.dbv);
        this.dbw = bl2;
        this.XX();
    }

    public void e(boolean[] blArray) {
        this.daN.setEnabled(false);
        this.daO.setEnabled(false);
        this.dbs = blArray[0];
        this.dbt = blArray[1];
        this.dbu = blArray[2];
        this.dbv = blArray[3];
        this.daW.setSelected(this.dbs);
        this.daW.setEnabled(this.dbs);
        this.daS.setSelected(this.dbt);
        this.daS.setEnabled(this.dbt);
        this.daV.setSelected(this.dbu);
        this.daV.setEnabled(this.dbu);
        this.daT.setSelected(this.dbv);
        this.daT.setEnabled(this.dbv);
        this.dbw = true;
        this.XX();
    }

    public SFQuestMarkerUtil XV() {
        SFQuestMarkerUtil sFQuestMarkerUtil = null;
        if (!(this.daG.getText() == null || this.daG.getText().trim().equals("") || this.daI.getText() == null || this.daI.getText().trim().equals("") || this.daH.getText() == null || this.daI.getText().trim().equals(""))) {
            String string;
            String string2 = this.daJ.getText();
            sFQuestMarkerUtil = new SFQuestMarkerUtil();
            sFQuestMarkerUtil.setPosition(SFVector3.parseVector3(this.daI.getText()));
            sFQuestMarkerUtil.setMarkerTargetType(string2);
            sFQuestMarkerUtil.setFileName(this.daG.getText());
            sFQuestMarkerUtil.Caption = string2.equals(SFMinimapMarker$MarkerTypes.VENDOR.name()) || string2.equals(SFMinimapMarker$MarkerTypes.QUEST_ITEMS.name()) ? this.daH.getText() : (string2.equals(SFMinimapMarker$MarkerTypes.SPAWN_POINT.name()) ? (string = this.daM.getModel().getElementAt(0).toString()) : this.daH.getText());
        }
        return sFQuestMarkerUtil;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    @Override
    public void aT(String string) {
        this.daP.setText(string);
    }

    private void XW() {
        this.dbr = new kom((Frame)this.fx, true);
        this.dbr.setLocationRelativeTo(this);
        this.dbr.setResizable(false);
    }

    private void XX() {
        bse bse2 = new bse(this, null);
        bse2.start();
    }

    private void XY() {
        this.dbr.setVisible(true);
        this.XX();
    }

    private void dO(boolean bl2) {
        if (!bl2) {
            this.setCursor(new Cursor(3));
        } else {
            this.setCursor(new Cursor(0));
        }
        this.daM.setEnabled(bl2);
        this.daK.setEnabled(bl2);
        this.daX.setEnabled(bl2);
        if (bl2) {
            this.daW.setEnabled(this.dbs);
            this.daS.setEnabled(this.dbt);
            this.daV.setEnabled(this.dbu);
            this.daT.setEnabled(this.dbv);
            this.daY.setEnabled(this.dbt);
        }
        this.daQ.setEnabled(bl2);
        this.dbd.setEnabled(bl2);
    }

    public boolean XZ() {
        return this.dbw;
    }

    static /* synthetic */ void a(bwc bwc2, ActionEvent actionEvent) {
        bwc2.an(actionEvent);
    }

    static /* synthetic */ void b(bwc bwc2, ActionEvent actionEvent) {
        bwc2.al(actionEvent);
    }

    static /* synthetic */ void c(bwc bwc2, ActionEvent actionEvent) {
        bwc2.ao(actionEvent);
    }

    static /* synthetic */ void d(bwc bwc2, ActionEvent actionEvent) {
        bwc2.aq(actionEvent);
    }

    static /* synthetic */ void e(bwc bwc2, ActionEvent actionEvent) {
        bwc2.ar(actionEvent);
    }

    static /* synthetic */ void f(bwc bwc2, ActionEvent actionEvent) {
        bwc2.ap(actionEvent);
    }

    static /* synthetic */ void g(bwc bwc2, ActionEvent actionEvent) {
        bwc2.am(actionEvent);
    }

    static /* synthetic */ void h(bwc bwc2, ActionEvent actionEvent) {
        bwc2.au(actionEvent);
    }

    static /* synthetic */ void i(bwc bwc2, ActionEvent actionEvent) {
        bwc2.as(actionEvent);
    }

    static /* synthetic */ void j(bwc bwc2, ActionEvent actionEvent) {
        bwc2.at(actionEvent);
    }

    static /* synthetic */ JList a(bwc bwc2) {
        return bwc2.daM;
    }

    static /* synthetic */ Vector b(bwc bwc2) {
        return bwc2.dbp;
    }

    static /* synthetic */ JList c(bwc bwc2) {
        return bwc2.daK;
    }

    static /* synthetic */ Vector d(bwc bwc2) {
        return bwc2.dbq;
    }

    static /* synthetic */ JList e(bwc bwc2) {
        return bwc2.daX;
    }

    static /* synthetic */ void f(bwc bwc2) {
        bwc2.XT();
    }

    static /* synthetic */ void g(bwc bwc2) {
        bwc2.XO();
    }

    static /* synthetic */ boolean h(bwc bwc2) {
        return bwc2.dbj;
    }

    static /* synthetic */ void i(bwc bwc2) {
        bwc2.XM();
    }

    static /* synthetic */ void a(bwc bwc2, boolean bl2) {
        bwc2.dO(bl2);
    }

    static /* synthetic */ BufferedImage j(bwc bwc2) {
        return bwc2.dba;
    }

    static /* synthetic */ boolean k(bwc bwc2) {
        return bwc2.dbh;
    }

    static /* synthetic */ int[][] l(bwc bwc2) {
        return bwc2.dbg;
    }

    static /* synthetic */ Color m(bwc bwc2) {
        return bwc2.dbf;
    }

    static /* synthetic */ boolean n(bwc bwc2) {
        return bwc2.dbb;
    }

    static /* synthetic */ Point o(bwc bwc2) {
        return bwc2.dbc;
    }

    static /* synthetic */ Color p(bwc bwc2) {
        return bwc2.dK;
    }

    static /* synthetic */ Color a(bwc bwc2, Color color) {
        bwc2.dK = color;
        return bwc2.dK;
    }

    static /* synthetic */ bvq q(bwc bwc2) {
        return bwc2.dbd;
    }

    static /* synthetic */ void a(bwc bwc2, Point point) {
        bwc2.d(point);
    }

    static /* synthetic */ boolean b(bwc bwc2, boolean bl2) {
        bwc2.dbb = bl2;
        return bwc2.dbb;
    }
}

