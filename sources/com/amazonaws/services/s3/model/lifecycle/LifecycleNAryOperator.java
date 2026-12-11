package com.amazonaws.services.s3.model.lifecycle;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class LifecycleNAryOperator extends LifecycleFilterPredicate {
    public final List<LifecycleFilterPredicate> operands;

    public LifecycleNAryOperator(List<LifecycleFilterPredicate> list) {
        this.operands = list;
    }

    public List<LifecycleFilterPredicate> getOperands() {
        return this.operands;
    }
}
