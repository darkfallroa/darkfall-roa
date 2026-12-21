// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;
import javax.swing.filechooser.FileFilter;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class drj
extends JInternalFrame {
    private JTextField eBd;
    private JList eBe;
    private JCheckBox eBf;
    private JButton avr;
    private JButton eBg;
    private JButton eBh;
    private JButton eBi;
    private JTextField eBj;
    private JTextField eBk;
    private JTextField eBl;
    private JList eBm;
    private JButton eBn;
    private JTextField eBo;
    private JButton eBp;
    private JButton eBq;
    private JButton eBr;
    private JButton eBs;
    private JButton eBt;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JSlider avE;
    private frh fx;
    private avq eBu = new avq(false);
    private igg eBv;
    private igg eBw;
    cs aCb;
    private String[] eBx;
    private boolean eBy = false;
    private List eBz = kvs.cgy();
    private SFVector3 eBA = null;
    private String eBB = null;
    private String eBC = null;
    private static SFGUID eBD = null;
    private static SFGUID eBE = null;
    private static SFVector3 eBF = null;
    private static SFVector3 eBG = null;

    public drj() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.eBe = new JList();
        this.tW = new JPanel();
        this.dv = new JLabel();
        this.avE = new JSlider();
        this.eBh = new JButton();
        this.Nx = new JLabel();
        this.eBd = new JTextField();
        this.avr = new JButton();
        this.eBt = new JButton();
        this.eBg = new JButton();
        this.eBf = new JCheckBox();
        this.tX = new JPanel();
        this.ua = new JScrollPane();
        this.eBm = new JList();
        this.avC = new JPanel();
        this.ajJ = new JLabel();
        this.eBo = new JTextField();
        this.ajK = new JLabel();
        this.eBl = new JTextField();
        this.eBi = new JButton();
        this.eBq = new JButton();
        this.eBr = new JButton();
        this.eBn = new JButton();
        this.eBp = new JButton();
        this.eBs = new JButton();
        this.cGA = new JLabel();
        this.eBj = new JTextField();
        this.cGB = new JLabel();
        this.eBk = new JTextField();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Animation Player");
        this.tV.setBorder(BorderFactory.createTitledBorder("Animation File List"));
        this.eBe.setFont(new Font("DialogInput", 0, 11));
        this.tZ.setViewportView(this.eBe);
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.tZ, -1, 284, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tZ, -2, 294, -2));
        this.tW.setBorder(BorderFactory.createTitledBorder("*"));
        this.dv.setText("Pause (secs)");
        this.avE.setMajorTickSpacing(1);
        this.avE.setMaximum(20);
        this.avE.setPaintLabels(true);
        this.avE.setPaintTicks(true);
        this.avE.setSnapToTicks(true);
        this.avE.setToolTipText("Seconds to pause between animations");
        this.avE.setValue(4);
        this.eBh.setText("Play");
        this.eBh.addActionListener(new cqx(this));
        this.Nx.setText("Anim:");
        this.eBd.setEditable(false);
        this.avr.setText("Load Anim");
        this.avr.addActionListener(new cqw(this));
        this.eBt.setText("Stop");
        this.eBt.addActionListener(new cra(this));
        this.eBg.setText("Load Multiple Anims From Config");
        this.eBg.addActionListener(new cqy(this));
        this.eBf.setText("Big Animated objects");
        GroupLayout groupLayout2 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.avE, -1, 314, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.eBd, -1, 261, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.avr))).addGap(10, 10, 10)).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(16, 16, 16).addComponent(this.eBf)).addGroup(groupLayout2.createSequentialGroup().addComponent(this.eBh, -2, 53, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.eBt).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.eBg))).addContainerGap(88, Short.MAX_VALUE)))));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.dv)).addComponent(this.avE, -2, -1, -2)).addGap(18, 18, 18).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.avr).addComponent(this.eBd, -2, -1, -2)).addGap(18, 18, 18).addComponent(this.eBf).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.eBh).addComponent(this.eBt).addComponent(this.eBg)).addContainerGap(150, Short.MAX_VALUE)));
        this.tX.setBorder(BorderFactory.createTitledBorder("Special Effect List"));
        this.eBm.setBorder(BorderFactory.createBevelBorder(0));
        this.eBm.setModel(new crd(this));
        this.ua.setViewportView(this.eBm);
        this.avC.setBorder(new SoftBevelBorder(0));
        this.ajJ.setText("SFX");
        this.ajK.setText("Duration");
        this.eBi.setText("Add");
        this.eBi.addActionListener(new crb(this));
        this.eBq.setText("Remove");
        this.eBq.addActionListener(new cqp(this));
        this.eBr.setText("Save List");
        this.eBr.addActionListener(new cqq(this));
        this.eBn.setText("Load List");
        this.eBn.addActionListener(new cqn(this));
        this.eBp.setText("Play");
        this.eBp.addActionListener(new qs(this));
        this.eBs.setText("Stop");
        this.eBs.addActionListener(new qo(this));
        this.cGA.setText("Name");
        this.cGB.setText("Dist");
        GroupLayout groupLayout3 = new GroupLayout(this.avC);
        this.avC.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addComponent(this.ajJ).addGap(27, 27, 27).addComponent(this.eBo, -1, 156, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addComponent(this.cGA).addGap(18, 18, 18).addComponent(this.eBj, -1, 156, Short.MAX_VALUE)).addGroup(groupLayout3.createSequentialGroup().addComponent(this.eBi).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.eBq)).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.eBp, -1, -1, Short.MAX_VALUE).addComponent(this.eBr, GroupLayout.Alignment.LEADING)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.eBs, -1, -1, Short.MAX_VALUE).addComponent(this.eBn))).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.ajK).addComponent(this.cGB)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.eBk, -1, 156, Short.MAX_VALUE).addComponent(this.eBl, -1, 156, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.eBo, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGA, -2, 12, -2).addComponent(this.eBj, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajK).addComponent(this.eBl, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGB).addComponent(this.eBk, -2, -1, -2)).addGap(15, 15, 15).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.eBi).addComponent(this.eBq)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.eBr).addComponent(this.eBn)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.eBp).addComponent(this.eBs)).addGap(46, 46, 46)));
        GroupLayout groupLayout4 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.ua, -1, 486, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.avC, -2, -1, -2)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.ua, -1, 257, Short.MAX_VALUE).addComponent(this.avC, -1, 257, Short.MAX_VALUE)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGap(12, 12, 12).addComponent(this.tV, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tW, -1, -1, Short.MAX_VALUE)).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.tX, -1, -1, Short.MAX_VALUE)));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.tW, -1, -1, Short.MAX_VALUE).addComponent(this.tV, -1, 329, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tX, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    private void q(ActionEvent actionEvent) {
        this.atc();
    }

    private void bk(ActionEvent actionEvent) {
        this.eBy = false;
    }

    private void bl(ActionEvent actionEvent) {
        this.ate();
    }

    private void bm(ActionEvent actionEvent) {
        this.atf();
    }

    private void bn(ActionEvent actionEvent) {
        this.atg();
    }

    private void bo(ActionEvent actionEvent) {
        this.ath();
    }

    private void bp(ActionEvent actionEvent) {
        this.ati();
    }

    private void bq(ActionEvent actionEvent) {
        this.atj();
    }

    private void br(ActionEvent actionEvent) {
        this.atk();
    }

    private void bs(ActionEvent actionEvent) {
        this.atl();
    }

    private void it() {
        this.avE.setValue(1);
        this.avE.setMaximum(20);
        this.eBm.setModel(new qu(this));
        this.eBl.setText("0");
        this.eBk.setText("0");
    }

    private void atc() {
        Object object;
        Object object2;
        if (this.eBv != null) {
            this.eBy = false;
            object2 = (aon)this.fx.g(1027);
            ((aon)object2).bT = this.eBv.getGUID();
            ((SFMessageBase)object2).hD(this.eBv.getGUID());
            ((aon)object2).aMl = aon.aMk;
            this.fx.a((SFMessageBase)object2);
            this.eBv = null;
        }
        if (this.aCb != null) {
            object2 = (aon)this.fx.g(1027);
            ((aon)object2).bT = this.aCb.getGUID();
            ((SFMessageBase)object2).hD(this.aCb.getGUID());
            ((aon)object2).aMl = aon.aMk;
            this.fx.a((SFMessageBase)object2);
            this.aCb = null;
        }
        object2 = hip.igT + "xml-files/object/animation/";
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn((String)object2);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            n2 = krn2.showDialog(this, "Load Animation");
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return;
        }
        if (n2 != 0) {
            return;
        }
        object = krn2.lR();
        if (object == null) {
            return;
        }
        this.eBe.setListData(new String[]{((File)object).getName()});
        this.eBd.setText(((File)object).getName());
    }

    private void atd() {
        this.eBw = (igg)this.eBu.a("hum_f.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (this.eBw == null) {
            return;
        }
        this.eBw.setGUID(this.fx.DT());
        this.eBw.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        this.eBw.setRotation(new jei(0.0f, 0.0f, 0.0f));
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = this.eBw;
        this.fx.a(jlp2);
        this.d(this.eBw);
    }

    private void gQ(String string) {
        igg igg2 = (igg)this.eBu.a(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (igg2 == null) {
            return;
        }
        igg2.setGUID(this.fx.DT());
        igg2.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        igg2.x(new SFVector3(0.0f, 0.5233334f, 0.0f));
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = igg2;
        this.fx.a(jlp2);
        this.eBv = igg2;
        int n2 = lft.rz(this.eBv.dX());
        boolean bl2 = hsj.bvJ().isDescendant(n2, lft.kYg);
        if (bl2) {
            this.d(this.eBv);
        }
        this.fB(bl2);
    }

    private void c(bdf bdf2) {
        SFGUID sFGUID = bdf2.Jr();
        if (sFGUID == null) {
            dkh.c(5, this.getClass().getName(), "getObjectSize() : Engine guid is null!!");
            return;
        }
        ivs ivs2 = (ivs)this.fx.uk(3343);
        ivs2.c(sFGUID);
        ivs2.DY(1);
        qt qt2 = new qt(this);
        this.fx.a(ivs2, qt2, bdf2);
    }

    private void d(igg igg2) {
        this.aCb = new cs();
        this.aCb.a(igg2);
        this.aCb.setGUID(this.fx.DT());
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = this.aCb;
        this.fx.a(jlp2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.atd();
    }

    private void ate() {
        if (this.eBy) {
            dkh.c(0, this.getClass().getSimpleName(), "playAnimations() Already playing.");
            return;
        }
        this.eBy = true;
        Thread thread = new Thread(new dmb(this));
        thread.start();
    }

    public void fB(boolean bl2) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = hip.igT + "xml-files/worldbuilder/animation_player_states_monster.xml";
        if (bl2) {
            string = hip.igT + "xml-files/worldbuilder/animation_player_states_char.xml";
        }
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = kqo.qH(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        assert (string2.length() > 0);
        Object object = xStream.fromXML(string2);
        assert (object instanceof String[]);
        this.eBx = (String[])object;
    }

    public void atf() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = "";
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(hip.igT + "xml-files/" + "worldbuilder" + "/"));
        jFileChooser.setFileFilter(new ixr("xml", "xml files(*.xml)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            string = jFileChooser.getSelectedFile().getAbsolutePath().toLowerCase();
            String string2 = "";
            try {
                string2 = kqo.qH(string);
            }
            catch (FileNotFoundException fileNotFoundException) {
                fileNotFoundException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return;
            }
            assert (string2.length() > 0);
            Object object = xStream.fromXML(string2);
            assert (object instanceof String[]);
            String[] stringArray = (String[])object;
            this.eBe.setListData(stringArray);
            this.eBC = jFileChooser.getSelectedFile().getName();
        }
    }

    private void atg() {
        String string = this.eBo.getText();
        if (string.trim().length() == 0) {
            return;
        }
        double d2 = Double.valueOf(this.eBl.getText());
        float f2 = Float.valueOf(this.eBk.getText()).floatValue();
        this.eBz.add(new cgl(string, d2, this.eBj.getText(), f2));
        this.eBm.updateUI();
    }

    private void ath() {
        int n2 = this.eBm.getSelectedIndex();
        if (n2 < 0 || n2 >= this.eBz.size()) {
            return;
        }
        this.eBz.remove(n2);
        this.eBm.updateUI();
    }

    private void ati() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(hip.igT + "xml-files/" + "worldbuilder" + "/"));
        jFileChooser.setFileFilter(new ixr("xml", "xml files(*.xml)"));
        if (jFileChooser.showSaveDialog(this) == 0) {
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(igi.iQm);
            String string = xStream.toXML(this.eBz);
            kqo.c(new jtz(jFileChooser.getSelectedFile().getAbsolutePath()), string);
            this.eBB = jFileChooser.getSelectedFile().getName();
        }
    }

    private void atj() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(hip.igT + "xml-files/" + "worldbuilder" + "/"));
        jFileChooser.setFileFilter(new ixr("xml", "xml files(*.xml)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            jFileChooser.getSelectedFile();
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(igi.iQm);
            String string = null;
            try {
                string = kqo.qH(jFileChooser.getSelectedFile().getAbsolutePath());
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.eBB = jFileChooser.getSelectedFile().getName();
            if (string != null) {
                this.eBz = (List)xStream.fromXML(string);
                this.eBm.updateUI();
            }
        }
    }

    private void atk() {
        if (this.eBy) {
            return;
        }
        this.eBy = true;
        if (eBD == null) {
            eBF = act.agL.createCopy();
            eBF.add(new SFVector3(-1.5, -1.0, 7.0));
            eBD = this.a("npc_mahirim_m_guard_01.xml", eBF);
            eBG = act.agL.createCopy();
            eBG.add(new SFVector3(1.5f, -1.0f, 7.0f));
            eBE = this.a("npc_mahirim_m_guard_01.xml", eBG);
        }
        if (this.eBA == null) {
            this.eBA = act.agL.createCopy();
        }
        Thread thread = new Thread(new jai(this));
        thread.start();
    }

    private void atl() {
        this.eBy = false;
    }

    SFGUID a(String string, SFVector3 sFVector3) {
        igg igg2 = (igg)this.eBu.a(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (igg2 == null) {
            return null;
        }
        igg2.setGUID(this.fx.DT());
        igg2.setPosition(sFVector3);
        igg2.setRotation(new jei(0.0f, 0.0f, 0.0f));
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = igg2;
        this.fx.a(jlp2);
        String string2 = hip.igT + "xml-files/worldbuilder/animation_player_time_markers.txt";
        jtz jtz2 = new jtz(string2);
        return igg2.getGUID();
    }

    static /* synthetic */ void a(drj drj2, ActionEvent actionEvent) {
        drj2.bl(actionEvent);
    }

    static /* synthetic */ void b(drj drj2, ActionEvent actionEvent) {
        drj2.q(actionEvent);
    }

    static /* synthetic */ void c(drj drj2, ActionEvent actionEvent) {
        drj2.bk(actionEvent);
    }

    static /* synthetic */ void d(drj drj2, ActionEvent actionEvent) {
        drj2.bm(actionEvent);
    }

    static /* synthetic */ void e(drj drj2, ActionEvent actionEvent) {
        drj2.bn(actionEvent);
    }

    static /* synthetic */ void f(drj drj2, ActionEvent actionEvent) {
        drj2.bo(actionEvent);
    }

    static /* synthetic */ void g(drj drj2, ActionEvent actionEvent) {
        drj2.bp(actionEvent);
    }

    static /* synthetic */ void h(drj drj2, ActionEvent actionEvent) {
        drj2.bq(actionEvent);
    }

    static /* synthetic */ void i(drj drj2, ActionEvent actionEvent) {
        drj2.br(actionEvent);
    }

    static /* synthetic */ void j(drj drj2, ActionEvent actionEvent) {
        drj2.bs(actionEvent);
    }

    static /* synthetic */ List a(drj drj2) {
        return drj2.eBz;
    }

    static /* synthetic */ igg b(drj drj2) {
        return drj2.eBw;
    }

    static /* synthetic */ JList c(drj drj2) {
        return drj2.eBm;
    }

    static /* synthetic */ frh d(drj drj2) {
        return drj2.fx;
    }

    static /* synthetic */ SFVector3 e(drj drj2) {
        return drj2.eBA;
    }

    static /* synthetic */ SFGUID atm() {
        return eBE;
    }

    static /* synthetic */ SFGUID atn() {
        return eBD;
    }

    static /* synthetic */ SFVector3 ato() {
        return eBG;
    }

    static /* synthetic */ SFVector3 atp() {
        return eBF;
    }

    static /* synthetic */ JSlider f(drj drj2) {
        return drj2.avE;
    }

    static /* synthetic */ boolean g(drj drj2) {
        return drj2.eBy;
    }

    static /* synthetic */ boolean a(drj drj2, boolean bl2) {
        drj2.eBy = bl2;
        return drj2.eBy;
    }

    static /* synthetic */ String h(drj drj2) {
        return drj2.eBB;
    }

    static /* synthetic */ JList i(drj drj2) {
        return drj2.eBe;
    }

    static /* synthetic */ void a(drj drj2, String string) {
        drj2.gQ(string);
    }

    static /* synthetic */ String[] j(drj drj2) {
        return drj2.eBx;
    }

    static /* synthetic */ igg k(drj drj2) {
        return drj2.eBv;
    }

    static /* synthetic */ void a(drj drj2, bdf bdf2) {
        drj2.c(bdf2);
    }

    static /* synthetic */ igg a(drj drj2, igg igg2) {
        drj2.eBv = igg2;
        return drj2.eBv;
    }

    static /* synthetic */ String l(drj drj2) {
        return drj2.eBC;
    }
}

