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
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class fwq
extends JFrame
implements KeyEventDispatcher,
ActionListener,
KeyListener {
    private byu gWf = null;
    private dsq gWg;
    private lnr gWh;
    private bgy gWi;
    private cfh gWj;
    private hhn gWk;
    private btp gWl;
    private dgu gWm;
    private epf gWn;
    private fpd gWo;
    private hua gWp;
    private ijg gWq;
    private etb gWr;
    private bdl gWs;
    private ggg gWt;
    private iry gWu;
    private lyq gWv;
    private jsg gWw;
    private JTabbedPane gWx;
    private JTabbedPane gWy;
    private JSplitPane gWz;
    private List gWA = kvs.cgy();
    private dux dXA = hsj.bvF();
    private dux si = hsj.bvG();
    private dux Oz = hsj.bvH();
    private dux ResourceTree = hsj.bvJ();
    private dux Xl = hsj.bvK();
    private String gWB = null;
    private String gWC = null;
    private String gWD = null;
    private String gWE = null;
    private String gWF = null;
    private String gWG = null;
    private String gWH = null;
    private String gWI = null;
    private String gWJ = null;
    private String gWK = null;
    private csb gWL = null;
    private String gWM = "";
    private String gWN = "";
    private String gWO = "";
    private String gWP = "";
    private String gWQ = "";
    private String gWR = "";
    private fib gWS = new fib();
    private dax gWT = new dax();
    private hfr gWU = new hfr();
    private efg gWV = new efg();
    private boolean gWW = false;
    private boolean gWX = false;
    private kml gWY = null;
    private xg gWZ = null;
    private lav gXa = null;
    private Map gXb = new HashMap();
    private Map gXc = new HashMap();
    private Map gXd = new HashMap();

    public fwq() {
        this.init();
    }

    public fwq(byu byu2) {
        assert (this.gWf != null);
        this.gWf = byu2;
        try {
            this.aXF();
        }
        catch (iyg iyg2) {
            dkh.log("SFXMLEditor", iyg2);
            System.exit(0);
        }
    }

    private void init() {
        this.gWf = this.aXf();
        dkh.aqz().a(SFOutSocket$OutSocketTypes.XMLEDITOR);
        dkh.c(1, "SFXMLEditor", "init() Initializing XMLEditor...");
        try {
            this.aXF();
        }
        catch (iyg iyg2) {
            dkh.log("SFXMLEditor", iyg2);
            System.exit(0);
        }
        this.gWx = new JTabbedPane();
        this.gWy = new JTabbedPane();
        if (this.gWf.dpT) {
            this.gWg = new dsq(this);
            this.gWg.init();
            this.gWx.add("ActionTree", this.gWg);
        }
        if (this.gWf.dpU) {
            this.gWh = new lnr(this);
            this.gWh.init();
            this.gWx.add("EffectTree", this.gWh);
        }
        if (this.gWf.dpW) {
            this.gWq = new ijg(this);
            this.gWy.add("Gamelogic PropertyView", this.gWq);
        }
        if (this.gWf.dpX) {
            this.gWj = new cfh(this);
            this.gWj.init();
            this.gWx.add("ObjectTree", this.gWj);
        }
        if (this.gWf.dpV) {
            this.gWi = new bgy(this);
            this.gWi.init();
            this.gWx.add("FunctionTree", this.gWi);
            this.gWp = new hua(this);
            this.gWy.add("Function PropertyView", this.gWp);
        }
        if (this.gWf.dpY) {
            this.gWk = new hhn(this);
            this.gWk.init();
            this.gWx.add("PaperdollTree", this.gWk);
            this.gWr = new etb(this);
            this.gWy.add("Paperdoll PropertyView", this.gWr);
        }
        if (this.gWf.dpZ) {
            this.gWl = new btp(this);
            this.gWl.init();
            this.gWx.add("RecipeTree", this.gWl);
            this.gWs = new bdl(this);
            this.gWy.add("Recipe PropertyView", this.gWs);
        }
        if (this.gWf.dqa) {
            this.gWm = new dgu(this);
            this.gWm.init();
            this.gWx.add("ResourceTree", this.gWm);
            this.gWt = new ggg(this);
            this.gWy.add("Resource PropertyView", this.gWt);
        }
        if (this.gWf.dqb) {
            this.gWn = new epf(this);
            this.gWn.init();
            this.gWx.add("SkillTree", this.gWn);
            this.gWu = new iry(this);
            this.gWy.add("Skill PropertyView", this.gWu);
        }
        if (this.gWf.dqc) {
            this.gWo = new fpd(this);
            this.gWo.init();
            this.gWx.add("SpecialEffectTreeView", this.gWo);
            this.gWv = new lyq(this);
            this.gWy.add("SpecialEffect PropertyView", this.gWv);
        }
        if (this.gWf.dqd && this.gWf.dpU && this.gWf.dpV && this.gWf.dqa && this.gWf.dqb && this.gWf.dqc) {
            this.gWw = new jsg(this);
            this.gWy.add("XMLVerifier PropertyView", this.gWw);
        }
        og.JI = this.gWf.JI;
        this.gWz = new JSplitPane(1, this.gWx, this.gWy);
        this.gWz.setDividerLocation(400);
        this.setContentPane(this.gWz);
        this.setTitle("Lars Erik's XML Editor");
        this.setSize(new Dimension(this.gWf.dpR, this.gWf.dpS));
        this.setLocation(new Point(this.gWf.dpP, this.gWf.dpQ));
        this.a(this.gWx, this.gWf.dqe);
        this.a(this.gWy, this.gWf.dqf);
        if (this.gWf.doY > 1000) {
            this.gWY = new kml(40000, this.gWf.doY);
            this.gWY.bind();
        }
        this.aXe();
        this.setResizable(true);
        this.setVisible(true);
        this.addWindowListener(new aku(this));
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.addKeyListener(this);
        dkh.c(1, "SFXMLEditor", "init() Finished initialization.");
    }

    public void aXd() {
        dkh.aqz().aqy();
        if (this.gWY != null) {
            this.gWY.close();
        }
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.processKeyEvent(keyEvent);
        return false;
    }

    private void aXe() {
        JMenuBar jMenuBar = new JMenuBar();
        this.setJMenuBar(jMenuBar);
        JMenu jMenu = new JMenu("Preferences");
        jMenuBar.add(jMenu);
        JCheckBoxMenuItem jCheckBoxMenuItem = new JCheckBoxMenuItem("EnableActionEditing");
        jCheckBoxMenuItem.addActionListener(this);
        jCheckBoxMenuItem.setSelected(this.gWf.dpT);
        jMenu.add(jCheckBoxMenuItem);
        JCheckBoxMenuItem jCheckBoxMenuItem2 = new JCheckBoxMenuItem("EnableEffectEditing");
        jCheckBoxMenuItem2.addActionListener(this);
        jCheckBoxMenuItem2.setSelected(this.gWf.dpU);
        jMenu.add(jCheckBoxMenuItem2);
        JCheckBoxMenuItem jCheckBoxMenuItem3 = new JCheckBoxMenuItem("EnableFunctionEditing");
        jCheckBoxMenuItem3.addActionListener(this);
        jCheckBoxMenuItem3.setSelected(this.gWf.dpV);
        jMenu.add(jCheckBoxMenuItem3);
        JCheckBoxMenuItem jCheckBoxMenuItem4 = new JCheckBoxMenuItem("EnableGamelogicConfigEditing");
        jCheckBoxMenuItem4.addActionListener(this);
        jCheckBoxMenuItem4.setSelected(this.gWf.dpW);
        jMenu.add(jCheckBoxMenuItem4);
        JCheckBoxMenuItem jCheckBoxMenuItem5 = new JCheckBoxMenuItem("EnableObjectEditing");
        jCheckBoxMenuItem5.addActionListener(this);
        jCheckBoxMenuItem5.setSelected(this.gWf.dpX);
        jMenu.add(jCheckBoxMenuItem5);
        JCheckBoxMenuItem jCheckBoxMenuItem6 = new JCheckBoxMenuItem("EnablePaperDollEditing");
        jCheckBoxMenuItem6.addActionListener(this);
        jCheckBoxMenuItem6.setSelected(this.gWf.dpY);
        jMenu.add(jCheckBoxMenuItem6);
        JCheckBoxMenuItem jCheckBoxMenuItem7 = new JCheckBoxMenuItem("EnableRecipesEditing");
        jCheckBoxMenuItem7.addActionListener(this);
        jCheckBoxMenuItem7.setSelected(this.gWf.dpZ);
        jMenu.add(jCheckBoxMenuItem7);
        JCheckBoxMenuItem jCheckBoxMenuItem8 = new JCheckBoxMenuItem("EnableResourceEditing");
        jCheckBoxMenuItem8.addActionListener(this);
        jCheckBoxMenuItem8.setSelected(this.gWf.dqa);
        jMenu.add(jCheckBoxMenuItem8);
        JCheckBoxMenuItem jCheckBoxMenuItem9 = new JCheckBoxMenuItem("EnableSkillEditing");
        jCheckBoxMenuItem9.addActionListener(this);
        jCheckBoxMenuItem9.setSelected(this.gWf.dqb);
        jMenu.add(jCheckBoxMenuItem9);
        JCheckBoxMenuItem jCheckBoxMenuItem10 = new JCheckBoxMenuItem("EnableSpecialEffectEditing");
        jCheckBoxMenuItem10.addActionListener(this);
        jCheckBoxMenuItem10.setSelected(this.gWf.dqc);
        jMenu.add(jCheckBoxMenuItem10);
        JCheckBoxMenuItem jCheckBoxMenuItem11 = new JCheckBoxMenuItem("EnableXMLVerifierEditing");
        jCheckBoxMenuItem11.addActionListener(this);
        jCheckBoxMenuItem11.setSelected(this.gWf.dqd);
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
        jCheckBoxMenuItem12.setSelected(this.gWf.JI);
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

    public byu aXf() {
        byu byu2 = new byu();
        try {
            jtz jtz2 = new jtz(System.getProperty("user.dir") + "/" + "XMLEditorConfig.xml");
            BufferedReader bufferedReader = new BufferedReader(new FileReader(jtz2));
            String string = bufferedReader.readLine();
            while (string != null && string != "" && !string.startsWith("#")) {
                if (string.startsWith("WindowX")) {
                    byu2.dpP = Integer.parseInt(string.substring(8));
                } else if (string.startsWith("WindowY")) {
                    byu2.dpQ = Integer.parseInt(string.substring(8));
                } else if (string.startsWith("WindowWidth")) {
                    byu2.dpR = Integer.parseInt(string.substring(12));
                } else if (string.startsWith("WindowHeight")) {
                    byu2.dpS = Integer.parseInt(string.substring(13));
                } else if (string.startsWith("EnableActionEditing")) {
                    byu2.dpT = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnableEffectEditing")) {
                    byu2.dpU = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnableFunctionEditing")) {
                    byu2.dpV = Boolean.parseBoolean(string.substring(22));
                } else if (string.startsWith("EnableGamelogicConfigEditing")) {
                    byu2.dpW = Boolean.parseBoolean(string.substring(29));
                } else if (string.startsWith("EnableObjectEditing")) {
                    byu2.dpX = Boolean.parseBoolean(string.substring(20));
                } else if (string.startsWith("EnablePaperDollEditing")) {
                    byu2.dpY = Boolean.parseBoolean(string.substring(23));
                } else if (string.startsWith("EnableRecipesEditing")) {
                    byu2.dpZ = Boolean.parseBoolean(string.substring(21));
                } else if (string.startsWith("EnableResourceEditing")) {
                    byu2.dqa = Boolean.parseBoolean(string.substring(22));
                } else if (string.startsWith("EnableSkillEditing")) {
                    byu2.dqb = Boolean.parseBoolean(string.substring(19));
                } else if (string.startsWith("EnableSpecialEffectEditing")) {
                    byu2.dqc = Boolean.parseBoolean(string.substring(27));
                } else if (string.startsWith("EnableXMLVerifierEditing")) {
                    byu2.dqd = Boolean.parseBoolean(string.substring(25));
                } else if (string.startsWith("InverseSortOrder")) {
                    byu2.JI = Boolean.parseBoolean(string.substring(17));
                } else if (string.startsWith("SelectedTreeViewTab")) {
                    byu2.dqe = string.substring(20);
                } else if (string.startsWith("SelectedPropertyViewTab")) {
                    byu2.dqf = string.substring(24);
                } else if (string.startsWith("SendPortNumber")) {
                    byu2.doY = Integer.parseInt(string.substring(15));
                }
                string = bufferedReader.readLine();
            }
            bufferedReader.close();
        }
        catch (Exception exception) {
            dkh.c(1, "SFXMLEditor", "readConfig() No configfile found.");
        }
        return byu2;
    }

    public void a(byu byu2) {
        System.out.println("Writing editorconfig..");
        try {
            jtz jtz2 = new jtz(System.getProperty("user.dir") + "/" + "XMLEditorConfig.xml");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(jtz2));
            bufferedWriter.write("** XMLEditorConfig **\n");
            bufferedWriter.write("WindowX=" + (int)this.getLocation().getX() + "\n");
            bufferedWriter.write("WindowY=" + (int)this.getLocation().getY() + "\n");
            bufferedWriter.write("WindowWidth=" + (int)this.getSize().getWidth() + "\n");
            bufferedWriter.write("WindowHeight=" + (int)this.getSize().getHeight() + "\n");
            bufferedWriter.write("EnableActionEditing=" + byu2.dpT + "\n");
            bufferedWriter.write("EnableEffectEditing=" + byu2.dpU + "\n");
            bufferedWriter.write("EnableFunctionEditing=" + byu2.dpV + "\n");
            bufferedWriter.write("EnableGamelogicConfigEditing=" + byu2.dpW + "\n");
            bufferedWriter.write("EnableObjectEditing=" + byu2.dpX + "\n");
            bufferedWriter.write("EnablePaperDollEditing=" + byu2.dpY + "\n");
            bufferedWriter.write("EnableRecipesEditing=" + byu2.dpZ + "\n");
            bufferedWriter.write("EnableResourceEditing=true\n");
            bufferedWriter.write("EnableSkillEditing=" + byu2.dqb + "\n");
            bufferedWriter.write("EnableSpecialEffectEditing=" + byu2.dqc + "\n");
            bufferedWriter.write("EnableXMLVerifierEditing=" + byu2.dqd + "\n");
            bufferedWriter.write("InverseSortOrder=" + byu2.JI + "\n");
            if (this.gWx.getTabCount() == 0) {
                bufferedWriter.write("SelectedTreeViewTab=NULL\n");
            } else {
                bufferedWriter.write("SelectedTreeViewTab=" + this.gWx.getTitleAt(this.gWx.getSelectedIndex()) + "\n");
            }
            if (this.gWy.getTabCount() == 0) {
                bufferedWriter.write("SelectedPropertyViewTab=NULL\n");
            } else {
                bufferedWriter.write("SelectedPropertyViewTab=" + this.gWy.getTitleAt(this.gWy.getSelectedIndex()) + "\n");
            }
            bufferedWriter.write("SendPortNumber=" + byu2.doY);
            bufferedWriter.close();
        }
        catch (Exception exception) {
            dkh.log("SFXMLEditor", exception);
        }
    }

    private void a(JTabbedPane jTabbedPane, String string) {
        for (int i2 = 0; i2 < jTabbedPane.getTabCount(); ++i2) {
            if (!jTabbedPane.getTitleAt(i2).equalsIgnoreCase(string)) continue;
            jTabbedPane.setSelectedIndex(i2);
            return;
        }
    }

    public void w(int n2, String string) {
        if (this.gWY != null) {
            this.gWY.w(n2, string);
        }
    }

    public void jG(String string) {
        int n2 = this.dXA.getType(this.gWB);
        if (n2 > 0) {
            if (this.dXA.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Action called: " + string, "Unable to rename Action", 1);
                return;
            }
            dkh.c(0, "SFXMLEditor", "changeActionName() Changing name from " + this.gWB + " to " + string);
            fcv fcv2 = this.dXA.pi(n2);
            this.dXA.a(fcv2, string);
            this.gWg.lP(string);
            this.gWB = string;
        }
    }

    public void jH(String string) {
        if (this.gWg.f(this.gWB, this.gWC, string)) {
            int n2 = this.dXA.getType(this.gWB);
            int n3 = this.dXA.getType(string);
            fcv fcv2 = this.dXA.pi(n2);
            fcv fcv3 = this.dXA.pi(n3);
            this.ResourceTree.a(fcv2, fcv3);
            dkh.c(0, "SFXMLEditor", "moveAction() Moved Action '" + fcv2.getName() + "' in the tree.");
            this.gWC = string;
        } else {
            dkh.c(5, "SFXMLEditor", "moveAction() Unable to move Action '" + this.gWB + "' in the treeview.");
        }
    }

    public void jI(String string) {
        int n2 = this.si.getType(this.gWD);
        if (n2 > 0) {
            if (this.si.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Effect called: " + string, "Unable to rename Effect", 1);
                return;
            }
            dkh.c(0, "SFXMLEditor", "changeEffectName() Changing name from " + this.gWD + " to " + string);
            fcv fcv2 = this.si.pi(n2);
            this.si.a(fcv2, string);
            this.gWh.lP(string);
            this.gWD = string;
        }
    }

    public void jJ(String string) {
        if (this.gWh.f(this.gWD, this.gWE, string)) {
            int n2 = this.si.getType(this.gWD);
            int n3 = this.si.getType(string);
            fcv fcv2 = this.si.pi(n2);
            fcv fcv3 = this.si.pi(n3);
            this.ResourceTree.a(fcv2, fcv3);
            dkh.c(0, "SFXMLEditor", "moveEffect() Moved Effect '" + fcv2.getName() + "' in the tree.");
            this.gWE = string;
        } else {
            dkh.c(5, "SFXMLEditor", "moveEffect() Unable to move Effect '" + this.gWD + "' in the treeview.");
        }
    }

    public void jK(String string) {
        int n2 = this.Oz.getType(this.gWF);
        if (n2 > 0) {
            if (this.Oz.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a Function called: " + string, "Unable to rename Function", 1);
                return;
            }
            dkh.c(0, "SFXMLEditor", "changeFunctionName() Changing name from " + this.gWF + " to " + string);
            fcv fcv2 = this.Oz.pi(n2);
            this.Oz.a(fcv2, string);
            this.gWi.lP(string);
            this.gWF = string;
        }
    }

    public void jL(String string) {
        if (this.gWi.f(this.gWF, this.gWG, string)) {
            int n2 = this.Oz.getType(this.gWF);
            int n3 = this.Oz.getType(string);
            fcv fcv2 = this.Oz.pi(n2);
            fcv fcv3 = this.Oz.pi(n3);
            this.ResourceTree.a(fcv2, fcv3);
            dkh.c(0, "SFXMLEditor", "moveFunction() Moved function '" + fcv2.getName() + "' in the tree.");
            this.gWG = string;
        } else {
            dkh.c(5, "SFXMLEditor", "moveFunction() Unable to move function '" + this.gWF + "' in the treeview.");
        }
    }

    public void jM(String string) {
        int n2 = this.ResourceTree.getType(this.gWJ);
        if (n2 > 0) {
            if (this.ResourceTree.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a resource called: " + string, "Unable to rename resource", 1);
                return;
            }
            fcv fcv2 = this.ResourceTree.pi(n2);
            this.ResourceTree.a(fcv2, string);
            this.gWm.lP(string);
            this.gWJ = string;
        }
    }

    public void jN(String string) {
        if (this.gWm.f(this.gWJ, this.gWK, string)) {
            int n2 = this.ResourceTree.getType(this.gWJ);
            int n3 = this.ResourceTree.getType(string);
            fcv fcv2 = this.ResourceTree.pi(n2);
            fcv fcv3 = this.ResourceTree.pi(n3);
            this.ResourceTree.a(fcv2, fcv3);
            this.gWK = string;
        } else {
            dkh.c(5, "SFXMLEditor", "moveResource() Unable to move resource '" + this.gWJ + "' in the treeview.");
        }
    }

    public void jO(String string) {
        int n2 = this.Xl.getType(this.gWH);
        if (n2 > 0) {
            if (this.Xl.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a skill called: " + string, "Unable to rename skill", 1);
                return;
            }
            dkh.c(0, "SFXMLEditor", "changeSkillName() Changing name from '" + this.gWH + "' to '" + string + "'");
            fcv fcv2 = this.Xl.pi(n2);
            this.Xl.a(fcv2, string);
            this.gWn.lP(string);
            this.gWH = string;
        }
    }

    public void jP(String string) {
        if (this.gWn.f(this.gWH, this.gWI, string)) {
            int n2 = this.Xl.getType(this.gWH);
            int n3 = this.Xl.getType(string);
            fcv fcv2 = this.Xl.pi(n2);
            fcv fcv3 = this.Xl.pi(n3);
            this.Xl.a(fcv2, fcv3);
            dkh.c(0, "SFXMLEditor", "moveSkill() Moved Skill '" + fcv2.getName() + "' in the tree.");
            this.gWI = string;
        } else {
            dkh.c(5, "SFXMLEditor", "moveSkill() Unable to move Skill '" + this.gWH + "' in the treeview.");
        }
    }

    public void a(SFSpecialEffect sFSpecialEffect, String string) {
        int n2 = this.Xl.getType(this.gWH);
        if (n2 > 0) {
            if (this.Xl.contains(string)) {
                JOptionPane.showMessageDialog(this, "There already exists a skill called: " + string, "Unable to rename skill", 1);
                return;
            }
            dkh.c(0, "SFXMLEditor", "changeSkillName() Changing name from '" + this.gWH + "' to '" + string + "'");
            fcv fcv2 = this.Xl.pi(n2);
            this.Xl.a(fcv2, string);
            this.gWn.lP(string);
            this.gWH = string;
        }
    }

    public void F(String string, String string2) {
        this.gWD = string;
        this.gWE = string2;
        dkh.c(0, "SFXMLEditor", "selectEffect() Selected Effect='" + this.gWD + "' ParentEffect='" + this.gWE + "'");
    }

    public String aXg() {
        return this.gWD;
    }

    public void jQ(String string) {
        if (string.equals(this.gWD) || string.equals(this.gWE)) {
            this.F(null, null);
        }
    }

    public void G(String string, String string2) {
        if (this.gWO.equals("")) {
            this.gWF = string;
            this.gWG = string2;
            this.aXk();
            this.aXl();
        } else {
            String[] stringArray = this.gWp.bdN();
            if (this.gWO.equals("ParentFunction")) {
                stringArray[1] = string;
            } else if (this.gWO.equals("OF_ReactionFunction")) {
                stringArray[5] = string;
            } else if (this.gWO.equals("FA_Function")) {
                stringArray[6] = string;
            }
            this.gWp.s(stringArray);
        }
    }

    public void jR(String string) {
        if (string.equals(this.gWF) || string.equals(this.gWG)) {
            this.G(null, null);
        }
    }

    public void b(atq atq2) {
        this.gWs.a(atq2);
    }

    public void b(hou hou2) {
        this.gWs.a(hou2);
    }

    public void b(sd sd2) {
        this.gWr.a(sd2);
    }

    public void c(jie jie2) {
        this.gWr.b(jie2);
    }

    public void c(kzt kzt2) {
        this.gWr.a(kzt2);
    }

    public void d(aax aax2) {
        this.gWs.a(aax2);
    }

    public void c(fnj fnj2) {
        this.gWs.a(fnj2);
    }

    public void d(jhw jhw2) {
        this.gWs.c(jhw2);
    }

    public String aXh() {
        return this.gWJ;
    }

    public void H(String string, String string2) {
        if (this.gWQ.equals("")) {
            this.gWJ = string;
            this.gWK = string2;
            dkh.c(0, "SFXMLEditor", "selectResource() Selected Resource='" + this.gWJ + "' ParentResource='" + this.gWK + "'");
            this.aXp();
        } else {
            String[] stringArray = this.gWt.bdN();
            if (this.gWQ.equals("ParentResource") && !this.gWJ.equals(string)) {
                stringArray[1] = string;
            }
            this.gWt.s(stringArray);
        }
    }

    public void jS(String string) {
        if (string.equals(this.gWJ) || string.equals(this.gWK)) {
            this.H(null, null);
        }
    }

    public String aXi() {
        return this.gWH;
    }

    public void I(String string, String string2) {
        if (this.gWR.equals("")) {
            this.gWH = string;
            this.gWI = string2;
            dkh.c(0, "SFXMLEditor", "selectSkill() Selected Skill='" + this.gWH + "' ParentSkill='" + this.gWI + "'");
            this.aXq();
        } else {
            String[] stringArray = this.gWu.bdN();
            if (this.gWR.equals("ParentSkill") && !this.gWH.equals(string)) {
                stringArray[1] = string;
            } else if (this.gWR.equals("AS_Skill")) {
                stringArray[3] = string;
            }
            this.gWu.s(stringArray);
        }
    }

    public void jT(String string) {
        if (string.equals(this.gWH) || string.equals(this.gWI)) {
            this.I(null, null);
        }
    }

    public SFSpecialEffect aXj() {
        return this.gWv.aXj();
    }

    public void b(SFSpecialEffect sFSpecialEffect, boolean bl2) {
        this.gWv.c(sFSpecialEffect, bl2);
    }

    private void uG(int n2) {
        this.gWx.setSelectedIndex(n2 - 1);
    }

    private void uH(int n2) {
        this.gWy.setSelectedIndex(n2 - 1);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = actionEvent.getActionCommand();
        if (string.equals("EnableActionEditing")) {
            this.gWf.dpT = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableEffectEditing")) {
            this.gWf.dpU = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableFunctionEditing")) {
            this.gWf.dpV = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableGamelogicConfigEditing")) {
            this.gWf.dpW = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableObjectEditing")) {
            this.gWf.dpX = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnablePaperDollEditing")) {
            this.gWf.dpY = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableRecipesEditing")) {
            this.gWf.dpZ = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableResourceEditing")) {
            this.gWf.dqa = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableSkillEditing")) {
            this.gWf.dqb = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableSpecialEffectEditing")) {
            this.gWf.dqc = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (string.equals("EnableXMLVerifierEditing")) {
            this.gWf.dqd = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
        } else if (!string.equals("Enable All") && !string.equals("Disable All")) {
            if (string.equals("InverseSortOrder")) {
                og.JI = this.gWf.JI = ((JCheckBoxMenuItem)actionEvent.getSource()).isSelected();
            } else if (string.equals("Class Reflector")) {
                if (this.gWZ == null) {
                    this.gWZ = new xg(this, true);
                }
                this.gWZ.ag(true);
            } else if (string.equals("Enumeration Reflector")) {
                if (this.gWZ == null) {
                    this.gWZ = new xg(this, false);
                }
                this.gWZ.ag(false);
            } else {
                dkh.c(5, "SFXMLEditor", "actionPerformed() Invalid ActionCommand provided: '" + string + "'");
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 18) {
            this.gWW = true;
        } else if (keyEvent.getKeyCode() == 17) {
            this.gWX = true;
        } else if (this.gWW) {
            if (keyEvent.getKeyCode() == 112) {
                this.uH(1);
            } else if (keyEvent.getKeyCode() == 113) {
                this.uH(2);
            } else if (keyEvent.getKeyCode() == 114) {
                this.uH(3);
            } else if (keyEvent.getKeyCode() == 115) {
                keyEvent.consume();
            }
        } else if (this.gWX) {
            if (keyEvent.getKeyCode() == 70) {
                hjq hjq2 = (hjq)this.gWx.getSelectedComponent();
                if (hjq2 != null) {
                    hjq2.brr();
                }
            } else if (keyEvent.getKeyCode() == 112) {
                this.uG(1);
            } else if (keyEvent.getKeyCode() == 113) {
                this.uG(2);
            } else if (keyEvent.getKeyCode() == 114) {
                this.uG(3);
            } else if (keyEvent.getKeyCode() == 115) {
                this.uG(4);
            } else if (keyEvent.getKeyCode() == 9) {
                int n2 = this.gWx.getSelectedIndex();
                if (n2 == this.gWx.getTabCount() - 1) {
                    this.uG(1);
                } else {
                    this.uG(this.gWx.getSelectedIndex() + 2);
                }
            } else if (keyEvent.getKeyCode() == 16) {
                int n3 = this.gWy.getSelectedIndex();
                if (n3 == this.gWy.getTabCount() - 1) {
                    this.uH(1);
                } else {
                    this.uH(this.gWy.getSelectedIndex() + 2);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 18) {
            this.gWW = false;
        } else if (keyEvent.getKeyCode() == 17) {
            this.gWX = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    public void aXk() {
        String[] stringArray = this.gWp.bdN();
        stringArray[0] = this.gWF;
        stringArray[1] = this.gWG;
        stringArray[3] = this.gWF;
        stringArray[6] = this.gWF;
        this.gWp.s(stringArray);
    }

    public void aXl() {
        String[] stringArray = this.gWp.bdN();
        csb csb2 = this.J(stringArray[2], this.gWF);
        if (csb2 != null) {
            stringArray[4] = csb2.ajl();
            stringArray[5] = this.Oz.getName(csb2.dYv);
            this.gWL = csb2;
            this.gWp.lz(false);
        } else {
            stringArray[4] = "";
            stringArray[5] = "";
            this.gWL = null;
            this.gWp.lz(true);
        }
        this.gWp.s(stringArray);
    }

    public void aXm() {
        this.gWk.brq();
    }

    public void aXn() {
        this.gWl.brq();
    }

    public void aXo() {
        this.gWo.brq();
    }

    public void aXp() {
        String[] stringArray = this.gWt.bdN();
        stringArray[0] = this.gWJ;
        stringArray[1] = this.gWK;
        this.gWt.s(stringArray);
    }

    public void aXq() {
        String[] stringArray = this.gWu.bdN();
        stringArray[0] = this.gWH;
        stringArray[1] = this.gWI;
        stringArray[3] = this.gWH;
        this.gWu.s(stringArray);
    }

    public void jU(String string) {
        this.gWM = string;
    }

    public void jV(String string) {
        this.gWO = string;
    }

    public void jW(String string) {
        this.gWP = string;
    }

    public void jX(String string) {
        this.gWQ = string;
    }

    public void jY(String string) {
        this.gWR = string;
    }

    public void a(String string, String string2, String string3, String string4) {
        int n2 = this.aB(string);
        int n3 = this.Oz.getType(string2);
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string3);
        int n4 = this.Oz.getType(string4);
        if (n2 > 0 && n3 >= 0 && sFFunctionConstants$FunctionObjectTypes != null && n4 >= 0) {
            csb csb2 = this.H(n2, n3);
            if (csb2 != null) {
                dkh.c(4, "SFXMLEditor", "addObjectFunctionMapping() The mapping already exitst in the ObjectFunctionList!");
            } else {
                csb2 = new csb();
                csb2.ObjectType = n2;
                csb2.bt = n3;
                csb2.dYu = sFFunctionConstants$FunctionObjectTypes;
                csb2.dYv = n4;
                this.gWA.add(csb2);
                dkh.c(0, "SFXMLEditor", "addObjectFunctionMapping() Added a new mapping to the ObjectFunctionList.");
                this.G(this.gWF, this.gWG);
            }
        } else {
            dkh.c(0, "SFXMLEditor", "addObjectFunctionMapping() Invalid values provided.");
        }
    }

    public void b(String string, String string2, String string3, String string4) {
        int n2 = this.aB(string);
        int n3 = this.Oz.getType(string2);
        SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes = SFFunctionConstants$FunctionObjectTypes.getFunctionObjectType(string3);
        int n4 = this.Oz.getType(string4);
        if (n2 > 0 && n3 >= 0 && sFFunctionConstants$FunctionObjectTypes != null && n4 >= 0) {
            csb csb2 = this.H(n2, n3);
            if (csb2 != null) {
                csb2.ObjectType = n2;
                csb2.bt = n3;
                csb2.dYu = sFFunctionConstants$FunctionObjectTypes;
                csb2.dYv = n4;
                dkh.c(0, "SFXMLEditor", "changeObjectFunctionMapping() Changed the mapping in the ObjectFunctionList.");
            } else {
                dkh.c(5, "SFXMLEditor", "changeObjectFunctionMapping() The mapping was not found in the ObjectFunctionList.");
            }
        } else {
            dkh.c(5, "SFXMLEditor", "changeObjectFunctionMapping() Invalid values provided.");
        }
    }

    public void aXr() {
        if (this.gWL != null) {
            dkh.c(0, "SFXMLEditor", "removeObjectFunctionMapping() Removed selected mapping.");
            csb csb2 = this.bf(this.gWL.ObjectType, this.gWL.bt);
            this.G(this.gWF, this.gWG);
        } else {
            dkh.c(0, "SFXMLEditor", "removeObjectFunctionMapping() Unable to delete mapping since no mapping was selected.");
        }
    }

    public String[] adf() {
        if (this.gWj == null) {
            return new String[0];
        }
        return this.gWj.adf();
    }

    public int aB(String string) {
        return kiv.aB(string);
    }

    private csb J(String string, String string2) {
        int n2 = this.aB(string);
        int n3 = this.Oz.getType(string2);
        if (n2 > 0 && n3 >= 0) {
            return this.H(n2, n3);
        }
        return null;
    }

    private csb H(int n2, int n3) {
        csb csb2 = null;
        for (int i2 = 0; i2 < this.gWA.size(); ++i2) {
            csb2 = (csb)this.gWA.get(i2);
            if (!csb2.ag(n2, n3)) continue;
            return csb2;
        }
        return null;
    }

    private csb bf(int n2, int n3) {
        csb csb2 = null;
        for (int i2 = 0; i2 < this.gWA.size(); ++i2) {
            csb2 = (csb)this.gWA.get(i2);
            if (!csb2.ag(n2, n3)) continue;
            this.gWA.remove(i2);
            dkh.c(0, "SFXMLEditor", "removeObjectFunctionMapping() Removed the matching ObjectFunctionMapping.");
            return csb2;
        }
        dkh.c(0, "SFXMLEditor", "removeObjectFunctionMapping() Found no matching ObjectFunctionMapping.");
        return null;
    }

    public Object[] aXs() {
        return new Object[]{"Gui Action", "Input Action", "Basic Action"};
    }

    public int jZ(String string) {
        if (string.equals("Gui Action")) {
            return 4096;
        }
        if (string.equals("Input Action")) {
            return 8192;
        }
        if (string.equals("Basic Action")) {
            return 12288;
        }
        dkh.c(5, "SFXMLEditor", "getActionTypeForActionTypeName() Invalid ActionTypeName provided! " + string);
        assert (false);
        return -1;
    }

    public String uI(int n2) {
        int n3 = n2 & 0xF000;
        switch (n3) {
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
        dkh.c(5, "SFXMLEditor", "getActionTypeNameForAction() Invalid ActionType specified: " + n3);
        assert (false);
        return null;
    }

    public int uJ(int n2) {
        return -1;
    }

    public Object[] aXt() {
        return new Object[0];
    }

    public void ac(Object[] objectArray) {
        this.gWp.by(objectArray);
    }

    public void aXu() {
        Iterator iterator = hsj.bvZ().entrySet().iterator();
        Map.Entry entry = null;
        String string = null;
        while (iterator.hasNext()) {
            entry = iterator.next();
            string = (String)entry.getKey();
            if (!string.startsWith("EffectClass") || !(entry.getValue() instanceof bqk)) continue;
            this.gWv.b((bqk)entry.getValue());
        }
    }

    public void aXv() {
        hvq hvq2 = new hvq();
        String string = hip.igT + "xml-files/gamelogicinfo/" + "objectfunctionmapping.xml";
        hvq2.e(this.gWA, string);
    }

    public void aXw() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "actiontree.xml";
        this.gWS.a(this.dXA, string);
    }

    public void aXx() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "effecttree.xml";
        this.gWS.b(hsj.bvG(), string);
    }

    public void aXy() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "functiontree.xml";
        this.gWS.c(hsj.bvH(), string);
    }

    public void aXz() {
        String string = hip.igT + "xml-files/common/specialeffect/" + "reflectedclasses.xml";
        this.gWU.f(hsj.bvZ(), string);
    }

    public void aXA() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "objecttree.xml";
        this.gWS.d(hsj.bvI(), string);
    }

    public void b(String string, Map map2, boolean bl2) {
        String string2 = hip.igT + "xml-files/common/paperdoll/" + string;
        if (bl2) {
            this.gWT.b(string2, map2);
        } else {
            this.gWT.a(string2, map2);
        }
    }

    public void aXB() {
    }

    public void aXC() {
    }

    public void aXD() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "resourcetree.xml";
        this.gWS.e(hsj.bvJ(), string);
    }

    public void aXE() {
        String string = hip.igT + "xml-files/gamelogicinfo/" + "skilltree.xml";
        this.gWS.f(hsj.bvK(), string);
    }

    public void n(Map map2) {
        String string = hip.igT + "xml-files/common/specialeffect/" + "specialeffects.xml";
        String string2 = hip.igT + "xml-files/common/specialeffect/" + "specialeffects_1air_arc_em_fm_gm.xml";
        String string3 = hip.igT + "xml-files/common/specialeffect/" + "specialeffects_2lm_nm_sc_wat_wc.xml";
        agn agn2 = new agn();
        agn2.a(map2, string);
        agn2.a(this.gXb, string2);
        agn2.a(this.gXc, string3);
        for (Map.Entry entry : this.gXd.entrySet()) {
            String string4 = hip.igT + "xml-files/common/specialeffect/effects_for_objects/" + (String)entry.getKey();
            agn2.a((Map)entry.getValue(), string4);
        }
    }

    private void aXF() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        hip.ies = true;
        gwt gwt2 = new gwt();
        if (this.gWf.dpT) {
            gwt2.lc("xml-files/gamelogicinfo/actiontree.xml");
        }
        if (this.gWf.dpU) {
            gwt2.ld("xml-files/gamelogicinfo/effecttree.xml");
        }
        if (this.gWf.dpV) {
            gwt2.le("xml-files/gamelogicinfo/functiontree.xml");
        }
        if (this.gWf.dpX) {
            gwt2.lf("xml-files/gamelogicinfo/objecttree.xml");
        }
        if (this.gWf.dqa) {
            gwt2.lg("xml-files/gamelogicinfo/resourcetree.xml");
        }
        if (this.gWf.dqb) {
            gwt2.lh("xml-files/gamelogicinfo/skilltree.xml");
        }
        if (this.gWf.dqc) {
            object6 = "xml-files/common/specialeffect/reflectedclasses.xml";
            object5 = new lun();
            ((lun)object5).si((String)object6);
            object4 = new jal();
            object6 = "xml-files/common/specialeffect/specialeffects.xml";
            object3 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
            object2 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
            ((jal)object4).d((String)object6, hsj.bvN());
            ((jal)object4).a((String)object3, this.gXb, false, false);
            ((jal)object4).a((String)object2, this.gXc, false, false);
            object = null;
            String string = "xml-files/common/specialeffect/specialeffects_for_objects_index.xml";
            try {
                object = jqv.pK(string);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file! -> " + kfc2);
                return;
            }
            if (object == null) {
                dkh.c(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file. Document is null!");
                return;
            }
            Node node = jqv.f("SpecialEffectFiles", (Node)object);
            if (node == null) {
                dkh.c(5, this.getClass().getName(), "parseAllEffects() : SFFile [" + string + "] is invalid!");
                assert (false);
                return;
            }
            this.gXd.clear();
            List list = jqv.h("SFX", node);
            for (Node node2 : list) {
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("Filename");
                if (node3 != null) {
                    String string2 = node3.getNodeValue();
                    String string3 = "xml-files/common/specialeffect/effects_for_objects/" + string2;
                    HashMap hashMap = new HashMap();
                    try {
                        ((jal)object4).a(string3, hashMap, false, true);
                    }
                    catch (Exception exception) {
                        dkh.c(5, this.getClass().getName(), "loadDataFromXML() :failed to load " + string3 + " because " + exception);
                    }
                    this.gXd.put(string2, hashMap);
                    continue;
                }
                assert (false) : "AttribNode is null";
            }
        }
        if (this.gWf.dpV && this.gWf.dpX) {
            object6 = azx.Hp();
            ((azx)object6).do("xml-files/server/gamelogicinfo/objectfunctionmapping.xml");
            this.gWA = ((azx)object6).Hr();
        }
        if (this.gWf.dpY && this.gWf.dqa) {
            object6 = new jtj();
            object5 = "xml-files/common/paperdoll/paperdoll masterfile.xml";
            ((jtj)object6).pR((String)object5);
        }
        if (this.gWf.dpZ && this.gWf.dpU && this.gWf.dqa && this.gWf.dqb) {
            object6 = "xml-files/common/crafting/crafting recipes_masterfile.xml";
            object5 = new ibf();
            ((ibf)object5).np((String)object6);
        }
        if (this.gWf.dqd) {
            object6 = "xml-files/gamelogicinfo/missileinfolist.xml";
            object5 = new dpl();
            ((dpl)object5).gL((String)object6);
            object6 = "xml-files/gamelogicinfo/targetgroups.xml";
            object4 = new lc();
            ((lc)object4).M((String)object6);
            object3 = new mao();
            ((mao)object3).cuR();
            object2 = new jmg();
            ((jmg)object2).pC("xml-files/common/crafting/resourceattributeinfo.xml");
            object6 = "xml-files/common/enchanting/enchanting resource groups.xml";
            object = new evh();
            ((evh)object).it((String)object6);
            object6 = "xml-files/common/enchanting/enchanting info list.xml";
            ((evh)object).is((String)object6);
            object6 = "xml-files/server/enchanting/enchanting recipes_masterfile.xml";
            ((evh)object).iu((String)object6);
            object6 = "xml-files/gamelogicinfo/playerdefaultskilllist.xml";
            new drg().gP((String)object6);
        }
    }

    public static void main(String[] stringArray) {
        hip.ieO = 20;
        String string = SFJNIUtils.getBasePath();
        if (!string.endsWith("\\")) {
            string = string + "/";
        }
        hip.igT = string + "dfdata" + "/";
        hip.igT = string + "dfdata" + "/";
        lp.hR().setNodeID(3);
        new fwq();
    }

    static /* synthetic */ byu a(fwq fwq2) {
        return fwq2.gWf;
    }
}

