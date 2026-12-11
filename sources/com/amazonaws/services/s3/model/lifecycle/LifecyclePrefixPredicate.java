package com.amazonaws.services.s3.model.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class LifecyclePrefixPredicate extends LifecycleFilterPredicate {
    public final String prefix;

    public LifecyclePrefixPredicate(String str) {
        this.prefix = str;
    }

    @Override // com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate
    public void accept(LifecyclePredicateVisitor lifecyclePredicateVisitor) {
        lifecyclePredicateVisitor.visit(this);
    }

    public String getPrefix() {
        return this.prefix;
    }
}
