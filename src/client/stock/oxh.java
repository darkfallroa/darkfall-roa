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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class oxh
extends JInternalFrame
implements njc {
    private JTextField byyp;
    private JTextField byyq;
    private JTextField byyr;
    private JTextField byys;
    JList byyt;
    private JPanel bxtz;
    JList byyu;
    private JButton byyv;
    private JButton byyw;
    private JTextField byyx;
    private JButton byyy;
    private JCheckBox byyz;
    private JCheckBox byza;
    private JCheckBox byzb;
    private JCheckBox byzc;
    private JCheckBox byzd;
    private JCheckBox byze;
    JList byzf;
    private JButton byzg;
    private JTextField byzh;
    private JLabel icj;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JPanel ibj;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JScrollPane bxao;
    private nvt bwdk;
    BufferedImage byxu = null;
    boolean byya = false;
    Point byxw = null;
    oxv byzi = null;
    private Rectangle byxx = new Rectangle(0, 0, 768, 768);
    private Map kyi = null;
    Color byhr = new Color(1, 0, 0);
    Color byxy = new Color(1.0f, 0.0f, 0.0f, 0.3f);
    int[][] byzj = new int[32][32];
    boolean byxz = true;
    private static final int byzk = 24;
    boolean byzl;
    private String aah = "";
    private Map oyd = ner.rzk();
    private Map byzm = ner.rzk();
    private Map byzn = ner.rzk();
    private final Map byzo = ner.rzk();
    private cfq byzp;
    Vector byzq = new Vector();
    Vector byzr = new Vector();
    private static final String byzs = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
    private final pki byzt = new pki();
    private otw byzu = null;
    private boolean byzv = true;
    private boolean byzw = true;
    private boolean byzx = true;
    private boolean byzy = true;
    private boolean byzz = false;

    public oxh(nvt nvt2) {
        this.bwdk = nvt2;
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.byzh = new JTextField();
        this.bxtz = new JPanel();
        this.bwcg = new JPanel();
        this.ibj = new JPanel();
        this.byyw = new JButton();
        this.byyv = new JButton();
        this.ibi = new JPanel();
        this.byyy = new JButton();
        this.hzx = new JLabel();
        this.byyx = new JTextField();
        this.bwcf = new JPanel();
        this.byze = new JCheckBox();
        this.byza = new JCheckBox();
        this.byyz = new JCheckBox();
        this.byzc = new JCheckBox();
        this.byzd = new JCheckBox();
        this.byzb = new JCheckBox();
        this.byzg = new JButton();
        this.bwih = new JPanel();
        this.icj = new JLabel();
        this.byyp = new JTextField();
        this.bwce = new JLabel();
        this.byys = new JTextField();
        this.bphl = new JLabel();
        this.byyr = new JTextField();
        this.bphm = new JLabel();
        this.byyq = new JTextField();
        this.hzy = new JScrollPane();
        this.byyu = new JList();
        this.hzz = new JScrollPane();
        this.byyt = new JList();
        this.bxao = new JScrollPane();
        this.byzf = new JList();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("World overview");
        this.setMaximumSize(new Dimension(1038, 851));
        this.setMinimumSize(new Dimension(1038, 851));
        this.byzh.setEditable(false);
        this.byzh.setText("Status..");
        this.byzh.setToolTipText("Statusbar will give info about current status of the dialog");
        this.bxtz.setBorder(BorderFactory.createEtchedBorder());
        this.bxtz.setMaximumSize(new Dimension(768, 768));
        this.bxtz.setMinimumSize(new Dimension(768, 768));
        this.bxtz.setPreferredSize(new Dimension(768, 768));
        this.bxtz.setRequestFocusEnabled(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bxtz);
        this.bxtz.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 764, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 764, Short.MAX_VALUE));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 0, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(0, 804, Short.MAX_VALUE));
        this.ibj.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 51), new Color(0, 0, 0)), "Search for Resource", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.byyw.setText("Scan Tiles");
        this.byyw.setToolTipText("This needs to be done before the map can show resources on tiles");
        this.byyw.setEnabled(false);
        this.byyw.addActionListener(new oxi(this));
        this.byyv.setText("Scan Meshes for Resource mapping");
        this.byyv.setEnabled(false);
        this.byyv.addActionListener(new oxm(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.byyv).addPreferredGap(0).add((Component)this.byyw).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.byyv).add((Component)this.byyw)));
        this.ibi.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 51), new Color(0, 0, 0)), "Search for Resource", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.byyy.setText("Select");
        this.byyy.setEnabled(false);
        this.byyy.addActionListener(new oxn(this));
        this.hzx.setText("Resource:");
        this.hzx.setEnabled(false);
        this.byyx.setEnabled(false);
        GroupLayout groupLayout4 = new GroupLayout((Container)this.ibi);
        this.ibi.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.hzx).addPreferredGap(0).add((Component)this.byyx, -1, 158, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.byyy).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.byyx, -2, -1, -2).add((Component)this.hzx).add((Component)this.byyy)));
        this.bwcf.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 0, 0), new Color(0, 0, 0)), "Display options", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.byze.setText("Vendors");
        this.byze.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byze.setMargin(new Insets(0, 0, 0, 0));
        this.byze.addActionListener(new oxo(this));
        this.byza.setText("Monster Spawn points");
        this.byza.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byza.setMargin(new Insets(0, 0, 0, 0));
        this.byza.addActionListener(new oxp(this));
        this.byyz.setText("Cities");
        this.byyz.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byyz.setEnabled(false);
        this.byyz.setMargin(new Insets(0, 0, 0, 0));
        this.byyz.addActionListener(new oxq(this));
        this.byzc.setText("Selected Resources");
        this.byzc.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byzc.setEnabled(false);
        this.byzc.setMargin(new Insets(0, 0, 0, 0));
        this.byzc.addActionListener(new oxr(this));
        this.byzd.setText("Target Quest Items");
        this.byzd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byzd.setMargin(new Insets(0, 0, 0, 0));
        this.byzd.addActionListener(new oxs(this));
        this.byzb.setText("Dungeon Portals");
        this.byzb.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byzb.setMargin(new Insets(0, 0, 0, 0));
        this.byzb.addActionListener(new oxt(this));
        this.byzg.setText("Configure");
        this.byzg.addActionListener(new oxj(this));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.byza).addPreferredGap(0).add((Component)this.byzg, -1, 91, Short.MAX_VALUE)).add((Component)this.byzd).add((Component)this.byzb).add((Component)this.byyz).add((Component)this.byzc).add((Component)this.byze, -2, 150, -2)).addContainerGap()));
        groupLayout5.linkSize(new Component[]{this.byyz, this.byza, this.byzb, this.byzc, this.byzd}, 1);
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.byze).addPreferredGap(0).add((GroupLayout.Group)groupLayout5.createParallelGroup(3).add((Component)this.byza).add((Component)this.byzg)).addPreferredGap(0).add((Component)this.byzd).addPreferredGap(0, 8, Short.MAX_VALUE).add((Component)this.byzb).addPreferredGap(0).add((Component)this.byyz).addPreferredGap(0).add((Component)this.byzc).addContainerGap()));
        groupLayout5.linkSize(new Component[]{this.byyz, this.byza, this.byzb, this.byzc, this.byzd, this.byze}, 2);
        this.bwih.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(new Color(102, 51, 0), new Color(0, 0, 0)), "Dynamic Object properties", 0, 0, new Font("Tahoma", 0, 11), new Color(51, 51, 255)));
        this.icj.setText("Filename:");
        this.byyp.setEditable(false);
        this.bwce.setText("Type:");
        this.byys.setEditable(false);
        this.bphl.setText("Position:");
        this.byyr.setEditable(false);
        this.bphm.setText("Name:");
        this.byyq.setEditable(false);
        this.hzy.setBorder(BorderFactory.createTitledBorder("Monsters"));
        this.hzy.setViewportView(this.byyu);
        this.hzz.setBorder(BorderFactory.createTitledBorder("Loot"));
        this.hzz.setViewportView(this.byyt);
        this.bxao.setBorder(BorderFactory.createTitledBorder("Skinning Items"));
        this.bxao.setViewportView(this.byzf);
        GroupLayout groupLayout6 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(2).add(1, (Component)this.hzz, -1, 288, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.bwce).add((Component)this.bphl, -2, 56, -2).add((Component)this.icj).add(2, (Component)this.bphm, -1, 70, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(1, false).add((Component)this.byyp).add((Component)this.byys, -1, 213, Short.MAX_VALUE).add((Component)this.byyq).add((Component)this.byyr, -1, 214, Short.MAX_VALUE))).add((Component)this.hzy, -1, 288, Short.MAX_VALUE).add((Component)this.bxao, -1, 288, Short.MAX_VALUE)).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.bwce).add((Component)this.byys, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.icj).add((Component)this.byyp, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.bphl).add((Component)this.byyr, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout6.createParallelGroup(3).add((Component)this.bphm).add((Component)this.byyq, -2, -1, -2)).addPreferredGap(0).add((Component)this.hzy, -2, 78, -2).addPreferredGap(0).add((Component)this.hzz, -2, 115, -2).addPreferredGap(0).add((Component)this.bxao, -1, 130, Short.MAX_VALUE)));
        groupLayout6.linkSize(new Component[]{this.byyp, this.byyq, this.byyr, this.byys}, 2);
        GroupLayout groupLayout7 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((GroupLayout.Group)groupLayout7.createParallelGroup(2).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.bxtz, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((Component)this.bwih, 0, -1, Short.MAX_VALUE).add((Component)this.ibi, -1, -1, Short.MAX_VALUE).add((Component)this.bwcf, -1, 310, Short.MAX_VALUE).add(2, (Component)this.ibj, -1, -1, Short.MAX_VALUE))).add((Component)this.byzh, -1, 1084, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE)));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((Component)this.bwcg, -2, -1, -2).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((GroupLayout.Group)groupLayout7.createParallelGroup(1, false).add((Component)this.bxtz, -2, -1, -2).add(2, (GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.bwih, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.ibi, -2, -1, -2).add(10, 10, 10).add((Component)this.ibj, -2, -1, -2))).addPreferredGap(0).add((Component)this.byzh, -2, -1, -2)));
        this.pack();
    }

    void aen(ActionEvent actionEvent) {
        this.ttv();
    }

    void aeo(ActionEvent actionEvent) {
        this.tua();
    }

    void aep(ActionEvent actionEvent) {
        this.ttu();
    }

    void aeq(ActionEvent actionEvent) {
        this.ttt();
    }

    void aer(ActionEvent actionEvent) {
        this.tua();
    }

    void aes(ActionEvent actionEvent) {
        this.tua();
    }

    void aet(ActionEvent actionEvent) {
        this.tua();
    }

    void aeu(ActionEvent actionEvent) {
        this.tua();
    }

    void aev(ActionEvent actionEvent) {
        this.tub();
    }

    void aew(ActionEvent actionEvent) {
        this.tua();
    }

    private void tes() {
        this.ttz();
        this.tto();
        this.byze.setEnabled(this.byzv);
        this.byza.setEnabled(this.byzw);
        this.byzd.setEnabled(this.byzx);
        this.byzb.setEnabled(this.byzy);
        this.byze.setSelected(this.byzv);
        this.byza.setSelected(this.byzw);
        this.byzd.setSelected(this.byzx);
        this.byzb.setSelected(this.byzy);
        try {
            this.byxu = ImageIO.read(new lqo(SFDarkfallConfig.bprh + "worldbuilder/worldmap_vendor.jpg"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.kyi = SFGamelogicInfo.sdw();
        this.ttq();
        lts lts2 = new lts();
        this.oyd = lts2.qor();
        this.bxtz.add(this.byzi);
        oxu oxu2 = new oxu(this);
        new Thread(oxu2).start();
        this.ttr();
        pxs pxs2 = new pxs();
        this.byzn = pxs2.qoe();
        pxy pxy2 = new pxy();
        this.byzm = pxy2.qoe();
        this.byyu.addMouseListener(new oxk(this));
    }

    private void tto() {
        Map map2 = ahe.dhd;
        for (cgb cgb2 : map2.values()) {
            List list = cgb2.fux();
            for (cfp cfp2 : list) {
                this.byzo.put(cfp2.fuc(), cfp2.fud());
            }
        }
    }

    void aaj(Point point) {
        int n = point.x / 24;
        int n2 = point.y / 24;
        if (n > 31 || n2 > 31) {
            return;
        }
        this.aah = SFDarkfallConfig.aag(new ngk(n, n2)).toLowerCase();
        this.byxw = new Point(n, n2);
        this.byzh.setText(this.aah.toLowerCase() + " :: " + String.valueOf(this.kyi.get(this.aah.toLowerCase())));
    }

    void ttp() {
        int n;
        int n2;
        this.bxtz.removeAll();
        String[][] stringArray = this.tts();
        ArrayList[][] arrayListArray = new ArrayList[1][1];
        for (n2 = 0; n2 < 1; ++n2) {
            for (n = 0; n < 1; ++n) {
                String string = this.bws(stringArray[n2][n]);
                arrayListArray[n2][n] = this.bwt(string);
            }
        }
        n2 = 0;
        n = 0;
        for (int i = 0; i < 1; ++i) {
            for (int j = 0; j < 1; ++j) {
                n2 = i * 768;
                n = j * 768;
                Rectangle rectangle = new Rectangle(n2, n, 768, 768);
                Rectangle rectangle2 = new Rectangle(n2, n, 256, 256);
                lqo lqo2 = new lqo(this.bwr(stringArray[i][j]));
                String string = this.bws(stringArray[i][j]);
                oqd oqd2 = new oqd(stringArray[i][j], this, rectangle2, lqo2, this.byze.isSelected(), this.byzd.isSelected(), this.byza.isSelected(), this.byzb.isSelected());
                oqd2.bwj(stringArray[i][j] + " (" + String.valueOf(this.kyi.get(string.toLowerCase())) + ")");
                oqd2.setBounds(rectangle);
                if (arrayListArray[i][j] != null) {
                    oqd2.agj(arrayListArray[i][j]);
                }
                oqd2.setSize(768, 768);
                this.bxtz.add(oqd2);
            }
        }
        this.bxtz.revalidate();
        this.bxtz.repaint();
        this.byzl = false;
    }

    private String bws(String object) {
        Object object2 = "";
        Object object3 = "";
        for (int i = 0; i < ((String)object).toCharArray().length; ++i) {
            boolean bl = Character.isLetter(((String)object).toCharArray()[i]);
            if (bl) {
                object2 = (String)object2 + ((String)object).toCharArray()[i];
                continue;
            }
            object3 = (String)object3 + ((String)object).toCharArray()[i];
        }
        if (Integer.parseInt((String)object3) < 10) {
            object = (String)object2 + "0" + (String)object3;
        }
        return object;
    }

    protected void ttq() {
        this.bxtz.removeAll();
        if (this.byzi == null) {
            oxw oxw2 = new oxw(this);
            oxx oxx2 = new oxx(this);
            this.byzi = new oxv(this);
            this.byzi.setBounds(this.byxx.x, this.byxx.y, this.byxx.width, this.byxx.height);
            this.byzi.addMouseListener(oxw2);
            this.byzi.addMouseMotionListener(oxx2);
            this.byzi.setSize(this.byxx.width, this.byxx.height);
        }
        this.bxtz.add(this.byzi);
        this.byzl = true;
    }

    private List bwt(String string) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Map.Entry entry;
        Iterator iterator;
        Object object6;
        ArrayList arrayList = ner.rzj();
        String string2 = (string = string.toLowerCase()) + ".lvl";
        Integer n = (Integer)this.byzo.get(string2);
        if (n == null) {
            return arrayList;
        }
        if (this.byze.isSelected() && (object6 = (List)ahe.dgw.get(n)) != null) {
            iterator = object6.iterator();
            while (iterator.hasNext()) {
                entry = (SFLevelObject)iterator.next();
                object5 = new lqo(byzs + ((cfv)((Object)entry)).fum());
                this.byzt.abv((lqo)object5);
                object4 = new SFMinimapMarker();
                ((SFMinimapMarker)object4).aaf(Color.red);
                ((SFMinimapMarker)object4).aad(Color.red);
                ((SFMinimapMarker)object4).aaa(SFMinimapMarker$MarkerTypes.VENDOR);
                ((SFMinimapMarker)object4).amd(((cfv)((Object)entry)).fum());
                object3 = new SFVector3(((cfv)((Object)entry)).getPosition());
                ((SFMinimapMarker)object4).aai(this.aac((SFVector3)object3, string));
                ((SFMinimapMarker)object4).ala(((cfv)((Object)entry)).getPosition());
                ((SFMinimapMarker)object4).aaj(this.byzt.fge());
                ((SFMinimapMarker)object4).setRadius(10.0f);
                arrayList.add(object4);
            }
        }
        if (this.byza.isSelected() && (object6 = (List)ahe.dgv.get(n)) != null) {
            iterator = object6.iterator();
            while (iterator.hasNext()) {
                entry = (SFLevelObject)iterator.next();
                object5 = (cfz)((Object)entry);
                object4 = new luy();
                object3 = ((luy)object4).bis(((cfz)object5).fum());
                object2 = ((SFAISpawnpoint)object3).dia();
                object = this.byzu.tru();
                boolean bl = ((ArrayList)object).isEmpty();
                if (!bl) {
                    for (Map.Entry entry2 : object2.entrySet()) {
                        String string3 = (String)entry2.getKey();
                        int n2 = SFGamelogicInfo.sby().arm(string3);
                        for (int i = 0; i < ((ArrayList)object).size(); ++i) {
                            int n3 = (Integer)((ArrayList)object).get(i);
                            if (!SFGamelogicInfo.sby().adz(n2, n3)) continue;
                            bl = true;
                        }
                    }
                    if (!bl) continue;
                }
                SFMinimapMarker sFMinimapMarker = new SFMinimapMarker();
                sFMinimapMarker.aaf(Color.blue);
                sFMinimapMarker.aad(Color.blue);
                sFMinimapMarker.aaa(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
                sFMinimapMarker.amd(((cfz)object5).fum());
                SFVector3 sFVector3 = new SFVector3(((cfz)object5).getPosition());
                sFMinimapMarker.aai(this.aac(sFVector3, string));
                float f = this.bah(100.0f);
                f = this.bah(((SFAISpawnpoint)object3).dij());
                sFMinimapMarker.abg(((SFAISpawnpoint)object3).dia().keySet());
                sFMinimapMarker.setRadius(f);
                sFMinimapMarker.ala(((cfz)((Object)entry)).getPosition());
                sFMinimapMarker.aaj("SpawnPoint");
                arrayList.add(sFMinimapMarker);
            }
        }
        if (this.byzd.isSelected() && (object6 = SFGamelogicInfo.set()) != null && ((SFQuestTarget)object6).getChildren() != null && !((SFQuestTarget)object6).getChildren().isEmpty()) {
            iterator = ((SFQuestTarget)object6).getChildren().entrySet().iterator();
            while (iterator.hasNext()) {
                entry = iterator.next();
                object5 = (String)entry.getKey();
                object4 = (SFQuestTarget)entry.getValue();
                object3 = new SFMinimapMarker();
                ((SFMinimapMarker)object3).aaf(Color.YELLOW);
                ((SFMinimapMarker)object3).aad(Color.YELLOW);
                ((SFMinimapMarker)object3).aaa(SFMinimapMarker$MarkerTypes.QUEST_ITEMS);
                ((SFMinimapMarker)object3).amd(((SFQuestTarget)object4).FileName);
                object2 = this.aac(((SFQuestTarget)object4).Position.createCopy(), string);
                ((SFMinimapMarker)object3).aai((Point)object2);
                ((SFMinimapMarker)object3).ala(((SFQuestTarget)object4).Position);
                ((SFMinimapMarker)object3).setRadius(10.0f);
                ((SFMinimapMarker)object3).aaj(((SFQuestTarget)object4).DisplayName);
                arrayList.add(object3);
            }
        }
        if (this.byzb.isSelected() && (iterator = (List)(object6 = ahe.dha).get(n)) != null) {
            entry = iterator.iterator();
            while (entry.hasNext()) {
                object5 = (SFLevelObject)entry.next();
                object4 = (cfx)object5;
                object3 = ((cfx)object4).DisplayName;
                object2 = ((cfx)object4).Position;
                object = new SFMinimapMarker();
                ((SFMinimapMarker)object).aaf(Color.red);
                ((SFMinimapMarker)object).aad(Color.red);
                ((SFMinimapMarker)object).aaa(SFMinimapMarker$MarkerTypes.PORTALS);
                ((SFMinimapMarker)object).amd(((cfx)object4).ResourceName);
                Point point = this.aac(((SFVector3)object2).createCopy(), string);
                ((SFMinimapMarker)object).aai(point);
                ((SFMinimapMarker)object).ala((SFVector3)object2);
                ((SFMinimapMarker)object).setRadius(10.0f);
                ((SFMinimapMarker)object).aaj((String)object3);
                arrayList.add(object);
            }
        }
        return arrayList;
    }

    void ttr() {
        if (this.byzc.isSelected() && this.byyx.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "You need to select a resource to look for!");
            return;
        }
        ngk ngk2 = new ngk();
        for (int i = 0; i < this.byzj.length; ++i) {
            for (int j = 0; j < this.byzj.length; ++j) {
                ngk2.dlh(i);
                ngk2.dli(j);
                String string = SFDarkfallConfig.aag(ngk2);
                boolean bl = this.bwu(string.toLowerCase());
                this.byzj[i][j] = !bl ? 1 : 0;
            }
        }
    }

    private boolean bwu(String string) {
        Object object;
        Object object2;
        Iterator iterator22;
        List list;
        Object object3;
        string = string.toLowerCase();
        if (this.byzp == null) {
            this.byzp = (cfq)this.bwdk.aad(net.bpgm);
        }
        assert (this.byzp != null);
        String string2 = string + ".lvl";
        if (this.byyz.isSelected() && (object3 = (List)this.oyd.get(string)) != null && !object3.isEmpty()) {
            return true;
        }
        object3 = (Integer)this.byzo.get(string2);
        if (object3 == null) {
            return false;
        }
        List list2 = (List)ahe.dgv.get(object3);
        if (this.byza.isSelected() && list2 != null && !list2.isEmpty()) {
            list = this.byzu.tru();
            if (((ArrayList)list).isEmpty()) {
                return true;
            }
            for (Iterator iterator22 : list2) {
                cfz object4 = (cfz)((Object)iterator22);
                object2 = new luy();
                object = ((luy)object2).bis(object4.fum());
                Map map2 = ((SFAISpawnpoint)object).dia();
                for (Map.Entry entry : map2.entrySet()) {
                    String string3 = (String)entry.getKey();
                    int n = SFGamelogicInfo.sby().arm(string3);
                    for (int i = 0; i < ((ArrayList)list).size(); ++i) {
                        int n2 = (Integer)((ArrayList)list).get(i);
                        if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
                        return true;
                    }
                }
            }
        }
        list = (List)ahe.dgw.get(object3);
        if (this.byze.isSelected() && list != null && !list.isEmpty()) {
            return true;
        }
        SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
        if (this.byzd.isSelected() && sFQuestTarget != null && sFQuestTarget.getChildren() != null && !sFQuestTarget.getChildren().isEmpty()) {
            for (Map.Entry entry : sFQuestTarget.getChildren().entrySet()) {
                int n;
                object2 = ((SFQuestTarget)entry.getValue()).Tile;
                object = (Integer)this.byzo.get((String)object2 + ".lvl");
                if (object == null || (n = ((Integer)object).intValue()) != (Integer)object3) continue;
                return true;
            }
        }
        iterator22 = (List)ahe.dha.get(object3);
        return this.byzb.isSelected() && iterator22 != null && !iterator22.isEmpty();
    }

    private float bah(float f) {
        return f / (SFDarkfallConfig.bpkg.getX() / 768.0f);
    }

    private Point aac(SFVector3 sFVector3, String string) {
        SFVector3 sFVector32 = SFDarkfallConfig.bqr(string);
        SFVector3 sFVector33 = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
        sFVector3.subtract(sFVector32);
        int n = (int)(sFVector3.getX() / (SFDarkfallConfig.bpkg.getX() / 768.0f));
        int n2 = 768 - (int)(sFVector3.getZ() / (SFDarkfallConfig.bpkg.getZ() / 768.0f));
        sFVector3 = sFVector33;
        return new Point(n, n2);
    }

    private String[][] tts() {
        String string = "[a-f]{1}";
        String string2 = this.aah.substring(0, 1);
        String string3 = this.aah.substring(1, 2);
        int n = 2;
        if (!Pattern.matches("[a-f]{1}", string3)) {
            string3 = null;
            n = 1;
        }
        String string4 = this.aah.substring(0, n).toUpperCase();
        int n2 = 0;
        int n3 = Integer.parseInt(this.aah.substring(n, this.aah.length()));
        String[] stringArray = SFDarkfallConfig.bqaz;
        for (int i = 0; i < stringArray.length; ++i) {
            if (!string4.equalsIgnoreCase(stringArray[i])) continue;
            n2 = i;
            break;
        }
        String[][] stringArray2 = new String[1][1];
        for (int i = 0; i < 1; ++i) {
            for (int j = 0; j < 1; ++j) {
                stringArray2[i][j] = stringArray[n2 + i] + (n3 + j);
            }
        }
        return stringArray2;
    }

    private String bwr(String string) {
        String string2 = SFDarkfallConfig.bprh + "worldbuilder/minimap-bmps/gui_minimap_tile_";
        string = this.bws(string);
        return string2 + string + ".jpg";
    }

    public void aaa(SFMinimapMarker sFMinimapMarker) {
        this.byys.setText(sFMinimapMarker.tpt().name());
        this.byyp.setText(sFMinimapMarker.fum());
        this.byyr.setText(sFMinimapMarker.tqa().toString());
        this.byyq.setText(sFMinimapMarker.abn());
        this.byyu.setListData(sFMinimapMarker.tqb().toArray());
        this.byzq.clear();
        this.byyt.setListData(this.byzq);
        this.byzr.clear();
        this.byzf.setListData(this.byzr);
    }

    public void aab(SFMinimapMarker sFMinimapMarker) {
        dwv dwv2 = new dwv();
        dwv2.setGUID(new SFGUID(0, 0, 0));
        dwv2.setPosition(new SFVector3());
        dwv2.setRotation(new nir());
        dwv2.asp(sFMinimapMarker.fum());
        pmr pmr2 = new pmr(dwv2);
        pmr2.aaa(this.bwdk);
        this.bwdk.tdt().add(pmr2);
        pmr2.setVisible(true);
    }

    public void aac(SFMinimapMarker sFMinimapMarker) {
        SFVendorTrainerDialog sFVendorTrainerDialog = new SFVendorTrainerDialog(sFMinimapMarker.fum());
        sFVendorTrainerDialog.aaa(this.bwdk);
        this.bwdk.tdt().add(sFVendorTrainerDialog);
        sFVendorTrainerDialog.setVisible(true);
    }

    private void ttt() {
        osa osa2 = new osa((Frame)this.bwdk, false, this);
        osa2.brj(true);
        osa2.setLocationRelativeTo(this);
        osa2.setVisible(true);
    }

    private void ttu() {
        int n;
        if (this.byzn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Resource To Mesh mapping is empty. You need to rebuild it!");
            return;
        }
        if (!this.byzm.isEmpty() && (n = JOptionPane.showConfirmDialog(this, "Resouroce information already build. Are you sure you want to redo it?")) != 0) {
            return;
        }
        this.ttx();
    }

    private void ttv() {
        int n;
        if (!this.byzn.isEmpty() && (n = JOptionPane.showConfirmDialog(this, "Resouroce to Mesh Map exists. Are you sure you want to rescan the files?")) != 0) {
            return;
        }
        this.byzn.clear();
        oxl oxl2 = new oxl(this);
        oxl2.bmb();
    }

    void ttw() {
        nzh nzh2 = new nzh(null, false);
        nzh2.setLocationRelativeTo(this.bwdk);
        nzh2.bvm("Building ResourceToMeshMap");
        nzh2.setVisible(true);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/");
        ArrayList arrayList = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList, true);
        nzh2.aai(0, arrayList.size(), "Got Files..");
        int n = 0;
        for (lqo lqo3 : arrayList) {
            ++n;
            lul lul2 = new lul();
            if (lqo3.isDirectory()) {
                nzh2.aai(n, arrayList.size(), "File is Directory: " + lqo3.getAbsolutePath());
                continue;
            }
            String string = lul2.aay(lqo3);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "buildResourceToMeshMap() : NULL resource for file -> " + lqo3.getName());
                nzh2.aai(n, arrayList.size(), "File has no resource node: " + lqo3.getAbsolutePath());
                continue;
            }
            String string2 = lqo3.getAbsolutePath().toLowerCase();
            Set set2 = (Set)this.byzn.get(string);
            if (set2 == null) {
                set2 = ner.rzl();
                this.byzn.put(string, set2);
            }
            string2 = string2.substring(lqo2.getAbsolutePath().length());
            set2.add(string2);
            nzh2.aai(n, arrayList.size(), "Got: " + string2);
        }
        nzh2.aai(n, arrayList.size(), "FINISHED!");
        nzh2.bvm("Building ResourceToMeshMap\n\nFINISHED!");
        pxt pxt2 = new pxt();
        pxt2.abd(this.byzn);
    }

    private void ttx() {
        this.byzm.clear();
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/");
        ArrayList arrayList = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lra(), arrayList, false);
        luo luo2 = new luo();
        for (lqo lqo3 : arrayList) {
            String string = lqo3.getName().toLowerCase();
            Set set2 = ner.rzl();
            this.byzm.put(string, set2);
            ArrayList arrayList2 = ner.rzj();
            lqq.aaa(lqo3, (FileFilter)new lrb("xml"), arrayList2, false);
            for (lqo lqo4 : arrayList2) {
                Map map2;
                if (!lqo4.isFile() || !lqo4.exists() || (map2 = luo2.aac(lqo4, false)) == null) continue;
                for (SFObject sFObject : map2.values()) {
                    String string2 = sFObject.getObjectDescriptionFilename();
                    if (string2 == null || string2.equals("") || string2.equals("n/a")) continue;
                    set2.add(string2.toLowerCase());
                }
            }
        }
        pxz pxz2 = new pxz();
        pxz2.abd(this.byzm);
    }

    public void aaa(boolean[] blArray, boolean bl) {
        this.byyv.setEnabled(false);
        this.byyw.setEnabled(false);
        this.byzv = blArray[0];
        this.byzw = blArray[1];
        this.byzx = blArray[2];
        this.byzy = blArray[3];
        this.byze.setSelected(this.byzv);
        this.byze.setEnabled(this.byzv);
        this.byza.setSelected(this.byzw);
        this.byza.setEnabled(this.byzw);
        this.byzd.setSelected(this.byzx);
        this.byzd.setEnabled(this.byzx);
        this.byzb.setSelected(this.byzy);
        this.byzb.setEnabled(this.byzy);
        this.byzz = bl;
        this.tua();
    }

    public void aap(boolean[] blArray) {
        this.byyv.setEnabled(false);
        this.byyw.setEnabled(false);
        this.byzv = blArray[0];
        this.byzw = blArray[1];
        this.byzx = blArray[2];
        this.byzy = blArray[3];
        this.byze.setSelected(this.byzv);
        this.byze.setEnabled(this.byzv);
        this.byza.setSelected(this.byzw);
        this.byza.setEnabled(this.byzw);
        this.byzd.setSelected(this.byzx);
        this.byzd.setEnabled(this.byzx);
        this.byzb.setSelected(this.byzy);
        this.byzb.setEnabled(this.byzy);
        this.byzz = true;
        this.tua();
    }

    public SFQuestMarkerUtil tty() {
        SFQuestMarkerUtil sFQuestMarkerUtil = null;
        if (!(this.byyp.getText() == null || this.byyp.getText().trim().equals("") || this.byyr.getText() == null || this.byyr.getText().trim().equals("") || this.byyq.getText() == null || this.byyr.getText().trim().equals(""))) {
            String string;
            String string2 = this.byys.getText();
            sFQuestMarkerUtil = new SFQuestMarkerUtil();
            sFQuestMarkerUtil.setPosition(SFVector3.parseVector3(this.byyr.getText()));
            sFQuestMarkerUtil.setMarkerTargetType(string2);
            sFQuestMarkerUtil.setFileName(this.byyp.getText());
            sFQuestMarkerUtil.Caption = string2.equals(SFMinimapMarker$MarkerTypes.VENDOR.name()) || string2.equals(SFMinimapMarker$MarkerTypes.QUEST_ITEMS.name()) ? this.byyq.getText() : (string2.equals(SFMinimapMarker$MarkerTypes.SPAWN_POINT.name()) ? (string = this.byyu.getModel().getElementAt(0).toString()) : this.byyq.getText());
        }
        return sFQuestMarkerUtil;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    @Override
    public void bst(String string) {
        this.byyx.setText(string);
    }

    private void ttz() {
        this.byzu = new otw((Frame)this.bwdk, true);
        this.byzu.setLocationRelativeTo(this);
        this.byzu.setResizable(false);
    }

    private void tua() {
        oxy oxy2 = new oxy(this);
        oxy2.bmb();
    }

    private void tub() {
        this.byzu.setVisible(true);
        this.tua();
    }

    void brp(boolean bl) {
        if (!bl) {
            this.setCursor(new Cursor(3));
        } else {
            this.setCursor(new Cursor(0));
        }
        this.byyu.setEnabled(bl);
        this.byyt.setEnabled(bl);
        this.byzf.setEnabled(bl);
        if (bl) {
            this.byze.setEnabled(this.byzv);
            this.byza.setEnabled(this.byzw);
            this.byzd.setEnabled(this.byzx);
            this.byzb.setEnabled(this.byzy);
            this.byzg.setEnabled(this.byzw);
        }
        this.byyy.setEnabled(bl);
        this.byzi.setEnabled(bl);
    }

    public boolean tuc() {
        return this.byzz;
    }
}

