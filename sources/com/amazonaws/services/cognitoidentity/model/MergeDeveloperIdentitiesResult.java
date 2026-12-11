package com.amazonaws.services.cognitoidentity.model;

import d.a.a.a.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class MergeDeveloperIdentitiesResult implements Serializable {
    public String identityId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MergeDeveloperIdentitiesResult)) {
            return false;
        }
        MergeDeveloperIdentitiesResult mergeDeveloperIdentitiesResult = (MergeDeveloperIdentitiesResult) obj;
        if ((mergeDeveloperIdentitiesResult.getIdentityId() == null) ^ (getIdentityId() == null)) {
            return false;
        }
        return mergeDeveloperIdentitiesResult.getIdentityId() == null || mergeDeveloperIdentitiesResult.getIdentityId().equals(getIdentityId());
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public int hashCode() {
        return 31 + (getIdentityId() == null ? 0 : getIdentityId().hashCode());
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public String toString() {
        StringBuilder sbA = a.a("{");
        if (getIdentityId() != null) {
            StringBuilder sbA2 = a.a("IdentityId: ");
            sbA2.append(getIdentityId());
            sbA.append(sbA2.toString());
        }
        sbA.append("}");
        return sbA.toString();
    }

    public MergeDeveloperIdentitiesResult withIdentityId(String str) {
        this.identityId = str;
        return this;
    }
}
