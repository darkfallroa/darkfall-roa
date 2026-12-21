package dfhost.services;

import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class MeleeContact {
    private MeleeContact() { }

    public static SFVector3 aim(SFGUID engine, SFGUID owner, SFVector3 origin, float reach) {
        NativeServices s = NativeServices.instance();
        return s == null ? null : aim(s, engine, owner, origin, reach);
    }

    static SFVector3 aim(NativeServices s, SFGUID engine, SFGUID owner, SFVector3 origin, float reach) {
        if (origin == null || !(reach > 0) || !Float.isFinite(reach)
                || !Float.isFinite(origin.x) || !Float.isFinite(origin.y) || !Float.isFinite(origin.z)) return null;
        synchronized (s.sensors) {
            SensorService.Obj target = find(s.sensors, engine);
            if (target == null) target = find(s.sensors, owner);
            DiscService disc = s.requests.disc();
            if (target == null || disc == null) return null;
            DiscService.Body body = disc.body(target);
            if (body == null || body.box != null || body.spheres == null) return null;
            return point(body, target, origin, reach);
        }
    }

    private static SensorService.Obj find(SensorService sensors, SFGUID guid) {
        SensorService.Obj o = sensors.objectByEngineOrOwner(guid);

        if (o == null && guid != null && guid.getNodeID() != NativeServices.OWN_NODE)
            o = sensors.objectByEngineOrOwner(new SFGUID(NativeServices.OWN_NODE,
                    guid.getObjectSpaceGUID(), guid.getObjectGUID()));
        return o;
    }

    static SFVector3 point(DiscService.Body body, SensorService.Obj target, SFVector3 origin, float reach) {
        SFVector3 best = null;
        float nearest = reach;
        for (int i=0; i<body.spheres.length; i+=4) {
            float radius = body.spheres[i+3];
            if (!(radius > 0) || !Float.isFinite(radius)) continue;
            float[] centre = DiscService.rotate(target.qx, target.qy, target.qz, target.qw,
                    body.spheres[i], body.spheres[i+1], body.spheres[i+2]);
            float x=target.x+centre[0], y=target.y+centre[1], z=target.z+centre[2];
            float dx=x-origin.x, dy=y-origin.y, dz=z-origin.z;
            float distance=(float)Math.sqrt(dx*dx+dy*dy+dz*dz)-radius;
            if (Float.isFinite(distance) && distance <= nearest) {
                nearest=distance;
                best=new SFVector3(x,y,z);
            }
        }
        return best;
    }
}
