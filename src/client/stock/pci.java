// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.TransferHandler;

class pci
extends TransferHandler {
    private DefaultListModel bzlg;
    final /* synthetic */ pbs bzlh;

    public pci(pbs pbs2, DefaultListModel defaultListModel) {
        this.bzlh = pbs2;
        this.bzlg = defaultListModel;
    }

    @Override
    public boolean canImport(TransferHandler.TransferSupport transferSupport) {
        if (!transferSupport.isDrop()) {
            return false;
        }
        return transferSupport.isDataFlavorSupported(DataFlavor.stringFlavor);
    }

    @Override
    public boolean importData(TransferHandler.TransferSupport transferSupport) {
        String[] stringArray;
        String string;
        if (!this.canImport(transferSupport)) {
            return false;
        }
        Transferable transferable = transferSupport.getTransferable();
        try {
            string = (String)transferable.getTransferData(DataFlavor.stringFlavor);
        }
        catch (Exception exception) {
            return false;
        }
        JList.DropLocation dropLocation = (JList.DropLocation)transferSupport.getDropLocation();
        int n = dropLocation.getIndex();
        for (String string2 : stringArray = string.split(",")) {
            if (string2.isEmpty()) continue;
            string2 = new lqo(string2).getName();
            this.bzlg.add(n++, string2.trim());
        }
        return true;
    }
}

