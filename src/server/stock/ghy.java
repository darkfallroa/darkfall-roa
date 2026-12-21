// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.darkfall.SFGuiDarkfall$ClutterizerSelector;

public class ghy
extends hhv {
    public static final imh hpd = new imh(2.0, 10000.0);
    public static final eox hpe = new eox(SFGuiDarkfall$ClutterizerSelector.class);
    public static final imh hpf = new imh(0.001, 2.0);
    public static final imh hpg = new imh(0.0, 2.0);
    public static final imh hph = new imh(0.2, 5.0);
    public static final imh hpi = new imh(0.3, 1.0);
    public static final ghy hpj = new ghy();

    public ghy() {
        super(acs.class, Arrays.asList(new byl(hpd, "AnimationSpeed", new cgt(2000.0)), new byl(hpe, "ClutterizerSelector", new gwu(hpe, SFGuiDarkfall$ClutterizerSelector.FADING)), new byl(hpf, "ClutteringDuration", new cgt(0.2f)), new byl(cvd.eaF, "ConfirmItemDrops", new dvq(true)), new byl(cvd.eaF, "ConfirmPurchases", new dvq(true)), new byl(cvd.eaF, "ConfirmRebindings", new dvq(true)), new byl(hpg, "TooltipSpeed", new cgt(0.2)), new byl(hph, "AutoTooltipDuration", new cgt(2.0)), new byl(hpi, "ActiveWindowOpacity", new cgt(1.0)), new byl(hpi, "InactiveWindowOpacity", new cgt(0.8)), new byl(hpi, "GamemodeWindowOpacity", new cgt(0.8)), new byl(cvd.eaF, "IdentifyDistantTargets", new dvq(false)), new byl(cvd.eaF, "ShowDescriptionWindow", new dvq(true)), new byl(cvd.eaF, "ShowCompassWindow", new dvq(true)), new byl(bbh.buZ, "MinimapOptions", new gbl()), new byl(kyy.kQv, "WorldmapOptions", new idk()), new byl(cvd.eaF, "DisplayFPS", new dvq(false)), new byl(cvd.eaF, "DisplayPing", new dvq(true)), new byl(cvd.eaF, "ShowTutorialNextTime", new dvq(true)), new byl(cvd.eaF, "HotbarAutocollapse", new dvq(false)), new byl(new ksx(2, 10, 1), "ItemCounterSize", new dfq(5)), new byl(cvd.eaF, "ItemCounterHorizontal", new dvq(false))));
    }

    @Override
    protected String BT() {
        return "Gui Options";
    }
}

