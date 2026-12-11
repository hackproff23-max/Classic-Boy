package com.amazonaws.services.s3.model.inventory;

/* JADX INFO: loaded from: classes.dex */
public enum InventoryFrequency {
    Daily("Daily"),
    Weekly("Weekly");

    public final String frequency;

    InventoryFrequency(String str) {
        this.frequency = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.frequency;
    }
}
