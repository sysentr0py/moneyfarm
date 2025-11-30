package com.moneyfarm.ui.portfolio.uimodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceInfo.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003Ji\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "", "mean", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "perc0975", "perc0725", "perc0275", "perc0025", "investedAmount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMean", "()Ljava/util/List;", "getPerc0975", "getPerc0725", "getPerc0275", "getPerc0025", "getInvestedAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PerformanceInfo {
    public static final int $stable = 8;
    private final List<PerformanceHistory> investedAmount;
    private final List<PerformanceHistory> mean;
    private final List<PerformanceHistory> perc0025;
    private final List<PerformanceHistory> perc0275;
    private final List<PerformanceHistory> perc0725;
    private final List<PerformanceHistory> perc0975;

    public static /* synthetic */ PerformanceInfo copy$default(PerformanceInfo performanceInfo, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
        if ((i & 1) != 0) {
            list = performanceInfo.mean;
        }
        if ((i & 2) != 0) {
            list2 = performanceInfo.perc0975;
        }
        if ((i & 4) != 0) {
            list3 = performanceInfo.perc0725;
        }
        if ((i & 8) != 0) {
            list4 = performanceInfo.perc0275;
        }
        if ((i & 16) != 0) {
            list5 = performanceInfo.perc0025;
        }
        if ((i & 32) != 0) {
            list6 = performanceInfo.investedAmount;
        }
        List list7 = list5;
        List list8 = list6;
        return performanceInfo.copy(list, list2, list3, list4, list7, list8);
    }

    public final List<PerformanceHistory> component1() {
        return this.mean;
    }

    public final List<PerformanceHistory> component2() {
        return this.perc0975;
    }

    public final List<PerformanceHistory> component3() {
        return this.perc0725;
    }

    public final List<PerformanceHistory> component4() {
        return this.perc0275;
    }

    public final List<PerformanceHistory> component5() {
        return this.perc0025;
    }

    public final List<PerformanceHistory> component6() {
        return this.investedAmount;
    }

    public final PerformanceInfo copy(List<PerformanceHistory> mean, List<PerformanceHistory> perc0975, List<PerformanceHistory> perc0725, List<PerformanceHistory> perc0275, List<PerformanceHistory> perc0025, List<PerformanceHistory> investedAmount) {
        Intrinsics.checkNotNullParameter(mean, "mean");
        Intrinsics.checkNotNullParameter(perc0975, "perc0975");
        Intrinsics.checkNotNullParameter(perc0725, "perc0725");
        Intrinsics.checkNotNullParameter(perc0275, "perc0275");
        Intrinsics.checkNotNullParameter(perc0025, "perc0025");
        Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
        return new PerformanceInfo(mean, perc0975, perc0725, perc0275, perc0025, investedAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceInfo)) {
            return false;
        }
        PerformanceInfo performanceInfo = (PerformanceInfo) other;
        return Intrinsics.areEqual(this.mean, performanceInfo.mean) && Intrinsics.areEqual(this.perc0975, performanceInfo.perc0975) && Intrinsics.areEqual(this.perc0725, performanceInfo.perc0725) && Intrinsics.areEqual(this.perc0275, performanceInfo.perc0275) && Intrinsics.areEqual(this.perc0025, performanceInfo.perc0025) && Intrinsics.areEqual(this.investedAmount, performanceInfo.investedAmount);
    }

    public int hashCode() {
        return (((((((((this.mean.hashCode() * 31) + this.perc0975.hashCode()) * 31) + this.perc0725.hashCode()) * 31) + this.perc0275.hashCode()) * 31) + this.perc0025.hashCode()) * 31) + this.investedAmount.hashCode();
    }

    public String toString() {
        return "PerformanceInfo(mean=" + this.mean + ", perc0975=" + this.perc0975 + ", perc0725=" + this.perc0725 + ", perc0275=" + this.perc0275 + ", perc0025=" + this.perc0025 + ", investedAmount=" + this.investedAmount + ")";
    }

    public PerformanceInfo(List<PerformanceHistory> mean, List<PerformanceHistory> perc0975, List<PerformanceHistory> perc0725, List<PerformanceHistory> perc0275, List<PerformanceHistory> perc0025, List<PerformanceHistory> investedAmount) {
        Intrinsics.checkNotNullParameter(mean, "mean");
        Intrinsics.checkNotNullParameter(perc0975, "perc0975");
        Intrinsics.checkNotNullParameter(perc0725, "perc0725");
        Intrinsics.checkNotNullParameter(perc0275, "perc0275");
        Intrinsics.checkNotNullParameter(perc0025, "perc0025");
        Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
        this.mean = mean;
        this.perc0975 = perc0975;
        this.perc0725 = perc0725;
        this.perc0275 = perc0275;
        this.perc0025 = perc0025;
        this.investedAmount = investedAmount;
    }

    public final List<PerformanceHistory> getMean() {
        return this.mean;
    }

    public final List<PerformanceHistory> getPerc0975() {
        return this.perc0975;
    }

    public final List<PerformanceHistory> getPerc0725() {
        return this.perc0725;
    }

    public final List<PerformanceHistory> getPerc0275() {
        return this.perc0275;
    }

    public final List<PerformanceHistory> getPerc0025() {
        return this.perc0025;
    }

    public final List<PerformanceHistory> getInvestedAmount() {
        return this.investedAmount;
    }
}
