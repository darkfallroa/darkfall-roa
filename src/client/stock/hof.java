// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$PositionChoice;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$WeaponBarColumnChoice;
import spenefett.gui.darkfall.managers.HotbarEntry$CyclingMethod;

public class hof
extends npb {
    public static final nqn amek = new nqn(HotbarEntry$CyclingMethod.class);
    public static final nqn amel = new nqn(SFDocumentHotbarEntryOptions$PositionChoice.class);
    public static final nqn amem = new nqn(SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.class);
    public static final nrd amen = new nrd(-1, 30, 1);
    public static final hof ameo = new hof();

    public hof() {
        super(SFDocumentHotbarEntryOptions.class, Arrays.asList(new npc(amek, "MEMBER_CYCLING_MODE", new nqm(amek, SFDocumentHotbarEntryOptions.amdw)), new npc(npx.bvgg, "MEMBER_AUTO_CAST", new npw(false)), new npc(npx.bvgg, "MEMBER_TRIGGER_RELEASE", new npw(false)), new npc(npx.bvgg, "MEMBER_CHARGE_PRESS", new npw(false)), new npc(amen, "MEMBER_INDEX_SELECTOR", new nrc(-1)), new npc(amel, "MEMBER_COLUMN_SELECTOR", new nqm(amel, SFDocumentHotbarEntryOptions.ameh)), new npc(npx.bvgg, "MEMBER_AUTO_PARRY", new npw(false)), new npc(npx.bvgg, "MEMBER_MOUNT_LEAN_LEFT", new npw(false)), new npc(npx.bvgg, "MEMBER_MOUNT_LEAN_RIGHT", new npw(false)), new npc(npx.bvgg, "MEMBER_MOUNT_LEAN_AUTO_ATTACK", new npw(false)), new npc(npx.bvgg, "MEMBER_TRIGGER_WEAPON_BAR_ENTRY", new npw(false)), new npc(npx.bvgg, "MEMBER_FORCE_TRIGGER_WEAPON_BAR_ENTRY", new npw(false)), new npc(amem, "MEMBER_WEAPON_BAR_COLUMN_SELECTOR", new nqm(amem, SFDocumentHotbarEntryOptions.amei)), new npc(amel, "MEMBER_WEAPON_BAR_ROW_SELECTOR", new nqm(amel, SFDocumentHotbarEntryOptions.amej))));
    }
}

