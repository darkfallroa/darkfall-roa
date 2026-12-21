// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileSystemView;
import javax.swing.plaf.basic.BasicFileChooserUI;
import sun.awt.shell.ShellFolder;
import sun.swing.FilePane;

public class onl
extends BasicFileChooserUI {
    FilePane bxrv;
    JToggleButton bxrw;
    JToggleButton bxrx;
    private boolean bxry;
    private JPanel bxrz = new JPanel(new BorderLayout(11, 0));
    private JPanel bxsa = new JPanel();
    private static final Dimension bxsb = new Dimension(5, 1);
    private static final Insets bxsc = new Insets(0, 0, 0, 0);
    private JLabel bxsd = new JLabel("Name :");
    private JTextField bxse = new JTextField("");
    private JPanel bxsf = new JPanel(new GridLayout(1, 0, 2, 2));
    private JButton bxsg = new JButton("New");
    private JButton bxsh = new JButton("Rename");
    private JButton bxsi = new JButton("Copy");
    private JButton bxsj = new JButton("Delete");
    private JButton iaf = new JButton("Save");
    private JButton bxsk = new JButton("Show Resource Tree");
    private String bhex = "Default Title";
    private TitledBorder bxsl = BorderFactory.createTitledBorder(this.bhex);

    public onl(JFileChooser jFileChooser) {
        super(jFileChooser);
    }

    @Override
    public void installComponents(JFileChooser jFileChooser) {
        FileSystemView fileSystemView = jFileChooser.getFileSystemView();
        jFileChooser.setBorder(new TitledBorder(""));
        jFileChooser.setOpaque(false);
        jFileChooser.setLayout(new BorderLayout(0, 11));
        this.bxrv = new FilePane(new ono(this));
        jFileChooser.addPropertyChangeListener(this.bxrv);
        this.tns();
        this.bxsa.setLayout(new BoxLayout(this.bxsa, 2));
        this.bxrz.add((Component)this.bxsa, "After");
        this.bxrz.setPreferredSize(new Dimension(200, 20));
        jFileChooser.add((Component)this.bxrz, "North");
        this.bxsd.setPreferredSize(new Dimension(35, 30));
        this.bxrz.add((Component)this.bxsd, "West");
        this.bxse.setEditable(false);
        this.bxse.setOpaque(true);
        this.bxse.setBackground(Color.WHITE);
        this.bxse.setCursor(new Cursor(0));
        this.bxrz.add((Component)this.bxse, "Center");
        JButton jButton = new JButton(this.getChangeToParentDirectoryAction());
        jButton.setText(null);
        jButton.setIcon(this.upFolderIcon);
        jButton.setAlignmentX(0.0f);
        jButton.setAlignmentY(0.5f);
        jButton.setMargin(bxsc);
        this.bxsa.add(jButton);
        this.bxsa.add(Box.createRigidArea(bxsb));
        File file = fileSystemView.getHomeDirectory();
        JButton jButton2 = new JButton(this.homeFolderIcon);
        jButton2.setAlignmentX(0.0f);
        jButton2.setAlignmentY(0.5f);
        jButton2.setMargin(bxsc);
        jButton2.addActionListener(this.getGoHomeAction());
        this.bxsa.add(jButton2);
        this.bxsa.add(Box.createRigidArea(bxsb));
        if (!UIManager.getBoolean("FileChooser.readOnly")) {
            jButton2 = new JButton(this.bxrv.getNewFolderAction());
            jButton2.setText(null);
            jButton2.setIcon(this.newFolderIcon);
            jButton2.setAlignmentX(0.0f);
            jButton2.setAlignmentY(0.5f);
            jButton2.setMargin(bxsc);
        }
        this.bxsa.add(jButton2);
        this.bxsa.add(Box.createRigidArea(bxsb));
        ButtonGroup buttonGroup = new ButtonGroup();
        this.bxrw = new JToggleButton(this.listViewIcon);
        this.bxrw.setSelected(true);
        this.bxrw.setAlignmentX(0.0f);
        this.bxrw.setAlignmentY(0.5f);
        this.bxrw.setMargin(bxsc);
        this.bxrw.addActionListener(this.bxrv.getViewTypeAction(0));
        this.bxsa.add(this.bxrw);
        buttonGroup.add(this.bxrw);
        this.bxrx = new JToggleButton(this.detailsViewIcon);
        this.bxrx.setAlignmentX(0.0f);
        this.bxrx.setAlignmentY(0.5f);
        this.bxrx.setMargin(bxsc);
        this.bxrx.addActionListener(this.bxrv.getViewTypeAction(1));
        this.bxsa.add(this.bxrx);
        buttonGroup.add(this.bxrx);
        this.bxrv.addPropertyChangeListener(new onm(this));
        jFileChooser.add((Component)this.getAccessoryPanel(), "After");
        JComponent jComponent = jFileChooser.getAccessory();
        if (jComponent != null) {
            this.getAccessoryPanel().add(jComponent);
        }
        jFileChooser.add((Component)this.bxrv, "Center");
        this.bxrv.setBorder(this.bxsl);
        this.bxsf.add(this.bxsg);
        this.bxsg.setMargin(new Insets(0, 0, 0, 0));
        this.bxsg.setName("newButton");
        this.bxsf.add(this.bxsh);
        this.bxsh.setMargin(new Insets(0, 0, 0, 0));
        this.bxsh.setName("renameButton");
        this.bxsf.add(this.bxsi);
        this.bxsi.setMargin(new Insets(0, 0, 0, 0));
        this.bxsi.setName("copyButton");
        this.bxsf.add(this.bxsj);
        this.bxsj.setMargin(new Insets(0, 0, 0, 0));
        this.bxsj.setName("deleteButton");
        this.bxsf.add(this.iaf);
        this.iaf.setMargin(new Insets(0, 0, 0, 0));
        this.iaf.setName("saveButton");
        this.bxsf.add(this.bxsk);
        this.bxsk.setMargin(new Insets(0, 0, 0, 0));
        this.bxsk.setName("resourceButton");
        this.bxsf.setPreferredSize(new Dimension(200, 40));
        this.bxsf.setBorder(BorderFactory.createTitledBorder(""));
        jFileChooser.add((Component)this.bxsf, "South");
        if (jFileChooser.isMultiSelectionEnabled()) {
            this.setFileName(this.aab(jFileChooser.getSelectedFiles()));
        } else {
            this.setFileName(this.aag(jFileChooser.getSelectedFile()));
        }
    }

    void tns() {
        JFileChooser jFileChooser = this.getFileChooser();
        Boolean bl = (Boolean)jFileChooser.getClientProperty("FileChooser.useShellFolder");
        if (bl != null) {
            this.bxry = bl;
        } else {
            File[] fileArray;
            this.bxry = false;
            File[] fileArray2 = jFileChooser.getFileSystemView().getRoots();
            if (fileArray2 != null && fileArray2.length == 1 && (fileArray = (File[])ShellFolder.get("fileChooserComboBoxFolders")) != null && fileArray.length > 0 && fileArray2[0] == fileArray[0]) {
                this.bxry = true;
            }
        }
    }

    protected JPanel aaa(JFileChooser jFileChooser) {
        return this.bxrv.createList();
    }

    protected JPanel aab(JFileChooser jFileChooser) {
        return this.bxrv.createDetailsView();
    }

    @Override
    public ListSelectionListener createListSelectionListener(JFileChooser jFileChooser) {
        return super.createListSelectionListener(jFileChooser);
    }

    private String aag(File file) {
        if (file == null) {
            return null;
        }
        JFileChooser jFileChooser = this.getFileChooser();
        if (jFileChooser.isDirectorySelectionEnabled() && !jFileChooser.isFileSelectionEnabled()) {
            return file.getPath();
        }
        return file.getName();
    }

    private String aab(File[] fileArray) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; fileArray != null && i < fileArray.length; ++i) {
            if (i > 0) {
                stringBuffer.append(" ");
            }
            if (fileArray.length > 1) {
                stringBuffer.append("\"");
            }
            stringBuffer.append(this.aag(fileArray[i]));
            if (fileArray.length <= 1) continue;
            stringBuffer.append("\"");
        }
        return stringBuffer.toString();
    }

    void aaa(PropertyChangeEvent propertyChangeEvent) {
        File file = (File)propertyChangeEvent.getNewValue();
        JFileChooser jFileChooser = this.getFileChooser();
        if (file != null && (jFileChooser.isFileSelectionEnabled() && !file.isDirectory() || file.isDirectory() && jFileChooser.isDirectorySelectionEnabled())) {
            this.setFileName(this.aag(file));
        } else {
            this.setFileName(null);
        }
    }

    void aab(PropertyChangeEvent propertyChangeEvent) {
        File[] fileArray = (lqo[])propertyChangeEvent.getNewValue();
        JFileChooser jFileChooser = this.getFileChooser();
        if (fileArray != null && fileArray.length > 0 && (fileArray.length > 1 || jFileChooser.isDirectorySelectionEnabled() || !fileArray[0].isDirectory())) {
            this.setFileName(this.aab(fileArray));
        }
    }

    void aac(PropertyChangeEvent propertyChangeEvent) {
    }

    void aad(PropertyChangeEvent propertyChangeEvent) {
        this.clearIconCache();
    }

    void aae(PropertyChangeEvent propertyChangeEvent) {
        this.clearIconCache();
        JFileChooser jFileChooser = this.getFileChooser();
        if (jFileChooser != null) {
            File file = jFileChooser.getCurrentDirectory();
            if (file != null && jFileChooser.isDirectorySelectionEnabled() && !jFileChooser.isFileSelectionEnabled() && jFileChooser.getFileSystemView().isFileSystem(file)) {
                this.setFileName(file.getPath());
            } else {
                this.setFileName(null);
            }
        }
    }

    @Override
    public PropertyChangeListener createPropertyChangeListener(JFileChooser jFileChooser) {
        return new onn(this);
    }

    @Override
    public void rescanCurrentDirectory(JFileChooser jFileChooser) {
        this.bxrv.rescanCurrentDirectory();
    }

    @Override
    public void setFileName(String string) {
        if (string != null) {
            this.bxse.setText(string);
        } else {
            this.bxse.setText("");
        }
    }

    @Override
    protected void setDirectorySelected(boolean bl) {
        super.setDirectorySelected(bl);
        JFileChooser jFileChooser = this.getFileChooser();
    }

    public JButton tnt() {
        return this.bxsj;
    }

    public JButton tnu() {
        return this.bxsh;
    }

    public JButton tnv() {
        return this.bxsi;
    }

    public JButton tnw() {
        return this.bxsg;
    }

    public JButton tnx() {
        return this.iaf;
    }

    public JTextField tny() {
        return this.bxse;
    }

    public void brc(boolean bl) {
        this.bxsf.setVisible(bl);
    }

    public void brd(boolean bl) {
        this.bxrz.setVisible(bl);
    }

    public void bwf(String string) {
        this.bxsl.setTitle(string);
    }

    public String tnz() {
        return this.bxsl.getTitle();
    }

    public void bre(boolean bl) {
        if (!bl) {
            this.bxsf.remove(this.bxsk);
        }
    }

    public void aae(ActionListener actionListener) {
        this.bxsk.addActionListener(actionListener);
    }

    public void brf(boolean bl) {
        this.bxsg.setVisible(false);
        this.bxsf.remove(this.bxsg);
    }

    public void brg(boolean bl) {
        this.bxsa.setVisible(bl);
    }

    public void aaf(ActionListener actionListener) {
        this.iaf.addActionListener(actionListener);
    }

    public void aag(ActionListener actionListener) {
        this.bxsg.addActionListener(actionListener);
    }

    static /* synthetic */ boolean aaa(onl onl2) {
        return onl2.isDirectorySelected();
    }

    static /* synthetic */ File aab(onl onl2) {
        return onl2.getDirectory();
    }
}

