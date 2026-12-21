// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class gmu
extends JFrame
implements ActionListener,
ItemListener,
ChangeListener {
    private bot htA = null;
    private mau htB = null;
    private huv htC = null;
    private cvi htD = null;
    private lbx htE = null;
    private jec htF = null;
    private CardLayout ckV = null;
    private JPanel eCN = null;
    private JTabbedPane htG = null;
    private List htH = kvs.Il(2);
    private List htI = kvs.Il(1);
    private JMenu htJ;
    private JMenu htK;
    private JMenu htL;
    private JMenuItem htM;
    private JMenuItem htN;
    private JMenuItem htO;
    private JMenuItem htP;
    private JMenuItem htQ;
    private JMenuItem htR;
    private JMenuItem htS;
    private JMenuItem htT;
    private JMenuItem htU;
    private JCheckBoxMenuItem htV;
    private JCheckBoxMenuItem htW;
    private JCheckBoxMenuItem htX;
    private JCheckBoxMenuItem htY;
    private boolean gWW = false;
    private boolean gWX = false;

    public gmu() {
        this.init();
    }

    public bot bfU() {
        return this.htA;
    }

    public huv bfV() {
        return this.htC;
    }

    public void a(eoe[] eoeArray) {
        assert (eoeArray != null);
        this.htC.iAG = eoeArray;
        if (this.htH.isEmpty()) {
            return;
        }
        for (iae iae2 : this.htH) {
            if (!(iae2 instanceof bwn)) continue;
            bwn bwn2 = (bwn)iae2;
            bwn2.Yh();
        }
    }

    public void a(iae iae2) {
        assert (iae2 != null);
        int n2 = this.htG.indexOfComponent(iae2.bAh());
        if (n2 < 0) {
            dkh.c(5, "SFLogViewer", "updateViewSessionTabTitle() Could not find index of component.");
            return;
        }
        String string = iae2.zL();
        this.htG.setTitleAt(n2, string);
    }

    public void jR(boolean bl2) {
        if (this.htI.isEmpty()) {
            return;
        }
        for (iae iae2 : this.htI) {
            if (!(iae2 instanceof fzq)) continue;
            fzq fzq2 = (fzq)iae2;
            fzq2.jR(bl2);
        }
    }

    private void aXe() {
        JMenuBar jMenuBar = new JMenuBar();
        this.setJMenuBar(jMenuBar);
        this.htJ = this.bfX();
        this.htK = this.bfY();
        this.htL = this.bfZ();
        jMenuBar.add(this.bga());
        jMenuBar.add(this.htK);
        jMenuBar.add(this.htL);
        jMenuBar.add(this.htJ);
        jMenuBar.add(this.bfW());
    }

    private JMenu bfW() {
        JMenu jMenu = new JMenu("Help");
        JMenuItem jMenuItem = new JMenuItem("Keyboard Shortcuts");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        jMenuItem = new JMenuItem("About SFLogViewer");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu bfX() {
        JMenu jMenu = new JMenu("Layout");
        this.htP = new JMenuItem("Show TabView");
        this.htP.addActionListener(this);
        jMenu.add(this.htP);
        this.htT = new JMenuItem("Set Horizontal Split");
        this.htT.addActionListener(this);
        jMenu.add(this.htT);
        this.htU = new JMenuItem("Set Vertical Split");
        this.htU.addActionListener(this);
        jMenu.add(this.htU);
        jMenu.addSeparator();
        this.htQ = new JMenuItem("Show SplitView");
        this.htQ.addActionListener(this);
        jMenu.add(this.htQ);
        this.htR = new JMenuItem("Select ViewPaneA");
        this.htR.addActionListener(this);
        jMenu.add(this.htR);
        this.htS = new JMenuItem("Select ViewPaneB");
        this.htS.addActionListener(this);
        jMenu.add(this.htS);
        jMenu.addSeparator();
        JMenuItem jMenuItem = new JMenuItem("Remove SplitViewPanes");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu bfY() {
        JMenu jMenu = new JMenu("Logfile");
        jMenu.setEnabled(false);
        JMenuItem jMenuItem = new JMenuItem("Open Logfile...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Open Directory...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Refresh Logfile");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        jMenuItem = new JMenuItem("Add Directory");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Remove Directory");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Save Logfile...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu bfZ() {
        JMenu jMenu = new JMenu("Logger");
        jMenu.setEnabled(false);
        JMenuItem jMenuItem = new JMenuItem("Select PortNumber");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Select Reserved PortNumber");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        this.htN = new JMenuItem("Create Socket");
        this.htN.addActionListener(this);
        this.htN.setEnabled(false);
        jMenu.add(this.htN);
        jMenuItem = new JMenuItem("Log Separator");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Save Log...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        jMenuItem = new JMenuItem("Clear View");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        this.htO = new JMenuItem("Remove Socket");
        this.htO.addActionListener(this);
        this.htO.setEnabled(false);
        jMenu.add(this.htO);
        jMenu.addSeparator();
        this.htV = new JCheckBoxMenuItem("Autoscroll");
        this.htV.setSelected(this.htC.iAy);
        this.htV.addItemListener(this);
        jMenu.add(this.htV);
        jMenuItem = new JMenuItem("Set SleepLength");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Set Max SleepCount");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu bga() {
        JMenu jMenu = new JMenu("ViewSession");
        JMenuItem jMenuItem = new JMenuItem("Create Logfile ViewSession");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Create Logger ViewSession");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        this.htM = new JMenuItem("Close ViewSession");
        this.htM.addActionListener(this);
        this.htM.setEnabled(false);
        jMenu.add(this.htM);
        jMenu.addSeparator();
        jMenuItem = new JMenuItem("Edit Filters...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Search...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        JMenu jMenu2 = new JMenu("Set LogLevel");
        ButtonGroup buttonGroup = new ButtonGroup();
        for (int i2 = 0; i2 < dkh.etx.length; ++i2) {
            switch (i2) {
                case 0: {
                    jMenuItem = new JRadioButtonMenuItem("Debug");
                    break;
                }
                case 1: {
                    jMenuItem = new JRadioButtonMenuItem("Verbose");
                    break;
                }
                case 2: {
                    jMenuItem = new JRadioButtonMenuItem("Info");
                    break;
                }
                case 3: {
                    jMenuItem = new JRadioButtonMenuItem("Notice");
                    break;
                }
                case 4: {
                    jMenuItem = new JRadioButtonMenuItem("Warning");
                    break;
                }
                case 5: {
                    jMenuItem = new JRadioButtonMenuItem("Error");
                    break;
                }
                case 6: {
                    jMenuItem = new JRadioButtonMenuItem("Fatal");
                }
            }
            if (i2 == this.htC.iAC) {
                jMenuItem.setSelected(true);
            }
            jMenuItem.addActionListener(this);
            buttonGroup.add(jMenuItem);
            jMenu2.add(jMenuItem);
        }
        jMenu.add(jMenu2);
        this.htW = new JCheckBoxMenuItem("Show LineNumbers");
        this.htW.setSelected(this.htC.iAz);
        this.htW.addItemListener(this);
        this.htW.setEnabled(false);
        jMenu.add(this.htW);
        this.htX = new JCheckBoxMenuItem("Show Time");
        this.htX.setSelected(this.htC.iAA);
        this.htX.addItemListener(this);
        this.htX.setEnabled(false);
        jMenu.add(this.htX);
        this.htY = new JCheckBoxMenuItem("Show ExtraTime");
        this.htY.setSelected(this.htC.iAB);
        this.htY.addItemListener(this);
        this.htY.setEnabled(false);
        jMenu.add(this.htY);
        return jMenu;
    }

    private void a(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case 18: {
                this.gWW = true;
                break;
            }
            case 17: {
                this.gWX = true;
                break;
            }
            case 115: {
                if (!this.gWX) {
                    return;
                }
                iae iae2 = this.bgj();
                if (iae2 == null) break;
                this.c(iae2);
                break;
            }
            case 116: {
                if (this.gWX) {
                    return;
                }
                iae iae3 = this.bgj();
                if (iae3 == null) {
                    return;
                }
                if (iae3 instanceof bwn) {
                    bwn bwn2 = (bwn)this.bgj();
                    bwn2.Yh();
                    break;
                }
                fzq fzq2 = (fzq)this.bgj();
                if (fzq2.aZE()) break;
                fzq2.aZF();
                this.bgg();
                break;
            }
            case 68: {
                if (!this.gWX) {
                    return;
                }
                iae iae4 = this.bgj();
                if (iae4 == null || !(iae4 instanceof bwn)) break;
                bwn bwn3 = (bwn)iae4;
                bwn3.Yf();
                break;
            }
            case 69: {
                if (!this.gWX) break;
                this.bge();
                break;
            }
            case 70: {
                if (this.gWW) {
                    this.bgh();
                    break;
                }
                if (!this.gWX) break;
                this.aiM();
                break;
            }
            case 76: {
                if (!this.gWW) break;
                this.bgi();
                break;
            }
            case 79: {
                if (!this.gWX) {
                    return;
                }
                iae iae5 = this.bgj();
                if (iae5 == null || !(iae5 instanceof bwn)) break;
                bwn bwn4 = (bwn)iae5;
                bwn4.Yg();
                break;
            }
            case 83: {
                if (!this.gWX) break;
                this.kw(false);
                break;
            }
            case 84: {
                if (!this.gWX) break;
                this.kw(true);
                break;
            }
            case 9: {
                if (!this.gWX) {
                    return;
                }
                int n2 = this.htG.getSelectedIndex();
                if (++n2 >= this.htG.getTabCount()) {
                    n2 = 0;
                }
                this.htG.setSelectedIndex(n2);
                break;
            }
        }
    }

    private void b(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case 18: {
                this.gWW = false;
                break;
            }
            case 17: {
                this.gWX = false;
            }
        }
    }

    private void init() {
        this.htA = new bot(this);
        this.bgb();
        this.aXe();
        this.htG = new JTabbedPane();
        this.htG.addChangeListener(this);
        this.eCN = (JPanel)this.getContentPane();
        this.eCN.setBackground(this.htC.iAv);
        JPanel jPanel = new JPanel();
        jPanel.setBackground(this.htC.iAv);
        jPanel.setLayout(new BorderLayout());
        jPanel.add((Component)this.htG, "Center");
        this.htF = new jec(this);
        this.ckV = new CardLayout();
        this.eCN.setLayout(this.ckV);
        this.eCN.add((Component)jPanel, "TabView");
        this.eCN.add((Component)this.htF, "SplitView");
        this.setTitle("SFLogViewer");
        this.setSize(new Dimension(this.htC.iAn.dpR, this.htC.iAn.dpS));
        this.setLocation(new Point(this.htC.iAn.dpP, this.htC.iAn.dpQ));
        this.kw(true);
        this.setVisible(true);
        this.addWindowListener(new ifo(this));
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new ifm(this));
        this.addKeyListener(new ifl(this));
        if (this.htC.iAH != null) {
            bsi bsi2 = null;
            iae iae2 = null;
            for (int i2 = 0; i2 < this.htC.iAH.length; ++i2) {
                iae iae3;
                bsi2 = this.htC.iAH[i2];
                if (bsi2.cOx) {
                    iae3 = new bwn(this);
                    ((bwn)iae3).eI(bsi2.aIW);
                    ((bwn)iae3).eJ(bsi2.FileName);
                    this.b(iae3);
                    iae2 = iae3;
                } else {
                    iae3 = new fzq(this);
                    ((fzq)iae3).setPortNumber(bsi2.cOy);
                    this.b(iae3);
                    iae2 = iae3;
                }
                if (!bsi2.cOz) continue;
                iae2.bAp();
                if (bsi2.cOA) {
                    this.htF.a(iae2.bAq().bAh());
                    iae2.lK(true);
                    continue;
                }
                this.htF.b(iae2.bAq().bAh());
                iae2.lK(false);
            }
        }
    }

    private void bgb() {
        String string = System.getProperty("user.dir") + "/" + daa.eje;
        cvk cvk2 = new cvk();
        this.htC = cvk2.fN(string);
    }

    private void bgc() {
        Object object;
        Object object2;
        this.htC.iAy = this.htV.isSelected();
        this.htC.iAz = this.htW.isSelected();
        this.htC.iAA = this.htX.isSelected();
        this.htC.iAB = this.htY.isSelected();
        if (this.htH.isEmpty()) {
            this.htC.iAH = null;
        } else {
            object2 = new bsi[this.htH.size()];
            object = null;
            for (int i2 = 0; i2 < ((bsi[])object2).length; ++i2) {
                iae iae2;
                object = (iae)this.htH.get(i2);
                object2[i2] = new bsi();
                if (object instanceof bwn) {
                    iae2 = (bwn)object;
                    object2[i2].cOx = true;
                    ((bsi)object2[i2]).aIW = ((bwn)iae2).bE();
                    ((bsi)object2[i2]).FileName = ((bwn)iae2).Yd();
                } else {
                    iae2 = (fzq)object;
                    object2[i2].cOx = false;
                    ((bsi)object2[i2]).cOy = ((fzq)iae2).getPortNumber();
                }
                if (((iae)object).bAq() == null) continue;
                ((bsi)object2[i2]).cOz = true;
                ((bsi)object2[i2]).cOA = ((iae)object).bAi();
            }
            this.htC.iAH = object2;
        }
        object2 = new cvk();
        object = System.getProperty("user.dir") + "/" + daa.eje;
        String string = System.getProperty("user.dir") + "/" + daa.ejf;
        ((cvk)object2).o((String)object, string);
        ((cvk)object2).a((String)object, this.htC);
    }

    private void kv(boolean bl2) {
        if (bl2) {
            this.htC.iAn.dpP = this.getLocation().x;
            this.htC.iAn.dpQ = this.getLocation().y;
            this.htC.iAn.dpS = this.getSize().height;
            this.htC.iAn.dpR = this.getSize().width;
        } else {
            this.htC.iAm.dpP = this.getLocation().x;
            this.htC.iAm.dpQ = this.getLocation().y;
            this.htC.iAm.dpS = this.getSize().height;
            this.htC.iAm.dpR = this.getSize().width;
        }
    }

    private void bgd() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLogViewer version 2\n\n");
        stringBuilder.append("Author:  Lars Erik Liljeb\u00e4ck\n\n");
        JOptionPane.showMessageDialog(this, stringBuilder.toString(), "About SFLogViewer", -1, null);
    }

    private void bge() {
        if (this.htD == null) {
            this.htD = new cvi(this, this.htC.iAG);
            this.htD.setLocation(40, 40);
        }
        this.htD.setVisible(true);
    }

    private void aiM() {
        iae iae2 = this.bgj();
        if (iae2 == null) {
            return;
        }
        if (this.htE == null) {
            this.htE = new lbx(this);
            this.htE.setTitle("Search Dialog for: " + iae2.zL());
            this.htE.setLocation(40, 40);
        }
        if (this.htE.isVisible()) {
            return;
        }
        this.htE.d(iae2);
    }

    private void bgf() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Alt + F       - Create LogfileViewSession\n");
        stringBuilder.append("Alt + L       - Create LoggerViewSession\n");
        stringBuilder.append("Ctrl + F4     - Close current ViewSession\n");
        stringBuilder.append("Ctrl + F5     - Refresh current LogfileViewSession\n");
        stringBuilder.append("Ctrl + F5     - Create socket for current LoggerViewSession\n");
        stringBuilder.append("Ctrl + D      - Open Directory\n");
        stringBuilder.append("Ctrl + E      - Edit Filters\n");
        stringBuilder.append("Ctrl + F      - Show search dialog\n");
        stringBuilder.append("Ctrl + O      - Open Logfile\n");
        stringBuilder.append("Ctrl + S      - Show SplitView\n");
        stringBuilder.append("Ctrl + T      - Show TabView\n");
        stringBuilder.append("Ctrl + Tab - Select next ViewSession\n");
        JOptionPane.showMessageDialog(this, stringBuilder.toString(), "Keyboard Shortcuts", -1, null);
    }

    private void kw(boolean bl2) {
        if (bl2) {
            this.kv(true);
            this.setSize(new Dimension(this.htC.iAm.dpR, this.htC.iAm.dpS));
            this.setLocation(new Point(this.htC.iAm.dpP, this.htC.iAm.dpQ));
            this.validate();
            this.ckV.show(this.eCN, "TabView");
            iae iae2 = this.bgj();
            if (iae2 != null) {
                if (iae2 instanceof bwn) {
                    this.htK.setEnabled(true);
                    this.htL.setEnabled(false);
                } else {
                    this.htK.setEnabled(false);
                    this.htL.setEnabled(true);
                }
            }
        } else {
            this.kv(false);
            this.setSize(new Dimension(this.htC.iAn.dpR, this.htC.iAn.dpS));
            this.setLocation(new Point(this.htC.iAn.dpP, this.htC.iAn.dpQ));
            this.validate();
            this.ckV.show(this.eCN, "SplitView");
            this.htK.setEnabled(false);
            this.htL.setEnabled(false);
        }
        this.htP.setEnabled(!bl2);
        this.htQ.setEnabled(bl2);
        this.htR.setEnabled(bl2);
        this.htS.setEnabled(bl2);
        this.htT.setEnabled(!bl2);
        this.htU.setEnabled(!bl2);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        if (actionEvent.getActionCommand().equals("Keyboard Shortcuts")) {
            this.bgf();
        } else if (actionEvent.getActionCommand().equals("About SFLogViewer")) {
            this.bgd();
        } else if (actionEvent.getActionCommand().equals("Show TabView")) {
            this.kw(true);
        } else if (actionEvent.getActionCommand().equals("Show SplitView")) {
            this.kw(false);
        } else if (actionEvent.getActionCommand().equals("Select ViewPaneA")) {
            object = this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SELECT_VIEWPANEA) Current ViewSession is null.");
                return;
            }
            if (((iae)object).bAq() == null) {
                ((iae)object).bAp();
                this.htF.a(((iae)object).bAq().bAh());
                ((iae)object).lK(true);
            }
        } else if (actionEvent.getActionCommand().equals("Select ViewPaneB")) {
            object = this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SELECT_VIEWPANEB) Current ViewSession is null.");
                return;
            }
            if (((iae)object).bAq() == null) {
                ((iae)object).bAp();
                this.htF.b(((iae)object).bAq().bAh());
                ((iae)object).lK(false);
            }
        } else if (actionEvent.getActionCommand().equals("Set Horizontal Split")) {
            this.htF.mS(true);
        } else if (actionEvent.getActionCommand().equals("Set Vertical Split")) {
            this.htF.mS(false);
        } else if (actionEvent.getActionCommand().equals("Remove SplitViewPanes")) {
            this.bgk();
        } else if (actionEvent.getActionCommand().equals("Open Logfile...")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(OPEN_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((bwn)object).Yg();
        } else if (actionEvent.getActionCommand().equals("Open Directory...")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(OPEN_DIRECTORY) Current ViewSession is null.");
                return;
            }
            ((bwn)object).Yf();
        } else if (actionEvent.getActionCommand().equals("Refresh Logfile")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(REFRESH_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((bwn)object).Yh();
        } else if (actionEvent.getActionCommand().equals("Add Directory")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(ADD_DIRECTORY) Current ViewSession is null.");
                return;
            }
            String string = ((bwn)object).bE();
            if (string == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(ADD_DIRECTORY) Directory is null.");
                return;
            }
            this.htC.mF(string);
        } else if (actionEvent.getActionCommand().equals("Remove Directory")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(REMOVE_DIRECTORY) Current ViewSession is null.");
                return;
            }
            String string = ((bwn)object).bE();
            if (string == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(REMOVE_DIRECTORY) Directory is null.");
                return;
            }
            this.htC.mG(string);
        } else if (actionEvent.getActionCommand().equals("Save Logfile...")) {
            object = (bwn)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SAVE_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((bwn)object).Yi();
        } else if (actionEvent.getActionCommand().equals("Select PortNumber")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SELECT_PORTNUMBER) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZJ();
        } else if (actionEvent.getActionCommand().equals("Select Reserved PortNumber")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SELECT_RESERVED_PORTNUMBER) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZK();
        } else if (actionEvent.getActionCommand().equals("Create Socket")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(CREATE_SOCKET) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZF();
            this.bgg();
        } else if (actionEvent.getActionCommand().equals("Log Separator")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(LOG_SEPARATOR) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZG();
        } else if (actionEvent.getActionCommand().equals("Save Log...")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(SAVE_LOG) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZI();
        } else if (actionEvent.getActionCommand().equals("Clear View")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(CLEAR_VIEW) Current ViewSession is null.");
                return;
            }
            ((iae)object).bAn();
        } else if (actionEvent.getActionCommand().equals("Remove Socket")) {
            object = (fzq)this.bgj();
            if (object == null) {
                dkh.c(3, "SFLogViewer", "actionPerformed(REMOVE_SOCKET) Current ViewSession is null.");
                return;
            }
            ((fzq)object).aZH();
            this.bgg();
        } else if (actionEvent.getActionCommand().equals("Set SleepLength")) {
            assert (this.htB != null);
            object = JOptionPane.showInputDialog(this, "Set SleepLength", new Long(this.htC.iAD));
            if (object == null) {
                return;
            }
            long l2 = Long.parseLong((String)object);
            if (l2 < 100L) {
                dkh.c(5, "SFLogViewer", "actionPerformed() New SleepLength is invalid. Must be >= 100");
                return;
            }
            this.htC.iAD = l2;
            if (this.htB != null) {
                this.htB.E(l2);
            }
        } else if (actionEvent.getActionCommand().equals("Set Max SleepCount")) {
            object = JOptionPane.showInputDialog(this, "Set Max SleepCount", new Long(this.htC.iAE));
            if (object == null) {
                return;
            }
            int n2 = Integer.parseInt((String)object);
            if (n2 <= 0) {
                dkh.c(5, "SFLogViewer", "actionPerformed() New MaxSleepCount is invalid. Must be > 0");
                return;
            }
            this.htC.iAE = n2;
            if (this.htB != null) {
                this.htB.Mr(n2);
            }
        }
        if (actionEvent.getActionCommand().equals("Create Logfile ViewSession")) {
            this.bgh();
        } else if (actionEvent.getActionCommand().equals("Create Logger ViewSession")) {
            this.bgi();
        } else if (actionEvent.getActionCommand().equals("Close ViewSession")) {
            object = this.bgj();
            if (object == null) {
                dkh.c(5, "SFLogViewer", "actionPerformed() Current ViewSession is null.");
                return;
            }
            this.c((iae)object);
        } else if (actionEvent.getActionCommand().equals("Edit Filters...")) {
            this.bge();
        } else if (actionEvent.getActionCommand().equals("Search...")) {
            this.aiM();
        } else if (actionEvent.getActionCommand().equals("Debug")) {
            this.htC.iAC = 0;
        } else if (actionEvent.getActionCommand().equals("Verbose")) {
            this.htC.iAC = 1;
        } else if (actionEvent.getActionCommand().equals("Info")) {
            this.htC.iAC = 2;
        } else if (actionEvent.getActionCommand().equals("Notice")) {
            this.htC.iAC = 3;
        } else if (actionEvent.getActionCommand().equals("Warning")) {
            this.htC.iAC = 4;
        } else if (actionEvent.getActionCommand().equals("Error")) {
            this.htC.iAC = 5;
        } else if (actionEvent.getActionCommand().equals("Fatal")) {
            this.htC.iAC = 6;
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        JCheckBoxMenuItem jCheckBoxMenuItem = (JCheckBoxMenuItem)itemEvent.getItem();
        String string = jCheckBoxMenuItem.getActionCommand();
        if (string.equals("Autoscroll")) {
            this.htC.iAy = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show LineNumbers")) {
            this.htC.iAz = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show Time")) {
            this.htC.iAA = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show ExtraTime")) {
            this.htC.iAB = jCheckBoxMenuItem.isSelected();
        } else {
            System.out.println("ERROR: SFLogViewer: itemStateChanged() Invalid ActionCommand provided: '" + string + "'");
        }
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bgg();
    }

    private void bgg() {
        iae iae2 = this.bgj();
        if (iae2 instanceof bwn) {
            this.htK.setEnabled(true);
            this.htL.setEnabled(false);
            this.htM.setEnabled(true);
            this.htW.setEnabled(true);
            this.htX.setEnabled(true);
            this.htY.setEnabled(true);
        } else if (iae2 instanceof fzq) {
            this.htK.setEnabled(false);
            this.htL.setEnabled(true);
            this.htM.setEnabled(true);
            boolean bl2 = ((fzq)iae2).aZE();
            this.htN.setEnabled(!bl2);
            this.htO.setEnabled(bl2);
            this.htW.setEnabled(true);
            this.htX.setEnabled(true);
            this.htY.setEnabled(true);
        } else {
            this.htK.setEnabled(false);
            this.htL.setEnabled(false);
            this.htM.setEnabled(false);
            this.htW.setEnabled(false);
            this.htX.setEnabled(false);
            this.htY.setEnabled(false);
        }
    }

    private void b(iae iae2) {
        assert (iae2 != null);
        this.htH.add(iae2);
        if (iae2 instanceof bwn) {
            this.htG.add("Logfile", iae2.bAh());
        } else if (iae2 instanceof fzq) {
            this.htG.add("Logger", iae2.bAh());
            this.htI.add(iae2);
            if (this.htB == null) {
                this.htB = new mau(this);
                this.htB.E(this.htC.iAD);
                this.htB.Mr(this.htC.iAE);
                this.htB.start();
            }
        } else {
            dkh.c(5, "SFLogViewer", "getCurrentViewSession() Invalid viewsession provided: " + iae2.getClass().getName());
            return;
        }
        this.htG.setSelectedComponent(iae2.bAh());
        this.a(iae2);
    }

    private void bgh() {
        bwn bwn2 = new bwn(this);
        bwn2.eI(daa.ejg);
        bwn2.eJ(daa.ejh);
        this.b(bwn2);
    }

    private void bgi() {
        fzq fzq2 = new fzq(this);
        fzq2.setPortNumber(10000);
        this.b(fzq2);
    }

    private iae bgj() {
        if (this.htH.isEmpty()) {
            return null;
        }
        dyx dyx2 = (dyx)this.htG.getSelectedComponent();
        return dyx2.axH();
    }

    private void bgk() {
        iae iae22 = null;
        for (iae iae22 : this.htH) {
            if (iae22.bAq() == null) continue;
            if (iae22.bAi()) {
                this.htF.a(null);
                iae22.bAr();
                iae22.lK(true);
                continue;
            }
            this.htF.b(null);
            iae22.bAr();
            iae22.lK(true);
        }
    }

    private void c(iae iae2) {
        assert (iae2 != null);
        this.htH.remove(iae2);
        this.htG.remove(iae2.bAh());
        if (iae2 instanceof fzq) {
            this.htI.remove(iae2);
            if (this.htI.isEmpty()) {
                this.htB.pV(false);
            }
        }
        this.bgg();
    }

    public static void main(String[] stringArray) {
        new gmu();
    }

    static /* synthetic */ mau a(gmu gmu2) {
        return gmu2.htB;
    }

    static /* synthetic */ JMenuItem b(gmu gmu2) {
        return gmu2.htP;
    }

    static /* synthetic */ void a(gmu gmu2, boolean bl2) {
        gmu2.kv(bl2);
    }

    static /* synthetic */ void c(gmu gmu2) {
        gmu2.bgc();
    }

    static /* synthetic */ bot d(gmu gmu2) {
        return gmu2.htA;
    }

    static /* synthetic */ void a(gmu gmu2, KeyEvent keyEvent) {
        gmu2.processKeyEvent(keyEvent);
    }

    static /* synthetic */ void b(gmu gmu2, KeyEvent keyEvent) {
        gmu2.a(keyEvent);
    }

    static /* synthetic */ void c(gmu gmu2, KeyEvent keyEvent) {
        gmu2.b(keyEvent);
    }
}

