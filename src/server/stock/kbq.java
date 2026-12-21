// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.input.util.SFInputEvent;
import spenefett.hid.util.SFMainWindowState;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.jni.SFJNStub;

public class kbq {
    public static boolean bO(int n2, int n3) {
        SFRectangle sFRectangle = kbq.getClientRect();
        return sFRectangle.contains(n2, n3);
    }

    public static SFInputEvent[] readMessageInputEvents() {
        return SFJNStub.readMessageInputEvents();
    }

    public static SFMainWindowState bWv() {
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

    public static void L(SFPoint sFPoint) {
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

    public static void setCursorVisible(boolean bl2) {
        SFJNStub.setCursorVisible(bl2);
    }

    public static int getCursorType() {
        return SFJNStub.getCursorType();
    }

    public static void setCursorType(int n2) {
        SFJNStub.setCursorType(n2);
    }
}

