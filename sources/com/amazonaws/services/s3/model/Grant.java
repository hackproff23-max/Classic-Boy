package com.amazonaws.services.s3.model;

import d.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class Grant {
    public Grantee grantee;
    public Permission permission;

    public Grant(Grantee grantee, Permission permission) {
        this.grantee = null;
        this.permission = null;
        this.grantee = grantee;
        this.permission = permission;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Grant.class != obj.getClass()) {
            return false;
        }
        Grant grant = (Grant) obj;
        Grantee grantee = this.grantee;
        if (grantee == null) {
            if (grant.grantee != null) {
                return false;
            }
        } else if (!grantee.equals(grant.grantee)) {
            return false;
        }
        return this.permission == grant.permission;
    }

    public Grantee getGrantee() {
        return this.grantee;
    }

    public Permission getPermission() {
        return this.permission;
    }

    public int hashCode() {
        Grantee grantee = this.grantee;
        int iHashCode = ((grantee == null ? 0 : grantee.hashCode()) + 31) * 31;
        Permission permission = this.permission;
        return iHashCode + (permission != null ? permission.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = a.a("Grant [grantee=");
        sbA.append(this.grantee);
        sbA.append(", permission=");
        sbA.append(this.permission);
        sbA.append("]");
        return sbA.toString();
    }
}
