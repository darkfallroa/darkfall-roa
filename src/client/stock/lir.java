// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.input.util.SFInputEvent;
import spenefett.hid.util.SFMainWindowState;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.jni.SFJNStub;

public class lir {
    public static boolean aiu(int n, int n2) {
        SFRectangle sFRectangle = lir.getClientRect();
        return sFRectangle.contains(n, n2);
    }

    public static SFInputEvent[] readMessageInputEvents() {
        return SFJNStub.readMessageInputEvents();
    }

    public static SFMainWindowState pzl() {
        return SFMainWindowState.values()[SFJNStub.getWindowState()];
    }

    public static SFRectangle getWindowRect() {
        return SFJNStub.getWindowRect();
    }

    public static SFRectangle getClientRect() {
        return SFJNStub.getClientRect();
    }

    public static SFPoint getCursorPos() {
        return SFJNStub.getCursorPos();
    }

    public static void aco(SFPoint sFPoint) {
        SFJNStub.setCursorPos(sFPoint.X, sFPoint.Y);
    }

    public static String getTitle() {
        return SFJNStub.getTitle();
    }

    public static void setTitle(String string) {
        SFJNStub.setTitle(string);
    }

    public static boolean isCursorVisible() {
        return SFJNStub.isCursorVisible();
    }

    public static boolean isApplicationActive() {
        return SFJNStub.isApplicationActive();
    }

    public static void setCursorVisible(boolean bl) {
        SFJNStub.setCursorVisible(bl);
    }

    public static int getCursorType() {
        return SFJNStub.getCursorType();
    }

    public static void setCursorType(int n) {
        SFJNStub.setCursorType(n);
    }
}

