package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import d.a.a.a.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class DisableKeyRotationRequest extends AmazonWebServiceRequest implements Serializable {
    public String keyId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DisableKeyRotationRequest)) {
            return false;
        }
        DisableKeyRotationRequest disableKeyRotationRequest = (DisableKeyRotationRequest) obj;
        if ((disableKeyRotationRequest.getKeyId() == null) ^ (getKeyId() == null)) {
            return false;
        }
        return disableKeyRotationRequest.getKeyId() == null || disableKeyRotationRequest.getKeyId().equals(getKeyId());
    }

    public String getKeyId() {
        return this.keyId;
    }

    public int hashCode() {
        return 31 + (getKeyId() == null ? 0 : getKeyId().hashCode());
    }

    public void setKeyId(String str) {
        this.keyId = str;
    }

    public String toString() {
        StringBuilder sbA = a.a("{");
        if (getKeyId() != null) {
            StringBuilder sbA2 = a.a("KeyId: ");
            sbA2.append(getKeyId());
            sbA.append(sbA2.toString());
        }
        sbA.append("}");
        return sbA.toString();
    }

    public DisableKeyRotationRequest withKeyId(String str) {
        this.keyId = str;
        return this;
    }
}
