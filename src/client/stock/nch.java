// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class nch
implements ItemListener {
    final /* synthetic */ SFXMLVerifierPropertyView bong;

    public nch(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bong = sFXMLVerifierPropertyView;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.bong.bomp.setText(this.bong.bdx());
    }
}

