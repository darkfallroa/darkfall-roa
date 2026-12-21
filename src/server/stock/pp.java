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

public class pp
extends JFileChooser
implements ActionListener {
    private final String KG = hip.igT + "xml-files/server/";
    private bil KH = new bil(this);
    private JList KI;

    public pp() {
        super.setUI(this.KH);
        this.setFileSelectionMode(0);
        this.setCurrentDirectory(new jtz(this.KG));
        this.KH.NC().addActionListener(this);
        this.KH.ND().addActionListener(this);
        this.KH.NB().addActionListener(this);
    }

    public void bJ(int n2) {
        new un(this, n2).start();
    }

    public bil lQ() {
        return this.KH;
    }

    public jtz lR() {
        File file = super.getSelectedFile();
        if (file == null) {
            return null;
        }
        return new jtz(file.getAbsolutePath());
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            String string = this.lR().getAbsolutePath();
            String string2 = this.lR().getName();
            if (actionEvent.getSource() == this.KH.NC()) {
                if (this.lR().exists()) {
                    this.c(string, JOptionPane.showInputDialog(this, (Object)("New name for :" + string2)));
                }
                return;
            }
            if (actionEvent.getSource() == this.KH.ND()) {
                if (this.lR().exists()) {
                    this.d(JOptionPane.showInputDialog(this, (Object)("Destination SFFile Name for :" + string2)), string);
                }
                return;
            }
            if (actionEvent.getSource() == this.KH.NB()) {
                if (this.lR().exists()) {
                    this.ax(string);
                }
                return;
            }
        }
        catch (Exception exception) {
            dkh.c(0, this.getClass().getName(), "Can not alter directories");
        }
    }

    private void ax(String string) {
        jtz jtz2 = new jtz(string);
        if (jtz2.exists()) {
            if (jtz2.canWrite()) {
                if (jtz2.isDirectory()) {
                    JOptionPane.showMessageDialog(this, string + " is a directory");
                } else if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + jtz2.getAbsolutePath() + "?") == 0) {
                    if (jtz2.delete()) {
                        this.KH.NG().setText("");
                        this.rescanCurrentDirectory();
                    } else {
                        JOptionPane.showMessageDialog(this, "Something wrong.Couldn't delete the file :" + jtz2.getAbsolutePath());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Write Protected :" + string);
            }
        } else {
            JOptionPane.showMessageDialog(this, "No such file or directory :" + jtz2.getName());
        }
    }

    private void c(String string, String string2) {
        if (string2 != null) {
            string2 = kqo.qI(string2);
            jtz jtz2 = new jtz(string);
            jtz jtz3 = new jtz(this.getCurrentDirectory() + "/" + string2);
            if (jtz2.renameTo(jtz3)) {
                this.rescanCurrentDirectory();
                this.KH.NG().setText(jtz3.getName());
            } else {
                JOptionPane.showMessageDialog(this, "Something wrong.Couldn't rename the file");
            }
        }
    }

    private void d(String string, String string2) {
        if (string != null && !string.equals("")) {
            string = kqo.qI(string);
            jtz jtz2 = new jtz(string2);
            jtz jtz3 = new jtz(this.getCurrentDirectory() + "/" + string);
            this.a(jtz2, jtz3);
            this.rescanCurrentDirectory();
        }
    }

    private void a(jtz jtz2, jtz jtz3) {
        String string;
        int n2;
        kqo.c(jtz3, jtz2);
        if (jtz2 != null && jtz2.exists() && (n2 = (string = jtz2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n2);
            dkh.c(0, this.getClass().getName(), "itemCopyButtonPressed() : SourceNoExtension = " + string);
            String string2 = jtz3.getName();
            n2 = string2.lastIndexOf(".");
            if (n2 != -1) {
                string2 = string2.substring(0, n2);
                dkh.c(0, this.getClass().getName(), "itemCopyButtonPressed() : TargetNoExtension = " + string2);
                int n3 = hsj.bvJ().getType(string2);
                dkh.c(0, this.getClass().getName(), "itemCopyButtonPressed() : ResourceType returned =" + n3);
                if (n3 > 0) {
                    Object object;
                    Document document = null;
                    try {
                        document = jqv.al(jtz3);
                    }
                    catch (kfc kfc2) {
                        dkh.c(5, this.getClass().getName(), "itemCopyButtonPressed() : Could not Parse Document [" + jtz3 + "] Exception: " + kfc2);
                    }
                    if (document != null) {
                        object = jqv.c("SFResourceName", document);
                        object = this.m((Node)object);
                        object.setNodeValue(string2);
                    }
                    gbw.b(document, jtz3);
                    object = (cex)hsj.bvJ().pi(n3);
                    if (object != null) {
                        ((cex)object).eq(true);
                        fib fib2 = new fib();
                        fib2.e(hsj.bvJ(), hip.igT + "xml-files/gamelogicinfo/" + "resourcetree.xml");
                    } else {
                        dkh.c(4, this.getClass().getName(), "itemCopyButtonPressed() : ResourceFile [" + jtz2 + "] was not found in the ResourceTree! Cannot not set HasResourceFile attribute to TRUE.");
                    }
                } else {
                    dkh.c(5, this.getClass().getName(), "loadResourceFile() : ResourceType returned was less than 0 !");
                }
            }
        }
    }

    private Node m(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            dkh.print("SFXMLFileParser: Did not find SFString Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void a(KeyListener keyListener) {
        this.a(this, keyListener);
    }

    protected void a(JFileChooser jFileChooser, KeyListener keyListener) {
        Vector<Component> vector = new Vector<Component>();
        Stack<Component> stack = new Stack<Component>();
        stack.push(jFileChooser);
        while (!stack.isEmpty()) {
            Component component = (Component)stack.pop();
            if (!(component instanceof Container)) continue;
            Container container = (Container)component;
            for (int i2 = 0; i2 < container.getComponentCount(); ++i2) {
                if (container.getComponent(i2) instanceof JList) {
                    vector.add(container.getComponent(i2));
                    this.KI = (JList)container.getComponent(i2);
                    this.KI.addKeyListener(keyListener);
                    return;
                }
                stack.push(container.getComponent(i2));
            }
        }
    }

    public void a(MouseListener mouseListener) {
        if (this.KI != null) {
            this.KI.addMouseListener(mouseListener);
        } else {
            dkh.c(5, this.getClass().getName(), " dialogList Null [keyListener]");
        }
    }

    public JList lS() {
        return this.KI;
    }
}

