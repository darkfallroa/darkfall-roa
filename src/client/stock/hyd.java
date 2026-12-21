// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.datatransfer.StringSelection;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragSource;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefBrowser_N;
import org.cef.browser.CefFrame;
import org.cef.browser.CefRequestContext;
import org.cef.callback.CefDragData;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.jni.SFJNStub;
import sun.nio.ch.DirectBuffer;

public class hyd
extends CefBrowser_N
implements CefRenderHandler {
    protected boolean apbr = false;
    protected long apbs = 0L;
    protected Rectangle apbt = new Rectangle(0, 0, 1200, 1200);
    protected Point apbu = new Point(0, 0);
    protected double apbv = 1.0;
    protected int apbw = 32;
    protected int apbx = 8;
    protected boolean apby = false;
    protected Rectangle apbz = new Rectangle(0, 0, 0, 0);
    protected Rectangle apca = new Rectangle(0, 0, 0, 0);
    protected int apcb = 0;
    protected int apcc = 0;
    protected long apcd;
    protected String apce = null;
    protected hyf apcf;
    protected int apcg = 0;

    public hyd(CefClient cefClient, String string, boolean bl, CefRequestContext cefRequestContext, hyd hyd2, Point point, long l) {
        super(cefClient, string, cefRequestContext, hyd2, point);
        this.apcd = l;
        this.apcf = new hyf(this);
    }

    @Override
    protected CefBrowser_N createDevToolsBrowser(CefClient cefClient, String string, CefRequestContext cefRequestContext, CefBrowser_N cefBrowser_N, Point point) {
        return null;
    }

    @Override
    public void createImmediately() {
        this.apbr = true;
        this.bbm(false);
    }

    @Override
    public Component getUIComponent() {
        return this.apcf;
    }

    public CompletableFuture createScreenshot(boolean bl) {
        return null;
    }

    public void bbm(boolean bl) {
        long l = 0L;
        if (bl) {
            l = this.mri();
        }
        if (this.getNativeRef("CefBrowser") == 0L) {
            if (this.getParentBrowser() == null) {
                this.createBrowser(this.getClient(), l, this.getUrl(), true, false, null, this.getRequestContext());
            }
        } else if (bl && this.apbr) {
            this.mrj();
            this.setFocus(true);
            this.apbr = false;
        }
    }

    private synchronized long mri() {
        if (this.apbs == 0L) {
            // empty if block
        }
        return this.apbs;
    }

    protected void mrj() {
        this.getClient().onAfterParentChanged(this);
    }

    @Override
    public Rectangle getViewRect(CefBrowser cefBrowser) {
        return this.apbt;
    }

    public void aab(SFRectangle sFRectangle) {
        this.apbt.x = sFRectangle.X;
        this.apbt.y = sFRectangle.Y;
        this.apbt.width = sFRectangle.W;
        this.apbt.height = sFRectangle.H;
        this.mrl();
    }

    @Override
    public boolean getScreenInfo(CefBrowser cefBrowser, CefScreenInfo cefScreenInfo) {
        cefScreenInfo.Set(this.apbv, this.apbw, this.apbx, false, this.apbt.getBounds(), this.apbt.getBounds());
        return true;
    }

    @Override
    public Point getScreenPoint(CefBrowser cefBrowser, Point point) {
        Point point2 = new Point(this.apbu);
        point2.translate(point.x, point.y);
        return point2;
    }

    @Override
    public void onPopupShow(CefBrowser cefBrowser, boolean bl) {
        if (!bl) {
            this.mrk();
            this.invalidate();
        }
    }

    protected void mrk() {
        this.apbz.setBounds(0, 0, 0, 0);
        this.apca.setBounds(0, 0, 0, 0);
    }

    @Override
    public void onPopupSize(CefBrowser cefBrowser, Rectangle rectangle) {
        if (rectangle.width <= 0 || rectangle.height <= 0) {
            return;
        }
        this.apca = rectangle;
        this.apbz = this.aaa(this.apca);
    }

    protected Rectangle aaa(Rectangle rectangle) {
        Rectangle rectangle2 = rectangle;
        if (rectangle2.x < 0) {
            rectangle2.x = 0;
        }
        if (rectangle2.y < 0) {
            rectangle2.y = 0;
        }
        if (rectangle2.x + rectangle2.width > this.apcb) {
            rectangle2.x = this.apcb - rectangle2.width;
        }
        if (rectangle2.y + rectangle2.height > this.apcc) {
            rectangle2.y = this.apcc - rectangle2.height;
        }
        if (rectangle2.x < 0) {
            rectangle2.x = 0;
        }
        if (rectangle2.y < 0) {
            rectangle2.y = 0;
        }
        return rectangle2;
    }

    @Override
    public void onPaint(CefBrowser cefBrowser, boolean bl, Rectangle[] rectangleArray, ByteBuffer byteBuffer, int n, int n2) {
        System.out.println(((DirectBuffer)((Object)byteBuffer)).address());
        Arrays.stream(rectangleArray).forEach(rectangle -> System.out.println(rectangle.toString()));
        if (bl) {
            return;
        }
        for (int i = 0; i < rectangleArray.length; ++i) {
            Rectangle rectangle2 = rectangleArray[i];
            SFJNStub.onPaintBrowser(this.apcd, rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height, ((DirectBuffer)((Object)byteBuffer)).address(), n, n2);
        }
    }

    @Override
    public boolean onCursorChange(CefBrowser cefBrowser, int n) {
        if (n != 0 && n != 12 && n != 2) {
            nhv.brk("Cursortype " + n);
        }
        this.apcg = n;
        return true;
    }

    public int getCursorType() {
        return this.apcg;
    }

    @Override
    public boolean startDragging(CefBrowser cefBrowser, CefDragData cefDragData, int n, int n2, int n3) {
        int n4 = (n & 0x10) == 0 ? 1 : 2;
        MouseEvent mouseEvent = new MouseEvent(this.apcf, 506, 0L, 0, n2, n3, 0, false);
        DragGestureEvent dragGestureEvent = new DragGestureEvent(new hyg(this.apcf, n4, mouseEvent), n4, new Point(n2, n3), new ArrayList<MouseEvent>(Arrays.asList(mouseEvent)));
        DragSource.getDefaultDragSource().startDrag(dragGestureEvent, null, new StringSelection(cefDragData.getFragmentText()), new hye(this, n));
        return true;
    }

    @Override
    public void updateDragCursor(CefBrowser cefBrowser, int n) {
    }

    @Override
    public synchronized boolean doClose() {
        return true;
    }

    @Override
    public CefRenderHandler getRenderHandler() {
        return this;
    }

    public boolean aaa(CefFrame cefFrame, String string, String string2) {
        return false;
    }

    public void mrl() {
        this.wasResized(this.apbt.width, this.apbt.height);
    }

    public void mrm() {
    }

    @Override
    public void onBeforeClose() {
    }

    public void azo(String string) {
        this.apce = string;
        nhv.brk("Browser statusmessage " + string);
    }

    public void aaa(char c) {
        long l = new Date().getTime();
        this.sendKeyEvent(new KeyEvent(this.apcf, 400, l, 0, 0, c, 0));
    }

    public void cxz(int n) {
        long l = new Date().getTime();
        char c = '\uffff';
        if (n >= 48 && n <= 57 || n >= 65 && n <= 90) {
            c = (char)n;
        }
        this.sendKeyEvent(this.aaa(new KeyEvent(this.apcf, 401, l, 0, n, c, 1)));
    }

    protected KeyEvent aaa(KeyEvent keyEvent) {
        int n = 0;
        int n2 = keyEvent.getKeyCode();
        switch (n2) {
            case 10: {
                n = 24;
                break;
            }
            case 127: {
                n = 83;
                break;
            }
            case 38: {
                n = 72;
                break;
            }
            case 40: {
                n = 80;
                break;
            }
            case 37: {
                n = 75;
                break;
            }
            case 39: {
                n = 77;
                break;
            }
            case 9: {
                n = 15;
                break;
            }
            case 36: {
                n = 71;
                break;
            }
            case 35: {
                n = 79;
                break;
            }
            case 155: {
                n = 82;
                break;
            }
            case 34: {
                n = 81;
                break;
            }
            case 33: {
                n = 73;
                break;
            }
            case 8: {
                n = 14;
            }
        }
        char c = keyEvent.getKeyChar();
        if (n != 0) {
            try {
                Field field = keyEvent.getClass().getDeclaredField("rawCode");
                field.setAccessible(true);
                field.setLong(keyEvent, n2);
                field = keyEvent.getClass().getDeclaredField("extendedKeyCode");
                field.setAccessible(true);
                field.setLong(keyEvent, n2);
                field = keyEvent.getClass().getDeclaredField("primaryLevelUnicode");
                field.setAccessible(true);
                field.setLong(keyEvent, c);
                field = keyEvent.getClass().getDeclaredField("scancode");
                field.setAccessible(true);
                field.setLong(keyEvent, n);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return keyEvent;
    }

    public void cya(int n) {
        long l = new Date().getTime();
        char c = '\uffff';
        if (n >= 48 && n <= 57 || n >= 65 && n <= 90) {
            c = (char)n;
        }
        this.sendKeyEvent(this.aaa(new KeyEvent(this.apcf, 402, l, 0, n, c, 1)));
    }

    public void aaf(SFPoint sFPoint) {
        long l = new Date().getTime();
        this.sendMouseEvent(new MouseEvent(this.apcf, 503, l, 0, sFPoint.X, sFPoint.Y, 0, false, 0));
    }

    public void aaa(SFPoint sFPoint, int n) {
        long l = new Date().getTime();
        int n2 = n > 0 ? 1 : -1;
        this.sendMouseWheelEvent(new MouseWheelEvent(this.apcf, 507, l, 0, sFPoint.X, sFPoint.Y, 0, 0, 0, false, 0, 20, n2, n2));
    }

    public void aad(SFPoint sFPoint) {
        long l = new Date().getTime();
        this.sendMouseEvent(new MouseEvent(this.apcf, 501, l, 0, sFPoint.X, sFPoint.Y, 0, 0, 1, false, 1));
    }

    public void aae(SFPoint sFPoint) {
        long l = new Date().getTime();
        this.sendMouseEvent(new MouseEvent(this.apcf, 502, l, 0, sFPoint.X, sFPoint.Y, 0, 0, 1, false, 1));
    }

    public SFGUID ehf() {
        return new SFGUID(this.apcd);
    }

    public void aaa(lni lni2) {
        if (this.getFocusedFrame() == null) {
            this.setFocus(true);
        }
        if (lni2.bdtm == 512) {
            this.aaf(new SFPoint(lni2.bdtp, lni2.bdtq));
            return;
        }
        if (lni2.bdtm == 513) {
            this.aad(new SFPoint(lni2.bdtp, lni2.bdtq));
            return;
        }
        if (lni2.bdtm == 514) {
            this.aae(new SFPoint(lni2.bdtp, lni2.bdtq));
            return;
        }
        if (lni2.bdtm == 522) {
            this.aaa(new SFPoint(lni2.bdto & 0xFFFF, lni2.bdto >> 16), (lni2.bdtn >> 16) / 120);
            return;
        }
        if (lni2.bdtm == 256) {
            this.cxz(lni2.bdtn);
            return;
        }
        if (lni2.bdtm == 257) {
            this.cya(lni2.bdtn);
            return;
        }
    }

    static /* synthetic */ void aaa(hyd hyd2, Point point, int n) {
        hyd2.dragSourceEndedAt(point, n);
    }

    static /* synthetic */ void aaa(hyd hyd2) {
        hyd2.dragSourceSystemDragEnded();
    }
}

