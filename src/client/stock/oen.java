// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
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
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oen
extends JInternalFrame {
    private JTextField bwxk;
    JList bwxl;
    private JCheckBox bwxm;
    private JButton bwcv;
    private JButton bwxn;
    private JButton bwxo;
    private JButton bwxp;
    private JTextField bwxq;
    private JTextField bwxr;
    private JTextField bwxs;
    JList bwxt;
    private JButton bwxu;
    private JTextField bwxv;
    private JButton bwxw;
    private JButton bwxx;
    private JButton bwxy;
    private JButton bwxz;
    private JButton bwya;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JScrollPane hzy;
    private JScrollPane hzz;
    JSlider bwyb;
    nvt bwdk;
    private lvo vji = new lvo(false);
    SFAnimatedMeshObjectClient bwyc;
    SFAnimatedMeshObjectClient bwyd;
    cow bwye;
    String[] bwyf;
    boolean bwyg = false;
    List bwyh = ner.rzj();
    SFVector3 bwyi = null;
    String bwyj = null;
    String bwyk = null;
    static SFGUID bwyl = null;
    static SFGUID bwym = null;
    static SFVector3 bwyn = null;
    static SFVector3 bwyo = null;

    public oen() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bwxl = new JList();
        this.bwcg = new JPanel();
        this.icj = new JLabel();
        this.bwyb = new JSlider();
        this.bwxo = new JButton();
        this.ick = new JLabel();
        this.bwxk = new JTextField();
        this.bwcv = new JButton();
        this.bwya = new JButton();
        this.bwxn = new JButton();
        this.bwxm = new JCheckBox();
        this.bwih = new JPanel();
        this.hzz = new JScrollPane();
        this.bwxt = new JList();
        this.ibi = new JPanel();
        this.bwce = new JLabel();
        this.bwxv = new JTextField();
        this.hzx = new JLabel();
        this.bwxs = new JTextField();
        this.bwxp = new JButton();
        this.bwxx = new JButton();
        this.bwxy = new JButton();
        this.bwxu = new JButton();
        this.bwxw = new JButton();
        this.bwxz = new JButton();
        this.bphl = new JLabel();
        this.bwxq = new JTextField();
        this.bphm = new JLabel();
        this.bwxr = new JTextField();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Animation Player");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Animation File List"));
        this.bwxl.setFont(new Font("DialogInput", 0, 11));
        this.hzy.setViewportView(this.bwxl);
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.hzy, -1, 284, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzy, -2, 294, -2));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("*"));
        this.icj.setText("Pause (secs)");
        this.bwyb.setMajorTickSpacing(1);
        this.bwyb.setMaximum(20);
        this.bwyb.setPaintLabels(true);
        this.bwyb.setPaintTicks(true);
        this.bwyb.setSnapToTicks(true);
        this.bwyb.setToolTipText("Seconds to pause between animations");
        this.bwyb.setValue(4);
        this.bwxo.setText("Play");
        this.bwxo.addActionListener(new oeo(this));
        this.ick.setText("Anim:");
        this.bwxk.setEditable(false);
        this.bwcv.setText("Load Anim");
        this.bwcv.addActionListener(new oet(this));
        this.bwya.setText("Stop");
        this.bwya.addActionListener(new oeu(this));
        this.bwxn.setText("Load Multiple Anims From Config");
        this.bwxn.addActionListener(new oev(this));
        this.bwxm.setText("Big Animated objects");
        GroupLayout groupLayout2 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwyb, -1, 314, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout2.createSequentialGroup().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwxk, -1, 261, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcv))).addGap(10, 10, 10)).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(16, 16, 16).addComponent(this.bwxm)).addGroup(groupLayout2.createSequentialGroup().addComponent(this.bwxo, -2, 53, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwya).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwxn))).addContainerGap(88, Short.MAX_VALUE)))));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.icj)).addComponent(this.bwyb, -2, -1, -2)).addGap(18, 18, 18).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bwcv).addComponent(this.bwxk, -2, -1, -2)).addGap(18, 18, 18).addComponent(this.bwxm).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwxo).addComponent(this.bwya).addComponent(this.bwxn)).addContainerGap(150, Short.MAX_VALUE)));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Special Effect List"));
        this.bwxt.setBorder(BorderFactory.createBevelBorder(0));
        this.bwxt.setModel(new oew(this));
        this.hzz.setViewportView(this.bwxt);
        this.ibi.setBorder(new SoftBevelBorder(0));
        this.bwce.setText("SFX");
        this.hzx.setText("Duration");
        this.bwxp.setText("Add");
        this.bwxp.addActionListener(new oex(this));
        this.bwxx.setText("Remove");
        this.bwxx.addActionListener(new oey(this));
        this.bwxy.setText("Save List");
        this.bwxy.addActionListener(new oez(this));
        this.bwxu.setText("Load List");
        this.bwxu.addActionListener(new ofa(this));
        this.bwxw.setText("Play");
        this.bwxw.addActionListener(new oep(this));
        this.bwxz.setText("Stop");
        this.bwxz.addActionListener(new oeq(this));
        this.bphl.setText("Name");
        this.bphm.setText("Dist");
        GroupLayout groupLayout3 = new GroupLayout(this.ibi);
        this.ibi.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addComponent(this.bwce).addGap(27, 27, 27).addComponent(this.bwxv, -1, 156, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addComponent(this.bphl).addGap(18, 18, 18).addComponent(this.bwxq, -1, 156, Short.MAX_VALUE)).addGroup(groupLayout3.createSequentialGroup().addComponent(this.bwxp).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwxx)).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bwxw, -1, -1, Short.MAX_VALUE).addComponent(this.bwxy, GroupLayout.Alignment.LEADING)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bwxz, -1, -1, Short.MAX_VALUE).addComponent(this.bwxu))).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzx).addComponent(this.bphm)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwxr, -1, 156, Short.MAX_VALUE).addComponent(this.bwxs, -1, 156, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.bwxv, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphl, -2, 12, -2).addComponent(this.bwxq, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hzx).addComponent(this.bwxs, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphm).addComponent(this.bwxr, -2, -1, -2)).addGap(15, 15, 15).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwxp).addComponent(this.bwxx)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwxy).addComponent(this.bwxu)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwxw).addComponent(this.bwxz)).addGap(46, 46, 46)));
        GroupLayout groupLayout4 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.hzz, -1, 486, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibi, -2, -1, -2)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.hzz, -1, 257, Short.MAX_VALUE).addComponent(this.ibi, -1, 257, Short.MAX_VALUE)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGap(12, 12, 12).addComponent(this.bwcf, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE)).addGroup(groupLayout5.createSequentialGroup().addContainerGap().addComponent(this.bwih, -1, -1, Short.MAX_VALUE)));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, -1, 329, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwih, -1, -1, Short.MAX_VALUE)));
        this.pack();
    }

    void abt(ActionEvent actionEvent) {
        this.tjh();
    }

    void abu(ActionEvent actionEvent) {
        this.bwyg = false;
    }

    void abv(ActionEvent actionEvent) {
        this.tjj();
    }

    void abw(ActionEvent actionEvent) {
        this.tjk();
    }

    void abx(ActionEvent actionEvent) {
        this.tjl();
    }

    void aby(ActionEvent actionEvent) {
        this.tjm();
    }

    void abz(ActionEvent actionEvent) {
        this.tjn();
    }

    void aca(ActionEvent actionEvent) {
        this.tjo();
    }

    void acb(ActionEvent actionEvent) {
        this.tjp();
    }

    void acc(ActionEvent actionEvent) {
        this.tjq();
    }

    private void tes() {
        this.bwyb.setValue(1);
        this.bwyb.setMaximum(20);
        this.bwxt.setModel(new oer(this));
        this.bwxs.setText("0");
        this.bwxr.setText("0");
    }

    private void tjh() {
        Object object;
        Object object2;
        if (this.bwyc != null) {
            this.bwyg = false;
            object2 = (gdg)this.bwdk.aac(1027);
            ((gdg)object2).eer = this.bwyc.getGUID();
            ((SFMessageBase)object2).bfa(this.bwyc.getGUID());
            ((gdg)object2).aiuz = gdg.aiuy;
            this.bwdk.aaa((SFMessageBase)object2);
            this.bwyc = null;
        }
        if (this.bwye != null) {
            object2 = (gdg)this.bwdk.aac(1027);
            ((gdg)object2).eer = this.bwye.getGUID();
            ((SFMessageBase)object2).bfa(this.bwye.getGUID());
            ((gdg)object2).aiuz = gdg.aiuy;
            this.bwdk.aaa((SFMessageBase)object2);
            this.bwye = null;
        }
        object2 = SFDarkfallConfig.bprh + "xml-files/object/animation/";
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx((String)object2);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            n = nwx2.showDialog(this, "Load Animation");
        }
        catch (Exception exception) {
            nhv.brk("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        if (n != 0) {
            return;
        }
        object = nwx2.tfa();
        if (object == null) {
            return;
        }
        this.bwxl.setListData(new String[]{((File)object).getName()});
        this.bwxk.setText(((File)object).getName());
    }

    private void tji() {
        this.bwyd = (SFAnimatedMeshObjectClient)this.vji.aad("hum_f.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (this.bwyd == null) {
            return;
        }
        this.bwyd.setGUID(this.bwdk.kbu());
        this.bwyd.ado(new SFVector3(0.0f, 0.0f, 0.0f));
        this.bwyd.aag(new nir(0.0f, 0.0f, 0.0f));
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = this.bwyd;
        this.bwdk.aaa(hfy2);
        this.aae(this.bwyd);
    }

    void bvv(String string) {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.vji.aad(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (sFAnimatedMeshObjectClient == null) {
            return;
        }
        sFAnimatedMeshObjectClient.setGUID(this.bwdk.kbu());
        sFAnimatedMeshObjectClient.ado(new SFVector3(0.0f, 0.0f, 0.0f));
        sFAnimatedMeshObjectClient.adq(new SFVector3(0.0f, 0.5233334f, 0.0f));
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFAnimatedMeshObjectClient;
        this.bwdk.aaa(hfy2);
        this.bwyc = sFAnimatedMeshObjectClient;
        int n = SFResourceConstants.aqe(this.bwyc.gar());
        boolean bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs);
        if (bl) {
            this.aae(this.bwyc);
        }
        this.bqx(bl);
    }

    void aaf(cjc cjc2) {
        SFGUID sFGUID = cjc2.gau();
        if (sFGUID == null) {
            nhv.aav(5, this.getClass().getName(), "getObjectSize() : Engine guid is null!!");
            return;
        }
        mkm mkm2 = (mkm)this.bwdk.atj(3343);
        mkm2.ahm(sFGUID);
        mkm2.drh(1);
        oes oes2 = new oes(this);
        this.bwdk.aaa(mkm2, oes2, cjc2);
    }

    private void aae(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.bwye = new cow();
        this.bwye.aab(sFAnimatedMeshObjectClient);
        this.bwye.setGUID(this.bwdk.kbu());
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = this.bwye;
        this.bwdk.aaa(hfy2);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.tji();
    }

    private void tjj() {
        if (this.bwyg) {
            nhv.aav(0, this.getClass().getSimpleName(), "playAnimations() Already playing.");
            return;
        }
        this.bwyg = true;
        Thread thread = new Thread(new ofb(this));
        thread.start();
    }

    public void bqx(boolean bl) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Object object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_player_states_monster.xml";
        if (bl) {
            object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_player_states_char.xml";
        }
        object = ((String)object).toLowerCase();
        String string = "";
        try {
            string = lqq.bez((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        assert (string.length() > 0);
        Object object2 = xStream.fromXML(string);
        assert (object2 instanceof String[]);
        this.bwyf = (String[])object2;
    }

    public void tjk() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        String string = "";
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(SFDarkfallConfig.bprh + "xml-files/worldbuilder/"));
        jFileChooser.setFileFilter(new pxc("xml", "xml files(*.xml)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            string = jFileChooser.getSelectedFile().getAbsolutePath().toLowerCase();
            String string2 = "";
            try {
                string2 = lqq.bez(string);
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
            this.bwxl.setListData(stringArray);
            this.bwyk = jFileChooser.getSelectedFile().getName();
        }
    }

    private void tjl() {
        String string = this.bwxv.getText();
        if (string.trim().length() == 0) {
            return;
        }
        double d = Double.valueOf(this.bwxs.getText());
        float f = Float.valueOf(this.bwxr.getText()).floatValue();
        this.bwyh.add(new oih(string, d, this.bwxq.getText(), f));
        this.bwxt.updateUI();
    }

    private void tjm() {
        int n = this.bwxt.getSelectedIndex();
        if (n < 0 || n >= this.bwyh.size()) {
            return;
        }
        this.bwyh.remove(n);
        this.bwxt.updateUI();
    }

    private void tjn() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(SFDarkfallConfig.bprh + "xml-files/worldbuilder/"));
        jFileChooser.setFileFilter(new pxc("xml", "xml files(*.xml)"));
        if (jFileChooser.showSaveDialog(this) == 0) {
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(NativeClassLoader.Instance);
            String string = xStream.toXML(this.bwyh);
            lqq.aab(new lqo(jFileChooser.getSelectedFile().getAbsolutePath()), string);
            this.bwyj = jFileChooser.getSelectedFile().getName();
        }
    }

    private void tjo() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setCurrentDirectory(new File(SFDarkfallConfig.bprh + "xml-files/worldbuilder/"));
        jFileChooser.setFileFilter(new pxc("xml", "xml files(*.xml)"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            jFileChooser.getSelectedFile();
            XStream xStream = new XStream(new DomDriver());
            xStream.setClassLoader(NativeClassLoader.Instance);
            String string = null;
            try {
                string = lqq.bez(jFileChooser.getSelectedFile().getAbsolutePath());
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.bwyj = jFileChooser.getSelectedFile().getName();
            if (string != null) {
                this.bwyh = (List)xStream.fromXML(string);
                this.bwxt.updateUI();
            }
        }
    }

    private void tjp() {
        if (this.bwyg) {
            return;
        }
        this.bwyg = true;
        if (bwyl == null) {
            bwyn = SFWorldbuilderGlobals.bvxf.createCopy();
            bwyn.add(new SFVector3(-1.5, -1.0, 7.0));
            bwyl = this.aae("npc_mahirim_m_guard_01.xml", bwyn);
            bwyo = SFWorldbuilderGlobals.bvxf.createCopy();
            bwyo.add(new SFVector3(1.5f, -1.0f, 7.0f));
            bwym = this.aae("npc_mahirim_m_guard_01.xml", bwyo);
        }
        if (this.bwyi == null) {
            this.bwyi = SFWorldbuilderGlobals.bvxf.createCopy();
        }
        Thread thread = new Thread(new ofc(this));
        thread.start();
    }

    private void tjq() {
        this.bwyg = false;
    }

    SFGUID aae(String string, SFVector3 sFVector3) {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.vji.aad(string, SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (sFAnimatedMeshObjectClient == null) {
            return null;
        }
        sFAnimatedMeshObjectClient.setGUID(this.bwdk.kbu());
        sFAnimatedMeshObjectClient.ado(sFVector3);
        sFAnimatedMeshObjectClient.aag(new nir(0.0f, 0.0f, 0.0f));
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFAnimatedMeshObjectClient;
        this.bwdk.aaa(hfy2);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_player_time_markers.txt";
        lqo lqo2 = new lqo(string2);
        return sFAnimatedMeshObjectClient.getGUID();
    }
}

