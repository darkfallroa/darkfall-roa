// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.KeyEventDispatcher;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class mxm
extends JFrame
implements KeyEventDispatcher,
ActionListener,
KeyListener {
    mwo bnyk = null;
    private mwz bnyl;
    private mxq bnym;
    private myj bnyn;
    private myv bnyo;
    private mzd bnyp;
    private nac bnyq;
    private nan bnyr;
    private nbh bnys;
    private nbo bnyt;
    private mxv bnyu;
    private myo bnyv;
    private myz bnyw;
    private mzp bnyx;
    private nai bnyy;
    private nay bnyz;
    private nbl bnza;
    private SFXMLVerifierPropertyView bnzb;
    private JTabbedPane bnzc;
    private JTabbedPane bnzd;
    private JSplitPane bnze;
    private List bnzf = ner.rzj();
    private SFListItemTree bdwa = SFGamelogicInfo.sbu();
    private SFListItemTree caw = SFGamelogicInfo.sbv();
    private SFListItemTree nht = SFGamelogicInfo.sbw();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private String bnzg = null;
    private String bnzh = null;
    private String bnzi = null;
    private String bnzj = null;
    private String bnzk = null;
    private String bnzl = null;
    private String bnzm = null;
    private String bnzn = null;
    private String bnzo = null;
    private String bnzp = null;
    private bvx bnzq = null;
    private String bnzr = "";
    private String bnzs = "";
    private String bnzt = "";
    private String bnzu = "";
    private String bnzv = "";
    private String bnzw = "";
    private lsn bnzx = new lsn();
    private lxu bnzy = new lxu();
    private lwt bnzz = new lwt();
    private lwv boaa = new lwv();
    private boolean bnta = false;
    private boolean bntb = false;
    private mxo aig = null;
    private mxe boab = null;
    private mwn boac = null;
    private Map boad = new HashMap();
    private Map boae = new HashMap();
    private Map boaf = new HashMap();

    public mxm() {
        this.ack();
    }

    public mxm(mwo mwo2) {
        assert (this.bnyk != null);
        this.bnyk = mwo2;
        try {
            this.rvu();
        }
        catch (acf acf2) {
            nhv.aad("SFXMLEditor", acf2);
            System.exit(0);
        }
    }

    private void ack() {
        this.bnyk = this.rut();
        nhv.sgx().aaa(SFOutSocket$OutSocketTypes.XMLEDITOR);
        nhv.aav(1, "SFXMLEditor", "init() Initializing XMLEditor...");
        try {
            this.rvu();
        }
        catch (acf acf2) {
            nhv.aad("SFXMLEditor", acf2);
            System.exit(0);
        }
        this.bnzc = new JTabbedPane();
        this.bnzd = new JTabbedPane();
        if (this.bnyk.bnvr) {
            this.bnyl = new mwz(this);
            this.bnyl.ack();
            this.bnzc.add("ActionTree", this.bnyl);
        }
        if (this.bnyk.bnvs) {
            this.bnym = new mxq(this);
            this.bnym.ack();
            this.bnzc.add("EffectTree", this.bnym);
        }
        if (this.bnyk.bnvu) {
            this.bnyv = new myo(this);
            this.bnzd.add("Gamelogic PropertyView", this.bnyv);
        }
        if (this.bnyk.bnvv) {
            this.bnyo = new myv(this);
            this.bnyo.ack();
            this.bnzc.add("ObjectTree", this.bnyo);
        }
        if (this.bnyk.bnvt) {
            this.bnyn = new myj(this);
            this.bnyn.ack();
            this.bnzc.add("FunctionTree", this.bnyn);
            this.bnyu = new mxv(this);
            this.bnzd.add("Function PropertyView", this.bnyu);
        }
        if (this.bnyk.bnvw) {
            this.bnyp = new mzd(this);
            this.bnyp.ack();
            this.bnzc.add("PaperdollTree", this.bnyp);
            this.bnyw = new myz(this);
            this.bnzd.add("Paperdoll PropertyView", this.bnyw);
        }
        if (this.bnyk.bnvx) {
            this.bnyq = new nac(this);
            this.bnyq.ack();
            this.bnzc.add("RecipeTree", this.bnyq);
            this.bnyx = new mzp(this);
            this.bnzd.add("Recipe PropertyView", this.bnyx);
        }
        if (this.bnyk.bnvy) {
            this.bnyr = new nan(this);
            this.bnyr.ack();
            this.bnzc.add("ResourceTree", this.bnyr);
            this.bnyy = new nai(this);
            this.bnzd.add("Resource PropertyView", this.bnyy);
        }
        if (this.bnyk.bnvz) {
            this.bnys = new nbh(this);
            this.bnys.ack();
            this.bnzc.add("SkillTree", this.bnys);
            this.bnyz = new nay(this);
            this.bnzd.add("Skill PropertyView", this.bnyz);
        }
        if (this.bnyk.bnwa) {
            this.bnyt = new nbo(this);
            this.bnyt.ack();
            this.bnzc.add("SpecialEffectTreeView", this.bnyt);
            this.bnza = new nbl(this);
            this.bnzd.add("SpecialEffect PropertyView", this.bnza);
        }
        if (this.bnyk.bnwb && this.bnyk.bnvs && this.bnyk.bnvt && this.bnyk.bnvy && this.bnyk.bnvz && this.bnyk.bnwa) {
            this.bnzb = new SFXMLVerifierPropertyView(this);
            this.bnzd.add("XMLVerifier PropertyView", this.bnzb);
        }
        mys.bnwf = this.bnyk.bnwf;
        this.bnze = new JSplitPane(1, this.bnzc, this.bnzd);
        this.bnze.setDividerLocation(400);
        this.setContentPane(this.bnze);
        this.setTitle("Lars Erik's XML Editor");
        this.setSize(new Dimension(this.bnyk.bmdy, this.bnyk.bmdx));
        this.setLocation(new Point(this.bnyk.bnun, this.bnyk.bnuo));
        this.aaa(this.bnzc, this.bnyk.bnwc);
        this.aaa(this.bnzd, this.bnyk.bnwd);
        if (this.bnyk.bnwe > 1000) {
            this.aig = new mxo(40000, this.bnyk.bnwe);
            this.aig.sgp();
        }
        this.rrz();
        this.setResizable(true);
        this.setVisible(true);
        this.addWindowListener(new mxn(this));
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.addKeyListener(this);
        nhv.aav(1, "SFXMLEditor", "init() Finished initialization.");
    }

    public void rus() {
        nhv.sgx().sgw();
        if (this.aig != null) {
            this.aig.close();
        }
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.processKeyEvent(keyEvent);
        return false;
    }

    private void rrz() {
        JMenuBar jMenuBar = new JMenuBar();
        this.setJMenuBar(jMenuBar);
        JMenu jMenu = new JMenu("Preferences");
        jMenuBar.add(jMenu);
        JCheckBoxMenuItem jCheckBoxMenuItem = new JCheckBoxMenuItem("EnableActionEditing");
        jCheckBoxMenuItem.addActionListener(this);
        jCheckBoxMenuItem.setSelected(this.bnyk.bnvr);
        jMenu.add(jCheckBoxMenuItem);
        JCheckBoxMenuItem jCheckBoxMenuItem2 = new JCheckBoxMenuItem("EnableEffectEditing");
        jCheckBoxMenuItem2.addActionListener(this);
        jCheckBoxMenuItem2.setSelected(this.bnyk.bnvs);
        jMenu.add(jCheckBoxMenuItem2);
        JCheckBoxMenuItem jCheckBoxMenuItem3 = new JCheckBoxMenuItem("EnableFunctionEditing");
        jCheckBoxMenuItem3.addActionListener(this);
        jCheckBoxMenuItem3.setSelected(this.bnyk.bnvt);
        jMenu.add(jCheckBoxMenuItem3);
        JCheckBoxMenuItem jCheckBoxMenuItem4 = new JCheckBoxMenuItem("EnableGamelogicConfigEditing");
        jCheckBoxMenuItem4.addActionListener(this);
        jCheckBoxMenuItem4.setSelected(this.bnyk.bnvu);
        jMenu.add(jCheckBoxMenuItem4);
        JCheckBoxMenuItem jCheckBoxMenuItem5 = new JCheckBoxMenuItem("EnableObjectEditing");
        jCheckBoxMenuItem5.addActionListener(this);
        jCheckBoxMenuItem5.setSelected(this.bnyk.bnvv);
        jMenu.add(jCheckBoxMenuItem5);
        JCheckBoxMenuItem jCheckBoxMenuItem6 = new JCheckBoxMenuItem("EnablePaperDollEditing");
        jCheckBoxMenuItem6.addActionListener(this);
        jCheckBoxMenuItem6.setSelected(this.bnyk.bnvw);
        jMenu.add(jCheckBoxMenuItem6);
        JCheckBoxMenuItem jCheckBoxMenuItem7 = new JCheckBoxMenuItem("EnableRecipesEditing");
        jCheckBoxMenuItem7.addActionListener(this);
        jCheckBoxMenuItem7.setSelected(this.bnyk.bnvx);
        jMenu.add(jCheckBoxMenuItem7);
        JCheckBoxMenuItem jCheckBoxMenuItem8 = new JCheckBoxMenuItem("EnableResourceEditing");
        jCheckBoxMenuItem8.addActionListener(this);
        jCheckBoxMenuItem8.setSelected(this.bnyk.bnvy);
        jMenu.add(jCheckBoxMenuItem8);
        JCheckBoxMenuItem jCheckBoxMenuItem9 = new JCheckBoxMenuItem("EnableSkillEditing");
        jCheckBoxMenuItem9.addActionListener(this);
        jCheckBoxMenuItem9.setSelected(this.bnyk.bnvz);
        jMenu.add(jCheckBoxMenuItem9);
        JCheckBoxMenuItem jCheckBoxMenuItem10 = new JCheckBoxMenuItem("EnableSpecialEffectEditing");
        jCheckBoxMenuItem10.addActionListener(this);
        jCheckBoxMenuItem10.setSelected(this.bnyk.bnwa);
        jMenu.add(jCheckBoxMenuItem10);
        JCheckBoxMenuItem jCheckBoxMenuItem11 = new JCheckBoxMenuItem("EnableXMLVerifierEditing");
        jCheckBoxMenuItem11.addActionListener(this);
        jCheckBoxMenuItem11.setSelected(this.bnyk.bnwb);
        jMenu.add(jCheckBoxMenuItem11);
        jMenu.addSeparator();
        JMenuItem jMenuItem = new JMenuItem("Enable All");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        JMenuItem jMenuItem2 = new JMenuItem("Disable All");
        jMenuItem2.addActionListener(this);
        jMenu.add(jMenuItem2);
        jMenu.addSeparator();
        JCheckBoxMenuItem jCheckBoxMenuItem12 = new JCheckBoxMenuItem("InverseSortOrder");
        jCheckBoxMenuItem12.addActionListener(this);
        jCheckBoxMenuItem12.setSelected(this.bnyk.bnwf);
        jMenu.add(jCheckBoxMenuItem12);
        JMenu jMenu2 = new JMenu("Tools");
        jMenuBar.add(jMenu2);
        JMenuItem jMenuItem3 = new JMenuItem("Class Reflector");
        jMenuItem3.addActionListener(this);
        jMenu2.add(jMenuItem3);
        JMenuItem jMenuItem4 = new JMenuItem("Enumeration Reflector");
        jMenuItem4.addActionListener(this);
        jMenu2.add(jMenuItem4);
    }

    public mwo rut() {
        mwo mwo2 = new mwo();
        try {
            lqo lqo2 = new lqo(System.getProperty("user.dir") + "/XMLEditorConfig.xml");
            BufferedReader bufferedReader = new BufferedReader(new FileReader(lqo2));
            String string = bufferedReader.readLine();
            while (string != null && string != "" && !string.startsWith("#")) {
                if (string.startsWith("WindowX")) {
                    mwo2.bnun = Integer.parseInt(string.substring(8));
                } else if (string.startsWith("WindowY")) {
                    mwo2.bnuo = Integer.parseInt(string.substring(8));
                } else if (string.startsWith("WindowWidth")) {
                    mwo2.bmdy = Integer.parseInt(string.substring(12));
                } else if (string.startsWith("WindowHeight")) {
                    mwo2.bmdx = Integer.parseInt(string.substring(13));
                } else if (string.startsWith("EnableActionEditing")) {
                    mwo2.bnvr = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnableEffectEditing")) {
                    mwo2.bnvs = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnableFunctionEditing")) {
                    mwo2.bnvt = Boolean.parseBoolean(string.substring(22));
                } else if (string.startsWith("EnableGamelogicConfigEditing")) {
                    mwo2.bnvu = Boolean.parseBoolean(string.substring(29));
                } else if (string.startsWith("EnableObjectEditing")) {
                    mwo2.bnvv = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnablePaperDollEditing")) {
                    mwo2.bnvw = Boolean.parseBoolean(string.substring(23));
                } else if (string.startsWith("EnableRecipesEditing")) {
                    mwo2.bnvx = Boolean.parseBoolean(string.substring(21));
                } else if (string.startsWith("EnableResourceEditing")) {
                    mwo2.bnvy = Boolean.parseBoolean(string.substring(22));
                } else if (string.startsWith("EnableSkillEditing")) {
                    mwo2.bnvz = Boolean.parseBoolean(string.substring(19));
                } else if (string.startsWith("EnableSpecialEffectEditing")) {
                    mwo2.bnwa = Boolean.parseBoolean(string.substring(27));
                } else if (string.startsWith("EnableXMLVerifierEditing")) {
                    mwo2.bnwb = Boolean.parseBoolean(string.substring(25));
                } else if (string.startsWith("InverseSortOrder")) {
                    mwo2.bnwf = Boolean.parseBoolean(string.substring(17));
                } else if (string.startsWith("SelectedTreeViewTab")) {
                    mwo2.bnwc = string.substring(20);
                } else if (string.startsWith("SelectedPropertyViewTab")) {
                    mwo2.bnwd = string.substring(24);
                } else if (string.startsWith("SendPortNumber")) {
                    mwo2.bnwe = Integer.parseInt(string.substring(15));
                }
                string = bufferedReader.readLine();
            }
            bufferedReader.close();
        }
        catch (Exception exception) {
            nhv.aav(1, "SFXMLEditor", "readConfig() No configfile found.");
        }
        return mwo2;
    }

    public void aaa(mwo mwo2) {
        System.out.println("Writing editorconfig..");
        try {
            lqo lqo2 = new lqo(System.getProperty("user.dir") + "/XMLEditorConfig.xml");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(lqo2));
            bufferedWriter.write("** XMLEditorConfig **\n");
            bufferedWriter.write("WindowX=" + (int)this.getLocation().getX() + "\n");
            bufferedWriter.write("WindowY=" + (int)this.getLocation().getY() + "\n");
            bufferedWriter.write("WindowWidth=" + (int)this.getSize().getWidth() + "\n");
            bufferedWriter.write("WindowHeight=" + (int)this.getSize().getHeight() + "\n");
            bufferedWriter.write("EnableActionEditing=" + mwo2.bnvr + "\n");
            bufferedWriter.write("EnableEffectEditing=" + mwo2.bnvs + "\n");
            bufferedWriter.write("EnableFunctionEditing=" + mwo2.bnvt + "\n");
            bufferedWriter.write("EnableGamelogicConfigEditing=" + mwo2.bnvu + "\n");
            bufferedWriter.write("EnableObjectEditing=" + mwo2.bnvv + "\n");
            bufferedWriter.write("EnablePaperDollEditing=" + mwo2.bnvw + "\n");
            bufferedWriter.write("EnableRecipesEditing=" + mwo2.bnvx + "\n");
            bufferedWriter.write("EnableResourceEditing=true\n");
            bufferedWriter.write("EnableSkillEditing=" + mwo2.bnvz + "\n");
            bufferedWriter.write("EnableSpecialEffectEditing=" + mwo2.bnwa + "\n");
            bufferedWriter.write("EnableXMLVerifierEditing=" + mwo2.bnwb + "\n");
            bufferedWriter.write("InverseSortOrder=" + mwo2.bnwf + "\n");
            if (this.bnzc.getTabCount() == 0) {
                bufferedWriter.write("SelectedTreeViewTab=NULL\n");
            } else {
                bufferedWriter.write("SelectedTreeViewTab=" + this.bnzc.getTitleAt(this.bnzc.getSelectedIndex()) + "\n");
            }
            if (this.bnzd.getTabCount() == 0) {
                bufferedWriter.write("SelectedPropertyViewTab=NULL\n");
            } else {
                bufferedWriter.write("SelectedPropertyViewTab=" + this.bnzd.getTitleAt(this.bnzd.getSelectedIndex()) + "\n");
            }
            bufferedWriter.write("SendPortNumber=" + mwo2.bnwe);
            bufferedWriter.close();
        }
        catch (Exception exception) {
            nhv.aad("SFXMLEditor", exception);
        }
    }

    private void aaa(JTabbedPane jTabbedPane, String string) {
        for (int i = 0; i < jTabbedPane.getTabCount(); ++i) {
            if (!jTabbedPane.getTitleAt(i).equalsIgnoreCase(string)) continue;
            jTabbedPane.setSelectedIndex(i);
            return;
        }
    }

    public void aby(int n, String string) {
        if (this.aig != null) {
            this.aig.abz(n, string);
        }
    }

    public void bok(String string) {
        int n = this.bdwa.arm(this.bnzg);
        if (n > 0) {
            if (this.bdwa.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Action called: " + string, "Unable to rename Action", 1);
                return;
            }
            nhv.aav(0, "SFXMLEditor", "changeActionName() Changing name from " + this.bnzg + " to " + string);
            ngx ngx2 = this.bdwa.dxj(n);
            this.bdwa.aaa(ngx2, string);
            this.bnyl.bpy(string);
            this.bnzg = string;
        }
    }

    public void bol(String string) {
        if (this.bnyl.aaf(this.bnzg, this.bnzh, string)) {
            int n = this.bdwa.arm(this.bnzg);
            int n2 = this.bdwa.arm(string);
            ngx ngx2 = this.bdwa.dxj(n);
            ngx ngx3 = this.bdwa.dxj(n2);
            this.ResourceTree.aab(ngx2, ngx3);
            nhv.aav(0, "SFXMLEditor", "moveAction() Moved Action '" + ngx2.getName() + "' in the tree.");
            this.bnzh = string;
        } else {
            nhv.aav(5, "SFXMLEditor", "moveAction() Unable to move Action '" + this.bnzg + "' in the treeview.");
        }
    }

    public void bom(String string) {
        int n = this.caw.arm(this.bnzi);
        if (n > 0) {
            if (this.caw.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Effect called: " + string, "Unable to rename Effect", 1);
                return;
            }
            nhv.aav(0, "SFXMLEditor", "changeEffectName() Changing name from " + this.bnzi + " to " + string);
            ngx ngx2 = this.caw.dxj(n);
            this.caw.aaa(ngx2, string);
            this.bnym.bpy(string);
            this.bnzi = string;
        }
    }

    public void bon(String string) {
        if (this.bnym.aaf(this.bnzi, this.bnzj, string)) {
            int n = this.caw.arm(this.bnzi);
            int n2 = this.caw.arm(string);
            ngx ngx2 = this.caw.dxj(n);
            ngx ngx3 = this.caw.dxj(n2);
            this.ResourceTree.aab(ngx2, ngx3);
            nhv.aav(0, "SFXMLEditor", "moveEffect() Moved Effect '" + ngx2.getName() + "' in the tree.");
            this.bnzj = string;
        } else {
            nhv.aav(5, "SFXMLEditor", "moveEffect() Unable to move Effect '" + this.bnzi + "' in the treeview.");
        }
    }

    public void boo(String string) {
        int n = this.nht.arm(this.bnzk);
        if (n > 0) {
            if (this.nht.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Function called: " + string, "Unable to rename Function", 1);
                return;
            }
            nhv.aav(0, "SFXMLEditor", "changeFunctionName() Changing name from " + this.bnzk + " to " + string);
            ngx ngx2 = this.nht.dxj(n);
            this.nht.aaa(ngx2, string);
            this.bnyn.bpy(string);
            this.bnzk = string;
        }
    }

    public void bop(String string) {
        if (this.bnyn.aaf(this.bnzk, this.bnzl, string)) {
            int n = this.nht.arm(this.bnzk);
            int n2 = this.nht.arm(string);
            ngx ngx2 = this.nht.dxj(n);
            ngx ngx3 = this.nht.dxj(n2);
            this.ResourceTree.aab(ngx2, ngx3);
            nhv.aav(0, "SFXMLEditor", "moveFunction() Moved function '" + ngx2.getName() + "' in the tree.");
            this.bnzl = string;
        } else {
            nhv.aav(5, "SFXMLEditor", "moveFunction() Unable to move function '" + this.bnzk + "' in the treeview.");
        }
    }

    public void boq(String string) {
        int n = this.ResourceTree.arm(this.bnzo);
        if (n > 0) {
            if (this.ResourceTree.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a resource called: " + string, "Unable to rename resource", 1);
                return;
            }
            ngx ngx2 = this.ResourceTree.dxj(n);
            this.ResourceTree.aaa(ngx2, string);
            this.bnyr.bpy(string);
            this.bnzo = string;
        }
    }

    public void bor(String string) {
        if (this.bnyr.aaf(this.bnzo, this.bnzp, string)) {
            int n = this.ResourceTree.arm(this.bnzo);
            int n2 = this.ResourceTree.arm(string);
            ngx ngx2 = this.ResourceTree.dxj(n);
            ngx ngx3 = this.ResourceTree.dxj(n2);
            this.ResourceTree.aab(ngx2, ngx3);
            this.bnzp = string;
        } else {
            nhv.aav(5, "SFXMLEditor", "moveResource() Unable to move resource '" + this.bnzo + "' in the treeview.");
        }
    }

    public void bos(String string) {
        int n = this.kps.arm(this.bnzm);
        if (n > 0) {
            if (this.kps.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a skill called: " + string, "Unable to rename skill", 1);
                return;
            }
            nhv.aav(0, "SFXMLEditor", "changeSkillName() Changing name from '" + this.bnzm + "' to '" + string + "'");
            ngx ngx2 = this.kps.dxj(n);
            this.kps.aaa(ngx2, string);
            this.bnys.bpy(string);
            this.bnzm = string;
        }
    }

    public void bot(String string) {
        if (this.bnys.aaf(this.bnzm, this.bnzn, string)) {
            int n = this.kps.arm(this.bnzm);
            int n2 = this.kps.arm(string);
            ngx ngx2 = this.kps.dxj(n);
            ngx ngx3 = this.kps.dxj(n2);
            this.kps.aab(ngx2, ngx3);
            nhv.aav(0, "SFXMLEditor", "moveSkill() Moved Skill '" + ngx2.getName() + "' in the tree.");
            this.bnzn = string;
        } else {
            nhv.aav(5, "SFXMLEditor", "moveSkill() Unable to move Skill '" + this.bnzm + "' in the treeview.");
        }
    }

    public void aaa(SFSpecialEffect sFSpecialEffect, String string) {
        int n = this.kps.arm(this.bnzm);
        if (n > 0) {
            if (this.kps.aje(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a skill called: " + string, "Unable to rename skill", 1);
                return;
            }
            nhv.aav(0, "SFXMLEditor", "changeSkillName() Changing name from '" + this.bnzm + "' to '" + string + "'");
            ngx ngx2 = this.kps.dxj(n);
            this.kps.aaa(ngx2, string);
            this.bnys.bpy(string);
            this.bnzm = string;
        }
    }

    public void acn(String string, String string2) {
        this.bnzi = string;
        this.bnzj = string2;
        nhv.aav(0, "SFXMLEditor", "selectEffect() Selected Effect='" + this.bnzi + "' ParentEffect='" + this.bnzj + "'");
    }

    public String ruu() {
        return this.bnzi;
    }

    public void bou(String string) {
        if (string.equals(this.bnzi) || string.equals(this.bnzj)) {
            this.acn(null, null);
        }
    }

    public void aco(String string, String string2) {
        if (this.bnzt.equals("")) {
            this.bnzk = string;
            this.bnzl = string2;
            this.ruy();
            this.ruz();
        } else {
            String[] stringArray = this.bnyu.rvx();
            if (this.bnzt.equals("ParentFunction")) {
                stringArray[1] = string;
            } else if (this.bnzt.equals("OF_ReactionFunction")) {
                stringArray[5] = string;
            } else if (this.bnzt.equals("FA_Function")) {
                stringArray[6] = string;
            }
            this.bnyu.abx(stringArray);
        }
    }

    public void bov(String string) {
        if (string.equals(this.bnzk) || string.equals(this.bnzl)) {
            this.aco(null, null);
        }
    }

    public void aaa(azq azq2) {
        this.bnyx.aab(azq2);
    }

    public void aaa(ddz ddz2) {
        this.bnyx.aab(ddz2);
    }

    public void aad(cpj cpj2) {
        this.bnyw.aae(cpj2);
    }

    public void aad(SFMeshItem sFMeshItem) {
        this.bnyw.aae(sFMeshItem);
    }

    public void aab(cpo cpo2) {
        this.bnyw.aac(cpo2);
    }

    public void aai(deh deh2) {
        this.bnyx.aaj(deh2);
    }

    public void aaa(dei dei2) {
        this.bnyx.aab(dei2);
    }

    public void aac(dek dek2) {
        this.bnyx.aad(dek2);
    }

    public String ruv() {
        return this.bnzo;
    }

    public void acp(String string, String string2) {
        if (this.bnzv.equals("")) {
            this.bnzo = string;
            this.bnzp = string2;
            nhv.aav(0, "SFXMLEditor", "selectResource() Selected Resource='" + this.bnzo + "' ParentResource='" + this.bnzp + "'");
            this.rvd();
        } else {
            String[] stringArray = this.bnyy.rvx();
            if (this.bnzv.equals("ParentResource") && !this.bnzo.equals(string)) {
                stringArray[1] = string;
            }
            this.bnyy.abx(stringArray);
        }
    }

    public void bow(String string) {
        if (string.equals(this.bnzo) || string.equals(this.bnzp)) {
            this.acp(null, null);
        }
    }

    public String ruw() {
        return this.bnzm;
    }

    public void acq(String string, String string2) {
        if (this.bnzw.equals("")) {
            this.bnzm = string;
            this.bnzn = string2;
            nhv.aav(0, "SFXMLEditor", "selectSkill() Selected Skill='" + this.bnzm + "' ParentSkill='" + this.bnzn + "'");
            this.rve();
        } else {
            String[] stringArray = this.bnyz.rvx();
            if (this.bnzw.equals("ParentSkill") && !this.bnzm.equals(string)) {
                stringArray[1] = string;
            } else if (this.bnzw.equals("AS_Skill")) {
                stringArray[3] = string;
            }
            this.bnyz.abx(stringArray);
        }
    }

    public void box(String string) {
        if (string.equals(this.bnzm) || string.equals(this.bnzn)) {
            this.acq(null, null);
        }
    }

    public SFSpecialEffect rux() {
        return this.bnza.rux();
    }

    public void aaa(SFSpecialEffect sFSpecialEffect, boolean bl) {
        this.bnza.aab(sFSpecialEffect, bl);
    }

    private void dvo(int n) {
        this.bnzc.setSelectedIndex(n - 1);
    }

    private void dvp(int n) {
        this.bnzd.setSelectedIndex(n - 1);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = actionEvent.getActionCommand();
        if (string.equals("EnableActionEditing")) {
            this.bnyk.bnvr = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableEffectEditing")) {
            this.bnyk.bnvs = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableFunctionEditing")) {
            this.bnyk.bnvt = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableGamelogicConfigEditing")) {
            this.bnyk.bnvu = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableObjectEditing")) {
            this.bnyk.bnvv = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnablePaperDollEditing")) {
            this.bnyk.bnvw = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableRecipesEditing")) {
            this.bnyk.bnvx = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableResourceEditing")) {
            this.bnyk.bnvy = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableSkillEditing")) {
            this.bnyk.bnvz = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableSpecialEffectEditing")) {
            this.bnyk.bnwa = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableXMLVerifierEditing")) {
            this.bnyk.bnwb = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (!string.equals("Enable All") && !string.equals("Disable All")) {
            if (string.equals("InverseSortOrder")) {
                mys.bnwf = this.bnyk.bnwf = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
            } else if (string.equals("Class Reflector")) {
                if (this.boab == null) {
                    this.boab = new mxe(this, true);
                }
                this.boab.bop(true);
            } else if (string.equals("Enumeration Reflector")) {
                if (this.boab == null) {
                    this.boab = new mxe(this, false);
                }
                this.boab.bop(false);
            } else {
                nhv.aav(5, "SFXMLEditor", "actionPerformed() Invalid ActionCommand provided: '" + string + "'");
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 18) {
            this.bnta = true;
        } else if (keyEvent.getKeyCode() == 17) {
            this.bntb = true;
        } else if (this.bnta) {
            if (keyEvent.getKeyCode() == 112) {
                this.dvp(1);
            } else if (keyEvent.getKeyCode() == 113) {
                this.dvp(2);
            } else if (keyEvent.getKeyCode() == 114) {
                this.dvp(3);
            } else if (keyEvent.getKeyCode() == 115) {
                keyEvent.consume();
            }
        } else if (this.bntb) {
            if (keyEvent.getKeyCode() == 70) {
                nbu nbu2 = (nbu)this.bnzc.getSelectedComponent();
                if (nbu2 != null) {
                    nbu2.rxy();
                }
            } else if (keyEvent.getKeyCode() == 112) {
                this.dvo(1);
            } else if (keyEvent.getKeyCode() == 113) {
                this.dvo(2);
            } else if (keyEvent.getKeyCode() == 114) {
                this.dvo(3);
            } else if (keyEvent.getKeyCode() == 115) {
                this.dvo(4);
            } else if (keyEvent.getKeyCode() == 9) {
                int n = this.bnzc.getSelectedIndex();
                if (n == this.bnzc.getTabCount() - 1) {
                    this.dvo(1);
                } else {
                    this.dvo(this.bnzc.getSelectedIndex() + 2);
                }
            } else if (keyEvent.getKeyCode() == 16) {
                int n = this.bnzd.getSelectedIndex();
                if (n == this.bnzd.getTabCount() - 1) {
                    this.dvp(1);
                } else {
                    this.dvp(this.bnzd.getSelectedIndex() + 2);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 18) {
            this.bnta = false;
        } else if (keyEvent.getKeyCode() == 17) {
            this.bntb = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    public void ruy() {
        String[] stringArray = this.bnyu.rvx();
        stringArray[0] = this.bnzk;
        stringArray[1] = this.bnzl;
        stringArray[3] = this.bnzk;
        stringArray[6] = this.bnzk;
        this.bnyu.abx(stringArray);
    }

    public void ruz() {
        String[] stringArray = this.bnyu.rvx();
        bvx bvx2 = this.acr(stringArray[2], this.bnzk);
        if (bvx2 != null) {
            stringArray[4] = bvx2.fct();
            stringArray[5] = this.nht.dww(bvx2.nhx);
            this.bnzq = bvx2;
            this.bnyu.boq(false);
        } else {
            stringArray[4] = "";
            stringArray[5] = "";
            this.bnzq = null;
            this.bnyu.boq(true);
        }
        this.bnyu.abx(stringArray);
    }

    public void rva() {
        this.bnyp.rxx();
    }

    public void rvb() {
        this.bnyq.rxx();
    }

    public void rvc() {
        this.bnyt.rxx();
    }

    public void rvd() {
        String[] stringArray = this.bnyy.rvx();
        stringArray[0] = this.bnzo;
        stringArray[1] = this.bnzp;
        this.bnyy.abx(stringArray);
    }

    public void rve() {
        String[] stringArray = this.bnyz.rvx();
        stringArray[0] = this.bnzm;
        stringArray[1] = this.bnzn;
        stringArray[3] = this.bnzm;
        this.bnyz.abx(stringArray);
    }

    public void boy(String string) {
        this.bnzr = string;
    }

    public void boz(String string) {
        this.bnzt = string;
    }

    public void bpa(String string) {
        this.bnzu = string;
    }

    public void bpb(String string) {
        this.bnzv = string;
    }

    public void bpc(String string) {
        this.bnzw = string;
    }

    public void aaa(String string, String string2, String string3, String string4) {
        int n = this.agj(string);
        int n2 = this.nht.arm(string2);
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string3);
        int n3 = this.nht.arm(string4);
        if (n > 0 && n2 >= 0 && sFFunctionConstants$FunctionObjectTypes != null && n3 >= 0) {
            bvx bvx2 = this.acm(n, n2);
            if (bvx2 != null) {
                nhv.aav(4, "SFXMLEditor", "addObjectFunctionMapping() The mapping already exitst in the ObjectFunctionList!");
            } else {
                bvx2 = new bvx();
                bvx2.ObjectType = n;
                bvx2.hig = n2;
                bvx2.nhw = sFFunctionConstants$FunctionObjectTypes;
                bvx2.nhx = n3;
                this.bnzf.add(bvx2);
                nhv.aav(0, "SFXMLEditor", "addObjectFunctionMapping() Added a new mapping to the ObjectFunctionList.");
                this.aco(this.bnzk, this.bnzl);
            }
        } else {
            nhv.aav(0, "SFXMLEditor", "addObjectFunctionMapping() Invalid values provided.");
        }
    }

    public void aab(String string, String string2, String string3, String string4) {
        int n = this.agj(string);
        int n2 = this.nht.arm(string2);
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string3);
        int n3 = this.nht.arm(string4);
        if (n > 0 && n2 >= 0 && sFFunctionConstants$FunctionObjectTypes != null && n3 >= 0) {
            bvx bvx2 = this.acm(n, n2);
            if (bvx2 != null) {
                bvx2.ObjectType = n;
                bvx2.hig = n2;
                bvx2.nhw = sFFunctionConstants$FunctionObjectTypes;
                bvx2.nhx = n3;
                nhv.aav(0, "SFXMLEditor", "changeObjectFunctionMapping() Changed the mapping in the ObjectFunctionList.");
            } else {
                nhv.aav(5, "SFXMLEditor", "changeObjectFunctionMapping() The mapping was not found in the ObjectFunctionList.");
            }
        } else {
            nhv.aav(5, "SFXMLEditor", "changeObjectFunctionMapping() Invalid values provided.");
        }
    }

    public void rvf() {
        if (this.bnzq != null) {
            nhv.aav(0, "SFXMLEditor", "removeObjectFunctionMapping() Removed selected mapping.");
            bvx bvx2 = this.ajl(this.bnzq.ObjectType, this.bnzq.hig);
            this.aco(this.bnzk, this.bnzl);
        } else {
            nhv.aav(0, "SFXMLEditor", "removeObjectFunctionMapping() Unable to delete mapping since no mapping was selected.");
        }
    }

    public String[] rvg() {
        if (this.bnyo == null) {
            return new String[0];
        }
        return this.bnyo.rvg();
    }

    public int agj(String string) {
        return bbi.agj(string);
    }

    private bvx acr(String string, String string2) {
        int n = this.agj(string);
        int n2 = this.nht.arm(string2);
        if (n > 0 && n2 >= 0) {
            return this.acm(n, n2);
        }
        return null;
    }

    private bvx acm(int n, int n2) {
        bvx bvx2 = null;
        for (int i = 0; i < this.bnzf.size(); ++i) {
            bvx2 = (bvx)this.bnzf.get(i);
            if (!bvx2.acp(n, n2)) continue;
            return bvx2;
        }
        return null;
    }

    private bvx ajl(int n, int n2) {
        bvx bvx2 = null;
        for (int i = 0; i < this.bnzf.size(); ++i) {
            bvx2 = (bvx)this.bnzf.get(i);
            if (!bvx2.acp(n, n2)) continue;
            this.bnzf.remove(i);
            nhv.aav(0, "SFXMLEditor", "removeObjectFunctionMapping() Removed the matching ObjectFunctionMapping.");
            return bvx2;
        }
        nhv.aav(0, "SFXMLEditor", "removeObjectFunctionMapping() Found no matching ObjectFunctionMapping.");
        return null;
    }

    public Object[] rvh() {
        return new Object[]{"Gui Action", "Input Action", "Basic Action"};
    }

    public int bpd(String string) {
        if (string.equals("Gui Action")) {
            return 4096;
        }
        if (string.equals("Input Action")) {
            return 8192;
        }
        if (string.equals("Basic Action")) {
            return 12288;
        }
        nhv.aav(5, "SFXMLEditor", "getActionTypeForActionTypeName() Invalid ActionTypeName provided! " + string);
        assert (false);
        return -1;
    }

    public String dvq(int n) {
        int n2 = n & 0xF000;
        switch (n2) {
            case 4096: {
                return "Gui Action";
            }
            case 8192: {
                return "Input Action";
            }
            case 12288: {
                return "Basic Action";
            }
        }
        nhv.aav(5, "SFXMLEditor", "getActionTypeNameForAction() Invalid ActionType specified: " + n2);
        assert (false);
        return null;
    }

    public int dvr(int n) {
        return -1;
    }

    public Object[] rvi() {
        return new Object[0];
    }

    public void ahk(Object[] objectArray) {
        this.bnyu.ahl(objectArray);
    }

    public void rvj() {
        Iterator iterator = SFGamelogicInfo.scn().entrySet().iterator();
        Map.Entry entry = null;
        String string = null;
        while (iterator.hasNext()) {
            entry = iterator.next();
            string = (String)entry.getKey();
            if (!string.startsWith("EffectClass") || !(entry.getValue() instanceof dyl)) continue;
            this.bnza.aab((dyl)entry.getValue());
        }
    }

    public void rvk() {
        lsb lsb2 = new lsb();
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/objectfunctionmapping.xml";
        lsb2.aac(this.bnzf, string);
    }

    public void rvl() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/actiontree.xml";
        this.bnzx.aaa(this.bdwa, string);
    }

    public void rvm() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/effecttree.xml";
        this.bnzx.aab(SFGamelogicInfo.sbv(), string);
    }

    public void rvn() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/functiontree.xml";
        this.bnzx.aac(SFGamelogicInfo.sbw(), string);
    }

    public void rvo() {
        String string = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/reflectedclasses.xml";
        this.bnzz.aag(SFGamelogicInfo.scn(), string);
    }

    public void rvp() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/objecttree.xml";
        this.bnzx.aad(SFGamelogicInfo.sbx(), string);
    }

    public void aab(String string, Map map2, boolean bl) {
        String string2 = SFDarkfallConfig.bprh + "xml-files/common/paperdoll/" + string;
        if (bl) {
            this.bnzy.aae(string2, map2);
        } else {
            this.bnzy.aad(string2, map2);
        }
    }

    public void rvq() {
    }

    public void rvr() {
    }

    public void rvs() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/resourcetree.xml";
        this.bnzx.aae(SFGamelogicInfo.sby(), string);
    }

    public void rvt() {
        String string = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/skilltree.xml";
        this.bnzx.aaf(SFGamelogicInfo.sbz(), string);
    }

    public void abg(Map map2) {
        String string = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/specialeffects.xml";
        String string2 = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
        String string3 = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
        lzl lzl2 = new lzl();
        lzl2.aah(map2, string);
        lzl2.aah(this.boad, string2);
        lzl2.aah(this.boae, string3);
        for (Map.Entry entry : this.boaf.entrySet()) {
            String string4 = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/effects_for_objects/" + (String)entry.getKey();
            lzl2.aah((Map)entry.getValue(), string4);
        }
    }

    private void rvu() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        SFDarkfallConfig.bpll = true;
        lsm lsm2 = new lsm();
        if (this.bnyk.bnvr) {
            lsm2.bgl("xml-files/gamelogicinfo/actiontree.xml");
        }
        if (this.bnyk.bnvs) {
            lsm2.bgm("xml-files/gamelogicinfo/effecttree.xml");
        }
        if (this.bnyk.bnvt) {
            lsm2.bgn("xml-files/gamelogicinfo/functiontree.xml");
        }
        if (this.bnyk.bnvv) {
            lsm2.bgo("xml-files/gamelogicinfo/objecttree.xml");
        }
        if (this.bnyk.bnvy) {
            lsm2.bgp("xml-files/gamelogicinfo/resourcetree.xml");
        }
        if (this.bnyk.bnvz) {
            lsm2.bgq("xml-files/gamelogicinfo/skilltree.xml");
        }
        if (this.bnyk.bnwa) {
            object6 = "xml-files/common/specialeffect/reflectedclasses.xml";
            object5 = new lws();
            ((lws)object5).bjl((String)object6);
            object4 = new lzj();
            object6 = "xml-files/common/specialeffect/specialeffects.xml";
            object3 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
            object2 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
            ((lzj)object4).aaf((String)object6, SFGamelogicInfo.jde());
            ((lzj)object4).aaa((String)object3, this.boad, false, false);
            ((lzj)object4).aaa((String)object2, this.boae, false, false);
            object = null;
            String string = "xml-files/common/specialeffect/specialeffects_for_objects_index.xml";
            try {
                object = lrq.bfw(string);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file! -> " + String.valueOf(acn2));
                return;
            }
            if (object == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file. Document is null!");
                return;
            }
            Node node = lrq.aaa("SpecialEffectFiles", (Node)object);
            if (node == null) {
                nhv.aav(5, this.getClass().getName(), "parseAllEffects() : SFFile [" + string + "] is invalid!");
                assert (false);
                return;
            }
            this.boaf.clear();
            List list = lrq.aac("SFX", node);
            for (Node node2 : list) {
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("Filename");
                if (node3 != null) {
                    String string2 = node3.getNodeValue();
                    String string3 = "xml-files/common/specialeffect/effects_for_objects/" + string2;
                    HashMap hashMap = new HashMap();
                    try {
                        ((lzj)object4).aaa(string3, hashMap, false, true);
                    }
                    catch (Exception exception) {
                        nhv.aav(5, this.getClass().getName(), "loadDataFromXML() :failed to load " + string3 + " because " + String.valueOf(exception));
                    }
                    this.boaf.put(string2, hashMap);
                    continue;
                }
                assert (false) : "AttribNode is null";
            }
        }
        if (this.bnyk.bnvt && this.bnyk.bnvv) {
            object6 = lsa.qnk();
            ((lsa)object6).bgd("xml-files/server/gamelogicinfo/objectfunctionmapping.xml");
            this.bnzf = ((lsa)object6).qnm();
        }
        if (this.bnyk.bnvw && this.bnyk.bnvy) {
            object6 = new lxk();
            object5 = "xml-files/common/paperdoll/paperdoll masterfile.xml";
            ((lxk)object6).bju((String)object5);
        }
        if (this.bnyk.bnvx && this.bnyk.bnvs && this.bnyk.bnvy && this.bnyk.bnvz) {
            object6 = "xml-files/common/crafting/crafting recipes_masterfile.xml";
            object5 = new lxa();
            ((lxa)object5).bjo((String)object6);
        }
        if (this.bnyk.bnwb) {
            object6 = "xml-files/gamelogicinfo/missileinfolist.xml";
            object5 = new lyp();
            ((lyp)object5).bkt((String)object6);
            object6 = "xml-files/gamelogicinfo/targetgroups.xml";
            object4 = new ltd();
            ((ltd)object4).bhe((String)object6);
            object3 = new lyz();
            ((lyz)object3).qqb();
            object2 = new lyi();
            ((lyi)object2).bke("xml-files/common/crafting/resourceattributeinfo.xml");
            object6 = "xml-files/common/enchanting/enchanting resource groups.xml";
            object = new lyl();
            ((lyl)object).bkk((String)object6);
            object6 = "xml-files/common/enchanting/enchanting info list.xml";
            ((lyl)object).bkj((String)object6);
            object6 = "xml-files/common/enchanting/enchanting recipes_masterfile.xml";
            ((lyl)object).bkl((String)object6);
            object6 = "xml-files/gamelogicinfo/playerdefaultskilllist.xml";
            new lsf().bgf((String)object6);
        }
    }

    public static void main(String[] stringArray) {
        SFDarkfallConfig.bpmh = 20;
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "/";
        }
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        ngb.sbn().dwz(3);
        new mxm();
    }
}

