// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import javax.swing.Action;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;

public class btp
extends hjq {
    private Action cQk;
    private Action cQl;
    private Action cQm;
    private Map cQn = null;
    private Map cQo = null;
    private dux ResourceTree = hsj.bvJ();
    private dux Xl = hsj.bvK();

    public btp(fwq fwq2) {
        super(fwq2);
    }

    @Override
    public void init() {
        super.init();
        this.dSS.setCellRenderer(new adm());
    }

    @Override
    protected DefaultTreeModel Mb() {
        this.imx = new og(16, 0, "Recipes");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
        return defaultTreeModel;
    }

    private og b(aax aax2) {
        og og2 = new og(12, aax2);
        this.a((sb)aax2, og2);
        if (aax2.rp() != null) {
            this.a(aax2, og2);
        }
        return og2;
    }

    private og b(fnj fnj2) {
        og og2 = new og(13, fnj2);
        this.a((sb)fnj2, og2);
        this.a(fnj2, og2);
        return og2;
    }

    private void a(fnj fnj2, og og2) {
    }

    private void a(sb sb2, og og2) {
        assert (sb2 != null);
        assert (og2 != null);
        assert (sb2.Ingredients != null);
        hou[] houArray = sb2.Ingredients;
        for (int i2 = 0; i2 < houArray.length; ++i2) {
            og2.add(new og(7, houArray[i2]));
        }
    }

    private void a(aax aax2, og og2) {
        assert (aax2 != null);
        assert (og2 != null);
        assert (aax2.rp() != null);
        jhw[] jhwArray = aax2.rp();
        for (int i2 = 0; i2 < jhwArray.length; ++i2) {
            og2.add(new og(14, jhwArray[i2]));
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new itc(this, "Add Node");
        this.cQk = new ita(this, "Create NodeCopy");
        this.imD = new ite(this, "Delete Node");
        this.cQl = new itd(this, "Save RecipeCraftingTree");
        this.cQm = new iti(this, "Save RecipeEnchantingTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.cQk);
        jPopupMenu.add(this.imF);
        jPopupMenu.add(this.cQl);
        jPopupMenu.add(this.cQm);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    private int Wg() {
        if (this.cQo.isEmpty()) {
            return 1;
        }
        Iterator iterator = this.cQo.entrySet().iterator();
        Map.Entry entry = null;
        int n2 = 0;
        while (iterator.hasNext()) {
            int n3;
            entry = iterator.next();
            if (!(entry.getKey() instanceof Integer) || (n3 = ((Integer)entry.getKey()).intValue()) <= n2) continue;
            n2 = n3;
        }
        return ++n2;
    }

    static /* synthetic */ dux a(btp btp2) {
        return btp2.ResourceTree;
    }

    static /* synthetic */ Map b(btp btp2) {
        return btp2.cQn;
    }

    static /* synthetic */ og a(btp btp2, aax aax2) {
        return btp2.b(aax2);
    }

    static /* synthetic */ Map c(btp btp2) {
        return btp2.cQo;
    }

    static /* synthetic */ int d(btp btp2) {
        return btp2.Wg();
    }

    static /* synthetic */ dux e(btp btp2) {
        return btp2.Xl;
    }

    static /* synthetic */ og a(btp btp2, fnj fnj2) {
        return btp2.b(fnj2);
    }
}

