// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.BasicMarqueeHandler;
import com.jgraph.graph.CellView;
import com.jgraph.graph.GraphConstants;
import com.jgraph.graph.Port;
import com.jgraph.graph.PortView;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.util.Map;
import javax.swing.SwingUtilities;

public class oim
extends BasicMarqueeHandler {
    protected Point bxgk;
    protected Point bxgl;
    protected PortView bxgm;
    protected PortView bxgn;
    final /* synthetic */ oik bxgo;

    public oim(oik oik2) {
        this.bxgo = oik2;
    }

    public boolean isForceMarqueeEvent(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            return true;
        }
        this.bxgm = this.aag(mouseEvent.getPoint());
        if (this.bxgm != null && this.bxgo.isPortsVisible()) {
            return true;
        }
        return super.isForceMarqueeEvent(mouseEvent);
    }

    public void mousePressed(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            Point point = this.bxgo.fromScreen(mouseEvent.getPoint());
            Object object = this.bxgo.getFirstCellForLocation(point.x, point.y);
        } else if (this.bxgm != null && !mouseEvent.isConsumed() && this.bxgo.isPortsVisible()) {
            this.bxgk = this.bxgo.toScreen(this.bxgm.getLocation(null));
            this.bxgn = this.bxgm;
            mouseEvent.consume();
        } else {
            super.mousePressed(mouseEvent);
        }
    }

    public void mouseDragged(MouseEvent mouseEvent) {
        if (this.bxgk != null && !mouseEvent.isConsumed()) {
            Graphics graphics = this.bxgo.getGraphics();
            this.aaa(Color.black, this.bxgo.getBackground(), graphics);
            this.bxgm = this.aah(mouseEvent.getPoint());
            this.bxgl = this.bxgm != null ? this.bxgo.toScreen(this.bxgm.getLocation(null)) : this.bxgo.snap(mouseEvent.getPoint());
            this.aaa(this.bxgo.getBackground(), Color.black, graphics);
            mouseEvent.consume();
        }
        super.mouseDragged(mouseEvent);
    }

    public PortView aag(Point point) {
        Point point2 = this.bxgo.fromScreen(new Point(point));
        return this.bxgo.getPortViewAt(point2.x, point2.y);
    }

    protected PortView aah(Point point) {
        Object object = this.bxgo.getFirstCellForLocation(point.x, point.y);
        nhv.brk("Getting Cell: " + String.valueOf(object));
        int n = this.bxgo.getModel().getChildCount(object);
        for (int i = 0; i < n; ++i) {
            Object object2 = this.bxgo.getModel().getChild(object, i);
            object2 = this.bxgo.getGraphLayoutCache().getMapping(object2, false);
            if (!(object2 instanceof PortView) || object2 == this.bxgn) continue;
            return (PortView)object2;
        }
        nhv.brk("No Portview found for Cell: " + String.valueOf(object));
        return this.aag(point);
    }

    public void mouseReleased(MouseEvent mouseEvent) {
        if (mouseEvent != null && !mouseEvent.isConsumed() && this.bxgm != null && this.bxgn != null && this.bxgn != this.bxgm) {
            nhv.brk("<> MouseReleased: Connecting FirstPort[" + String.valueOf(this.bxgn.getParentView().getCell()) + "] and port[" + String.valueOf(this.bxgm.getParentView().getCell()) + "]");
            nhv.brk("<> MouseReleased: Connecting FirstPort[" + this.bxgn.getClass().getName() + "] and port[" + this.bxgm.getClass().getName() + "]");
            this.bxgo.aaa((Port)this.bxgn.getCell(), (Port)this.bxgm.getCell());
            mouseEvent.consume();
        } else {
            this.bxgo.repaint();
        }
        this.bxgm = null;
        this.bxgn = null;
        this.bxgl = null;
        this.bxgk = null;
        super.mouseReleased(mouseEvent);
    }

    public void mouseMoved(MouseEvent mouseEvent) {
        if (mouseEvent != null && this.aag(mouseEvent.getPoint()) != null && !mouseEvent.isConsumed() && this.bxgo.isPortsVisible()) {
            this.bxgo.setCursor(new Cursor(12));
            mouseEvent.consume();
        }
        super.mouseReleased(mouseEvent);
    }

    protected void aaa(Color color, Color color2, Graphics graphics) {
        graphics.setColor(color);
        graphics.setXORMode(color2);
        this.aac(this.bxgo.getGraphics());
        if (this.bxgn != null && this.bxgk != null && this.bxgl != null) {
            graphics.drawLine(this.bxgk.x, this.bxgk.y, this.bxgl.x, this.bxgl.y);
        }
    }

    protected void aac(Graphics graphics) {
        if (this.bxgm != null) {
            boolean bl = GraphConstants.getOffset((Map)this.bxgm.getAttributes()) != null;
            Rectangle rectangle = bl ? this.bxgm.getBounds() : this.bxgm.getParentView().getBounds();
            rectangle = this.bxgo.toScreen(new Rectangle(rectangle));
            rectangle.setBounds(rectangle.x - 3, rectangle.y - 3, rectangle.width + 6, rectangle.height + 6);
            this.bxgo.getUI().paintCell(graphics, (CellView)this.bxgm, rectangle, true);
        }
    }
}

