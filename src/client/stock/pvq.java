// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileFilter;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class pvq
extends nzd
implements ActionListener {
    nhv ajf = nhv.sgx();
    private nvt bwdk = null;
    pvs cbqk = null;
    pvt cbql = null;
    nwc cbqm = null;
    private Document abh = null;
    DefaultMutableTreeNode cbqn = null;
    TreePath cbqo = null;
    private lqo cbqp = null;
    private lrs bhqy = new lrs();
    private boolean cbqq = false;

    public pvq(lqo lqo2) {
        this.cbqp = lqo2;
        nhv.aav(2, this.getClass().getName(), "Absolute path SFFile: " + lqo2.getAbsolutePath());
        this.setTitle("Edit XML SFFile");
        this.setSize(400, 300);
        this.cbqk = new pvs(this);
        try {
            this.abh = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        this.cbqm = new nwc(this.abh);
        this.cbqm.addMouseListener(new pvr(this));
        JScrollPane jScrollPane = new JScrollPane(this.cbqm);
        this.bwhv.add((Component)jScrollPane, "Center");
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    protected void ufl() {
        this.cbqm.revalidate();
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        if (this.cbqq) {
            boolean bl = this.ufn();
            if (bl) {
                this.dispose();
            }
        } else {
            this.dispose();
        }
    }

    @Override
    protected void aao(ActionEvent actionEvent) {
        if (this.cbqq) {
            this.ufn();
        }
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        if (this.cbqq) {
            int n = JOptionPane.showInternalConfirmDialog(this, "Close window and lose all changes?", "Close XML Editor Dialog", 0);
            if (n == 0) {
                this.dispose();
            }
        } else {
            this.dispose();
        }
    }

    public void ufm() {
        this.cbql = null;
        this.cbqm.aaa(this.cbqm.aej(this.cbqn), (DefaultMutableTreeNode)this.cbqo.getLastPathComponent());
    }

    private boolean ufn() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(this.cbqp.getAbsolutePath());
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.bve(".xml");
            nwx2.setSelectedFile(this.cbqp);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return false;
        }
        if (n == 0) {
            object = nwx2.tfa();
            if (object == null) {
                return false;
            }
        } else {
            return false;
        }
        lrr.aaa(this.abh, (lqo)object);
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Edit Node")) {
            this.ufp();
        } else if (actionEvent.getActionCommand().equals("Add Node")) {
            this.rxz();
        } else if (actionEvent.getActionCommand().equals("Add Attribute")) {
            this.txr();
        } else if (actionEvent.getActionCommand().equals("Delete Node")) {
            this.ufo();
        } else if (actionEvent.getActionCommand().equals("Repaint Tree")) {
            nhv.aav(0, this.getClass().getName(), "Repainting Tree!");
            this.cbqm.updateUI();
        }
    }

    private void ufo() {
        if (this.cbqn != null) {
            nhv.aav(0, this.getClass().getName(), "Deleting node!");
            this.cbqn.removeFromParent();
            this.cbqm.treeDidChange();
            this.cbqm.updateUI();
        }
    }

    private void ufp() {
        if (this.cbqn != null) {
            if (this.cbql == null) {
                if (this.cbqn != null) {
                    Node node = this.cbqm.aej(this.cbqn);
                    if (node != null) {
                        this.cbql = new pvt(this, node);
                        this.getDesktopPane().add(this.cbql);
                        this.cbql.setVisible(true);
                        this.cbqq = true;
                    } else {
                        nhv.aav(5, this.getClass().getName(), "DomTree.getNode(SelectedNode) == null. Cannot open EditNode window!");
                    }
                } else {
                    nhv.aav(5, this.getClass().getName(), "SelectedNode == null. Cannot open EditNode window!");
                }
            } else {
                JOptionPane.showInternalMessageDialog(this, "Close other Node Dialog first!", "Error: Node Dialog already opened", 0);
                try {
                    this.cbql.setSelected(true);
                }
                catch (PropertyVetoException propertyVetoException) {
                    propertyVetoException.printStackTrace();
                }
                this.cbql.requestFocus();
            }
        }
    }

    private void txr() {
        String string;
        String string2;
        Element element;
        if (this.cbqn != null && (element = (Element)this.cbqm.aej(this.cbqn)) != null && (string2 = JOptionPane.showInternalInputDialog(this, "Enter name of new Attribute:", "Enter Attribute name", 3)) != null && (string = JOptionPane.showInternalInputDialog(this, "Enter value of new Attribute:", "Enter Attribute value", 3)) != null) {
            element.setAttribute(string2, string);
            this.cbqm.aaa(element, this.cbqn);
            nhv.aav(0, this.getClass().getName(), "Adding attrib [" + string2 + "], value [" + string + "]");
        }
    }

    private void rxz() {
        if (this.cbqn != null) {
            Element element = null;
            String string = JOptionPane.showInternalInputDialog(this, "Enter name of new node:", "Enter node name", 3);
            if (string != null) {
                Element element2 = null;
                Object[] objectArray = new String[]{"EMTPY", "SFVector3", "SFColor", "SFString", "SFInteger", "SFLong", "SFFloat", "SFBool"};
                Object object = JOptionPane.showInputDialog(this, "Choose type of node:", "Choose node type", 3, null, objectArray, objectArray[0]);
                if (object != null) {
                    for (int i = 0; i < objectArray.length; ++i) {
                        if (object.equals("SFFloat")) {
                            element2 = this.bhqy.aaa(this.abh, 0.0f);
                            continue;
                        }
                        if (object.equals("SFVector3")) {
                            element2 = this.bhqy.aaa(this.abh, new SFVector3(0.0f, 0.0f, 0.0f));
                            continue;
                        }
                        if (object.equals("SFString")) {
                            element2 = this.bhqy.aab(this.abh, "enter text");
                            continue;
                        }
                        if (object.equals("SFInteger")) {
                            element2 = this.bhqy.aaa(this.abh, 0);
                            continue;
                        }
                        if (object.equals("SFLong")) {
                            element2 = this.bhqy.aaa(this.abh, 0L);
                            continue;
                        }
                        if (object.equals("SFColor")) {
                            element2 = this.bhqy.aaa(this.abh, new SFColorRGBA(0, 0, 0, 0));
                            continue;
                        }
                        if (!object.equals("SFBool")) continue;
                        element2 = this.bhqy.aaa(this.abh, false);
                    }
                    if (element2 != null) {
                        element = this.abh.createElement(string);
                        element.appendChild(element2);
                        Node node = this.cbqm.aej(this.cbqn);
                        Node node2 = node.appendChild(element);
                        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode();
                        DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode();
                        this.cbqn.add(defaultMutableTreeNode);
                        this.cbqm.aaa(element, defaultMutableTreeNode);
                        defaultMutableTreeNode.add(defaultMutableTreeNode2);
                        this.cbqm.aaa(element2, defaultMutableTreeNode2);
                        this.cbqm.updateUI();
                        nhv.aav(0, this.getClass().getName(), "Adding node [" + element.getClass().getName() + "], type[" + element.getNodeType() + " to:" + this.cbqm.aej(this.cbqn).getClass().getName() + ", type[" + node.getNodeType() + "]");
                        this.cbqq = true;
                    } else {
                        element = this.abh.createElement(string);
                        Node node = this.cbqm.aej(this.cbqn);
                        Node node3 = node.appendChild(element);
                        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode();
                        this.cbqn.add(defaultMutableTreeNode);
                        this.cbqm.aaa(element, defaultMutableTreeNode);
                        this.cbqm.updateUI();
                        nhv.aav(0, this.getClass().getName(), "Adding node [" + string + "]");
                        this.cbqq = true;
                    }
                }
            }
        }
    }
}

