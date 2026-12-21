// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.Stack;
import java.util.Vector;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JOptionPane;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class onv
extends JFileChooser
implements ActionListener {
    private final String bxts = SFDarkfallConfig.bprh + "xml-files/server/";
    private onl bxtt = new onl(this);
    private JList bxtu;

    public onv() {
        super.setUI(this.bxtt);
        this.setFileSelectionMode(0);
        this.setCurrentDirectory(new lqo(this.bxts));
        this.bxtt.tnu().addActionListener(this);
        this.bxtt.tnv().addActionListener(this);
        this.bxtt.tnt().addActionListener(this);
    }

    public void ecx(int n) {
        new onw(this, n).start();
    }

    public onl toe() {
        return this.bxtt;
    }

    public lqo tfa() {
        File file = super.getSelectedFile();
        if (file == null) {
            return null;
        }
        return new lqo(file.getAbsolutePath());
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            String string = this.tfa().getAbsolutePath();
            String string2 = this.tfa().getName();
            if (actionEvent.getSource() == this.bxtt.tnu()) {
                if (this.tfa().exists()) {
                    this.adh(string, JOptionPane.showInputDialog(this, (Object)("New name for :" + string2)));
                }
                return;
            }
            if (actionEvent.getSource() == this.bxtt.tnv()) {
                if (this.tfa().exists()) {
                    this.adi(JOptionPane.showInputDialog(this, (Object)("Destination SFFile Name for :" + string2)), string);
                }
                return;
            }
            if (actionEvent.getSource() == this.bxtt.tnt()) {
                if (this.tfa().exists()) {
                    this.bwh(string);
                }
                return;
            }
        }
        catch (Exception exception) {
            nhv.aav(0, this.getClass().getName(), "Can not alter directories");
        }
    }

    private void bwh(String string) {
        lqo lqo2 = new lqo(string);
        if (lqo2.exists()) {
            if (lqo2.canWrite()) {
                if (lqo2.isDirectory()) {
                    JOptionPane.showMessageDialog(this, string + " is a directory");
                } else if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + lqo2.getAbsolutePath() + "?") == 0) {
                    if (lqo2.delete()) {
                        this.bxtt.tny().setText("");
                        this.rescanCurrentDirectory();
                    } else {
                        JOptionPane.showMessageDialog(this, "Something wrong.Couldn't delete the file :" + lqo2.getAbsolutePath());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Write Protected :" + string);
            }
        } else {
            JOptionPane.showMessageDialog(this, "No such file or directory :" + lqo2.getName());
        }
    }

    private void adh(String string, String string2) {
        if (string2 != null) {
            string2 = lqq.bfa(string2);
            lqo lqo2 = new lqo(string);
            lqo lqo3 = new lqo(String.valueOf(this.getCurrentDirectory()) + "/" + string2);
            if (lqo2.renameTo(lqo3)) {
                this.rescanCurrentDirectory();
                this.bxtt.tny().setText(lqo3.getName());
            } else {
                JOptionPane.showMessageDialog(this, "Something wrong.Couldn't rename the file");
            }
        }
    }

    private void adi(String string, String string2) {
        if (string != null && !string.equals("")) {
            string = lqq.bfa(string);
            lqo lqo2 = new lqo(string2);
            lqo lqo3 = new lqo(String.valueOf(this.getCurrentDirectory()) + "/" + string);
            this.aab(lqo2, lqo3);
            this.rescanCurrentDirectory();
        }
    }

    private void aab(lqo lqo2, lqo lqo3) {
        String string;
        int n;
        lqq.aaa(lqo3, lqo2);
        if (lqo2 != null && lqo2.exists() && (n = (string = lqo2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n);
            nhv.aav(0, this.getClass().getName(), "itemCopyButtonPressed() : SourceNoExtension = " + string);
            String string2 = lqo3.getName();
            n = string2.lastIndexOf(".");
            if (n != -1) {
                string2 = string2.substring(0, n);
                nhv.aav(0, this.getClass().getName(), "itemCopyButtonPressed() : TargetNoExtension = " + string2);
                int n2 = SFGamelogicInfo.sby().arm(string2);
                nhv.aav(0, this.getClass().getName(), "itemCopyButtonPressed() : ResourceType returned =" + n2);
                if (n2 > 0) {
                    Object object;
                    Document document = null;
                    try {
                        document = lrq.aan(lqo3);
                    }
                    catch (acn acn2) {
                        nhv.aav(5, this.getClass().getName(), "itemCopyButtonPressed() : Could not Parse Document [" + String.valueOf(lqo3) + "] Exception: " + String.valueOf(acn2));
                    }
                    if (document != null) {
                        object = lrq.aaa("SFResourceName", document);
                        object = this.aas((Node)object);
                        object.setNodeValue(string2);
                    }
                    lrr.aaa(document, lqo3);
                    object = (njb)SFGamelogicInfo.sby().dxj(n2);
                    if (object != null) {
                        ((njb)object).bph(true);
                        lsn lsn2 = new lsn();
                        lsn2.aae(SFGamelogicInfo.sby(), SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/resourcetree.xml");
                    } else {
                        nhv.aav(4, this.getClass().getName(), "itemCopyButtonPressed() : ResourceFile [" + String.valueOf(lqo2) + "] was not found in the ResourceTree! Cannot not set HasResourceFile attribute to TRUE.");
                    }
                } else {
                    nhv.aav(5, this.getClass().getName(), "loadResourceFile() : ResourceType returned was less than 0 !");
                }
            }
        }
    }

    private Node aas(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            nhv.brk("SFXMLFileParser: Did not find SFString Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void aab(KeyListener keyListener) {
        this.aaa(this, keyListener);
    }

    protected void aaa(JFileChooser jFileChooser, KeyListener keyListener) {
        Vector<Component> vector = new Vector<Component>();
        Stack<Component> stack = new Stack<Component>();
        stack.push(jFileChooser);
        while (!stack.isEmpty()) {
            Component component = (Component)stack.pop();
            if (!(component instanceof Container)) continue;
            Container container = (Container)component;
            for (int i = 0; i < container.getComponentCount(); ++i) {
                if (container.getComponent(i) instanceof JList) {
                    vector.add(container.getComponent(i));
                    this.bxtu = (JList)container.getComponent(i);
                    this.bxtu.addKeyListener(keyListener);
                    return;
                }
                stack.push(container.getComponent(i));
            }
        }
    }

    public void aab(MouseListener mouseListener) {
        if (this.bxtu != null) {
            this.bxtu.addMouseListener(mouseListener);
        } else {
            nhv.aav(5, this.getClass().getName(), " dialogList Null [keyListener]");
        }
    }

    public JList tof() {
        return this.bxtu;
    }

    @Override
    public /* synthetic */ File getSelectedFile() {
        return this.tfa();
    }
}

