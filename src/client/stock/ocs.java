// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.AbstractButton;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreationStatesTemplateMapper;
import spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreationStatesTemplateMapper$Mapping;

public class ocs
extends nzy
implements ActionListener,
nxt {
    private JButton bwsk = new JButton("Save Animation");
    private JButton bwsl = new JButton("Synchronize Animation Tracks");
    private nym bwsm = new nym("Max Tracks", "1");
    private nym bwsn = new nym("Max Events", "1");
    private nyf bwso = new nyf("Animation XML file", "n/a", false);
    private nyf bwsp = new nyf("Animation Mesh file", "n/a", false);
    private nyf bwsq = new nyf("GUID", "n/a", false);
    oif bwsr = null;
    JTable bwss = null;
    nya bwst = null;
    nya bwsu = null;
    private ody bwsv = null;
    nvt bwdk = null;
    SFAnimatedMeshObjectClient bwsw = null;
    ogp bwsx;
    ohf bwsy;
    odz bwsz;
    nxx bwta = null;
    nxx bwtb = null;
    private JButton bwtc = new JButton("Change AnimationPart Info");
    private JButton bwtd = new JButton("Save AnimationPart Info");
    private nyf bwte = new nyf("Multi-part Template type", "n/a");
    private nyf bwtf = new nyf("Number of Animation Parts", "n/a");
    private JButton bwtg = new JButton("Save Transitions");
    private JButton bwth = new JButton("Load Transitions");
    private JButton bwti = new JButton("Add Transition");
    private nym bwtj = new nym("Name", "n/a");
    private nyf bwtk = new nyf("Filename", "n/a");
    private JButton bwtl = new JButton("New");
    private JButton bwtm = new JButton("Delete");
    private JButton bwtn = new JButton("Save AttachPoints SFFile");
    private JButton bwto = new JButton("Dump Frame names to console");
    oig bwtp;
    private JButton bwtq = new JButton("Play Selected State");
    private JButton bwtr = new JButton("Add State");
    private JButton bwts = new JButton("RemoveState");
    private JButton bwtt = new JButton("Auto-setup States");
    private JButton bwtu = new JButton("Visualize Attachpoints");
    private JButton bwtv = new JButton("Reload APs");
    private JButton bwtw = new JButton("Refresh Durations");
    private JButton bwtx = new JButton("Load State file");
    private JButton bwty = new JButton("Save State file");
    private nyf bwtz = new nyf("States XML file", "n/a");
    private JButton bwua = new JButton("Normal_Idle");
    private JButton bwub = new JButton("Attack_Idle");
    JCheckBox bwuc = new JCheckBox("Attach Weapons on playback");
    private JPanel bwud;
    private nyf bwue = new nyf("Filename", "n/a");
    private JButton bwuf = new JButton("Load DistanceTimer SFFile");
    private JButton bwug = new JButton("Save DistanceTimer SFFile");
    SFVector3 bwuh = null;
    nir bwui = null;
    SFGUID bwuj = null;
    private Dimension bwry = new Dimension(1100, 450);
    private Map bwuk = new HashMap();
    odx bwul = null;
    JTextField bwum = null;

    public ocs(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        super(false);
        this.bwsw = sFAnimatedMeshObjectClient;
        assert (this.bwsw != null) : "AnimationObject is null!";
        this.bwsx = new ogp(this);
        this.bwsy = new ohf(this);
        this.bwsz = new odz(this);
        this.bwsv = new ody(this);
        this.setTitle("Edit Animation Properties");
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.tia();
        this.tic();
        this.tih();
        this.tii();
        this.tib();
        this.tik();
        this.til();
        this.tid();
        this.thz();
        this.pack();
        this.bwjo.setSelectedIndex(2);
    }

    @Override
    public void dispose() {
        this.tig();
        super.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public nvt thc() {
        return this.bwdk;
    }

    private void thz() {
        pmu pmu2 = new pmu();
        pmu2.aaf(this.bwsw);
        pmu2.aaa(this.bwdk);
        this.aaa("Dress Char", pmu2);
    }

    private void tia() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.bwso.bvb(this.bwsw.gar());
        jPanel.add(this.bwso);
        this.bwsp.bvb(this.bwsw.getObjectDescriptionFilename());
        jPanel.add(this.bwsp);
        this.bwsq.bvb(this.bwsw.getGUID().toString());
        jPanel.add(this.bwsq);
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder(1));
        this.bwsm.bvb(Integer.toString(this.bwsw.gce()));
        jPanel2.add(this.bwsm);
        this.bwsn.bvb(Integer.toString(this.bwsw.gcf()));
        jPanel2.add(this.bwsn);
        jPanel.add(jPanel2);
        this.bwsk.setToolTipText("<HTML>Save the Animation SFFile you<br>Remember to save ALL the other files too.</HTML>");
        this.bwsk.addActionListener(new oct(this));
        jPanel.add(this.bwsk);
        this.bwsl.setToolTipText("<HTML>Synchronize the animation tracks, so all parts have the same position</HTML>");
        this.bwsl.addActionListener(new ode(this));
        jPanel.add(this.bwsl);
        this.aaa("General", jPanel);
    }

    private void tib() {
        Object var1_1 = null;
        List list = null;
        list = this.bwsw.gck().spj();
        this.bwsu = new nya();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.aaa("Tracks", jScrollPane);
        JPanel jPanel = null;
        jPanel = this.aga(list);
        box2.add(jPanel);
    }

    private void tic() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.bwtk.bvb(this.bwsw.gci().spz());
        jPanel2.add(this.bwtk);
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        jPanel3.add(this.bwth);
        this.bwth.addActionListener(new odp(this));
        jPanel3.add(this.bwtg);
        this.bwtg.addActionListener(new odq(this));
        jPanel3.add(this.bwti);
        this.bwti.addActionListener(new odr(this));
        jPanel.add((Component)jPanel3, "South");
        jPanel.add((Component)jPanel2, "North");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        this.aah(jPanel4);
        jPanel.add((Component)jPanel4, "Center");
        this.aaa("Transitions", jPanel);
    }

    private void tid() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout());
        this.bwta = new nxx(ner.rzj(), "Attachpoints defined for this Animation", true);
        this.bwta.ebw(10);
        this.bwta.aaa(this.bwsv);
        this.tie();
        jPanel2.add(this.bwta);
        this.bwto.addActionListener(new ods(this));
        jPanel3.add(this.bwto);
        this.bwtl.addActionListener(new odt(this));
        jPanel3.add(this.bwtl);
        this.bwtm.addActionListener(new odu(this));
        jPanel3.add(this.bwtm);
        this.bwtn.addActionListener(new odv(this));
        jPanel3.add(this.bwtn);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.aaa("Attach Points", jPanel);
    }

    private void tie() {
        List list = ner.rzv();
        Map map2 = afl.acb(this.bwsw.getFileName());
        if (map2 != null) {
            int n = 0;
            for (afk afk2 : map2.values()) {
                ++n;
                list.add(afk2);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "updateListData() : NO AttachPoints found for Mesh = " + this.bwsw.gar());
        }
        Collections.sort(list);
        this.bwta.tfn().setListData((Vector)list);
        this.bwta.revalidate();
    }

    private odx tif() {
        if (this.bwul != null) {
            return this.bwul;
        }
        lul lul2 = new lul();
        String string = lul2.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + this.bwsw.getObjectDescriptionFilename()));
        odx odx2 = (odx)this.bwuk.get(string);
        if (odx2 == null) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            ngx ngx2 = sFListItemTree.brf(string);
            string = (ngx2 = sFListItemTree.aai(ngx2)).getName();
            odx2 = (odx)this.bwuk.get(string);
            if (odx2 == null) {
                ngx2 = sFListItemTree.aai(ngx2);
                string = ngx2.getName();
                odx2 = (odx)this.bwuk.get(string);
            }
        }
        this.bwul = odx2;
        return odx2;
    }

    void tig() {
        if (this.bwuj != null) {
            mow mow2 = (mow)this.bwdk.atj(2310);
            mow2.ajnu = true;
            mow2.evk = this.bwuj;
            ocu ocu2 = new ocu(this);
            this.bwdk.aaa(mow2, ocu2, null);
        }
    }

    private void tih() {
        Object object;
        Object object2;
        Object object3;
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.bwtq.addActionListener(new ocv(this));
        jPanel3.add(this.bwtq);
        this.bwtr.addActionListener(new ocw(this));
        jPanel3.add(this.bwtr);
        this.bwts.addActionListener(new ocx(this));
        jPanel3.add(this.bwts);
        this.bwtt.addActionListener(new ocy(this));
        jPanel3.add(this.bwtt);
        this.bwtu.addActionListener(new ocz(this));
        jPanel3.add(this.bwtu);
        this.bwtv.addActionListener(new oda(this));
        jPanel3.add(this.bwtv);
        this.bwtw.addActionListener(new odb(this));
        jPanel3.add(this.bwtw);
        this.bwtx.addActionListener(new odc(this));
        jPanel3.add(this.bwtx);
        this.bwty.addActionListener(new odd(this));
        jPanel3.add(this.bwty);
        this.bwtz.bvb(this.bwsw.gcj().lfj());
        jPanel4.add(this.bwtz);
        jPanel4.add(this.bwua);
        jPanel4.add(this.bwub);
        jPanel4.add(this.bwuc);
        Document document = null;
        try {
            document = lrq.bfw("xml-files/gamelogicinfo/creaturemovementspeedlist.xml");
            object3 = lrq.aaa("list", (Node)document);
            object2 = lrq.aac("MovementSpeedInfo", (Node)object3);
            object = object2.iterator();
            while (object.hasNext()) {
                Node node = (Node)object.next();
                odx odx2 = new odx(this);
                String string = lrq.aad("ResourceName", node).getTextContent();
                odx2.bwvr = Float.valueOf(lrq.aad("ContactVelocityClimbing", node).getTextContent()).floatValue();
                odx2.bwvs = Float.valueOf(lrq.aad("ContactVelocityCrouchWalk", node).getTextContent()).floatValue();
                odx2.bwvt = Float.valueOf(lrq.aad("ContactVelocityWalk", node).getTextContent()).floatValue();
                odx2.bwvu = Float.valueOf(lrq.aad("ContactVelocityRun", node).getTextContent()).floatValue();
                odx2.bwvv = Float.valueOf(lrq.aad("ContactVelocityRunStrafe", node).getTextContent()).floatValue();
                odx2.bwvw = Float.valueOf(lrq.aad("ContactVelocitySprint", node).getTextContent()).floatValue();
                odx2.bwvx = Float.valueOf(lrq.aad("ContactVelocitySwim", node).getTextContent()).floatValue();
                odx2.bwvy = Float.valueOf(lrq.aad("ContactVelocitySwimFast", node).getTextContent()).floatValue();
                this.bwuk.put(string, odx2);
            }
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "createStatesTab() : failed to load creature movement speed list xml file ");
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getName(), "createStatesTab() : failed to load creature movement speed list." + acf2.getMessage());
        }
        object3 = new JButton("Run!");
        jPanel4.add((Component)object3);
        ((AbstractButton)object3).addActionListener(new odf(this));
        object2 = new JButton("Reset");
        ((AbstractButton)object2).addActionListener(new odh(this));
        jPanel4.add((Component)object2);
        this.bwum = new JTextField("0");
        jPanel4.add(this.bwum);
        object = new Dimension(80, 20);
        this.bwum.setPreferredSize((Dimension)object);
        this.bwum.setMinimumSize((Dimension)object);
        this.bwuc.addActionListener(new odi(this));
        this.bwua.addActionListener(new odj(this));
        this.bwub.addActionListener(new odk(this));
        this.aag(jPanel2);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.aaa("States", jPanel);
    }

    private void tii() {
        JPanel jPanel = new JPanel(new BorderLayout());
        odw odw2 = new odw(this, new BorderLayout());
        this.aaf(odw2);
        jPanel.add((Component)odw2, "Center");
        this.aaa("Animation Sets", jPanel);
    }

    private void aaf(JPanel jPanel) {
        List list = this.bwsw.gcl().soc();
        ofh ofh2 = new ofh(list);
        this.bwsr = new oif(ofh2);
        this.bwsr.addMouseListener(this.bwsv);
        this.bwsr.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwsr.getTableHeader();
        this.bwsr.setShowVerticalLines(true);
        this.bwsr.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwsr.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwsr);
        jPanel.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        jPanel.add(jScrollPane);
    }

    void tij() {
        nni nni2 = this.bwsw.gcj();
        nnd nnd2 = this.bwsw.gcl();
        for (nnh nnh2 : nni2.sow()) {
            nnb nnb2 = nnd2.btq(nnh2.getSetName());
            if (nnb2 != null) {
                nnh2.ayo((float)nnb2.getDuration());
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "refreshStateDurations() : not found animation set " + nnh2.getSetName());
        }
        this.bwtp.updateUI();
    }

    private void aag(JPanel jPanel) {
        ogm ogm2 = new ogm(this.bwsw.gcj().sow());
        this.bwtp = new oig(ogm2);
        this.bwtp.addMouseListener(this.bwsv);
        this.bwtp.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwtp.getTableHeader();
        this.bwtp.setShowVerticalLines(true);
        this.bwtp.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwtp.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
            tableColumnModel.getColumn(i).setPreferredWidth(ogm2.tkf()[i]);
            tableColumnModel.getColumn(i).setMinWidth(ogm2.tkf()[i]);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwtp);
        jPanel.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        jPanel.add(jScrollPane);
    }

    private JPanel aga(List list) {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JLabel jLabel = new JLabel("Track table for [" + this.bwsw.getObjectDescriptionFilename() + "]");
        jPanel2.add((Component)jLabel, "North");
        jPanel2.setBackground(Color.RED);
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(615, 150));
        ogq ogq2 = new ogq(list);
        this.bwsu = new nya(ogq2);
        this.bwsu.addMouseListener(this.bwsv);
        this.bwsu.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwsu.getTableHeader();
        this.bwsu.setShowVerticalLines(true);
        this.bwsu.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwsu.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwsu);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "North");
        return jPanel;
    }

    private void tik() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JPanel jPanel4 = new JPanel(new FlowLayout(2));
        nna nna2 = this.bwsw.gcr();
        if (nna2 != null) {
            this.bwte.bvb(nna2.getName());
            this.bwtf.bvb(Integer.toString(nna2.snt()));
            Object[] objectArray = nna2.snu();
            this.bwtb = new nxx(objectArray);
        } else {
            Object[] objectArray = new String[]{"no partfile loaded"};
            this.bwtb = new nxx(objectArray);
        }
        jPanel3.add(this.bwte);
        jPanel3.add(this.bwtf);
        this.bwtb.ebw(10);
        this.bwtb.aaa(this.bwsv);
        jPanel2.add(this.bwtb);
        this.bwtc.addActionListener(new odl(this));
        jPanel4.add(this.bwtc);
        this.bwtd.addActionListener(new odm(this));
        jPanel4.add(this.bwtd);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "North");
        jPanel.add((Component)jPanel4, "South");
        this.aaa("Animation Parts", jPanel);
    }

    private void aah(JPanel jPanel) {
        ohe ohe2 = new ohe(this.bwsw.gch(), this.bwsw.gcj());
        this.bwst = new nya(ohe2);
        this.bwst.addMouseListener(this.bwsv);
        this.bwst.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwst.getTableHeader();
        this.bwst.setShowVerticalLines(true);
        this.bwst.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        TableColumnModel tableColumnModel = this.bwst.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwst);
        jPanel.add(jScrollPane);
    }

    private void til() {
        JPanel jPanel = new JPanel(new BorderLayout());
        this.bwud = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel("Distance Timers");
        jPanel3.add(jLabel);
        this.bwue.bvb(this.bwsw.gcq().lfj());
        jPanel3.add(this.bwue);
        this.aai(this.bwud);
        this.bwuf.addActionListener(new odn(this));
        jPanel2.add(this.bwuf);
        this.bwug.addActionListener(new odo(this));
        jPanel2.add(this.bwug);
        jPanel.add((Component)jPanel3, "North");
        jPanel.add((Component)this.bwud, "Center");
        jPanel.add((Component)jPanel2, "South");
        this.aaa("DistanceTimers", jPanel);
    }

    private void aai(JPanel jPanel) {
        oeb oeb2 = new oeb(this.bwsw.gcq().sng());
        this.bwss = new nya(oeb2);
        this.bwss.addMouseListener(this.bwsv);
        this.bwss.setSelectionMode(2);
        JTableHeader jTableHeader = this.bwss.getTableHeader();
        this.bwss.setShowVerticalLines(true);
        this.bwss.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        ola ola2 = new ola();
        jTableHeader.addMouseListener(new okz(jTableHeader, ola2));
        jTableHeader.addMouseListener(this.bwsv);
        TableColumnModel tableColumnModel = this.bwss.getColumnModel();
        int n = tableColumnModel.getColumnCount();
        for (int i = 0; i < n; ++i) {
            tableColumnModel.getColumn(i).setHeaderRenderer(ola2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.bwss);
        jPanel.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        jPanel.add(jScrollPane);
    }

    protected void tim() {
        Map map2;
        int n;
        afk afk2 = (afk)this.bwta.tfn().getSelectedValue();
        if (afk2 != null && (n = JOptionPane.showConfirmDialog(this, "Are you sure want to delete AttachPoint: " + afk2.getName() + " ?")) == 0 && (map2 = afl.acb(this.bwsw.getFileName())) != null) {
            map2.remove(afk2.getName());
            this.tie();
        }
    }

    protected void tin() {
        lxq lxq2 = new lxq();
        lxq2.abe(SFGamelogicInfo.scq());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }

    protected void tio() {
        String[] stringArray = this.bwsw.gcg();
        if (stringArray != null) {
            nhv.aav(0, this.getClass().getName(), "showAnimationFramesButton_ActionPerformed() : ---- Start Frames List ----");
            for (int i = 0; i < stringArray.length; ++i) {
                System.out.println(stringArray[i]);
            }
            nhv.aav(0, this.getClass().getName(), "showAnimationFramesButton_ActionPerformed() : ---- End Frames List ----");
        }
    }

    protected void tip() {
        block3: {
            Object object = JOptionPane.showInputDialog(this, "AttachPoint", "Choose new Attach point", -1, null, afl.anb(), afl.anb()[0]);
            if (object != null) {
                Map map2 = afl.acb(this.bwsw.getFileName());
                if (map2 == null) {
                    nhv.aav(4, this.getClass().getName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + this.bwsw.gar() + ", Creating New AttachPointsMap");
                    map2 = ner.rzk();
                    afl.aaa(this.bwsw.getFileName(), map2);
                }
                Object object2 = map2.keySet().iterator();
                while (object2.hasNext()) {
                    if (!object2.next().equals(object)) continue;
                    int n = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?");
                    if (n != 0) break block3;
                }
                object2 = new afk();
                ((afk)object2).setName((String)object);
                ((afk)object2).aby(this.bwsw.gcg()[0]);
                ((afk)object2).setRotation(new SFVector3());
                ((afk)object2).aas(new SFVector3());
                map2.put(((afk)object2).getName(), object2);
                this.tie();
                return;
            }
        }
    }

    @Override
    protected void tgg() {
        if (this.bwtj.nbh()) {
            this.bwsw.gci().setName(this.bwtj.ter());
        }
    }

    private void bvs(String string) {
        Object[] objectArray;
        nna nna2 = null;
        if (string != null) {
            objectArray = new lvm();
            nna2 = objectArray.bjf(string);
        } else {
            nna2 = this.tiq();
        }
        objectArray = nna2.snu();
        this.bwte.bvb(nna2.getName());
        this.bwte.updateUI();
        this.bwtf.bvb(Integer.toString(nna2.snt()));
        this.bwtf.updateUI();
        this.bwtb.ahp(objectArray);
        this.bwtb.updateUI();
        this.bwsw.aaa(nna2);
    }

    private nna tiq() {
        nna nna2 = new nna();
        nna2.avo("No SFFile");
        nna2.setName("No Name");
        nna2.dyt(1);
        nna2.acb(new String[]{"Whole Animation"});
        return nna2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Properties")) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Properties!");
        } else if (!actionEvent.getActionCommand().equals("Refresh")) {
            if (actionEvent.getActionCommand().equals("Add Attachpoint")) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Attatchpoint");
            } else if (actionEvent.getActionCommand().equals("Remove Attachpoint")) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Attatchpoint");
            } else if (actionEvent.getActionCommand().equals("Add Transition")) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Transition");
                this.tis();
            } else if (actionEvent.getActionCommand().equals("Remove Transition")) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Transition");
                this.tit();
            } else if (actionEvent.getActionCommand().equals("Refresh")) {
                this.bwss.repaint();
            } else if (actionEvent.getActionCommand().equals("Add DistanceTimer")) {
                this.tir();
            } else if (actionEvent.getActionCommand().equals("Remove DistanceTimer")) {
                this.sne();
            }
        }
    }

    private void sne() {
        oeb oeb2;
        nmu nmu2;
        if (this.bwss.getSelectedRow() != -1 && (nmu2 = (oeb2 = (oeb)this.bwss.getModel()).ecg(this.bwss.getSelectedRow())) != null) {
            this.bwsw.gcq().aab(nmu2);
            this.bwss.revalidate();
        }
    }

    private void tir() {
        Object[] objectArray = this.bwsw.gcl().sod();
        String string = (String)JOptionPane.showInternalInputDialog(this, "Choose Set", "Choose Set for DistanceTimer", 3, null, objectArray, objectArray[0]);
        if (string != null) {
            nmu nmu2 = new nmu();
            nmu2.blt(string);
            this.bwsw.gcq().aaa(nmu2);
            this.bwss.revalidate();
        }
    }

    void tis() {
        nnn nnn2 = new nnn();
        this.bwsw.gci().aab(nnn2);
        this.bwst.revalidate();
    }

    private void tit() {
        ohe ohe2;
        nnn nnn2 = null;
        if (this.bwst.getSelectedRow() != -1 && (nnn2 = (ohe2 = (ohe)this.bwst.getModel()).ecm(this.bwst.getSelectedRow())) != null) {
            this.bwsw.gci().aac(nnn2);
            this.bwst.revalidate();
        }
    }

    protected void abd(ActionEvent actionEvent) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.bfa(this.bwsw.getGUID());
        enk2.aal(net.bowf);
        enk2.cij(65536);
        this.bwdk.aaa(enk2);
    }

    void abe(ActionEvent actionEvent) {
        nnh nnh2 = new nnh();
        nnh2.setSetName("normal_idle");
        this.bwsw.gcj().aab(nnh2);
        this.bwtp.revalidate();
    }

    void abf(ActionEvent actionEvent) {
        int n;
        int[] nArray = this.bwtp.getSelectedRows();
        if (nArray.length == 0) {
            JOptionPane.showInternalMessageDialog(this, "An AnimationState Must be selected from the list!", "Error: No Selected State", 0);
            return;
        }
        nnh[] nnhArray = new nnh[nArray.length];
        for (n = 0; n < nArray.length; ++n) {
            nnhArray[n] = ((ogm)this.bwtp.getModel()).eck(nArray[n]);
        }
        for (n = 0; n < nnhArray.length; ++n) {
            if (nnhArray[n] == null) continue;
            int n2 = nnhArray[n].soi();
            this.bwsw.gcj().dzb(n2);
        }
        this.bwtp.revalidate();
    }

    String tiu() {
        SFAnimationCreationStatesTemplateMapper sFAnimationCreationStatesTemplateMapper = this.tiy();
        List list = sFAnimationCreationStatesTemplateMapper.bwwb;
        for (SFAnimationCreationStatesTemplateMapper$Mapping sFAnimationCreationStatesTemplateMapper$Mapping : list) {
            List list2 = sFAnimationCreationStatesTemplateMapper$Mapping.AnimationFilenames;
            if (!list2.contains(this.bwsw.gar())) continue;
            return sFAnimationCreationStatesTemplateMapper$Mapping.TemplateFilename;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bvt(String string) {
        assert (string != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/states/" + string);
        if (!lqo2.exists()) {
            nhv.aav(5, this.getClass().getSimpleName(), "autoSetupMagic() : TEMPLATE NOT EXIST MY GOD OUCH ommmfg! ->" + String.valueOf(lqo2));
            return;
        }
        lvn lvn2 = new lvn();
        lvn2.aet(this.bwsw.gar());
        nni nni2 = lvn2.bjg(lqo2.getName());
        Object object = this.bwsw;
        synchronized (object) {
            this.bwsw.aaa(nni2);
            this.bwtp.tlf().afz(nni2.sow());
            this.bwsw.gcj().avo(lqo2.getName());
        }
        this.bwtp.revalidate();
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadAnimationStateListButton_actionPerformed() : AnimationStateList is " + String.valueOf(nni2));
        object = this.bwsw.gcj().sow();
        ArrayList arrayList = ner.rzj();
        Object object2 = object.iterator();
        while (object2.hasNext()) {
            nnh nnh2 = (nnh)object2.next();
            this.aac(nnh2);
            this.aad(nnh2);
            if (nnh2.sok() != 0.0f) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is 0 for State [" + nnk.dzk(nnh2.soi()) + "], so AnimSet does not exist. Removing State.");
            arrayList.add(nnh2);
            object2.remove();
        }
        object2 = this.bwsw.gar();
        int n = ((String)object2).lastIndexOf(".xml");
        assert (n > 0);
        object2 = ((String)object2).substring(0, n) + "_states.xml";
        nhv.aav(0, this.getClass().getSimpleName(), "autoSetupMagic() : StateFilename = " + (String)object2);
        this.bwsw.gcj().avo((String)object2);
        this.bwtz.bvb(this.bwsw.gcj().lfj());
        this.bwtz.repaint();
        if (arrayList.isEmpty()) {
            return;
        }
        Object object3 = "== Erros setting up animation ==\n";
        for (nnh nnh3 : arrayList) {
            object3 = (String)object3 + "Missing AnimationSet [" + nnh3.getSetName() + "]  for State [" + nnk.dzk(nnh3.soi()) + "]\n";
        }
        nzh nzh2 = new nzh((Frame)this.bwdk, false);
        nzh2.bvl((String)object3);
        nzh2.setLocationRelativeTo(this.bwdk);
        nzh2.bvm("Animation Auto Setup Error Results");
        nzh2.bvl((String)object3);
        nzh2.setVisible(true);
    }

    void tiv() {
        Object object;
        List list = this.bwsw.gcl().soc();
        String[] stringArray = nnk.soy();
        String[] stringArray2 = nnk.soz();
        ArrayList arrayList = ner.rzj();
        int n = 0;
        for (Object object2 : list) {
            boolean bl = false;
            for (int i = 0; i < stringArray.length; ++i) {
                object = this.bwsw.gcj().dzd(nnk.btt(stringArray[i]));
                if (object != null) continue;
                String string = null;
                boolean bl2 = false;
                if (stringArray[i].equalsIgnoreCase(((nnb)object2).ral())) {
                    string = stringArray[i];
                    bl2 = true;
                }
                if (!bl2 && stringArray2[i] != null && stringArray2[i].equalsIgnoreCase(((nnb)object2).ral())) {
                    string = stringArray2[i];
                    bl2 = true;
                }
                if (!bl2 || string == null) continue;
                ++n;
                nnh nnh2 = new nnh();
                if (((nnb)object2).soa() == 1) {
                    nnh2.bps(true);
                    nnh2.setLooping(false);
                    nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : AnimationSet [" + ((nnb)object2).ral() + "] is Partial. Setting State to Pure Partial!");
                }
                int n2 = nnk.bts(stringArray[i]);
                nnh2.dyy(n2);
                nnh2.setSetName(((nnb)object2).ral());
                this.aac(nnh2);
                int n3 = string.lastIndexOf("_");
                if (n3 != -1) {
                    String string2 = string.substring(n3 + 1);
                    nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Last Part of Anim is: " + string2);
                    if (string2.equals("01")) {
                        nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : GOT NUMBERSTRING = \"" + string2 + "\" Integer Value = " + Integer.parseInt(string2));
                        this.aaa(nnh2, list);
                    }
                }
                this.bwsw.gcj().aab(nnh2);
                nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Found Matching State for Set [" + ((nnb)object2).ral() + "], State = " + String.valueOf(nnh2));
                bl = true;
            }
            if (bl) continue;
            nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Found NO Matching State for Set [" + ((nnb)object2).ral() + "]");
            arrayList.add(((nnb)object2).ral());
        }
        Object object3 = "";
        for (String string : arrayList) {
            object3 = (String)object3 + "[" + string + "]\n ";
        }
        if (!arrayList.isEmpty()) {
            Object object2;
            object2 = new JPanel(new BorderLayout());
            ((Container)object2).add((Component)new JLabel("Animation Sets not converted (" + arrayList.size() + "):"), "North");
            JScrollPane jScrollPane = new JScrollPane((Component)object2);
            Dimension dimension = new Dimension(300, 500);
            jScrollPane.setMaximumSize(dimension);
            jScrollPane.setPreferredSize(dimension);
            object = new JList<Object>(arrayList.toArray());
            ((Container)object2).add((Component)object, "Center");
            nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Sets Mapped = " + n + ", Sets NOT Mapped = " + (list.size() - n) + ", The sets = " + String.valueOf(arrayList));
            JOptionPane.showMessageDialog(this, jScrollPane, "Error Mapping Animation Sets!", 0);
        }
        nhv.aav(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Sets Mapped = " + n + ", Sets NOT Mapped = " + (list.size() - n) + ", The sets = " + String.valueOf(arrayList));
        this.bwtp.revalidate();
    }

    private void aaa(nnh nnh2, List list) {
        Object object;
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        String string = nnk.dzk(nnh2.soi());
        if (string == null) {
            nhv.aav(5, this.getClass().getName(), "findAlternativeAnimationSets : ERROR");
            return;
        }
        int n = string.lastIndexOf("_");
        if (n != -1) {
            object = string.substring(n + 1);
            if (!((String)object).equals("01")) {
                return;
            }
        } else {
            return;
        }
        string = string.substring(0, n + 1);
        nhv.aav(0, this.getClass().getName(), "findAlternativeAnimationSets() : Substringed StateName = " + string);
        object = ner.rzk();
        for (nnb nnb2 : list) {
            object.put(nnb2.ral(), nnb2);
        }
        ArrayList arrayList = ner.rzj();
        int n2 = 2;
        boolean bl = false;
        do {
            bl = false;
            String string2 = decimalFormat.format(n2);
            String string3 = string + string2;
            ++n2;
            nhv.aav(0, this.getClass().getName(), "findAlternativeAnimationSets() : Trying to Find AnimSet with name = " + string3);
            for (nnb nnb3 : list) {
                if (!nnb3.ral().equalsIgnoreCase(string3)) continue;
                nhv.aav(0, this.getClass().getName(), "findAlternativeAnimationSets() : Found Alternative Set = " + nnb3.ral());
                arrayList.add(nnb3.ral());
                bl = true;
            }
        } while (bl);
        if (!arrayList.isEmpty()) {
            nnh2.afl(arrayList);
        }
        nhv.aav(0, this.getClass().getName(), "findAlternativeAnimationSets() : Done Adding [" + arrayList.size() + "] Alternative Sets for State = " + string);
    }

    public boolean aac(nnh nnh2) {
        boolean bl = false;
        double d = 0.0;
        String string = null;
        nnd nnd2 = this.bwsw.gcl();
        nnb nnb2 = null;
        string = nnh2.getSetName();
        nnb2 = nnd2.btq(string);
        if (nnb2 != null) {
            d = nnb2.getDuration();
            int n = nnh2.soi();
            if (nnk.dzf(n)) {
                nhv.aav(0, "SFAnimationCreateDialog", "calculateStateDuration() Shortening state = " + String.valueOf(nnb2));
                d -= d * (double)0.1f;
                if (d < 0.0) {
                    nhv.aav(5, "SFAnimationCreateDialog", "calculateStateDuration() Duration is too short!!!!!");
                    d = nnb2.getDuration();
                }
            }
            bl = true;
        } else {
            nhv.aav(0, this.getClass().getName(), "calculateStateDuration() : Something Wrong. Set not Found for State: " + string);
        }
        nnh2.ayo((float)d);
        return bl;
    }

    public void aad(nnh nnh2) {
        double d = 0.0;
        String string = null;
        nnd nnd2 = this.bwsw.gcl();
        nnb nnb2 = null;
        string = nnh2.getSetName();
        nnb2 = nnd2.btq(string);
        if (nnb2 != null) {
            boolean bl = false;
            if (nnb2.soa() == 1) {
                bl = true;
            }
            if (nnh2.soj() != bl) {
                nhv.aav(4, this.getClass().getSimpleName(), "checkStateType() : State and Set Partial Type to not match for State [" + nnk.dzk(nnh2.soi()) + "]. Setting State to Partial = " + bl);
                nnh2.bps(bl);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "checkStateType() : Something Wrong. Set not Found for State: " + string);
        }
    }

    void tiw() {
        nnh nnh2 = this.bwtp.tle();
        if (nnh2 != null && nnh2 instanceof nnh) {
            Object object;
            Object object22;
            nnh nnh3 = nnh2;
            if (nnh3.getSetName() == null) {
                String string = nnk.dzk(nnh3.soi());
                JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + string + "] has invalid setname [null]!");
                return;
            }
            List list = this.bwsw.gcl().soc();
            boolean bl = false;
            for (Object object22 : list) {
                if (!((nnb)object22).ral().equalsIgnoreCase(nnh3.getSetName())) continue;
                bl = true;
                break;
            }
            if (!bl) {
                object = nnk.dzk(nnh3.soi());
                JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + (String)object + "] refers to non-existing set [" + nnh3.getSetName() + "] !");
                return;
            }
            nhv.aav(0, this.getClass().getSimpleName(), "playStateButton_ActionPerformed() : Sending AnimationStartMessage!");
            object = this.tif();
            if (object != null) {
                object22 = nnk.dzk(nnh3.soi());
                Float f = Float.valueOf(0.0f);
                if (((String)object22).contains("run")) {
                    f = Float.valueOf(((odx)object).bwvu);
                } else if (((String)object22).contains("walk")) {
                    f = Float.valueOf(((odx)object).bwvt);
                } else if (((String)object22).contains("swim")) {
                    f = Float.valueOf(((odx)object).bwvx);
                }
                if (((String)object22).contains("sprint")) {
                    f = Float.valueOf(((odx)object).bwvw);
                }
                if (((String)object22).contains("crouch")) {
                    f = Float.valueOf(((odx)object).bwvs);
                }
                if (((String)object22).contains("backward")) {
                    f = Float.valueOf(-f.floatValue());
                }
                this.bwum.setText(f.toString());
            }
            object22 = (enh)this.bwdk.aac(7425);
            ((SFMessageBase)object22).bfa(this.bwsw.getGUID());
            ((SFMessageBase)object22).aal(net.bowf);
            ((enh)object22).pou = nnh3.soi();
            this.bwdk.aaa((SFMessageBase)object22);
        } else {
            JOptionPane.showInternalMessageDialog(this, "An AnimationState Must be selected from the list!", "Error: No Selected State", 0);
        }
    }

    void abg(ActionEvent actionEvent) {
        lvk lvk2;
        nmv nmv2;
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/distancetimers/");
            object = new pxa("xml", "DistanceTimer Templates");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0 && (nmv2 = (lvk2 = new lvk()).bje(((File)object).getName())) != null) {
            this.bwsw.aaa(nmv2);
            this.bwue.bvb(nmv2.lfj());
            this.bwue.repaint();
            ((oeb)this.bwss.getModel()).afy(nmv2.sng());
            this.bwss.revalidate();
        }
    }

    protected void abh(ActionEvent actionEvent) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/distancetimers/");
            nwx2.addChoosableFileFilter(new pxa("xml", "XML Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null && n == 0) {
            String string = lqo2.toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveDistanceTimerButton_actionPerformed() : Save DistanceTimer file");
                lwm lwm2 = new lwm();
                lwm2.aaa(this.bwsw.gcq(), lqo2);
                this.bwsw.gcq().avo(lqo2.getName());
                this.bwue.bvb(lqo2.getName());
                this.bwue.repaint();
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void abi(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/states/");
            object = new pxa("xml", "Animation State Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            lvn lvn2 = new lvn();
            lvn2.aet(this.bwsw.gar());
            nni nni2 = lvn2.bjg(((File)object).getName());
            SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = this.bwsw;
            synchronized (sFAnimatedMeshObjectClient) {
                this.bwsw.aaa(nni2);
                this.bwtp.tlf().afz(nni2.sow());
                this.bwsw.gcj().avo(((File)object).getName());
                this.bwtz.bvb(this.bwsw.gcj().lfj());
                this.bwtz.repaint();
            }
            this.bwtp.revalidate();
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadAnimationStateListButton_actionPerformed() : AnimationStateList is " + String.valueOf(nni2));
        }
    }

    protected void abj(ActionEvent actionEvent) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        boolean bl = this.tix();
        if (!bl) {
            // empty if block
        }
        nwx nwx2 = null;
        int n = 0;
        String string = this.bwsw.gcj().lfj();
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/states/");
            nwx2.addChoosableFileFilter(new pxa("xml", "XML Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            if (string != null && string.length() > 0) {
                nwx2.setSelectedFile(new lqo(string));
            }
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null) {
            object4 = this.bwsw.gcj().sow();
            object3 = object4.iterator();
            while (object3.hasNext()) {
                object2 = (nnh)object3.next();
                this.aac((nnh)object2);
                if (((nnh)object2).sok() == 0.0f) {
                    nhv.aav(5, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is 0 for State [" + nnk.dzk(((nnh)object2).soi()) + "], so AnimSet does not exist. Removing State.");
                }
                nhv.aav(5, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is [" + ((nnh)object2).sok() + "] for State [" + nnk.dzk(((nnh)object2).soi()) + "]");
            }
            if (n == 0) {
                object3 = lqo2.toString();
                object2 = ((String)object3).substring(0, SFDarkfallConfig.bprh.length());
                object3 = ((String)object3).substring(SFDarkfallConfig.bprh.length() - 1);
                if (((String)object2).equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                    nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveAnimationStateListButton_actionPerformed() : Save StateList file");
                    object = new lwp();
                    ((lwp)object).aaa(this.bwsw.gcj(), lqo2);
                    this.bwsw.gcj().avo(lqo2.getName());
                    this.bwtz.bvb(this.bwsw.gcj().lfj());
                    this.bwtz.repaint();
                } else {
                    JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
                }
            }
        }
        object4 = new lwn();
        object3 = ner.rzk();
        object2 = this.bwsw.gcj().sow();
        object = object2.iterator();
        while (object.hasNext()) {
            nnh nnh2 = (nnh)object.next();
            List list = nnh2.sos();
            if (list == null || list.isEmpty()) continue;
            String string2 = nnk.dzk(nnh2.soi());
            object3.put(string2, list);
        }
        object = lqq.bfj(this.bwsw.gar()) + "_effects.xml";
        if (!object3.isEmpty()) {
            ((lwn)object4).aaf((Map)object3, (String)object);
        }
    }

    private boolean tix() {
        boolean bl = true;
        List list = this.bwsw.gcj().sow();
        for (nnh nnh2 : list) {
            Object object;
            if (nnh2.getSetName() == null) {
                object = nnk.dzk(nnh2.soi());
                nhv.aav(5, this.getClass().getSimpleName(), "validateStateMappings() : State [" + (String)object + "] has invalid setname [null]!");
                bl = false;
            }
            object = this.bwsw.gcl().soc();
            boolean bl2 = false;
            Object object2 = object.iterator();
            while (object2.hasNext()) {
                nnb nnb2 = (nnb)object2.next();
                if (!nnb2.ral().equalsIgnoreCase(nnh2.getSetName())) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            object2 = nnk.dzk(nnh2.soi());
            nhv.aav(5, this.getClass().getSimpleName(), "validateStateMappings() : State [" + (String)object2 + "] refers to non-existing set [" + nnh2.getSetName() + "] !");
            bl = false;
        }
        return bl;
    }

    void abk(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/parts/");
            object = new pxa("xml", "Animation Part Templates");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            this.bvs(((File)object).getName());
        }
    }

    protected void abl(ActionEvent actionEvent) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/parts/");
            nwx2.addChoosableFileFilter(new pxa("xml", "XML Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null && n == 0) {
            String string = lqo2.toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveTransitionButtonButton_actionPerformed() : Save Transition file");
                lwo lwo2 = new lwo();
                lwo2.aaa(this.bwsw.gcr(), lqo2);
                this.bwsw.gcr().avo(lqo2.getName());
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    protected void abm(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/transitions/");
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadTransitionButtonButton_actionPerformed() : Load Transition");
            lvp lvp2 = new lvp();
            nno nno2 = lvp2.abk((lqo)object);
            if (nno2 != null) {
                this.bwsw.aaa(nno2);
                ohe ohe2 = (ohe)this.bwst.getModel();
                ohe2.agc(nno2.spy());
                this.bwtj.bvb(nno2.getName());
                this.bwtk.bvb(nno2.spz());
                this.bwtk.repaint();
            }
            this.bwst.revalidate();
        }
    }

    protected void abn(ActionEvent actionEvent) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/transitions/");
            nwx2.addChoosableFileFilter(new pxa("xml", "XML Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null && n == 0) {
            String string = lqo2.toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveTransitionButtonButton_actionPerformed() : Save Transition file");
                lwi lwi2 = new lwi();
                lwi2.aaa(this.bwsw.gci(), lqo2);
                this.bwsw.gci().btu(lqo2.getName());
                this.bwtk.bvb(this.bwsw.gci().spz());
                this.bwtk.repaint();
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    void abo(ActionEvent actionEvent) {
        boolean bl = false;
        int n = JOptionPane.showConfirmDialog(this, "Save All Files?", "Save options", 0, 3);
        if (n == 0) {
            bl = true;
        }
        nwx nwx2 = null;
        n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/animation/");
            nwx2.addChoosableFileFilter(new pxa("xml", "Animation Files"));
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        lqo lqo2 = nwx2.tfa();
        if (lqo2 != null && n == 0) {
            String string = lqo2.toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                lwq lwq2 = new lwq();
                lwq2.aaa(this.bwsw, lqo2, bl);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    @Override
    public void aaa(nwx nwx2, lqo lqo2) {
        SFGUID sFGUID = this.bwdk.ted().azx(this.bwsw.getGUID());
        nhv.aav(0, this.getClass().getName(), "loadFileChooserFile() : Callback from Attachable Item FikleExplorer! NewGUID = " + String.valueOf(sFGUID));
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(lqo2.getAbsolutePath());
        hge2.ahm(sFGUID);
        hge2.azp(true);
        this.bwdk.aaa(hge2);
        SFWorldbuilderGlobals.bvwo = sFGUID;
    }

    void bvu(String string) {
        off off2;
        String[] stringArray = this.bwsw.gcg();
        if (stringArray == null) {
            nhv.aav(5, this.getClass().getName(), "showSetFrameInfo() : AnimObject's framenames is null!");
            return;
        }
        Map map2 = this.bwsw.gcs();
        if (map2 == null) {
            nhv.aav(5, this.getClass().getName(), "showSetFrameInfo() : SetFrameInfoMap is null!");
            return;
        }
        String[] stringArray2 = (String[])map2.get(string);
        if (stringArray2 == null) {
            nhv.aav(5, this.getClass().getName(), "showSetFrameInfo() : SetFrameInfoMap does not contain FrameNames for Set [" + string + "]");
            return;
        }
        nhv.aav(0, this.getClass().getName(), "showSetFrameInfo() : Frames for Set [" + string + "]");
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i];
            String string3 = "n/a";
            for (int j = 0; j < stringArray2.length; ++j) {
                if (!string2.equals(stringArray2[j])) continue;
                string3 = stringArray2[j];
                arrayList2.add(string3);
                break;
            }
            off2 = new off(string2, string3);
            arrayList.add(off2);
        }
        if (arrayList2.size() != stringArray2.length) {
            nhv.aav(0, this.getClass().getName(), "showSetFrameInfo() : SetFrameNames.length = " + stringArray2.length + ", MappedSetFrameList.size() = " + arrayList2.size());
            ArrayList arrayList3 = ner.rzj();
            for (int i = 0; i < stringArray2.length; ++i) {
                arrayList3.add(stringArray2[i]);
            }
            arrayList3.removeAll(arrayList2);
            for (String string3 : arrayList3) {
                off2 = new off("NOT IN REF.POSE", string3);
                arrayList.add(off2);
            }
        }
        ofd ofd2 = new ofd(string, arrayList);
        this.bwdk.tdt().add(ofd2);
        ofd2.setVisible(true);
    }

    public void aaa(SFAnimationCreationStatesTemplateMapper sFAnimationCreationStatesTemplateMapper) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFAnimationCreationStatesTemplateMapper.class});
        xStream.processAnnotations(SFAnimationCreationStatesTemplateMapper.class);
        String string = xStream.toXML(sFAnimationCreationStatesTemplateMapper);
        Document document = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_statemapping.xml";
        lrr.aaa(document, new lqo(string2));
    }

    public SFAnimationCreationStatesTemplateMapper tiy() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFAnimationCreationStatesTemplateMapper.class});
        xStream.processAnnotations(SFAnimationCreationStatesTemplateMapper.class);
        Object object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_statemapping.xml";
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
            return null;
        }
        assert (string.length() > 0);
        Object object2 = xStream.fromXML(string);
        assert (object2 instanceof SFAnimationCreationStatesTemplateMapper);
        return (SFAnimationCreationStatesTemplateMapper)object2;
    }
}

