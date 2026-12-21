package dfhost.pets;





public final class PetMotion {
    public static final class Position {
        public final float x, y, z;
        public Position(float x, float y, float z) {
            finite(x); finite(y); finite(z); this.x = x; this.y = y; this.z = z;
        }
        public float distance(Position other) {
            double x = (double)this.x - other.x, y = (double)this.y - other.y, z = (double)this.z - other.z;
            return (float)Math.sqrt(x*x + y*y + z*z);
        }
    }
    public enum Action { STOP, WALK, RUN, SPRINT, CATCH_UP, REMOVE }
    public static final class GroundStep {
        public final Action action;
        public final Position destination;
        public final boolean fallRescue;
        private GroundStep(Action action, Position destination, boolean fallRescue) {
            this.action = action; this.destination = destination; this.fallRescue = fallRescue;
        }
    }
    public static Position heel(Position owner, float yaw) {
        finite(yaw);
        return new Position(owner.x + (float)Math.sin(yaw)*2, owner.y, owner.z + (float)Math.cos(yaw)*2);
    }
    public static final class Ground {
        private double previous = -1, progressAt = -1, caughtAt = -1, fallAt = -1;
        private float bestDistance = Float.MAX_VALUE;
        private boolean stopped, removed;
        private int falls;
        public GroundStep step(Position owner, float ownerYaw, Position pet, double now) {
            time(now, previous); previous = now; finite(ownerYaw);
            if (removed) return new GroundStep(Action.REMOVE, null, false);
            float distance = pet.distance(owner);
            if (progressAt < 0 || distance < bestDistance - .5f || distance <= 2.5f) {
                bestDistance = distance; progressAt = now;
            }
            boolean falling = false;
            if (owner.y - pet.y > 10 && (fallAt < 0 || now - fallAt >= 2)) {
                fallAt = now;
                if (++falls > 3) { removed = true; return new GroundStep(Action.REMOVE, null, false); }
                falling = true;
            }
            if (falling || distance > 40 || now - progressAt > 6 && distance > 5) {
                if (caughtAt < 0 || now - caughtAt >= (falling ? 10 : 2)) {
                    caughtAt = now; progressAt = now; bestDistance = Float.MAX_VALUE; stopped = true;
                    return new GroundStep(Action.CATCH_UP, heel(owner, ownerYaw), falling);
                }
            }
            if (stopped) {
                if (distance <= 4) return new GroundStep(Action.STOP, null, false);
                stopped = false;
            } else if (distance <= 2.5f) {
                stopped = true; return new GroundStep(Action.STOP, null, false);
            }
            return new GroundStep(distance > 10.5f ? Action.SPRINT : distance > 7 ? Action.RUN : Action.WALK, owner, false);
        }
    }
    public static final class Pose {
        public final Position position;
        public final float yaw;
        public final boolean caughtUp;
        private Pose(Position position, float yaw, boolean caughtUp) {
            this.position = position; this.yaw = yaw; this.caughtUp = caughtUp;
        }
    }

    public static final class Hover {
        private final float height, yawOffset;
        private Position position, previousOwner, turnAnchor;
        private float directionX, directionZ, anchorYaw, desiredAnchorYaw, facing, lastHeading;
        private boolean moving, hasDirection, hasFacing;
        private double previousTime = -1;
        private int previousFrame;
        private Pose last;
        public Hover(float height, float yawOffset) {
            finite(height); finite(yawOffset);
            if (height < 0 || height > 100) throw new IllegalArgumentException("Invalid native hover height");
            this.height = height; this.yawOffset = yawOffset;
        }
        public Pose step(Position owner, float ownerYaw, Position initialPet, double now, int frame) {
            time(now, previousTime); finite(ownerYaw);
            if (last != null && frame == previousFrame) return last;
            double dt = previousTime < 0 ? 0 : now - previousTime;
            previousTime = now; previousFrame = frame;
            if (previousOwner != null) {
                float dx = owner.x - previousOwner.x, dz = owner.z - previousOwner.z;
                float distance = (float)Math.sqrt(dx*dx + dz*dz);
                double speed = distance / (dt > 0 ? dt : .02);
                if (moving) { if (speed < .15) moving = false; }
                else if (speed > .4) moving = true;
                if (speed > .05 && distance > 0) {
                    float x = dx / distance, z = dz / distance;
                    if (!hasDirection) { directionX = x; directionZ = z; hasDirection = true; }
                    else { directionX += (x-directionX)*.15f; directionZ += (z-directionZ)*.15f; }
                }
            }
            previousOwner = owner;
            if (turnAnchor == null) {
                anchorYaw = desiredAnchorYaw = ownerYaw; turnAnchor = owner;
            } else {
                float dx = owner.x-turnAnchor.x, dz = owner.z-turnAnchor.z;
                if (Math.sqrt(dx*dx + dz*dz) >= .75 && hasDirection) {
                    float heading = heading(directionX, directionZ);
                    if (Math.abs(wrap(heading-desiredAnchorYaw)) > Math.PI/3) desiredAnchorYaw = heading;
                    turnAnchor = owner;
                }
                anchorYaw = turn(anchorYaw, desiredAnchorYaw, Math.PI/2*dt);
            }
            Position destination = new Position(owner.x + (float)Math.sin(anchorYaw+.35f)*5,
                    owner.y+height, owner.z + (float)Math.cos(anchorYaw+.35f)*5);
            if (position == null) position = initialPet == null ? destination : initialPet;
            float distance = position.distance(destination);
            boolean caught = distance > 40;
            if (caught) position = destination;
            else if (distance > 1.e-4f) {
                float travel = (float)((distance > 10.5f ? 14 : 6)*dt);
                if (travel > 0) {
                    if (distance <= travel) position = destination;
                    else {
                        float ratio = travel/distance;
                        position = new Position(position.x+(destination.x-position.x)*ratio,
                                position.y+(destination.y-position.y)*ratio, position.z+(destination.z-position.z)*ratio);
                    }
                }
            }
            if (moving && hasDirection) lastHeading = heading(directionX, directionZ);
            else {
                float dx = owner.x-position.x, dz = owner.z-position.z;
                if (Math.sqrt(dx*dx+dz*dz) > .05) lastHeading = heading(dx, dz);
                else if (!hasFacing) lastHeading = ownerYaw;
            }
            facing = hasFacing ? turn(facing, lastHeading+yawOffset, Math.PI*dt) : wrap(lastHeading+yawOffset);
            hasFacing = true; last = new Pose(position, facing, caught); return last;
        }
    }
    public static float wrap(double angle) {
        double result = angle % (Math.PI*2);
        if (result > Math.PI) result -= Math.PI*2;
        else if (result < -Math.PI) result += Math.PI*2;
        return (float)result;
    }
    private static float heading(float dx, float dz) { return (float)Math.atan2(-dx, -dz); }
    private static float turn(float from, float to, double maximum) {
        double difference = wrap(to-from);
        return wrap(from + Math.max(-maximum, Math.min(maximum, difference)));
    }
    private static void finite(float value) {
        if (Float.isNaN(value) || Float.isInfinite(value)) throw new IllegalArgumentException("Invalid pet coordinate/angle");
    }
    private static void time(double now, double previous) {
        if (Double.isNaN(now) || Double.isInfinite(now) || now < 0 || now < previous)
            throw new IllegalArgumentException("Pet motion requires a monotonic finite game clock");
    }
    private PetMotion() { }
}
