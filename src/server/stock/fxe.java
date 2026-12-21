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

public class fxe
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
        dkh.print("SFObjectDropListener: dropActionChanged");
        if (!this.a(dropTargetDragEvent)) {
            dropTargetDragEvent.rejectDrag();
            return;
        }
    }

    @Override
    public void drop(DropTargetDropEvent dropTargetDropEvent) {
        dkh.c(0, this.getClass().getName(), "Drop incoming.");
        if (!this.a(dropTargetDropEvent)) {
            dropTargetDropEvent.rejectDrop();
            return;
        }
        DropTargetContext dropTargetContext = dropTargetDropEvent.getDropTargetContext();
        Component component = dropTargetContext.getComponent();
        if (dropTargetDropEvent.getSource().equals(component)) {
            dropTargetDropEvent.rejectDrop();
            dkh.print("SFObjectDropListener: Drop not accepted. Same component!");
            return;
        }
        dkh.c(0, this.getClass().getName(), "drop() : Source = " + dropTargetDropEvent.getSource() + ", Target=" + component);
        dropTargetDropEvent.acceptDrop(1);
        Transferable transferable = dropTargetDropEvent.getTransferable();
        DataFlavor[] dataFlavorArray = transferable.getTransferDataFlavors();
        for (int i2 = 0; i2 < dataFlavorArray.length; ++i2) {
            DataFlavor dataFlavor = dataFlavorArray[i2];
            try {
                Object object;
                Object object2;
                if (dataFlavor.getHumanPresentableName().equals(bmk.cEz.getHumanPresentableName())) {
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    if (component instanceof amo) {
                        this.a((amo)((Object)component), (esw)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        dkh.c(4, this.getClass().getName(), "Wrong type of (WorldObject) Drop Target! [" + component + "}");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(bmk.cED.getHumanPresentableName())) {
                    dkh.c(0, this.getClass().getName(), "(ObjectSpace)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    dkh.print("SFObjectDropListener: The drop object is: " + object2 + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof faw) {
                        this.a((faw)((Object)component), (guv)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        dkh.c(4, this.getClass().getName(), "Wrong type of (ObjectSpace) Drop Target for [" + bmk.cED + "]");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(bmk.cEA.getHumanPresentableName())) {
                    dkh.c(0, this.getClass().getName(), "(LogicObject)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    dkh.print("SFObjectDropListener: The drop object is: " + object2 + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof amo) {
                        this.a((amo)((Object)component), (esw)object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        dkh.c(4, this.getClass().getName(), "Wrong type of (LogicObject) Drop Target for  [" + bmk.cEA + "]");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.getHumanPresentableName().equals(bmk.cEC.getHumanPresentableName())) {
                    dkh.c(0, this.getClass().getName(), "(Object Array)Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                    object2 = transferable.getTransferData(dataFlavor);
                    object = dropTargetDropEvent.getLocation();
                    dkh.print("SFObjectDropListener: The drop object is: " + object2 + ", at point: " + ((Point)object).getX() + " , " + ((Point)object).getY());
                    if (component instanceof hox) {
                        this.a((hox)((Object)component), (kof[])object2, ((Point)object).getX(), ((Point)object).getY());
                    } else {
                        dkh.c(4, this.getClass().getName(), "Wrong type of Drop Target for FLAVOR_OBJECT_ARRAY. DropTarget is: " + component);
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.equals(DataFlavor.stringFlavor)) {
                    object2 = dropTargetDropEvent.getLocation();
                    if (component instanceof lkk) {
                        dkh.c(0, this.getClass().getName(), "(String) Drop accepted. For DataType [" + dataFlavor.getHumanPresentableName() + "]");
                        this.a((lkk)((Object)component), (String)transferable.getTransferData(dataFlavor), ((Point)object2).getX(), ((Point)object2).getY());
                    } else {
                        dkh.c(4, this.getClass().getName(), "Wrong type of (String) Drop Target! [" + component.getClass().getName() + "}");
                    }
                    dropTargetDropEvent.dropComplete(true);
                    break;
                }
                if (dataFlavor.equals(DataFlavor.javaFileListFlavor)) {
                    object2 = (List)transferable.getTransferData(DataFlavor.javaFileListFlavor);
                    object = transferable.getTransferData(dataFlavor);
                    Point point = dropTargetDropEvent.getLocation();
                    if (component instanceof aln) {
                        dkh.c(0, this.getClass().getName(), "drop() : TransData = " + object.getClass().getName());
                        dkh.c(0, this.getClass().getName(), "drop() : Comp = " + component.getClass().getName());
                        this.a((aln)((Object)component), (List)object, point.getX(), point.getY());
                        dropTargetDropEvent.dropComplete(true);
                        break;
                    }
                    dkh.c(4, this.getClass().getName(), "Wrong type of (FileList) Drop Target! [" + component + "}");
                    continue;
                }
                dkh.c(4, this.getClass().getName(), "No correct DropFlavor for (" + dataFlavor.getHumanPresentableName() + ") Recognized!");
                continue;
            }
            catch (Exception exception) {
                dkh.print("SFObjectDropListener: Exception.: " + exception);
                exception.printStackTrace();
            }
        }
    }

    public void a(lkk lkk2, String string, double d2, double d3) {
        lkk2.a(string, d2, d3);
    }

    public void a(faw faw2, guv guv2, double d2, double d3) {
        faw2.a(guv2, d2, d3);
    }

    public void a(aln aln2, List list, double d2, double d3) {
        aln2.a(list, d2, d3);
    }

    public void a(amo amo2, esw esw2, double d2, double d3) {
        amo2.a(esw2, d2, d3);
    }

    public void a(hox hox2, kof[] kofArray, double d2, double d3) {
        hox2.a(kofArray, d2, d3);
    }

    public boolean a(DropTargetDragEvent dropTargetDragEvent) {
        return (dropTargetDragEvent.getDropAction() & 3) != 0;
    }

    public boolean a(DropTargetDropEvent dropTargetDropEvent) {
        return (dropTargetDropEvent.getDropAction() & 3) != 0;
    }
}

