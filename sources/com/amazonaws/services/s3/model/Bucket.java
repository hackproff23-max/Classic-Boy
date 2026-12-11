package com.amazonaws.services.s3.model;

import d.a.a.a.a;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class Bucket implements Serializable {
    public static final long serialVersionUID = -8646831898339939580L;
    public Date creationDate;
    public String name;
    public Owner owner;

    public Bucket() {
        this.name = null;
        this.owner = null;
        this.creationDate = null;
    }

    public Bucket(String str) {
        this.name = null;
        this.owner = null;
        this.creationDate = null;
        this.name = str;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public String getName() {
        return this.name;
    }

    public Owner getOwner() {
        return this.owner;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public String toString() {
        StringBuilder sbA = a.a("S3Bucket [name=");
        sbA.append(getName());
        sbA.append(", creationDate=");
        sbA.append(getCreationDate());
        sbA.append(", owner=");
        sbA.append(getOwner());
        sbA.append("]");
        return sbA.toString();
    }
}
