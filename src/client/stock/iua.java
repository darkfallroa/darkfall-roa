// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;

public class iua
extends kay {
    private final hud asbr;
    private final kvo asbs;
    private final kvo cuig;
    private boolean Initialized;
    private static final SFColorRGBA cuih = new SFColorRGBA(0.35f, 0.35f, 0.35f, 1.0f);
    private boolean yug;

    public iua(kbr kbr2, String string, hud hud2) {
        super(kbr2, string, hud2.aonz, hud2.aooa.btxx);
        this.asbr = hud2;
        kvo kvo2 = new kvo(kbr2, null, SFPoint.ZERO, null, hud2.aoob);
        this.aal(kvo2);
        this.cuig = kvo2;
        this.asbs = new kvo(kbr2, null, SFPoint.ZERO, null, hud2.aooa);
        this.aal(this.asbs);
    }

    public final void bcw(boolean bl) {
        this.asbs.bew(bl);
    }

    public final void bzp(boolean bl) {
        if (bl == this.yug) {
            return;
        }
        this.yug = bl;
        SFColorRGBA sFColorRGBA = bl ? cuih : SFColorRGBA.COLORSHIFT_NEUTRAL;
        this.asbs.abw(sFColorRGBA);
        this.cuig.abw(sFColorRGBA);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        if (this.asbr.aonx == SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.nmr().axba, "Click looted items will"));
            linkedList.add(new kdu(this.nmr().axba, "be placed into this bag."));
            this.axfv.aaa(null, linkedList);
            return;
        }
        if (this.asbr.aonx == SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            if (this.asbr.aony <= 0) {
                linkedList.add(new kdu(this.nmr().axba, "Rune Book or Talisman"));
            } else if (!this.yug) {
                linkedList.add(new kdu(this.nmr().axba, "Talisman"));
            } else {
                SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
                int n = sFSlayerConfig == null ? 0 : sFSlayerConfig.getTalismanSlotLevel(this.asbr.aony - 1);
                linkedList.add(new kdu(this.nmr().axba, "Talisman - locked"));
                linkedList.add(new kdu(this.nmr().axba, (String)(n > 0 ? "Slayer Master Aero sells this slot from Slayer level " + n + "." : "Slayer Master Aero sells this slot.")));
            }
            this.axfv.aaa(null, linkedList);
        } else if (this.asbr.aonx == SFPaperdollConstants$LayerTypes.LAYER_FOOD) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.nmr().axba, "Food in this slot is eaten"));
            linkedList.add(new kdu(this.nmr().axba, "whenever your meal runs out."));
            this.axfv.aaa(null, linkedList);
        } else if (this.asbr.aonx == SFPaperdollConstants$LayerTypes.LAYER_FIGURINE) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.nmr().axba, "Mount, ship and warhulk figurines"));
            this.axfv.aaa(null, linkedList);
        }
        super.lzu();
    }

    protected final SFGuiDarkfall nmr() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nms() {
        return this.nmr().mfz();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

