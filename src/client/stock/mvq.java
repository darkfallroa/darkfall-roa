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
import spenefett.tools.logviewer.SFLogViewFilter;
import spenefett.tools.logviewer.SFLogfileViewSession;

public class mvq
extends JFrame
implements ActionListener,
ItemListener,
ChangeListener {
    mvo bnrz = null;
    mvp bnsa = null;
    private mux bnsb = null;
    private muz bnsc = null;
    private mvg bnsd = null;
    private mvx bnse = null;
    private CardLayout bnsf = null;
    private JPanel bnsg = null;
    private JTabbedPane bnsh = null;
    private List bnsi = ner.dwb(2);
    private List bnsj = ner.dwb(1);
    private JMenu bnsk;
    private JMenu bnsl;
    private JMenu bnsm;
    private JMenuItem bnsn;
    private JMenuItem bnso;
    private JMenuItem bnsp;
    JMenuItem bnsq;
    private JMenuItem bnsr;
    private JMenuItem bnss;
    private JMenuItem bnst;
    private JMenuItem bnsu;
    private JMenuItem bnsv;
    private JCheckBoxMenuItem bnsw;
    private JCheckBoxMenuItem bnsx;
    private JCheckBoxMenuItem bnsy;
    private JCheckBoxMenuItem bnsz;
    private boolean bnta = false;
    private boolean bntb = false;

    public mvq() {
        this.ack();
    }

    public mvo rrx() {
        return this.bnrz;
    }

    public mux rry() {
        return this.bnsb;
    }

    public void aaa(SFLogViewFilter[] sFLogViewFilterArray) {
        assert (sFLogViewFilterArray != null);
        this.bnsb.bnme = sFLogViewFilterArray;
        if (this.bnsi.isEmpty()) {
            return;
        }
        for (mvz mvz2 : this.bnsi) {
            if (!(mvz2 instanceof SFLogfileViewSession)) continue;
            SFLogfileViewSession sFLogfileViewSession = (SFLogfileViewSession)mvz2;
            sFLogfileViewSession.rsv();
        }
    }

    public void aab(mvz mvz2) {
        assert (mvz2 != null);
        int n = this.bnsh.indexOfComponent(mvz2.rto());
        if (n < 0) {
            nhv.aav(5, "SFLogViewer", "updateViewSessionTabTitle() Could not find index of component.");
            return;
        }
        String string = mvz2.mth();
        this.bnsh.setTitleAt(n, string);
    }

    public void boi(boolean bl) {
        if (this.bnsj.isEmpty()) {
            return;
        }
        for (mvz mvz2 : this.bnsj) {
            if (!(mvz2 instanceof mvu)) continue;
            mvu mvu2 = (mvu)mvz2;
            mvu2.boi(bl);
        }
    }

    private void rrz() {
        JMenuBar jMenuBar = new JMenuBar();
        this.setJMenuBar(jMenuBar);
        this.bnsk = this.rsb();
        this.bnsl = this.rsc();
        this.bnsm = this.rsd();
        jMenuBar.add(this.rse());
        jMenuBar.add(this.bnsl);
        jMenuBar.add(this.bnsm);
        jMenuBar.add(this.bnsk);
        jMenuBar.add(this.rsa());
    }

    private JMenu rsa() {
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

    private JMenu rsb() {
        JMenu jMenu = new JMenu("Layout");
        this.bnsq = new JMenuItem("Show TabView");
        this.bnsq.addActionListener(this);
        jMenu.add(this.bnsq);
        this.bnsu = new JMenuItem("Set Horizontal Split");
        this.bnsu.addActionListener(this);
        jMenu.add(this.bnsu);
        this.bnsv = new JMenuItem("Set Vertical Split");
        this.bnsv.addActionListener(this);
        jMenu.add(this.bnsv);
        jMenu.addSeparator();
        this.bnsr = new JMenuItem("Show SplitView");
        this.bnsr.addActionListener(this);
        jMenu.add(this.bnsr);
        this.bnss = new JMenuItem("Select ViewPaneA");
        this.bnss.addActionListener(this);
        jMenu.add(this.bnss);
        this.bnst = new JMenuItem("Select ViewPaneB");
        this.bnst.addActionListener(this);
        jMenu.add(this.bnst);
        jMenu.addSeparator();
        JMenuItem jMenuItem = new JMenuItem("Remove SplitViewPanes");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu rsc() {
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

    private JMenu rsd() {
        JMenu jMenu = new JMenu("Logger");
        jMenu.setEnabled(false);
        JMenuItem jMenuItem = new JMenuItem("Select PortNumber");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Select Reserved PortNumber");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        this.bnso = new JMenuItem("Create Socket");
        this.bnso.addActionListener(this);
        this.bnso.setEnabled(false);
        jMenu.add(this.bnso);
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
        this.bnsp = new JMenuItem("Remove Socket");
        this.bnsp.addActionListener(this);
        this.bnsp.setEnabled(false);
        jMenu.add(this.bnsp);
        jMenu.addSeparator();
        this.bnsw = new JCheckBoxMenuItem("Autoscroll");
        this.bnsw.setSelected(this.bnsb.bnlw);
        this.bnsw.addItemListener(this);
        jMenu.add(this.bnsw);
        jMenuItem = new JMenuItem("Set SleepLength");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Set Max SleepCount");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        return jMenu;
    }

    private JMenu rse() {
        JMenu jMenu = new JMenu("ViewSession");
        JMenuItem jMenuItem = new JMenuItem("Create Logfile ViewSession");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Create Logger ViewSession");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        this.bnsn = new JMenuItem("Close ViewSession");
        this.bnsn.addActionListener(this);
        this.bnsn.setEnabled(false);
        jMenu.add(this.bnsn);
        jMenu.addSeparator();
        jMenuItem = new JMenuItem("Edit Filters...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        jMenuItem = new JMenuItem("Search...");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        JMenu jMenu2 = new JMenu("Set LogLevel");
        ButtonGroup buttonGroup = new ButtonGroup();
        for (int i = 0; i < nhv.btjb.length; ++i) {
            switch (i) {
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
            if (i == this.bnsb.bnma) {
                jMenuItem.setSelected(true);
            }
            jMenuItem.addActionListener(this);
            buttonGroup.add(jMenuItem);
            jMenu2.add(jMenuItem);
        }
        jMenu.add(jMenu2);
        this.bnsx = new JCheckBoxMenuItem("Show LineNumbers");
        this.bnsx.setSelected(this.bnsb.bnlx);
        this.bnsx.addItemListener(this);
        this.bnsx.setEnabled(false);
        jMenu.add(this.bnsx);
        this.bnsy = new JCheckBoxMenuItem("Show Time");
        this.bnsy.setSelected(this.bnsb.bnly);
        this.bnsy.addItemListener(this);
        this.bnsy.setEnabled(false);
        jMenu.add(this.bnsy);
        this.bnsz = new JCheckBoxMenuItem("Show ExtraTime");
        this.bnsz.setSelected(this.bnsb.bnlz);
        this.bnsz.addItemListener(this);
        this.bnsz.setEnabled(false);
        jMenu.add(this.bnsz);
        return jMenu;
    }

    void aab(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case 18: {
                this.bnta = true;
                break;
            }
            case 17: {
                this.bntb = true;
                break;
            }
            case 115: {
                if (!this.bntb) {
                    return;
                }
                mvz mvz2 = this.rso();
                if (mvz2 == null) break;
                this.aad(mvz2);
                break;
            }
            case 116: {
                if (this.bntb) {
                    return;
                }
                mvz mvz3 = this.rso();
                if (mvz3 == null) {
                    return;
                }
                if (mvz3 instanceof SFLogfileViewSession) {
                    SFLogfileViewSession sFLogfileViewSession = (SFLogfileViewSession)this.rso();
                    sFLogfileViewSession.rsv();
                    break;
                }
                mvu mvu2 = (mvu)this.rso();
                if (mvu2.rta()) break;
                mvu2.rtb();
                this.rsl();
                break;
            }
            case 68: {
                if (!this.bntb) {
                    return;
                }
                mvz mvz4 = this.rso();
                if (mvz4 == null || !(mvz4 instanceof SFLogfileViewSession)) break;
                SFLogfileViewSession sFLogfileViewSession = (SFLogfileViewSession)mvz4;
                sFLogfileViewSession.rst();
                break;
            }
            case 69: {
                if (!this.bntb) break;
                this.rsi();
                break;
            }
            case 70: {
                if (this.bnta) {
                    this.rsm();
                    break;
                }
                if (!this.bntb) break;
                this.rsj();
                break;
            }
            case 76: {
                if (!this.bnta) break;
                this.rsn();
                break;
            }
            case 79: {
                if (!this.bntb) {
                    return;
                }
                mvz mvz5 = this.rso();
                if (mvz5 == null || !(mvz5 instanceof SFLogfileViewSession)) break;
                SFLogfileViewSession sFLogfileViewSession = (SFLogfileViewSession)mvz5;
                sFLogfileViewSession.rsu();
                break;
            }
            case 83: {
                if (!this.bntb) break;
                this.bok(false);
                break;
            }
            case 84: {
                if (!this.bntb) break;
                this.bok(true);
                break;
            }
            case 9: {
                if (!this.bntb) {
                    return;
                }
                int n = this.bnsh.getSelectedIndex();
                if (++n >= this.bnsh.getTabCount()) {
                    n = 0;
                }
                this.bnsh.setSelectedIndex(n);
                break;
            }
        }
    }

    void aac(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case 18: {
                this.bnta = false;
                break;
            }
            case 17: {
                this.bntb = false;
            }
        }
    }

    private void ack() {
        this.bnrz = new mvo(this);
        this.rsf();
        this.rrz();
        this.bnsh = new JTabbedPane();
        this.bnsh.addChangeListener(this);
        this.bnsg = (JPanel)this.getContentPane();
        this.bnsg.setBackground(this.bnsb.bnlt);
        JPanel jPanel = new JPanel();
        jPanel.setBackground(this.bnsb.bnlt);
        jPanel.setLayout(new BorderLayout());
        jPanel.add((Component)this.bnsh, "Center");
        this.bnse = new mvx(this);
        this.bnsf = new CardLayout();
        this.bnsg.setLayout(this.bnsf);
        this.bnsg.add((Component)jPanel, "TabView");
        this.bnsg.add((Component)this.bnse, "SplitView");
        this.setTitle("SFLogViewer");
        this.setSize(new Dimension(this.bnsb.bnll.bmdy, this.bnsb.bnll.bmdx));
        this.setLocation(new Point(this.bnsb.bnll.bnun, this.bnsb.bnll.bnuo));
        this.bok(true);
        this.setVisible(true);
        this.addWindowListener(new mvr(this));
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new mvs(this));
        this.addKeyListener(new mvt(this));
        if (this.bnsb.bnmf != null) {
            mwb mwb2 = null;
            mvz mvz2 = null;
            for (int i = 0; i < this.bnsb.bnmf.length; ++i) {
                mwb2 = this.bnsb.bnmf[i];
                if (mwb2.bnuk) {
                    var5_5 = new SFLogfileViewSession(this);
                    ((SFLogfileViewSession)var5_5).bnx(mwb2.bjno);
                    ((SFLogfileViewSession)var5_5).bny(mwb2.FileName);
                    this.aac(var5_5);
                    mvz2 = var5_5;
                } else {
                    var5_5 = new mvu(this);
                    ((mvu)var5_5).dvi(mwb2.bntk);
                    this.aac(var5_5);
                    mvz2 = var5_5;
                }
                if (!mwb2.bnul) continue;
                mvz2.rty();
                if (mwb2.bnug) {
                    this.bnse.aaa(mvz2.rtz().rto());
                    mvz2.bom(true);
                    continue;
                }
                this.bnse.aab(mvz2.rtz().rto());
                mvz2.bom(false);
            }
        }
    }

    private void rsf() {
        String string = System.getProperty("user.dir") + "/" + muy.bnmg;
        mvf mvf2 = new mvf();
        this.bnsb = mvf2.bnt(string);
    }

    void rsg() {
        Object object;
        Object object2;
        this.bnsb.bnlw = this.bnsw.isSelected();
        this.bnsb.bnlx = this.bnsx.isSelected();
        this.bnsb.bnly = this.bnsy.isSelected();
        this.bnsb.bnlz = this.bnsz.isSelected();
        if (this.bnsi.isEmpty()) {
            this.bnsb.bnmf = null;
        } else {
            object2 = new mwb[this.bnsi.size()];
            object = null;
            for (int i = 0; i < ((mwb[])object2).length; ++i) {
                object = (mvz)this.bnsi.get(i);
                object2[i] = new mwb();
                if (object instanceof SFLogfileViewSession) {
                    var4_5 = (SFLogfileViewSession)object;
                    ((mwb)object2[i]).bnuk = true;
                    ((mwb)object2[i]).bjno = ((SFLogfileViewSession)var4_5).rsq();
                    ((mwb)object2[i]).FileName = ((SFLogfileViewSession)var4_5).rsr();
                } else {
                    var4_5 = (mvu)object;
                    ((mwb)object2[i]).bnuk = false;
                    ((mwb)object2[i]).bntk = ((mvu)var4_5).rsz();
                }
                if (((mvz)object).rtz() == null) continue;
                ((mwb)object2[i]).bnul = true;
                ((mwb)object2[i]).bnug = ((mvz)object).rtq();
            }
            this.bnsb.bnmf = object2;
        }
        object2 = new mvf();
        object = System.getProperty("user.dir") + "/" + muy.bnmg;
        String string = System.getProperty("user.dir") + "/" + muy.bnmh;
        ((mvf)object2).aci((String)object, string);
        ((mvf)object2).aaa((String)object, this.bnsb);
    }

    void boj(boolean bl) {
        if (bl) {
            this.bnsb.bnll.bnun = this.getLocation().x;
            this.bnsb.bnll.bnuo = this.getLocation().y;
            this.bnsb.bnll.bmdx = this.getSize().height;
            this.bnsb.bnll.bmdy = this.getSize().width;
        } else {
            this.bnsb.bnlk.bnun = this.getLocation().x;
            this.bnsb.bnlk.bnuo = this.getLocation().y;
            this.bnsb.bnlk.bmdx = this.getSize().height;
            this.bnsb.bnlk.bmdy = this.getSize().width;
        }
    }

    private void rsh() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLogViewer version 2\n\n");
        stringBuilder.append("Author:  Lars Erik Liljeb\u00e4ck\n\n");
        JOptionPane.showMessageDialog(this, stringBuilder.toString(), "About SFLogViewer", -1, null);
    }

    private void rsi() {
        if (this.bnsc == null) {
            this.bnsc = new muz(this, this.bnsb.bnme);
            this.bnsc.setLocation(40, 40);
        }
        this.bnsc.setVisible(true);
    }

    private void rsj() {
        mvz mvz2 = this.rso();
        if (mvz2 == null) {
            return;
        }
        if (this.bnsd == null) {
            this.bnsd = new mvg(this);
            this.bnsd.setTitle("Search Dialog for: " + mvz2.mth());
            this.bnsd.setLocation(40, 40);
        }
        if (this.bnsd.isVisible()) {
            return;
        }
        this.bnsd.aaa(mvz2);
    }

    private void rsk() {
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

    private void bok(boolean bl) {
        if (bl) {
            this.boj(true);
            this.setSize(new Dimension(this.bnsb.bnlk.bmdy, this.bnsb.bnlk.bmdx));
            this.setLocation(new Point(this.bnsb.bnlk.bnun, this.bnsb.bnlk.bnuo));
            this.validate();
            this.bnsf.show(this.bnsg, "TabView");
            mvz mvz2 = this.rso();
            if (mvz2 != null) {
                if (mvz2 instanceof SFLogfileViewSession) {
                    this.bnsl.setEnabled(true);
                    this.bnsm.setEnabled(false);
                } else {
                    this.bnsl.setEnabled(false);
                    this.bnsm.setEnabled(true);
                }
            }
        } else {
            this.boj(false);
            this.setSize(new Dimension(this.bnsb.bnll.bmdy, this.bnsb.bnll.bmdx));
            this.setLocation(new Point(this.bnsb.bnll.bnun, this.bnsb.bnll.bnuo));
            this.validate();
            this.bnsf.show(this.bnsg, "SplitView");
            this.bnsl.setEnabled(false);
            this.bnsm.setEnabled(false);
        }
        this.bnsq.setEnabled(!bl);
        this.bnsr.setEnabled(bl);
        this.bnss.setEnabled(bl);
        this.bnst.setEnabled(bl);
        this.bnsu.setEnabled(!bl);
        this.bnsv.setEnabled(!bl);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        if (actionEvent.getActionCommand().equals("Keyboard Shortcuts")) {
            this.rsk();
        } else if (actionEvent.getActionCommand().equals("About SFLogViewer")) {
            this.rsh();
        } else if (actionEvent.getActionCommand().equals("Show TabView")) {
            this.bok(true);
        } else if (actionEvent.getActionCommand().equals("Show SplitView")) {
            this.bok(false);
        } else if (actionEvent.getActionCommand().equals("Select ViewPaneA")) {
            object = this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SELECT_VIEWPANEA) Current ViewSession is null.");
                return;
            }
            if (((mvz)object).rtz() == null) {
                ((mvz)object).rty();
                this.bnse.aaa(((mvz)object).rtz().rto());
                ((mvz)object).bom(true);
            }
        } else if (actionEvent.getActionCommand().equals("Select ViewPaneB")) {
            object = this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SELECT_VIEWPANEB) Current ViewSession is null.");
                return;
            }
            if (((mvz)object).rtz() == null) {
                ((mvz)object).rty();
                this.bnse.aab(((mvz)object).rtz().rto());
                ((mvz)object).bom(false);
            }
        } else if (actionEvent.getActionCommand().equals("Set Horizontal Split")) {
            this.bnse.bol(true);
        } else if (actionEvent.getActionCommand().equals("Set Vertical Split")) {
            this.bnse.bol(false);
        } else if (actionEvent.getActionCommand().equals("Remove SplitViewPanes")) {
            this.rsp();
        } else if (actionEvent.getActionCommand().equals("Open Logfile...")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(OPEN_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((SFLogfileViewSession)object).rsu();
        } else if (actionEvent.getActionCommand().equals("Open Directory...")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(OPEN_DIRECTORY) Current ViewSession is null.");
                return;
            }
            ((SFLogfileViewSession)object).rst();
        } else if (actionEvent.getActionCommand().equals("Refresh Logfile")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(REFRESH_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((SFLogfileViewSession)object).rsv();
        } else if (actionEvent.getActionCommand().equals("Add Directory")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(ADD_DIRECTORY) Current ViewSession is null.");
                return;
            }
            String string = ((SFLogfileViewSession)object).rsq();
            if (string == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(ADD_DIRECTORY) Directory is null.");
                return;
            }
            this.bnsb.bnm(string);
        } else if (actionEvent.getActionCommand().equals("Remove Directory")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(REMOVE_DIRECTORY) Current ViewSession is null.");
                return;
            }
            String string = ((SFLogfileViewSession)object).rsq();
            if (string == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(REMOVE_DIRECTORY) Directory is null.");
                return;
            }
            this.bnsb.bnn(string);
        } else if (actionEvent.getActionCommand().equals("Save Logfile...")) {
            object = (SFLogfileViewSession)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SAVE_LOGFILE) Current ViewSession is null.");
                return;
            }
            ((SFLogfileViewSession)object).rsw();
        } else if (actionEvent.getActionCommand().equals("Select PortNumber")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SELECT_PORTNUMBER) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rtf();
        } else if (actionEvent.getActionCommand().equals("Select Reserved PortNumber")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SELECT_RESERVED_PORTNUMBER) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rtg();
        } else if (actionEvent.getActionCommand().equals("Create Socket")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(CREATE_SOCKET) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rtb();
            this.rsl();
        } else if (actionEvent.getActionCommand().equals("Log Separator")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(LOG_SEPARATOR) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rtc();
        } else if (actionEvent.getActionCommand().equals("Save Log...")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(SAVE_LOG) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rte();
        } else if (actionEvent.getActionCommand().equals("Clear View")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(CLEAR_VIEW) Current ViewSession is null.");
                return;
            }
            ((mvz)object).rtw();
        } else if (actionEvent.getActionCommand().equals("Remove Socket")) {
            object = (mvu)this.rso();
            if (object == null) {
                nhv.aav(3, "SFLogViewer", "actionPerformed(REMOVE_SOCKET) Current ViewSession is null.");
                return;
            }
            ((mvu)object).rtd();
            this.rsl();
        } else if (actionEvent.getActionCommand().equals("Set SleepLength")) {
            assert (this.bnsa != null);
            object = JOptionPane.showInputDialog(this, "Set SleepLength", new Long(this.bnsb.bnmb));
            if (object == null) {
                return;
            }
            long l = Long.parseLong((String)object);
            if (l < 100L) {
                nhv.aav(5, "SFLogViewer", "actionPerformed() New SleepLength is invalid. Must be >= 100");
                return;
            }
            this.bnsb.bnmb = l;
            if (this.bnsa != null) {
                this.bnsa.acd(l);
            }
        } else if (actionEvent.getActionCommand().equals("Set Max SleepCount")) {
            object = JOptionPane.showInputDialog(this, "Set Max SleepCount", new Long(this.bnsb.bnmc));
            if (object == null) {
                return;
            }
            int n = Integer.parseInt((String)object);
            if (n <= 0) {
                nhv.aav(5, "SFLogViewer", "actionPerformed() New MaxSleepCount is invalid. Must be > 0");
                return;
            }
            this.bnsb.bnmc = n;
            if (this.bnsa != null) {
                this.bnsa.dvh(n);
            }
        }
        if (actionEvent.getActionCommand().equals("Create Logfile ViewSession")) {
            this.rsm();
        } else if (actionEvent.getActionCommand().equals("Create Logger ViewSession")) {
            this.rsn();
        } else if (actionEvent.getActionCommand().equals("Close ViewSession")) {
            object = this.rso();
            if (object == null) {
                nhv.aav(5, "SFLogViewer", "actionPerformed() Current ViewSession is null.");
                return;
            }
            this.aad((mvz)object);
        } else if (actionEvent.getActionCommand().equals("Edit Filters...")) {
            this.rsi();
        } else if (actionEvent.getActionCommand().equals("Search...")) {
            this.rsj();
        } else if (actionEvent.getActionCommand().equals("Debug")) {
            this.bnsb.bnma = 0;
        } else if (actionEvent.getActionCommand().equals("Verbose")) {
            this.bnsb.bnma = 1;
        } else if (actionEvent.getActionCommand().equals("Info")) {
            this.bnsb.bnma = 2;
        } else if (actionEvent.getActionCommand().equals("Notice")) {
            this.bnsb.bnma = 3;
        } else if (actionEvent.getActionCommand().equals("Warning")) {
            this.bnsb.bnma = 4;
        } else if (actionEvent.getActionCommand().equals("Error")) {
            this.bnsb.bnma = 5;
        } else if (actionEvent.getActionCommand().equals("Fatal")) {
            this.bnsb.bnma = 6;
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        JCheckBoxMenuItem jCheckBoxMenuItem = (JCheckBoxMenuItem)itemEvent.getItem();
        String string = jCheckBoxMenuItem.getActionCommand();
        if (string.equals("Autoscroll")) {
            this.bnsb.bnlw = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show LineNumbers")) {
            this.bnsb.bnlx = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show Time")) {
            this.bnsb.bnly = jCheckBoxMenuItem.isSelected();
        } else if (string.equals("Show ExtraTime")) {
            this.bnsb.bnlz = jCheckBoxMenuItem.isSelected();
        } else {
            System.out.println("ERROR: SFLogViewer: itemStateChanged() Invalid ActionCommand provided: '" + string + "'");
        }
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.rsl();
    }

    private void rsl() {
        mvz mvz2 = this.rso();
        if (mvz2 instanceof SFLogfileViewSession) {
            this.bnsl.setEnabled(true);
            this.bnsm.setEnabled(false);
            this.bnsn.setEnabled(true);
            this.bnsx.setEnabled(true);
            this.bnsy.setEnabled(true);
            this.bnsz.setEnabled(true);
        } else if (mvz2 instanceof mvu) {
            this.bnsl.setEnabled(false);
            this.bnsm.setEnabled(true);
            this.bnsn.setEnabled(true);
            boolean bl = ((mvu)mvz2).rta();
            this.bnso.setEnabled(!bl);
            this.bnsp.setEnabled(bl);
            this.bnsx.setEnabled(true);
            this.bnsy.setEnabled(true);
            this.bnsz.setEnabled(true);
        } else {
            this.bnsl.setEnabled(false);
            this.bnsm.setEnabled(false);
            this.bnsn.setEnabled(false);
            this.bnsx.setEnabled(false);
            this.bnsy.setEnabled(false);
            this.bnsz.setEnabled(false);
        }
    }

    private void aac(mvz mvz2) {
        assert (mvz2 != null);
        this.bnsi.add(mvz2);
        if (mvz2 instanceof SFLogfileViewSession) {
            this.bnsh.add("Logfile", mvz2.rto());
        } else if (mvz2 instanceof mvu) {
            this.bnsh.add("Logger", mvz2.rto());
            this.bnsj.add(mvz2);
            if (this.bnsa == null) {
                this.bnsa = new mvp(this);
                this.bnsa.acd(this.bnsb.bnmb);
                this.bnsa.dvh(this.bnsb.bnmc);
                this.bnsa.start();
            }
        } else {
            nhv.aav(5, "SFLogViewer", "getCurrentViewSession() Invalid viewsession provided: " + mvz2.getClass().getName());
            return;
        }
        this.bnsh.setSelectedComponent(mvz2.rto());
        this.aab(mvz2);
    }

    private void rsm() {
        SFLogfileViewSession sFLogfileViewSession = new SFLogfileViewSession(this);
        sFLogfileViewSession.bnx(muy.bnmi);
        sFLogfileViewSession.bny(muy.bnmj);
        this.aac(sFLogfileViewSession);
    }

    private void rsn() {
        mvu mvu2 = new mvu(this);
        mvu2.dvi(10000);
        this.aac(mvu2);
    }

    private mvz rso() {
        if (this.bnsi.isEmpty()) {
            return null;
        }
        mvy mvy2 = (mvy)this.bnsh.getSelectedComponent();
        return mvy2.rth();
    }

    private void rsp() {
        mvz mvz22 = null;
        for (mvz mvz22 : this.bnsi) {
            if (mvz22.rtz() == null) continue;
            if (mvz22.rtq()) {
                this.bnse.aaa(null);
                mvz22.rua();
                mvz22.bom(true);
                continue;
            }
            this.bnse.aab(null);
            mvz22.rua();
            mvz22.bom(true);
        }
    }

    private void aad(mvz mvz2) {
        assert (mvz2 != null);
        this.bnsi.remove(mvz2);
        this.bnsh.remove(mvz2.rto());
        if (mvz2 instanceof mvu) {
            this.bnsj.remove(mvz2);
            if (this.bnsj.isEmpty()) {
                this.bnsa.boh(false);
            }
        }
        this.rsl();
    }

    public static void main(String[] stringArray) {
        new mvq();
    }

    static /* synthetic */ void aaa(mvq mvq2, KeyEvent keyEvent) {
        mvq2.processKeyEvent(keyEvent);
    }
}

