// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DropTargetContext;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;

public class pwj
implements DropTargetListener {
    @Override
    public void dragEnter(DropTargetDragEvent dropTargetDragEvent) {
    }

    @Override
    public void dragOver(DropTargetDragEvent dropTargetDragEvent) {
    }

    @Override
    public void dragExit(DropTargetEvent dropTargetEvent) {
    }

    @Override
    public void dropActionChanged(DropTargetDragEvent dropTargetDragEvent) {
        nhv.brk("SFObjectDropListener: dropActionChanged");
        if (!this.aaa(dropTargetDragEvent)) {
            dropTargetDragEvent.rejectDrag();
            return;
        }
    }

    @Override
    public void drop(DropTargetDropEvent dropTargetDropEvent) {
        nhv.aav(0, this.getClass().getName(), "Drop incoming.");
        if (!this.aaa(dropTargetDropEvent)) {
            dropTargetDropEvent.rejectDrop();
            return;
        }
        DropTargetContext dropTargetContext = dropTargetDropEvent.getDropTargetContext();
        Component component = dropTargetContext.getComponent();
        if (dropTargetDropEvent.getSource().equals(component)) {
            dropTargetDropEvent.rejectDrop();
            nhv.brk("SFObjectDropListener: Drop not accepted. Same component!");
            return;
        }
        nhv.aav(0, this.getClass().getName(), "drop() : Source = " + String.valueOf(dropTargetDropEvent.getSource()) + ", Target=" + String.valueOf(component));
        dropTargetDropEvent.acceptDrop(1);
        Transferable transferable = dropTargetDropEvent.getTransferable();
        DataFlavor[] dataFlavorArray = transferable.getTransferDataFlavors();
        for (int i = 0; i < dataFlavorArray.length; ++i) {
            DataFlavor dataFlavor = dataFlavorArray[i];
            try {
                Object object;
                Object object2;
                if (dataFlavor.getHumanPresentableName().equals(pwo.cbqw.getHumanPresentableName())) {
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    if (component instanceof pwa) {
                        this.aaa((pwa)((Object)component), (cgf)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        nhv.aav(4, this.getClass().getName(), "Wrong type of (WorldObject) Drop Target! [" + String.valueOf(component) + "}");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(pwo.cbra.getHumanPresentableName())) {
                    nhv.aav(0, this.getClass().getName(), "(ObjectSpace)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    nhv.brk("SFObjectDropListener: The drop object is: " + String.valueOf(object2) + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof pwc) {
                        this.aaa((pwc)((Object)component), (dxg)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        nhv.aav(4, this.getClass().getName(), "Wrong type of (ObjectSpace) Drop Target for [" + String.valueOf(pwo.cbra) + "]");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(pwo.cbqx.getHumanPresentableName())) {
                    nhv.aav(0, this.getClass().getName(), "(LogicObject)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    nhv.brk("SFObjectDropListener: The drop object is: " + String.valueOf(object2) + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof pwa) {
                        this.aaa((pwa)((Object)component), (cgf)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        nhv.aav(4, this.getClass().getName(), "Wrong type of (LogicObject) Drop Target for  [" + String.valueOf(pwo.cbqx) + "]");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(pwo.cbqz.getHumanPresentableName())) {
                    nhv.aav(0, this.getClass().getName(), "(Object Array)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    nhv.brk("SFObjectDropListener: The drop object is: " + String.valueOf(object2) + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof pwb) {
                        this.aaa((pwb)((Object)component), (SFObject[])object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        nhv.aav(4, this.getClass().getName(), "Wrong type of Drop Target for FLAVOR_OBJECT_ARRAY. DropTarget is: " + String.valueOf(component));
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.equals(DataFlavor.stringFlavor)) {
                    object2 = dropTargetDropEvent.getLocation();
                    if (component instanceof pwd) {
                        nhv.aav(0, this.getClass().getName(), "(String) Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                        this.aaa((pwd)((Object)component), (String)transferable.getTransferData(dataFlavor), ((Point)object2).getX(), ((Point)object2).getY());
                    } else {
                        nhv.aav(4, this.getClass().getName(), "Wrong type of (String) Drop Target! [" + component.getClass().getName() + "}");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.equals(DataFlavor.javaFileListFlavor)) {
                    object2 = (List)transferable.getTransferData(DataFlavor.javaFileListFlavor);
                    object = transferable.getTransferData(dataFlavor);
                    Point point = dropTargetDropEvent.getLocation();
                    if (component instanceof pvz) {
                        nhv.aav(0, this.getClass().getName(), "drop() : TransData = " + object.getClass().getName());
                        nhv.aav(0, this.getClass().getName(), "drop() : Comp = " + component.getClass().getName());
                        this.aaa((pvz)((Object)component), (List)object, point.getX(), point.getY());
                        dropTargetDropEvent.dropComplete(true);
                        break;
                    }
                    nhv.aav(4, this.getClass().getName(), "Wrong type of (FileList) Drop Target! [" + String.valueOf(component) + "}");
                    continue;
                }
                nhv.aav(4, this.getClass().getName(), "No correct DropFlavor for (" + dataFlavor.getHumanPresentableName() + ") Recognized!");
                continue;
            }
            catch (Exception exception) {
                nhv.brk("SFObjectDropListener: Exception.: " + String.valueOf(exception));
                exception.printStackTrace();
            }
        }
    }

    public void aaa(pwd pwd2, String string, double d, double d2) {
        pwd2.aaa(string, d, d2);
    }

    public void aaa(pwc pwc2, dxg dxg2, double d, double d2) {
        pwc2.aaa(dxg2, d, d2);
    }

    public void aaa(pvz pvz2, List list, double d, double d2) {
        pvz2.aaa(list, d, d2);
    }

    public void aaa(pwa pwa2, cgf cgf2, double d, double d2) {
        pwa2.aaa(cgf2, d, d2);
    }

    public void aaa(pwb pwb2, SFObject[] sFObjectArray, double d, double d2) {
        pwb2.aaa(sFObjectArray, d, d2);
    }

    public boolean aaa(DropTargetDragEvent dropTargetDragEvent) {
        return (dropTargetDragEvent.getDropAction() & 3) != 0;
    }

    public boolean aaa(DropTargetDropEvent dropTargetDropEvent) {
        return (dropTargetDropEvent.getDropAction() & 3) != 0;
    }
}

