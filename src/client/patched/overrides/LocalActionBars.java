// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.WeakHashMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class LocalActionBars {
    private static WeakReference<LocalActionBars> active = new WeakReference<Object>(null);
    private static final Map<SFGuiDarkfall, LocalActionBars> owners = new WeakHashMap<SFGuiDarkfall, LocalActionBars>();
    private static final nkh SLOT = new nkh(128, 128, "gui/roa_hud/slot.dds", true, true);
    private static final SFColorRGBA CLEAR = new SFColorRGBA(1, 1, 1, 0);
    private static final Map<Integer, nkh[]> sweeps = new HashMap<Integer, nkh[]>();
    private static final Map<Integer, nkh[]> glyphs = new HashMap<Integer, nkh[]>();
    private final SFGuiDarkfall gui;
    private final LocalActionBarLayout model;
    private final Path file;
    private final ArrayList<Bar> bars;
    private sed weapons;
    private LocalHudDrag weaponDrag;
    private int weaponLastX;
    private int weaponLastY;
    private final Map<SFComponent, Boolean> nativeHidden;
    private Settings settings;
    private kdw bindingPrompt;
    private boolean enabled;
    private boolean dirty;
    private long nextPoll;
    private long saveAfter;
    private int selectedBar;
    private int selectedCell;

    private LocalActionBars(SFGuiDarkfall sFGuiDarkfall) {
        Properties properties;
        block8: {
            this.bars = new ArrayList();
            this.nativeHidden = new WeakHashMap<SFComponent, Boolean>();
            this.gui = sFGuiDarkfall;
            int n = sFGuiDarkfall.mfz().aofz.eyp().getObjectSpaceGUID();
            this.file = Path.of(System.getProperty("roa.localUiOverride"), new String[0]).getParent().resolve("userdata/action-bars/" + n + ".properties");
            properties = new Properties();
            try {
                if (!Files.isRegularFile(this.file, new LinkOption[0]) || Files.size(this.file) >= 65536L) break block8;
                try (InputStream inputStream = Files.newInputStream(this.file, new OpenOption[0]);){
                    properties.load(inputStream);
                }
            }
            catch (IOException iOException) {
                System.out.println("Action bars: could not read saved layout: " + iOException.getClass().getSimpleName());
            }
        }
        this.model = LocalActionBarLayout.read((Properties)properties);
    }

    public static void tick(SFGuiDarkfall sFGuiDarkfall) {
        if (sFGuiDarkfall.anvb == null || sFGuiDarkfall.mfz().aofz == null || sFGuiDarkfall.mfz().aofz.eyp() == null) {
            return;
        }
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        if (localActionBars == null) {
            localActionBars = new LocalActionBars(sFGuiDarkfall);
            owners.put(sFGuiDarkfall, localActionBars);
            active = new WeakReference<LocalActionBars>(localActionBars);
        }
        localActionBars.update();
    }

    static boolean legacyPreference(SFGuiDarkfall sFGuiDarkfall) {
        npu npu2;
        now now2;
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        if (localActionBars != null && localActionBars.model.legacy != null) {
            return localActionBars.model.legacy;
        }
        return sFGuiDarkfall.anvb != null && (now2 = sFGuiDarkfall.anvb.btz("LegacyActionBars")) instanceof npu && (npu2 = (npu)now2).sse() ? true : true;
    }

    static void setLegacy(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        Object object;
        now now2 = sFGuiDarkfall.anvb.btz("LegacyActionBars");
        if (now2 instanceof npu && (object = (npu)now2).sse() != bl) {
            object.bqe(bl);
        }
        if ((object = owners.get(sFGuiDarkfall)) != null && !Objects.equals(((LocalActionBars)object).model.legacy, bl)) {
            ((LocalActionBars)object).model.legacy = bl;
            ((LocalActionBars)object).dirty = true;
            ((LocalActionBars)object).save();
        }
    }

    private void update() {
        boolean bl;
        long l = System.nanoTime();
        if (this.dirty && l >= this.saveAfter) {
            this.save();
        }
        boolean bl2 = bl = !LocalCombatHud.barsLegacy((SFGuiDarkfall)this.gui);
        if (bl != this.enabled) {
            this.enabled = bl;
            if (bl) {
                this.rebuild();
            } else {
                this.clearBars();
                this.restoreNative();
                if (this.settings != null) {
                    this.settings.ous();
                    this.settings = null;
                }
            }
        }
        if (!bl) {
            return;
        }
        this.suppressNative();
        for (Bar bar : this.bars) {
            bar.editing(this.gui.mgd() && !this.model.locked);
            bar.moved();
        }
        this.updateWeapon();
        if (l >= this.nextPoll) {
            this.nextPoll = l + 100000000L;
            for (Bar bar : this.bars) {
                for (Cell object : bar.cells) {
                    object.poll();
                }
            }
        }
        double d = this.gui.mfz().bcal.ryj();
        for (Bar bar : this.bars) {
            for (Cell cell : bar.cells) {
                cell.animate(d);
            }
        }
    }

    private void updateWeapon() {
        if (this.weapons == null || !this.weapons.ouu()) {
            this.weapons = null;
            this.weaponDrag = null;
            for (Object e : this.gui.anux.oxp()) {
                sed sed2;
                if (!(e instanceof sed)) continue;
                this.weapons = sed2 = (sed)e;
                this.weaponDrag = new LocalHudDrag((SFComponent)sed2, (SFComponent)sed2);
                if (!this.model.nativeWeapon) {
                    this.model.weaponX = sed2.ovn();
                    this.model.weaponY = sed2.ovo();
                    this.model.nativeWeapon = true;
                    this.changed(false);
                }
                sed2.ahl(LocalActionBarLayout.dragCoordinate((int)this.model.weaponX, (int)0, (int)this.gui.anux.ovt(), (int)sed2.ovt()), LocalActionBarLayout.dragCoordinate((int)this.model.weaponY, (int)0, (int)this.gui.anux.ovu(), (int)sed2.ovu()));
                this.weaponLastX = sed2.ovn();
                this.weaponLastY = sed2.ovo();
                break;
            }
        }
        if (this.weapons == null) {
            return;
        }
        this.weaponDrag.move();
        if (this.weaponLastX != this.weapons.ovn() || this.weaponLastY != this.weapons.ovo()) {
            this.weaponLastX = this.weapons.ovn();
            this.weaponLastY = this.weapons.ovo();
            this.model.weaponX = this.weaponLastX;
            this.model.weaponY = this.weaponLastY;
            this.changed(false);
        }
    }

    static boolean weaponIndependent(SFGuiDarkfall sFGuiDarkfall) {
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        return localActionBars != null && localActionBars.enabled && localActionBars.weapons != null && localActionBars.weapons.ouu();
    }

    static boolean weaponClick(sed sed2, jbe jbe2) {
        boolean bl;
        SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)sed2.axfv;
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        if (localActionBars == null || !localActionBars.enabled || localActionBars.model.locked || !sFGuiDarkfall.mgd()) {
            return false;
        }
        localActionBars.updateWeapon();
        SFPoint sFPoint = sed2.ovk();
        boolean bl2 = bl = sFPoint.Y >= 0 && sFPoint.Y < 32 && sFPoint.X >= 0 && sFPoint.X < sed2.ovt() && (sFPoint.Y >= 18 || sFPoint.X < sed2.ovt() - 28);
        if (!bl) {
            SFPoint sFPoint2 = jbe2.aav(new SFPoint(sFPoint.X - jbe2.ovn(), sFPoint.Y - jbe2.ovo()));
            bl = sFPoint2 != null && sFGuiDarkfall.mfz().aogh.agj(sFPoint2.Y, sFPoint2.X) == null && sFGuiDarkfall.mfz().aogh.afv(sFPoint2.Y, sFPoint2.X) == null;
        }
        return bl && localActionBars.weaponDrag != null && localActionBars.weapons == sed2 && localActionBars.weaponDrag.begin();
    }

    private void suppressNative() {
        if (this.gui.anse != null && this.gui.anse.ynv() != null) {
            this.hide((SFComponent)this.gui.anse.ynv());
        }
        for (Object e : this.gui.anux.oxp()) {
            kel kel2;
            if (!(e instanceof sek) && (!(e instanceof kel) || !((kel2 = (kel)e).pdh() instanceof sei))) continue;
            this.hide((SFComponent)e);
        }
    }

    private void hide(SFComponent sFComponent) {
        this.nativeHidden.putIfAbsent(sFComponent, sFComponent.ovr());
        if (!sFComponent.ovr()) {
            sFComponent.bew(true);
        }
    }

    private void restoreNative() {
        for (Map.Entry<SFComponent, Boolean> entry : this.nativeHidden.entrySet()) {
            if (!entry.getKey().ouu()) continue;
            entry.getKey().bew(entry.getValue().booleanValue());
        }
        this.nativeHidden.clear();
    }

    private void clearBars() {
        for (Bar bar : this.bars) {
            if (!bar.ouu()) continue;
            bar.ous();
        }
        this.bars.clear();
        if (this.weaponDrag != null) {
            this.weaponDrag.end();
        }
        this.weapons = null;
        this.weaponDrag = null;
    }

    private void rebuild() {
        this.clearBars();
        int n = 0;
        for (LocalActionBarLayout.Row row : this.model.rows) {
            if (!row.enabled) continue;
            Bar bar = new Bar(this, row);
            this.bars.add(bar);
            this.gui.anux.aal((SFComponent)bar);
            if (row.x < 0 || row.y < 0) {
                row.x = Math.max(0, (this.gui.anux.ovt() - bar.ovt()) / 2);
                row.y = Math.max(0, this.gui.anux.ovu() - 260 + n * 76);
            }
            bar.ahl(LocalActionBarLayout.clamp((int)row.x, (int)0, (int)Math.max(0, this.gui.anux.ovt() - bar.ovt())), LocalActionBarLayout.clamp((int)row.y, (int)0, (int)Math.max(0, this.gui.anux.ovu() - bar.ovu())));
            bar.lastX = bar.ovn();
            bar.lastY = bar.ovo();
            ++n;
        }
        System.out.println("Action bars: " + this.bars.size() + " native banks visible; cooldown labels at 10 Hz");
    }

    private void changed(boolean bl) {
        this.dirty = true;
        this.saveAfter = System.nanoTime() + 400000000L;
        if (bl) {
            LocalChatStyle.defer(this::rebuild);
        }
    }

    private void save() {
        try {
            Files.createDirectories(this.file.getParent(), new FileAttribute[0]);
            Path path = this.file.resolveSibling(String.valueOf(this.file.getFileName()) + ".tmp");
            try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
                this.model.write().store(outputStream, "Native action-bar layout");
            }
            try {
                Files.move(path, this.file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                Files.move(path, this.file, StandardCopyOption.REPLACE_EXISTING);
            }
            this.dirty = false;
        }
        catch (IOException iOException) {
            this.saveAfter = System.nanoTime() + 10000000000L;
            System.out.println("Action bars: save failed: " + iOException.getClass().getSimpleName());
        }
    }

    public static void openSettings(SFGuiDarkfall sFGuiDarkfall) {
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        if (localActionBars != null) {
            localActionBars.settings(0, 0);
        }
    }

    static boolean unlocked(SFGuiDarkfall sFGuiDarkfall) {
        LocalActionBars localActionBars = owners.get(sFGuiDarkfall);
        return localActionBars == null || !localActionBars.model.locked;
    }

    public static void nativeCooldown(kay kay2, kvo kvo2, kvo[] iot2) {
        iot iot3 = kay2.ovj();
        if (!(iot3 instanceof Entry)) {
            return;
        }
        Entry entry = (Entry)iot3;
        if (kvo2 != null) {
            kvo2.bew(true);
        }
        if (iot2 != null) {
            for (iot iot4 : iot2) {
                iot4.bew(true);
            }
        }
        if (kay2 instanceof iot) {
            hsf hsf2;
            iot3 = (iot)kay2;
            hrv hrv2 = iot3.aric;
            if (hrv2 instanceof hsf && (hsf2 = (hsf)hrv2).mkt() > entry.lyu().bcal.ryj()) {
                iot3.arik.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                entry.alhi.abn(SFColorRGBA.COLORSHIFT_NEUTRAL);
            }
        }
    }

    private static nkh[] sweepTextures(int n) {
        return sweeps.computeIfAbsent(n, n2 -> {
            nkh[] nkhArray = new nkh[256];
            for (int i = 0; i < nkhArray.length; ++i) {
                nkhArray[i] = new nkh(i % 16 * n, i / 16 * n, 128, 128, "gui/roa_hud/cooldown_sweep.dds", true, true);
            }
            return nkhArray;
        });
    }

    private static nkh glyphTexture(char c, int n) {
        nkh[] nkhArray = glyphs.computeIfAbsent(n, n2 -> {
            nkh[] nkhArray = new nkh[96];
            for (int i = 0; i < nkhArray.length; ++i) {
                nkhArray[i] = new nkh(i % 16 * n, i / 16 * n, 64, 64, "gui/roa_hud/action_labels.dds", true, true);
            }
            return nkhArray;
        });
        return nkhArray[c >= ' ' && c <= '\u007f' ? c - 32 : 31];
    }

    private void settings(int n, int n2) {
        this.selectedBar = n;
        this.selectedCell = n2;
        if (this.settings != null && this.settings.ouu()) {
            this.settings.refresh();
            this.settings.owt();
            return;
        }
        this.settings = new Settings(this);
        this.gui.anux.aal((SFComponent)this.settings);
        this.settings.owt();
        System.out.println("Action bars: interactive settings opened in the HUD window layer");
    }

    private void stack() {
        int n = Math.max(0, this.gui.anux.ovu() - 300);
        for (LocalActionBarLayout.Row row : this.model.rows) {
            if (!row.enabled) continue;
            row.horizontal = true;
            row.columns = 10;
            Arrays.fill(row.dx, 0);
            Arrays.fill(row.dy, 0);
            int n2 = 8;
            for (int i = 0; i < row.count; ++i) {
                n2 += row.size(i) + row.gap;
            }
            row.x = Math.max(0, (this.gui.anux.ovt() - n2) / 2);
            row.y = n;
            n += 28 + row.size + row.gap;
        }
        this.changed(true);
    }

    private static kwy style(int n, boolean bl, SFColorRGBA sFColorRGBA, SFComponentText.ALIGNMENT_X aLIGNMENT_X) {
        return new kxa(new kbp("Tahoma", n, bl ? 700 : 400, false), sFColorRGBA, aLIGNMENT_X, SFComponentText.ALIGNMENT_Y.MIDDLE);
    }

    private static SFComponentText label(SFGuiDarkfall sFGuiDarkfall, String string, int n, int n2, int n3, int n4, int n5) {
        return new SFComponentText((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, n4), LocalActionBars.style(n5, true, new SFColorRGBA(0.95f, 0.95f, 0.91f, 1.0f), SFComponentText.ALIGNMENT_X.LEFT), string);
    }

    private static lfq buttonLook(SFGuiDarkfall sFGuiDarkfall) {
        lfg lfg2 = new lfg(sFGuiDarkfall.awyx.bbuf.bbsv, new lfh[]{new lfh(1), new lfh(1)}, (nki[][])new nki[][]{{new nki(jze.awjn)}}, SFPoint.ZERO, (SFColorRGBA[][])new SFColorRGBA[][]{{new SFColorRGBA(0.08f, 0.1f, 0.11f, 0.95f)}});
        return new lfq(lfg2, LocalActionBars.style(12, false, new SFColorRGBA(0.95f, 0.95f, 0.91f, 1.0f), SFComponentText.ALIGNMENT_X.CENTER), 0, 0, 0, 0, SFSize.btwg);
    }

    private void cellMenu(Cell cell) {
        this.gui.aaa((SFComponent)cell, new String[]{"Bind key...", "Spell options...", "Cell size and position...", "Clear cell"}, new ndk[]{() -> LocalChatStyle.defer(() -> this.bind(cell)), () -> LocalChatStyle.defer(() -> {
            SFComponent sFComponent = cell.aqx(1, 1);
            if (sFComponent instanceof hjp) {
                hjp hjp2 = (hjp)sFComponent;
                hjp2.lzh();
            }
        }), () -> LocalChatStyle.defer(() -> this.settings(cell.bank, cell.slot)), () -> LocalChatStyle.defer(() -> this.gui.mfz().aogg.aab(cell.slot, cell.bank, null))});
    }

    private void bind(Cell cell) {
        if (this.bindingPrompt != null) {
            return;
        }
        SFSize sFSize = this.gui.annr.amub.aau(this.gui.axcu.axud.piq());
        kdw kdw2 = new kdw((kbr)this.gui, null, this.gui.axln.ovw().getPointToCenter(sFSize), sFSize, this.gui.axcu, new kea[0]);
        BindingCapture bindingCapture = new BindingCapture(this.gui, (nlg)new nly("Bar " + (cell.bank + 1) + ", Cell " + (cell.slot + 1)));
        kdw2.aaz((SFComponent)bindingCapture);
        this.bindingPrompt = kdw2;
        bindingCapture.oux().aaa(true, (ndm)((ndk)() -> LocalChatStyle.defer(() -> {
            this.bindingPrompt = null;
            if (!bindingCapture.nnp() || bindingCapture.nno() == null) {
                System.out.println("Action bars: binding cancelled or timed out");
                return;
            }
            lmn lmn2 = bindingCapture.nno();
            lml lml2 = lll.bdch[cell.bank][cell.slot];
            lmi lmi2 = SFGuiDarkfall.anuk.aac(lmn2);
            Runnable runnable = () -> LocalActionBars.lambda$bind$10(lmi2, (lmi)lml2, lmn2, cell);
            if (lmi2 != null && lmi2 != lml2) {
                ndk[] ndkArray = new ndk[2];
                ndkArray[0] = runnable::run;
                ndkArray[1] = () -> {};
                this.gui.aaa(new String[]{"Replace " + lmi2.qgv().fjh(), "Cancel"}, ndkArray);
            } else {
                runnable.run();
            }
        })));
        this.gui.aaa("Action bar binding", (SFComponent)kdw2);
        kdw2.owt();
        System.out.println("Action bars: waiting for a fresh binding press");
    }

    private static /* synthetic */ void lambda$bind$10(lmi lmi2, lmi lmi3, lmn lmn2, Cell cell) {
        if (lmi2 != null && lmi2 != lmi3) {
            SFGuiDarkfall.anuk.aaa(lmi2, null);
        }
        SFGuiDarkfall.anuk.aaa(lmi3, lmn2);
        cell.poll();
        System.out.println("Action bars: binding set for bar " + (cell.bank + 1) + ", cell " + (cell.slot + 1));
    }

    private static final class Bar
    extends hus {
        private final LocalActionBars owner;
        private final LocalActionBarLayout.Row row;
        private final ArrayList<Cell> cells = new ArrayList();
        private final ArrayList<SFComponent> tools = new ArrayList();
        private int lastX;
        private int lastY;

        Bar(LocalActionBars localActionBars, LocalActionBarLayout.Row row) {
            super(localActionBars.gui, "RoaActionBar" + row.bank, SFPoint.ZERO, new SFSize(480, 80), localActionBars.gui.anpi, new kea[0]);
            Cell cell;
            LocalActionBarLayout.Box box;
            this.owner = localActionBars;
            this.row = row;
            this.aaz((SFComponent)new FocusSurface(localActionBars.gui));
            LocalActionBarLayout.Box[] boxArray = LocalActionBarLayout.boxes((LocalActionBarLayout.Row)row);
            int n = 150;
            int n2 = 0;
            for (int i = 0; i < boxArray.length; ++i) {
                box = boxArray[i];
                cell = new Cell(localActionBars, row.bank, i, box.size());
                cell.ahl(box.x(), box.y());
                this.cells.add(cell);
                this.aal((SFComponent)cell);
                n = Math.max(n, box.x() + box.size() + 4);
                n2 = Math.max(n2, box.y() + box.size() + 4);
            }
            this.ahm(n, n2);
            Text text = new Text(localActionBars.gui, new SFPoint(10, 1), new SFSize(70, 20), LocalActionBars.style(10, true, new SFColorRGBA(0.9f, 0.9f, 0.85f, 1.0f), SFComponentText.ALIGNMENT_X.LEFT), "BAR " + (row.bank + 1));
            this.aal((SFComponent)text);
            this.tools.add((SFComponent)text);
            box = new Button(localActionBars.gui, "H/V", "Rotate bar", n - 73, 1, 32, 20, () -> {
                row.horizontal = row.columns == 1;
                row.columns = row.horizontal ? 10 : 1;
                localActionBars.changed(true);
            });
            this.aal((SFComponent)box);
            this.tools.add((SFComponent)box);
            cell = new Button(localActionBars.gui, "...", "Action bar settings", n - 38, 1, 28, 20, () -> localActionBars.settings(row.bank, 0));
            this.aal((SFComponent)cell);
            this.tools.add((SFComponent)cell);
        }

        public void cnd() {
            super.cnd();
            this.axtl.adf(CLEAR);
        }

        void editing(boolean bl) {
            for (SFComponent sFComponent : this.tools) {
                sFComponent.bew(!bl);
            }
        }

        void moved() {
            if (this.lastX == this.ovn() && this.lastY == this.ovo()) {
                return;
            }
            this.lastX = this.ovn();
            this.lastY = this.ovo();
            this.row.x = this.lastX;
            this.row.y = this.lastY;
            this.owner.changed(false);
        }

        public SFCursor mpq() {
            return this.owner.model.locked ? this.axfv.axla : super.mpq();
        }

        public boolean agi(int n, int n2) {
            return n2 >= 24 ? super.agi(n, n2) : !this.owner.model.locked && this.owner.gui.mgd() && super.agi(n, n2);
        }

        public void lyr() {
            if (this.ovk().Y < 24) {
                this.owner.settings(this.row.bank, 0);
            } else {
                super.lyr();
            }
        }
    }

    private static final class Cell
    extends ihr {
        private final LocalActionBars owner;
        private final int bank;
        private final int slot;
        private final int pixels;
        private final BitmapLabel keys;
        private final BitmapLabel clock;
        private final Passive sweep;
        private final ArrayList<kvo> plates = new ArrayList();
        private final Passive emptyRim;
        private Boolean wasEmpty;
        private final nkh[] sweepFrames;
        private int sweepIndex = -1;
        private double cooldownStart;
        private double cooldownEnd;
        private LocalHudDrag drag;
        private String keyValue = "";
        private String clockValue = "";
        private lmn previousBinding;
        private boolean showBinding;

        Cell(LocalActionBars localActionBars, int n, int n2, int n3) {
            super(localActionBars.gui, null, SFPoint.ZERO, 1, 1, true, new SFSize(0, 0), new SFSize(n3, n3), false, false);
            this.owner = localActionBars;
            this.bank = n;
            this.slot = n2;
            this.pixels = n3;
            for (Object e : this.oxp()) {
                if (!(e instanceof kvo)) continue;
                kvo kvo2 = (kvo)e;
                this.plates.add(kvo2);
            }
            this.emptyRim = new Passive(localActionBars.gui, new SFSize(n3, n3), new nkh(128, 128, "gui/roa_hud/slot_rim.dds", true, true));
            this.emptyRim.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.18f));
            this.aal((SFComponent)this.emptyRim);
            this.sweepFrames = LocalActionBars.sweepTextures(n3 - 6);
            this.sweep = new Passive(localActionBars.gui, new SFSize(n3 - 6, n3 - 6), this.sweepFrames[0]);
            this.sweep.ahl(3, 3);
            this.sweep.bew(true);
            this.aal((SFComponent)this.sweep);
            this.keys = new BitmapLabel(localActionBars.gui, n3, true);
            this.keys.bew(true);
            this.aal((SFComponent)this.keys);
            this.clock = new BitmapLabel(localActionBars.gui, n3, false);
            this.clock.bew(true);
            this.aal((SFComponent)this.clock);
        }

        public void mzy() {
        }

        protected void nad() {
            if (this.aqhv != null) {
                this.aqhv.bew(true);
            }
        }

        protected void ycs() {
            if (this.ctjb != null) {
                this.ctjb.bew(true);
            }
        }

        protected SFGuiItemClass afx(int n, int n2) {
            return this.naa().aogg.agj(this.slot, this.bank);
        }

        protected hrv afv(int n, int n2) {
            return this.naa().aogg.afv(this.slot, this.bank);
        }

        protected HotbarEntry aqz(int n, int n2) {
            HotbarEntry hotbarEntry;
            jjn jjn2 = this.naa().aogg.afw(this.slot, this.bank);
            return jjn2 instanceof HotbarEntry ? (hotbarEntry = (HotbarEntry)jjn2) : null;
        }

        protected void aaa(int n, int n2, hrv hrv2) {
            this.naa().aogg.aab(this.slot, this.bank, hrv2);
        }

        protected void aae(int n, int n2, int n3, int n4) {
            this.naa().aogg.aah(this.slot, this.bank, n3, n4);
            this.nab();
        }

        protected hjp aaa(SFGuiItemClass sFGuiItemClass, int n, int n2) {
            return sFGuiItemClass == null ? null : new Entry(this.owner.gui, this.pixels, this.slot, this.bank);
        }

        public void cnd() {
            super.cnd();
            this.poll();
        }

        protected void nac() {
            super.nac();
            if (this.plates != null) {
                this.wasEmpty = null;
                this.emptyStyle();
            }
            if (this.sweep != null) {
                this.sweep.ovx();
            }
            if (this.keys != null) {
                this.keys.ovx();
            }
            if (this.clock != null) {
                this.clock.ovx();
            }
        }

        private void emptyStyle() {
            boolean bl;
            if (this.owner == null || this.emptyRim == null) {
                return;
            }
            boolean bl2 = bl = this.naa().aogg.afv(this.slot, this.bank) == null && this.naa().aogg.agj(this.slot, this.bank) == null;
            if (this.wasEmpty != null && this.wasEmpty == bl) {
                return;
            }
            this.wasEmpty = bl;
            for (kvo kvo2 : this.plates) {
                kvo2.bew(bl || kvo2 == this.aqhv);
            }
            this.emptyRim.bew(!bl);
        }

        public void lyq() {
            kay kay2;
            if (this.naa().aogg.afv(this.slot, this.bank) == null && this.naa().aogg.agj(this.slot, this.bank) == null && (kay2 = this.ovj()) instanceof Bar) {
                Bar bar = (Bar)kay2;
                if (this.drag == null) {
                    this.drag = new LocalHudDrag((SFComponent)this, (SFComponent)bar);
                }
                if (this.drag.begin()) {
                    return;
                }
            }
            super.lyq();
        }

        public void lxy() {
            if (this.drag != null) {
                this.drag.move();
            }
            super.lxy();
        }

        public void lxz() {
            if (this.drag != null) {
                this.drag.end();
            }
            super.lxz();
        }

        public void mgl() {
            if (this.drag != null) {
                this.drag.end();
            }
            super.mgl();
        }

        public void cne() {
            if (this.drag != null) {
                this.drag.end();
            }
            super.cne();
        }

        public void lyr() {
            this.owner.cellMenu(this);
        }

        public void lzu() {
            hrv hrv2 = this.naa().aogg.afv(this.slot, this.bank);
            SFGuiItemClass sFGuiItemClass = this.naa().aogg.agj(this.slot, this.bank);
            ArrayList<kdu> arrayList = new ArrayList<kdu>();
            if (sFGuiItemClass != null) {
                this.owner.gui.aaa(hrv2, sFGuiItemClass, arrayList);
            }
            arrayList.add(new kdu(this.owner.gui.axba, "Bar " + (this.bank + 1) + " / Cell " + (this.slot + 1) + (String)(this.keyValue.isEmpty() ? "" : " / " + this.keyValue)));
            this.owner.gui.aaa(sFGuiItemClass == null ? null : sFGuiItemClass.fja(), arrayList);
        }

        void poll() {
            Object object;
            String string;
            this.emptyStyle();
            lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdch[this.bank][this.slot]);
            if (lmn2 == null && this.naa().aogg.avcm.sti() == this.bank) {
                lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdcg[this.slot]);
            }
            if (lmn2 != this.previousBinding || this.showBinding != this.owner.model.bindings) {
                this.previousBinding = lmn2;
                this.showBinding = this.owner.model.bindings;
                String string2 = string = this.showBinding ? LocalActionBarLayout.keyLabel((String)jjo.aaa((lmn)lmn2)) : "";
                if (!string.equals(this.keyValue)) {
                    this.keyValue = string;
                    this.keys.value(string);
                }
            }
            string = this.naa().aogg.afv(this.slot, this.bank);
            double d = 0.0;
            this.cooldownStart = 0.0;
            this.cooldownEnd = 0.0;
            if (string instanceof hsf) {
                object = (hsf)string;
                this.cooldownStart = object.mks();
                this.cooldownEnd = object.mkt();
                d = this.cooldownEnd - this.owner.gui.mfz().bcal.ryj();
            }
            String string3 = object = this.owner.model.timers ? LocalActionBarLayout.countdown((double)d) : "";
            if (!((String)object).equals(this.clockValue)) {
                this.clockValue = object;
                this.clock.value((String)object);
            }
        }

        void animate(double d) {
            int n = LocalActionBarLayout.sweepFrame((double)this.cooldownStart, (double)this.cooldownEnd, (double)d);
            if (n == this.sweepIndex) {
                return;
            }
            this.sweepIndex = n;
            this.sweep.bew(n < 0);
            if (n >= 0) {
                this.sweep.aag(this.sweepFrames[n]);
            } else {
                SFComponent sFComponent = this.aqx(1, 1);
                if (sFComponent instanceof Entry) {
                    Entry entry = (Entry)sFComponent;
                    entry.lyv();
                }
            }
        }
    }
}

