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

public class bil
extends BasicFileChooserUI {
    private FilePane cuj;
    private JToggleButton cuk;
    private JToggleButton cul;
    private boolean cum;
    private JPanel cun = new JPanel(new BorderLayout(11, 0));
    private JPanel cuo = new JPanel();
    private static final Dimension cup = new Dimension(5, 1);
    private static final Insets cuq = new Insets(0, 0, 0, 0);
    private JLabel cur = new JLabel("Name :");
    private JTextField cus = new JTextField("");
    private JPanel cut = new JPanel(new GridLayout(1, 0, 2, 2));
    private JButton cuu = new JButton("New");
    private JButton cuv = new JButton("Rename");
    private JButton cuw = new JButton("Copy");
    private JButton cux = new JButton("Delete");
    private JButton cuy = new JButton("Save");
    private JButton cuz = new JButton("Show Resource Tree");
    private String cfp = "Default Title";
    private TitledBorder cuA = BorderFactory.createTitledBorder(this.cfp);

    public bil(JFileChooser jFileChooser) {
        super(jFileChooser);
    }

    @Override
    public void installComponents(JFileChooser jFileChooser) {
        FileSystemView fileSystemView = jFileChooser.getFileSystemView();
        jFileChooser.setBorder(new TitledBorder(""));
        jFileChooser.setOpaque(false);
        jFileChooser.setLayout(new BorderLayout(0, 11));
        this.cuj = new FilePane(new fpa(this, null));
        jFileChooser.addPropertyChangeListener(this.cuj);
        this.NA();
        this.cuo.setLayout(new BoxLayout(this.cuo, 2));
        this.cun.add((Component)this.cuo, "After");
        this.cun.setPreferredSize(new Dimension(200, 20));
        jFileChooser.add((Component)this.cun, "North");
        this.cur.setPreferredSize(new Dimension(35, 30));
        this.cun.add((Component)this.cur, "West");
        this.cus.setEditable(false);
        this.cus.setOpaque(true);
        this.cus.setBackground(Color.WHITE);
        this.cus.setCursor(new Cursor(0));
        this.cun.add((Component)this.cus, "Center");
        JButton jButton = new JButton(this.getChangeToParentDirectoryAction());
        jButton.setText(null);
        jButton.setIcon(this.upFolderIcon);
        jButton.setAlignmentX(0.0f);
        jButton.setAlignmentY(0.5f);
        jButton.setMargin(cuq);
        this.cuo.add(jButton);
        this.cuo.add(Box.createRigidArea(cup));
        File file = fileSystemView.getHomeDirectory();
        JButton jButton2 = new JButton(this.homeFolderIcon);
        jButton2.setAlignmentX(0.0f);
        jButton2.setAlignmentY(0.5f);
        jButton2.setMargin(cuq);
        jButton2.addActionListener(this.getGoHomeAction());
        this.cuo.add(jButton2);
        this.cuo.add(Box.createRigidArea(cup));
        if (!UIManager.getBoolean("FileChooser.readOnly")) {
            jButton2 = new JButton(this.cuj.getNewFolderAction());
            jButton2.setText(null);
            jButton2.setIcon(this.newFolderIcon);
            jButton2.setAlignmentX(0.0f);
            jButton2.setAlignmentY(0.5f);
            jButton2.setMargin(cuq);
        }
        this.cuo.add(jButton2);
        this.cuo.add(Box.createRigidArea(cup));
        ButtonGroup buttonGroup = new ButtonGroup();
        this.cuk = new JToggleButton(this.listViewIcon);
        this.cuk.setSelected(true);
        this.cuk.setAlignmentX(0.0f);
        this.cuk.setAlignmentY(0.5f);
        this.cuk.setMargin(cuq);
        this.cuk.addActionListener(this.cuj.getViewTypeAction(0));
        this.cuo.add(this.cuk);
        buttonGroup.add(this.cuk);
        this.cul = new JToggleButton(this.detailsViewIcon);
        this.cul.setAlignmentX(0.0f);
        this.cul.setAlignmentY(0.5f);
        this.cul.setMargin(cuq);
        this.cul.addActionListener(this.cuj.getViewTypeAction(1));
        this.cuo.add(this.cul);
        buttonGroup.add(this.cul);
        this.cuj.addPropertyChangeListener(new dci(this));
        jFileChooser.add((Component)this.getAccessoryPanel(), "After");
        JComponent jComponent = jFileChooser.getAccessory();
        if (jComponent != null) {
            this.getAccessoryPanel().add(jComponent);
        }
        jFileChooser.add((Component)this.cuj, "Center");
        this.cuj.setBorder(this.cuA);
        this.cut.add(this.cuu);
        this.cuu.setMargin(new Insets(0, 0, 0, 0));
        this.cuu.setName("newButton");
        this.cut.add(this.cuv);
        this.cuv.setMargin(new Insets(0, 0, 0, 0));
        this.cuv.setName("renameButton");
        this.cut.add(this.cuw);
        this.cuw.setMargin(new Insets(0, 0, 0, 0));
        this.cuw.setName("copyButton");
        this.cut.add(this.cux);
        this.cux.setMargin(new Insets(0, 0, 0, 0));
        this.cux.setName("deleteButton");
        this.cut.add(this.cuy);
        this.cuy.setMargin(new Insets(0, 0, 0, 0));
        this.cuy.setName("saveButton");
        this.cut.add(this.cuz);
        this.cuz.setMargin(new Insets(0, 0, 0, 0));
        this.cuz.setName("resourceButton");
        this.cut.setPreferredSize(new Dimension(200, 40));
        this.cut.setBorder(BorderFactory.createTitledBorder(""));
        jFileChooser.add((Component)this.cut, "South");
        if (jFileChooser.isMultiSelectionEnabled()) {
            this.setFileName(this.a(jFileChooser.getSelectedFiles()));
        } else {
            this.setFileName(this.b(jFileChooser.getSelectedFile()));
        }
    }

    private void NA() {
        JFileChooser jFileChooser = this.getFileChooser();
        Boolean bl2 = (Boolean)jFileChooser.getClientProperty("FileChooser.useShellFolder");
        if (bl2 != null) {
            this.cum = bl2;
        } else {
            File[] fileArray;
            this.cum = false;
            File[] fileArray2 = jFileChooser.getFileSystemView().getRoots();
            if (fileArray2 != null && fileArray2.length == 1 && (fileArray = (File[])ShellFolder.get("fileChooserComboBoxFolders")) != null && fileArray.length > 0 && fileArray2[0] == fileArray[0]) {
                this.cum = true;
            }
        }
    }

    protected JPanel createList(JFileChooser jFileChooser) {
        return this.cuj.createList();
    }

    protected JPanel createDetailsView(JFileChooser jFileChooser) {
        return this.cuj.createDetailsView();
    }

    @Override
    public ListSelectionListener createListSelectionListener(JFileChooser jFileChooser) {
        return super.createListSelectionListener(jFileChooser);
    }

    private String b(File file) {
        if (file == null) {
            return null;
        }
        JFileChooser jFileChooser = this.getFileChooser();
        if (jFileChooser.isDirectorySelectionEnabled() && !jFileChooser.isFileSelectionEnabled()) {
            return file.getPath();
        }
        return file.getName();
    }

    private String a(File[] fileArray) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; fileArray != null && i2 < fileArray.length; ++i2) {
            if (i2 > 0) {
                stringBuffer.append(" ");
            }
            if (fileArray.length > 1) {
                stringBuffer.append("\"");
            }
            stringBuffer.append(this.b(fileArray[i2]));
            if (fileArray.length <= 1) continue;
            stringBuffer.append("\"");
        }
        return stringBuffer.toString();
    }

    private void doSelectedFileChanged(PropertyChangeEvent propertyChangeEvent) {
        File file = (File)propertyChangeEvent.getNewValue();
        JFileChooser jFileChooser = this.getFileChooser();
        if (file != null && (jFileChooser.isFileSelectionEnabled() && !file.isDirectory() || file.isDirectory() && jFileChooser.isDirectorySelectionEnabled())) {
            this.setFileName(this.b(file));
        } else {
            this.setFileName(null);
        }
    }

    private void doSelectedFilesChanged(PropertyChangeEvent propertyChangeEvent) {
        File[] fileArray = (jtz[])propertyChangeEvent.getNewValue();
        JFileChooser jFileChooser = this.getFileChooser();
        if (fileArray != null && fileArray.length > 0 && (fileArray.length > 1 || jFileChooser.isDirectorySelectionEnabled() || !fileArray[0].isDirectory())) {
            this.setFileName(this.a(fileArray));
        }
    }

    private void doDirectoryChanged(PropertyChangeEvent propertyChangeEvent) {
    }

    private void a(PropertyChangeEvent propertyChangeEvent) {
        this.clearIconCache();
    }

    private void doFileSelectionModeChanged(PropertyChangeEvent propertyChangeEvent) {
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
        return new dch(this);
    }

    @Override
    public void rescanCurrentDirectory(JFileChooser jFileChooser) {
        this.cuj.rescanCurrentDirectory();
    }

    @Override
    public void setFileName(String string) {
        if (string != null) {
            this.cus.setText(string);
        } else {
            this.cus.setText("");
        }
    }

    @Override
    protected void setDirectorySelected(boolean bl2) {
        super.setDirectorySelected(bl2);
        JFileChooser jFileChooser = this.getFileChooser();
    }

    public JButton NB() {
        return this.cux;
    }

    public JButton NC() {
        return this.cuv;
    }

    public JButton ND() {
        return this.cuw;
    }

    public JButton NE() {
        return this.cuu;
    }

    public JButton NF() {
        return this.cuy;
    }

    public JTextField NG() {
        return this.cus;
    }

    public void cG(boolean bl2) {
        this.cut.setVisible(bl2);
    }

    public void cH(boolean bl2) {
        this.cun.setVisible(bl2);
    }

    public void dP(String string) {
        this.cuA.setTitle(string);
    }

    public String NH() {
        return this.cuA.getTitle();
    }

    public void cI(boolean bl2) {
        if (!bl2) {
            this.cut.remove(this.cuz);
        }
    }

    public void b(ActionListener actionListener) {
        this.cuz.addActionListener(actionListener);
    }

    public void cJ(boolean bl2) {
        this.cuu.setVisible(false);
        this.cut.remove(this.cuu);
    }

    public void cK(boolean bl2) {
        this.cuo.setVisible(bl2);
    }

    public void c(ActionListener actionListener) {
        this.cuy.addActionListener(actionListener);
    }

    public void d(ActionListener actionListener) {
        this.cuu.addActionListener(actionListener);
    }

    static /* synthetic */ boolean a(bil bil2) {
        return bil2.isDirectorySelected();
    }

    static /* synthetic */ File b(bil bil2) {
        return bil2.getDirectory();
    }

    static /* synthetic */ FilePane c(bil bil2) {
        return bil2.cuj;
    }

    static /* synthetic */ JToggleButton d(bil bil2) {
        return bil2.cuk;
    }

    static /* synthetic */ JToggleButton e(bil bil2) {
        return bil2.cul;
    }

    static /* synthetic */ void a(bil bil2, PropertyChangeEvent propertyChangeEvent) {
        bil2.doSelectedFileChanged(propertyChangeEvent);
    }

    static /* synthetic */ void b(bil bil2, PropertyChangeEvent propertyChangeEvent) {
        bil2.doSelectedFilesChanged(propertyChangeEvent);
    }

    static /* synthetic */ void c(bil bil2, PropertyChangeEvent propertyChangeEvent) {
        bil2.doDirectoryChanged(propertyChangeEvent);
    }

    static /* synthetic */ void d(bil bil2, PropertyChangeEvent propertyChangeEvent) {
        bil2.a(propertyChangeEvent);
    }

    static /* synthetic */ void e(bil bil2, PropertyChangeEvent propertyChangeEvent) {
        bil2.doFileSelectionModeChanged(propertyChangeEvent);
    }

    static /* synthetic */ void f(bil bil2) {
        bil2.NA();
    }
}

