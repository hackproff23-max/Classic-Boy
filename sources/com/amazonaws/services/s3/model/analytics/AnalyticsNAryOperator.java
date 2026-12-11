package com.amazonaws.services.s3.model.analytics;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnalyticsNAryOperator extends AnalyticsFilterPredicate {
    public final List<AnalyticsFilterPredicate> operands;

    public AnalyticsNAryOperator(List<AnalyticsFilterPredicate> list) {
        this.operands = list;
    }

    public List<AnalyticsFilterPredicate> getOperands() {
        return this.operands;
    }
}
