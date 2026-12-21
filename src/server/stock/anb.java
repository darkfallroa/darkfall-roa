// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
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
import spenefett.util.SFVector3;

public class anb
extends JDialog {
    private JCheckBox aJp;
    private JButton Ns;
    private JButton aJq;
    private JComboBox aJr;
    private jzu aJs;
    private JButton Nv;
    private JButton aJt;
    private JLabel dv;
    private JList aJu;
    private JPanel tV;
    private JPanel tW;
    private JScrollPane tZ;
    private XStream aJv = null;
    private Vector aJw = new Vector();
    private SFVector3 Offset;
    private boolean aJx;
    private String AttachPointName;

    public anb(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.tW = new JPanel();
        this.aJp = new JCheckBox();
        this.aJr = new JComboBox();
        this.aJs = new jzu();
        this.aJq = new JButton();
        this.aJt = new JButton();
        this.dv = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("Copy Attachpoint");
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new luk(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new lul(this));
        this.aJu.setModel(new lum(this));
        this.tZ.setViewportView(this.aJu);
        this.tW.setBorder(BorderFactory.createTitledBorder("Extra Offset"));
        this.aJp.setText("Use Attachpoint Direction");
        this.aJp.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.aJp.setMargin(new Insets(0, 0, 0, 0));
        this.aJr.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.aJr.addActionListener(new luf(this));
        this.aJq.setText("Clear Offset");
        this.aJq.addActionListener(new lud(this));
        this.aJt.setText("Save Offset");
        this.aJt.addActionListener(new lui(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.aJp).add((Component)this.aJs, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.aJq).addPreferredGap(0).add((Component)this.aJt)).add((Component)this.aJr, 0, 392, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.aJp).addPreferredGap(0).add((Component)this.aJr, -2, -1, -2).addPreferredGap(0).add((Component)this.aJs, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.aJq).add((Component)this.aJt)).addContainerGap()));
        this.dv.setText("Choose attachpoint:");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add(1, (Component)this.tW, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0).add((Component)this.Ns)).add(1, (Component)this.dv).add(1, (Component)this.tZ, -1, 428, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.tZ, -2, 308, -2).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void x(ActionEvent actionEvent) {
        this.zZ();
    }

    private void y(ActionEvent actionEvent) {
        this.Aa();
    }

    private void d(ActionEvent actionEvent) {
        this.zW();
    }

    private void c(ActionEvent actionEvent) {
        this.zX();
    }

    private void z(ActionEvent actionEvent) {
        this.zY();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new luh());
    }

    private void it() {
        this.aJs.setTitle("Offset Position");
        this.zV();
        this.aJu.setListData(ezk.aKZ());
        this.aJu.setSelectedIndex(0);
    }

    private void zV() {
        this.aJw.clear();
        SFAttachpointOffset sFAttachpointOffset = new SFAttachpointOffset();
        sFAttachpointOffset.Filename = "new";
        sFAttachpointOffset.Offset = new SFVector3();
        this.aJw.add(sFAttachpointOffset);
        File file = new File(hip.igT + "xml-files/worldbuilder/attachpoint-offsets/");
        File[] fileArray = file.listFiles();
        for (int i2 = 0; i2 < fileArray.length; ++i2) {
            File file2 = fileArray[i2];
            if (!file2.isFile()) continue;
            try {
                SFAttachpointOffset sFAttachpointOffset2 = this.a(file2);
                this.aJw.add(sFAttachpointOffset2);
                continue;
            }
            catch (iyg iyg2) {
                dkh.c(5, this.getClass().getSimpleName(), "setupComboBox() : Could not load file [" + file2 + "] !");
                iyg2.printStackTrace();
            }
        }
        this.aJr.setModel(new DefaultComboBoxModel(this.aJw));
        this.aJr.setSelectedIndex(0);
    }

    private void zW() {
        this.dispose();
    }

    private void zX() {
        this.aJx = this.aJp.isSelected();
        this.Offset = this.aJs.aaq();
        this.AttachPointName = (String)this.aJu.getSelectedValue();
        this.dispose();
    }

    private void zY() {
        this.aJs.ad(new SFVector3());
        this.aJr.setSelectedItem(null);
    }

    private void zZ() {
        SFAttachpointOffset sFAttachpointOffset = (SFAttachpointOffset)this.aJr.getSelectedItem();
        if (sFAttachpointOffset == null) {
            return;
        }
        this.aJs.ad(sFAttachpointOffset.Offset);
    }

    private void Aa() {
        Object object;
        XStream xStream = new XStream(new DomDriver());
        this.a(xStream);
        int n2 = this.aJr.getSelectedIndex();
        if (n2 == 0) {
            object = JOptionPane.showInputDialog(this, (Object)"Filename for new AttachpointOffset:");
            if (object == null || ((String)object).equals("")) {
                return;
            }
            if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
                object = object + ".xml";
            }
            SFAttachpointOffset sFAttachpointOffset = (SFAttachpointOffset)this.aJw.get(0);
            sFAttachpointOffset.Filename = object;
            sFAttachpointOffset.Offset = new SFVector3(this.aJs.aaq());
        } else {
            if (this.aJr.getSelectedIndex() > 0) {
                object = (SFAttachpointOffset)this.aJw.get(n2);
                ((SFAttachpointOffset)object).Offset = new SFVector3(this.aJs.aaq());
            }
            this.aJw.remove(0);
        }
        for (SFAttachpointOffset sFAttachpointOffset : this.aJw) {
            String string = xStream.toXML(sFAttachpointOffset);
            Document document = jqv.pM(string);
            String string2 = hip.igT + "xml-files/worldbuilder/attachpoint-offsets/" + sFAttachpointOffset.Filename;
            gbw.b(document, new jtz(string2));
        }
        this.zV();
    }

    private void a(XStream xStream) {
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFAttachpointOffset.class);
    }

    private SFAttachpointOffset a(File file) {
        XStream xStream = new XStream(new DomDriver());
        this.a(xStream);
        String string = "";
        try {
            string = kqo.qH(file.getAbsolutePath());
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new iyg(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new iyg(iOException);
        }
        Object object = xStream.fromXML(string);
        assert (object instanceof SFAttachpointOffset);
        return (SFAttachpointOffset)object;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public boolean Ab() {
        return this.aJx;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    static /* synthetic */ void a(anb anb2, ActionEvent actionEvent) {
        anb2.c(actionEvent);
    }

    static /* synthetic */ void b(anb anb2, ActionEvent actionEvent) {
        anb2.d(actionEvent);
    }

    static /* synthetic */ void c(anb anb2, ActionEvent actionEvent) {
        anb2.x(actionEvent);
    }

    static /* synthetic */ void d(anb anb2, ActionEvent actionEvent) {
        anb2.z(actionEvent);
    }

    static /* synthetic */ void e(anb anb2, ActionEvent actionEvent) {
        anb2.y(actionEvent);
    }
}

