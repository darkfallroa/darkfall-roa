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

public class ahg
extends dqj
implements ActionListener {
    dkh Ua = dkh.aqz();
    private frh fx = null;
    private evg axi = null;
    private bao axj = null;
    private gvx axk = null;
    private Document pf = null;
    private DefaultMutableTreeNode axl = null;
    private TreePath axm = null;
    private jtz axn = null;
    private cuj bB = new cuj();
    private boolean axo = false;

    public ahg(jtz jtz2) {
        this.axn = jtz2;
        dkh.c(2, this.getClass().getName(), "Absolute path SFFile: " + jtz2.getAbsolutePath());
        this.setTitle("Edit XML SFFile");
        this.setSize(400, 300);
        this.axi = new evg(this);
        try {
            this.pf = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        this.axk = new gvx(this.pf);
        this.axk.addMouseListener(new edk(this));
        JScrollPane jScrollPane = new JScrollPane(this.axk);
        this.ezQ.add((Component)jScrollPane, "Center");
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    protected void vT() {
        this.axk.revalidate();
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        if (this.axo) {
            boolean bl2 = this.vV();
            if (bl2) {
                this.dispose();
            }
        } else {
            this.dispose();
        }
    }

    @Override
    protected void f(ActionEvent actionEvent) {
        if (this.axo) {
            this.vV();
        }
    }

    @Override
    protected void g(ActionEvent actionEvent) {
        if (this.axo) {
            int n2 = JOptionPane.showInternalConfirmDialog(this, "Close window and lose all changes?", "Close XML Editor Dialog", 0);
            if (n2 == 0) {
                this.dispose();
            }
        } else {
            this.dispose();
        }
    }

    public void vU() {
        this.axj = null;
        this.axk.a(this.axk.getNode(this.axl), (DefaultMutableTreeNode)this.axm.getLastPathComponent());
    }

    private boolean vV() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(this.axn.getAbsolutePath());
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.ec(".xml");
            krn2.setSelectedFile(this.axn);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return false;
        }
        if (n2 == 0) {
            object = krn2.lR();
            if (object == null) {
                return false;
            }
        } else {
            return false;
        }
        gbw.b(this.pf, (jtz)object);
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Edit Node")) {
            this.vX();
        } else if (actionEvent.getActionCommand().equals("Add Node")) {
            this.vZ();
        } else if (actionEvent.getActionCommand().equals("Add Attribute")) {
            this.vY();
        } else if (actionEvent.getActionCommand().equals("Delete Node")) {
            this.vW();
        } else if (actionEvent.getActionCommand().equals("Repaint Tree")) {
            dkh.c(0, this.getClass().getName(), "Repainting Tree!");
            this.axk.updateUI();
        }
    }

    private void vW() {
        if (this.axl != null) {
            dkh.c(0, this.getClass().getName(), "Deleting node!");
            this.axl.removeFromParent();
            this.axk.treeDidChange();
            this.axk.updateUI();
        }
    }

    private void vX() {
        if (this.axl != null) {
            if (this.axj == null) {
                if (this.axl != null) {
                    Node node = this.axk.getNode(this.axl);
                    if (node != null) {
                        this.axj = new bao(this, node);
                        this.getDesktopPane().add(this.axj);
                        this.axj.setVisible(true);
                        this.axo = true;
                    } else {
                        dkh.c(5, this.getClass().getName(), "DomTree.getNode(SelectedNode) == null. Cannot open EditNode window!");
                    }
                } else {
                    dkh.c(5, this.getClass().getName(), "SelectedNode == null. Cannot open EditNode window!");
                }
            } else {
                JOptionPane.showInternalMessageDialog(this, "Close other Node Dialog first!", "Error: Node Dialog already opened", 0);
                try {
                    this.axj.setSelected(true);
                }
                catch (PropertyVetoException propertyVetoException) {
                    propertyVetoException.printStackTrace();
                }
                this.axj.requestFocus();
            }
        }
    }

    private void vY() {
        String string;
        String string2;
        Element element;
        if (this.axl != null && (element = (Element)this.axk.getNode(this.axl)) != null && (string2 = JOptionPane.showInternalInputDialog(this, "Enter name of new Attribute:", "Enter Attribute name", 3)) != null && (string = JOptionPane.showInternalInputDialog(this, "Enter value of new Attribute:", "Enter Attribute value", 3)) != null) {
            element.setAttribute(string2, string);
            this.axk.a(element, this.axl);
            dkh.c(0, this.getClass().getName(), "Adding attrib [" + string2 + "], value [" + string + "]");
        }
    }

    private void vZ() {
        if (this.axl != null) {
            Element element = null;
            String string = JOptionPane.showInternalInputDialog(this, "Enter name of new node:", "Enter node name", 3);
            if (string != null) {
                Element element2 = null;
                Object[] objectArray = new String[]{"EMTPY", "SFVector3", "SFColor", "SFString", "SFInteger", "SFLong", "SFFloat", "SFBool"};
                Object object = JOptionPane.showInputDialog(this, "Choose type of node:", "Choose node type", 3, null, objectArray, objectArray[0]);
                if (object != null) {
                    for (int i2 = 0; i2 < objectArray.length; ++i2) {
                        if (object.equals("SFFloat")) {
                            element2 = this.bB.a(this.pf, 0.0f);
                            continue;
                        }
                        if (object.equals("SFVector3")) {
                            element2 = this.bB.a(this.pf, new SFVector3(0.0f, 0.0f, 0.0f));
                            continue;
                        }
                        if (object.equals("SFString")) {
                            element2 = this.bB.j(this.pf, "enter text");
                            continue;
                        }
                        if (object.equals("SFInteger")) {
                            element2 = this.bB.d(this.pf, 0);
                            continue;
                        }
                        if (object.equals("SFLong")) {
                            element2 = this.bB.a(this.pf, 0L);
                            continue;
                        }
                        if (object.equals("SFColor")) {
                            element2 = this.bB.a(this.pf, new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f));
                            continue;
                        }
                        if (!object.equals("SFBool")) continue;
                        element2 = this.bB.a(this.pf, false);
                    }
                    if (element2 != null) {
                        element = this.pf.createElement(string);
                        element.appendChild(element2);
                        Node node = this.axk.getNode(this.axl);
                        Node node2 = node.appendChild(element);
                        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode();
                        DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode();
                        this.axl.add(defaultMutableTreeNode);
                        this.axk.a(element, defaultMutableTreeNode);
                        defaultMutableTreeNode.add(defaultMutableTreeNode2);
                        this.axk.a(element2, defaultMutableTreeNode2);
                        this.axk.updateUI();
                        dkh.c(0, this.getClass().getName(), "Adding node [" + element.getClass().getName() + "], type[" + element.getNodeType() + " to:" + this.axk.getNode(this.axl).getClass().getName() + ", type[" + node.getNodeType() + "]");
                        this.axo = true;
                    } else {
                        element = this.pf.createElement(string);
                        Node node = this.axk.getNode(this.axl);
                        Node node3 = node.appendChild(element);
                        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode();
                        this.axl.add(defaultMutableTreeNode);
                        this.axk.a(element, defaultMutableTreeNode);
                        this.axk.updateUI();
                        dkh.c(0, this.getClass().getName(), "Adding node [" + string + "]");
                        this.axo = true;
                    }
                }
            }
        }
    }

    static /* synthetic */ bao a(ahg ahg2) {
        return ahg2.axj;
    }

    static /* synthetic */ evg b(ahg ahg2) {
        return ahg2.axi;
    }

    static /* synthetic */ gvx c(ahg ahg2) {
        return ahg2.axk;
    }

    static /* synthetic */ TreePath a(ahg ahg2, TreePath treePath) {
        ahg2.axm = treePath;
        return ahg2.axm;
    }

    static /* synthetic */ TreePath d(ahg ahg2) {
        return ahg2.axm;
    }

    static /* synthetic */ DefaultMutableTreeNode a(ahg ahg2, DefaultMutableTreeNode defaultMutableTreeNode) {
        ahg2.axl = defaultMutableTreeNode;
        return ahg2.axl;
    }
}

