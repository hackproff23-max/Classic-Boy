package com.amazonaws.services.s3.model.inventory;

/* JADX INFO: loaded from: classes.dex */
public final class InventoryPrefixPredicate extends InventoryFilterPredicate {
    public final String prefix;

    public InventoryPrefixPredicate(String str) {
        this.prefix = str;
    }

    @Override // com.amazonaws.services.s3.model.inventory.InventoryFilterPredicate
    public void accept(InventoryPredicateVisitor inventoryPredicateVisitor) {
        inventoryPredicateVisitor.visit(this);
    }

    public String getPrefix() {
        return this.prefix;
    }
}
