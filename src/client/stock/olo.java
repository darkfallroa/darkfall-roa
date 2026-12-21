// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import org.jdesktop.layout.GroupLayout;
import org.w3c.dom.Document;
import spenefett.util.SFAttachpointOffset;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class olo
extends JDialog {
    private JCheckBox bxnw;
    private JButton bojf;
    private JButton bxnx;
    private JComboBox bxny;
    private nyo bxnz;
    private JButton bwcz;
    private JButton bxoa;
    private JLabel icj;
    private JList bwhn;
    private JPanel bwcf;
    private JPanel bwcg;
    private JScrollPane hzy;
    private XStream bxob = null;
    private Vector bxoc = new Vector();
    private SFVector3 Offset;
    private boolean bxod;
    private String AttachPointName;

    public olo(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bwcg = new JPanel();
        this.bxnw = new JCheckBox();
        this.bxny = new JComboBox();
        this.bxnz = new nyo();
        this.bxnx = new JButton();
        this.bxoa = new JButton();
        this.icj = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("Copy Attachpoint");
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new olp(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new olq(this));
        this.bwhn.setModel(new olr(this));
        this.hzy.setViewportView(this.bwhn);
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Extra Offset"));
        this.bxnw.setText("Use Attachpoint Direction");
        this.bxnw.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxnw.setMargin(new Insets(0, 0, 0, 0));
        this.bxny.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bxny.addActionListener(new ols(this));
        this.bxnx.setText("Clear Offset");
        this.bxnx.addActionListener(new olt(this));
        this.bxoa.setText("Save Offset");
        this.bxoa.addActionListener(new olu(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxnw).add((Component)this.bxnz, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxnx).addPreferredGap(0).add((Component)this.bxoa)).add((Component)this.bxny, 0, 392, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bxnw).addPreferredGap(0).add((Component)this.bxny, -2, -1, -2).addPreferredGap(0).add((Component)this.bxnz, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxnx).add((Component)this.bxoa)).addContainerGap()));
        this.icj.setText("Choose attachpoint:");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add(1, (Component)this.bwcg, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0).add((Component)this.bojf)).add(1, (Component)this.icj).add(1, (Component)this.hzy, -1, 428, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.hzy, -2, 308, -2).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void adb(ActionEvent actionEvent) {
        this.tnb();
    }

    void adc(ActionEvent actionEvent) {
        this.tnc();
    }

    void aar(ActionEvent actionEvent) {
        this.tmz();
    }

    void aas(ActionEvent actionEvent) {
        this.tht();
    }

    void add(ActionEvent actionEvent) {
        this.tna();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new olv());
    }

    private void tes() {
        this.bxnz.setTitle("Offset Position");
        this.tmy();
        this.bwhn.setListData(afl.anb());
        this.bwhn.setSelectedIndex(0);
    }

    private void tmy() {
        this.bxoc.clear();
        SFAttachpointOffset sFAttachpointOffset = new SFAttachpointOffset();
        sFAttachpointOffset.Filename = "new";
        sFAttachpointOffset.Offset = new SFVector3();
        this.bxoc.add(sFAttachpointOffset);
        File file = new File(SFDarkfallConfig.bprh + "xml-files/worldbuilder/attachpoint-offsets/");
        File[] fileArray = file.listFiles();
        for (int i = 0; i < fileArray.length; ++i) {
            File file2 = fileArray[i];
            if (!file2.isFile()) continue;
            try {
                SFAttachpointOffset sFAttachpointOffset2 = this.aaf(file2);
                this.bxoc.add(sFAttachpointOffset2);
                continue;
            }
            catch (acf acf2) {
                nhv.aav(5, this.getClass().getSimpleName(), "setupComboBox() : Could not load file [" + String.valueOf(file2) + "] !");
                acf2.printStackTrace();
            }
        }
        this.bxny.setModel(new DefaultComboBoxModel(this.bxoc));
        this.bxny.setSelectedIndex(0);
    }

    private void tmz() {
        this.dispose();
    }

    private void tht() {
        this.bxod = this.bxnw.isSelected();
        this.Offset = this.bxnz.lhw();
        this.AttachPointName = (String)this.bwhn.getSelectedValue();
        this.dispose();
    }

    private void tna() {
        this.bxnz.ahg(new SFVector3());
        this.bxny.setSelectedItem(null);
    }

    private void tnb() {
        SFAttachpointOffset sFAttachpointOffset = (SFAttachpointOffset)this.bxny.getSelectedItem();
        if (sFAttachpointOffset == null) {
            return;
        }
        this.bxnz.ahg(sFAttachpointOffset.Offset);
    }

    private void tnc() {
        XStream xStream = new XStream(new DomDriver());
        this.aaa(xStream);
        int n = this.bxny.getSelectedIndex();
        if (n == 0) {
            var3_3 = JOptionPane.showInputDialog(this, (Object)"Filename for new AttachpointOffset:");
            if (var3_3 == null || ((String)var3_3).equals("")) {
                return;
            }
            if (!((String)(var3_3 = ((String)var3_3).toLowerCase())).endsWith(".xml")) {
                var3_3 = var3_3 + ".xml";
            }
            SFAttachpointOffset sFAttachpointOffset = (SFAttachpointOffset)this.bxoc.get(0);
            sFAttachpointOffset.Filename = var3_3;
            sFAttachpointOffset.Offset = new SFVector3(this.bxnz.lhw());
        } else {
            if (this.bxny.getSelectedIndex() > 0) {
                var3_3 = (SFAttachpointOffset)this.bxoc.get(n);
                ((SFAttachpointOffset)var3_3).Offset = new SFVector3(this.bxnz.lhw());
            }
            this.bxoc.remove(0);
        }
        for (SFAttachpointOffset sFAttachpointOffset : this.bxoc) {
            String string = xStream.toXML(sFAttachpointOffset);
            Document document = lrq.bfy(string);
            String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/attachpoint-offsets/" + sFAttachpointOffset.Filename;
            lrr.aaa(document, new lqo(string2));
        }
        this.tmy();
    }

    private void aaa(XStream xStream) {
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFAttachpointOffset.class});
        xStream.processAnnotations(SFAttachpointOffset.class);
    }

    private SFAttachpointOffset aaf(File file) {
        XStream xStream = new XStream(new DomDriver());
        this.aaa(xStream);
        String string = "";
        try {
            string = lqq.bez(file.getAbsolutePath());
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        Object object = xStream.fromXML(string);
        assert (object instanceof SFAttachpointOffset);
        return (SFAttachpointOffset)object;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public boolean tnd() {
        return this.bxod;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }
}

