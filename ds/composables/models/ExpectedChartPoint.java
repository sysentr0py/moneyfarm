package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IbbotsonChartData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint;", "", "x", "Ljava/time/LocalDate;", "y", "", "<init>", "(Ljava/time/LocalDate;D)V", "getX", "()Ljava/time/LocalDate;", "getY", "()D", "ProjectionPoint", "ContributionPoint", "Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint$ContributionPoint;", "Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint$ProjectionPoint;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class ExpectedChartPoint {
    public static final int $stable = 8;
    private final LocalDate x;
    private final double y;

    public /* synthetic */ ExpectedChartPoint(LocalDate localDate, double d, DefaultConstructorMarker defaultConstructorMarker) {
        this(localDate, d);
    }

    private ExpectedChartPoint(LocalDate localDate, double d) {
        this.x = localDate;
        this.y = d;
    }

    public LocalDate getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    /* compiled from: IbbotsonChartData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006#"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint$ProjectionPoint;", "Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint;", "x", "Ljava/time/LocalDate;", "y", "", "outerLowerBound", "innerLowerBound", "innerUpperBound", "outerUpperBound", "<init>", "(Ljava/time/LocalDate;DDDDD)V", "getX", "()Ljava/time/LocalDate;", "getY", "()D", "getOuterLowerBound", "getInnerLowerBound", "getInnerUpperBound", "getOuterUpperBound", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ProjectionPoint extends ExpectedChartPoint {
        public static final int $stable = 8;
        private final double innerLowerBound;
        private final double innerUpperBound;
        private final double outerLowerBound;
        private final double outerUpperBound;
        private final LocalDate x;
        private final double y;

        public static /* synthetic */ ProjectionPoint copy$default(ProjectionPoint projectionPoint, LocalDate localDate, double d, double d2, double d3, double d4, double d5, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = projectionPoint.x;
            }
            if ((i & 2) != 0) {
                d = projectionPoint.y;
            }
            if ((i & 4) != 0) {
                d2 = projectionPoint.outerLowerBound;
            }
            if ((i & 8) != 0) {
                d3 = projectionPoint.innerLowerBound;
            }
            if ((i & 16) != 0) {
                d4 = projectionPoint.innerUpperBound;
            }
            if ((i & 32) != 0) {
                d5 = projectionPoint.outerUpperBound;
            }
            double d6 = d5;
            double d7 = d4;
            double d8 = d3;
            return projectionPoint.copy(localDate, d, d2, d8, d7, d6);
        }

        /* renamed from: component1, reason: from getter */
        public final LocalDate getX() {
            return this.x;
        }

        /* renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        /* renamed from: component3, reason: from getter */
        public final double getOuterLowerBound() {
            return this.outerLowerBound;
        }

        /* renamed from: component4, reason: from getter */
        public final double getInnerLowerBound() {
            return this.innerLowerBound;
        }

        /* renamed from: component5, reason: from getter */
        public final double getInnerUpperBound() {
            return this.innerUpperBound;
        }

        /* renamed from: component6, reason: from getter */
        public final double getOuterUpperBound() {
            return this.outerUpperBound;
        }

        public final ProjectionPoint copy(LocalDate x, double y, double outerLowerBound, double innerLowerBound, double innerUpperBound, double outerUpperBound) {
            Intrinsics.checkNotNullParameter(x, "x");
            return new ProjectionPoint(x, y, outerLowerBound, innerLowerBound, innerUpperBound, outerUpperBound);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProjectionPoint)) {
                return false;
            }
            ProjectionPoint projectionPoint = (ProjectionPoint) other;
            return Intrinsics.areEqual(this.x, projectionPoint.x) && Double.compare(this.y, projectionPoint.y) == 0 && Double.compare(this.outerLowerBound, projectionPoint.outerLowerBound) == 0 && Double.compare(this.innerLowerBound, projectionPoint.innerLowerBound) == 0 && Double.compare(this.innerUpperBound, projectionPoint.innerUpperBound) == 0 && Double.compare(this.outerUpperBound, projectionPoint.outerUpperBound) == 0;
        }

        public int hashCode() {
            return (((((((((this.x.hashCode() * 31) + Double.hashCode(this.y)) * 31) + Double.hashCode(this.outerLowerBound)) * 31) + Double.hashCode(this.innerLowerBound)) * 31) + Double.hashCode(this.innerUpperBound)) * 31) + Double.hashCode(this.outerUpperBound);
        }

        public String toString() {
            return "ProjectionPoint(x=" + this.x + ", y=" + this.y + ", outerLowerBound=" + this.outerLowerBound + ", innerLowerBound=" + this.innerLowerBound + ", innerUpperBound=" + this.innerUpperBound + ", outerUpperBound=" + this.outerUpperBound + ")";
        }

        public final double getInnerLowerBound() {
            return this.innerLowerBound;
        }

        public final double getInnerUpperBound() {
            return this.innerUpperBound;
        }

        public final double getOuterLowerBound() {
            return this.outerLowerBound;
        }

        public final double getOuterUpperBound() {
            return this.outerUpperBound;
        }

        @Override // com.moneyfarm.ds.composables.models.ExpectedChartPoint
        public LocalDate getX() {
            return this.x;
        }

        @Override // com.moneyfarm.ds.composables.models.ExpectedChartPoint
        public double getY() {
            return this.y;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProjectionPoint(LocalDate x, double d, double d2, double d3, double d4, double d5) {
            super(x, d, null);
            Intrinsics.checkNotNullParameter(x, "x");
            this.x = x;
            this.y = d;
            this.outerLowerBound = d2;
            this.innerLowerBound = d3;
            this.innerUpperBound = d4;
            this.outerUpperBound = d5;
        }
    }

    /* compiled from: IbbotsonChartData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint$ContributionPoint;", "Lcom/moneyfarm/ds/composables/models/ExpectedChartPoint;", "x", "Ljava/time/LocalDate;", "y", "", "<init>", "(Ljava/time/LocalDate;D)V", "getX", "()Ljava/time/LocalDate;", "getY", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ContributionPoint extends ExpectedChartPoint {
        public static final int $stable = 8;
        private final LocalDate x;
        private final double y;

        public static /* synthetic */ ContributionPoint copy$default(ContributionPoint contributionPoint, LocalDate localDate, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = contributionPoint.x;
            }
            if ((i & 2) != 0) {
                d = contributionPoint.y;
            }
            return contributionPoint.copy(localDate, d);
        }

        /* renamed from: component1, reason: from getter */
        public final LocalDate getX() {
            return this.x;
        }

        /* renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final ContributionPoint copy(LocalDate x, double y) {
            Intrinsics.checkNotNullParameter(x, "x");
            return new ContributionPoint(x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContributionPoint)) {
                return false;
            }
            ContributionPoint contributionPoint = (ContributionPoint) other;
            return Intrinsics.areEqual(this.x, contributionPoint.x) && Double.compare(this.y, contributionPoint.y) == 0;
        }

        public int hashCode() {
            return (this.x.hashCode() * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "ContributionPoint(x=" + this.x + ", y=" + this.y + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContributionPoint(LocalDate x, double d) {
            super(x, d, null);
            Intrinsics.checkNotNullParameter(x, "x");
            this.x = x;
            this.y = d;
        }

        @Override // com.moneyfarm.ds.composables.models.ExpectedChartPoint
        public LocalDate getX() {
            return this.x;
        }

        @Override // com.moneyfarm.ds.composables.models.ExpectedChartPoint
        public double getY() {
            return this.y;
        }
    }
}
