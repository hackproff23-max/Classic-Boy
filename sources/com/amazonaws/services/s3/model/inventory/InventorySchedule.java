package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class InventorySchedule implements Serializable {
    public String frequency;

    public String getFrequency() {
        return this.frequency;
    }

    public void setFrequency(InventoryFrequency inventoryFrequency) {
        setFrequency(inventoryFrequency == null ? null : inventoryFrequency.toString());
    }

    public void setFrequency(String str) {
        this.frequency = str;
    }

    public InventorySchedule withFrequency(InventoryFrequency inventoryFrequency) {
        setFrequency(inventoryFrequency);
        return this;
    }

    public InventorySchedule withFrequency(String str) {
        setFrequency(str);
        return this;
    }
}
