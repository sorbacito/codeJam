package com.sorbac.adventOfCode.common;

public record Loc3D(long x, long y, long z) {
    public Loc3D move(Loc3D other) {
        return move(other.x, other.y, other.z);
    }

    public Loc3D move(long dx, long dy, long dz) {
        return new Loc3D(x + dx, y + dy, z + dz);
    }

    public long distanceSquared(Loc3D other) {
        long diffX = x - other.x;
        long diffY = y - other.y;
        long diffZ = z - other.z;
        return diffX * diffX + diffY * diffY + diffZ * diffZ;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Loc3D loc3D = (Loc3D) o;
        return x() == loc3D.x() && y() == loc3D.y() && z() == loc3D.z();
    }

    @Override
    public int hashCode() {
        int result = Long.hashCode(x());
        result = 31 * result + Long.hashCode(y());
        result = 31 * result + Long.hashCode(z());
        return result;
    }
}
