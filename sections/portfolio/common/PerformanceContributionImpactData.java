package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.ui.models.TimeFrame;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceContributionImpactData.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003Jg\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceContributionImpactData;", "", "timeFrames", "", "Lcom/moneyfarm/ui/models/TimeFrame;", "selectedTimeFrame", "selectedTimeFrameDates", "", "onTimeFrameSelected", "Lkotlin/Function1;", "", "series", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "inceptionDateMillis", "", "lastPerformanceDateMillis", "<init>", "(Ljava/util/List;Lcom/moneyfarm/ui/models/TimeFrame;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/List;JJ)V", "getTimeFrames", "()Ljava/util/List;", "getSelectedTimeFrame", "()Lcom/moneyfarm/ui/models/TimeFrame;", "getSelectedTimeFrameDates", "()Ljava/lang/String;", "getOnTimeFrameSelected", "()Lkotlin/jvm/functions/Function1;", "getSeries", "getInceptionDateMillis", "()J", "getLastPerformanceDateMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PerformanceContributionImpactData {
    public static final int $stable = 8;
    private final long inceptionDateMillis;
    private final long lastPerformanceDateMillis;
    private final Function1<TimeFrame, Unit> onTimeFrameSelected;
    private final TimeFrame selectedTimeFrame;
    private final String selectedTimeFrameDates;
    private final List<HistorySeries> series;
    private final List<TimeFrame> timeFrames;

    public PerformanceContributionImpactData() {
        this(null, null, null, null, null, 0L, 0L, 127, null);
    }

    public static /* synthetic */ PerformanceContributionImpactData copy$default(PerformanceContributionImpactData performanceContributionImpactData, List list, TimeFrame timeFrame, String str, Function1 function1, List list2, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = performanceContributionImpactData.timeFrames;
        }
        if ((i & 2) != 0) {
            timeFrame = performanceContributionImpactData.selectedTimeFrame;
        }
        if ((i & 4) != 0) {
            str = performanceContributionImpactData.selectedTimeFrameDates;
        }
        if ((i & 8) != 0) {
            function1 = performanceContributionImpactData.onTimeFrameSelected;
        }
        if ((i & 16) != 0) {
            list2 = performanceContributionImpactData.series;
        }
        if ((i & 32) != 0) {
            j = performanceContributionImpactData.inceptionDateMillis;
        }
        if ((i & 64) != 0) {
            j2 = performanceContributionImpactData.lastPerformanceDateMillis;
        }
        long j3 = j2;
        long j4 = j;
        List list3 = list2;
        String str2 = str;
        return performanceContributionImpactData.copy(list, timeFrame, str2, function1, list3, j4, j3);
    }

    public final List<TimeFrame> component1() {
        return this.timeFrames;
    }

    /* renamed from: component2, reason: from getter */
    public final TimeFrame getSelectedTimeFrame() {
        return this.selectedTimeFrame;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    public final Function1<TimeFrame, Unit> component4() {
        return this.onTimeFrameSelected;
    }

    public final List<HistorySeries> component5() {
        return this.series;
    }

    /* renamed from: component6, reason: from getter */
    public final long getInceptionDateMillis() {
        return this.inceptionDateMillis;
    }

    /* renamed from: component7, reason: from getter */
    public final long getLastPerformanceDateMillis() {
        return this.lastPerformanceDateMillis;
    }

    public final PerformanceContributionImpactData copy(List<? extends TimeFrame> timeFrames, TimeFrame selectedTimeFrame, String selectedTimeFrameDates, Function1<? super TimeFrame, Unit> onTimeFrameSelected, List<HistorySeries> series, long inceptionDateMillis, long lastPerformanceDateMillis) {
        Intrinsics.checkNotNullParameter(timeFrames, "timeFrames");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(onTimeFrameSelected, "onTimeFrameSelected");
        Intrinsics.checkNotNullParameter(series, "series");
        return new PerformanceContributionImpactData(timeFrames, selectedTimeFrame, selectedTimeFrameDates, onTimeFrameSelected, series, inceptionDateMillis, lastPerformanceDateMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceContributionImpactData)) {
            return false;
        }
        PerformanceContributionImpactData performanceContributionImpactData = (PerformanceContributionImpactData) other;
        return Intrinsics.areEqual(this.timeFrames, performanceContributionImpactData.timeFrames) && Intrinsics.areEqual(this.selectedTimeFrame, performanceContributionImpactData.selectedTimeFrame) && Intrinsics.areEqual(this.selectedTimeFrameDates, performanceContributionImpactData.selectedTimeFrameDates) && Intrinsics.areEqual(this.onTimeFrameSelected, performanceContributionImpactData.onTimeFrameSelected) && Intrinsics.areEqual(this.series, performanceContributionImpactData.series) && this.inceptionDateMillis == performanceContributionImpactData.inceptionDateMillis && this.lastPerformanceDateMillis == performanceContributionImpactData.lastPerformanceDateMillis;
    }

    public int hashCode() {
        return (((((((((((this.timeFrames.hashCode() * 31) + this.selectedTimeFrame.hashCode()) * 31) + this.selectedTimeFrameDates.hashCode()) * 31) + this.onTimeFrameSelected.hashCode()) * 31) + this.series.hashCode()) * 31) + Long.hashCode(this.inceptionDateMillis)) * 31) + Long.hashCode(this.lastPerformanceDateMillis);
    }

    public String toString() {
        return "PerformanceContributionImpactData(timeFrames=" + this.timeFrames + ", selectedTimeFrame=" + this.selectedTimeFrame + ", selectedTimeFrameDates=" + this.selectedTimeFrameDates + ", onTimeFrameSelected=" + this.onTimeFrameSelected + ", series=" + this.series + ", inceptionDateMillis=" + this.inceptionDateMillis + ", lastPerformanceDateMillis=" + this.lastPerformanceDateMillis + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PerformanceContributionImpactData(List<? extends TimeFrame> timeFrames, TimeFrame selectedTimeFrame, String selectedTimeFrameDates, Function1<? super TimeFrame, Unit> onTimeFrameSelected, List<HistorySeries> series, long j, long j2) {
        Intrinsics.checkNotNullParameter(timeFrames, "timeFrames");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(onTimeFrameSelected, "onTimeFrameSelected");
        Intrinsics.checkNotNullParameter(series, "series");
        this.timeFrames = timeFrames;
        this.selectedTimeFrame = selectedTimeFrame;
        this.selectedTimeFrameDates = selectedTimeFrameDates;
        this.onTimeFrameSelected = onTimeFrameSelected;
        this.series = series;
        this.inceptionDateMillis = j;
        this.lastPerformanceDateMillis = j2;
    }

    public /* synthetic */ PerformanceContributionImpactData(List list, TimeFrame.Preset preset, String str, Function1 function1, List list2, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? TimeFrame.Preset.ALL : preset, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? new Function1() { // from class: com.moneyfarm.sections.portfolio.common.PerformanceContributionImpactData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = PerformanceContributionImpactData._init_$lambda$0((TimeFrame) obj);
                return _init_$lambda$0;
            }
        } : function1, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? 0L : j2);
    }

    public final List<TimeFrame> getTimeFrames() {
        return this.timeFrames;
    }

    public final TimeFrame getSelectedTimeFrame() {
        return this.selectedTimeFrame;
    }

    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<TimeFrame, Unit> getOnTimeFrameSelected() {
        return this.onTimeFrameSelected;
    }

    public final List<HistorySeries> getSeries() {
        return this.series;
    }

    public final long getInceptionDateMillis() {
        return this.inceptionDateMillis;
    }

    public final long getLastPerformanceDateMillis() {
        return this.lastPerformanceDateMillis;
    }
}
