package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BreakdownEntity;", "", "breakdown", "", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownItemEntity;", "criteriaId", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/Criteria;)V", "getBreakdown", "()Ljava/util/List;", "getCriteriaId", "()Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BreakdownEntity {
    private final List<BreakdownItemEntity> breakdown;
    private final Criteria criteriaId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BreakdownEntity copy$default(BreakdownEntity breakdownEntity, List list, Criteria criteria, int i, Object obj) {
        if ((i & 1) != 0) {
            list = breakdownEntity.breakdown;
        }
        if ((i & 2) != 0) {
            criteria = breakdownEntity.criteriaId;
        }
        return breakdownEntity.copy(list, criteria);
    }

    public final List<BreakdownItemEntity> component1() {
        return this.breakdown;
    }

    /* renamed from: component2, reason: from getter */
    public final Criteria getCriteriaId() {
        return this.criteriaId;
    }

    public final BreakdownEntity copy(List<BreakdownItemEntity> breakdown, Criteria criteriaId) {
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(criteriaId, "criteriaId");
        return new BreakdownEntity(breakdown, criteriaId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakdownEntity)) {
            return false;
        }
        BreakdownEntity breakdownEntity = (BreakdownEntity) other;
        return Intrinsics.areEqual(this.breakdown, breakdownEntity.breakdown) && this.criteriaId == breakdownEntity.criteriaId;
    }

    public int hashCode() {
        return (this.breakdown.hashCode() * 31) + this.criteriaId.hashCode();
    }

    public String toString() {
        return "BreakdownEntity(breakdown=" + this.breakdown + ", criteriaId=" + this.criteriaId + ")";
    }

    public BreakdownEntity(List<BreakdownItemEntity> breakdown, Criteria criteriaId) {
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(criteriaId, "criteriaId");
        this.breakdown = breakdown;
        this.criteriaId = criteriaId;
    }

    public final List<BreakdownItemEntity> getBreakdown() {
        return this.breakdown;
    }

    public final Criteria getCriteriaId() {
        return this.criteriaId;
    }
}
