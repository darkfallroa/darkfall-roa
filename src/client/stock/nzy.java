// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JTabbedPane;

public abstract class nzy
extends nzd {
    protected JTabbedPane bwjo = new JTabbedPane();

    public nzy() {
        this.bwhv.add((Component)this.bwjo, "Center");
    }

    public void aaa(String string, Component component) {
        this.bwjo.add(string, component);
    }

    public void aaa(Component component) {
        this.bwjo.remove(component);
    }

    public nzy(boolean bl) {
        super(false);
        this.bwhv.add((Component)this.bwjo, "Center");
    }
}

