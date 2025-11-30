package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceBenchmarkComparisonData.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u000223B\u008c\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J$\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tHÆ\u0003J\u0015\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003J\u008e\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R,\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData;", "", "selectedTimeFrameDates", "", "initialData", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "selectedBenchmarkCode", "defaultBenchmarkCode", "onSelectBenchmark", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "code", "", "benchmarkPerformanceHistory", "", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData;", "onFetchInitialData", "Lkotlin/Function0;", "onFetchBenchmark", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getSelectedTimeFrameDates", "()Ljava/lang/String;", "getInitialData", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "getSelectedBenchmarkCode", "getDefaultBenchmarkCode", "getOnSelectBenchmark", "()Lkotlin/jvm/functions/Function1;", "getBenchmarkPerformanceHistory", "()Ljava/util/Map;", "getOnFetchInitialData", "()Lkotlin/jvm/functions/Function0;", "getOnFetchBenchmark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "InitialData", "BenchmarkData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PerformanceBenchmarkComparisonData {
    public static final int $stable = 8;
    private final Map<String, BenchmarkData> benchmarkPerformanceHistory;
    private final String defaultBenchmarkCode;
    private final InitialData initialData;
    private final Function0<Unit> onFetchBenchmark;
    private final Function0<Unit> onFetchInitialData;
    private final Function1<String, Unit> onSelectBenchmark;
    private final String selectedBenchmarkCode;
    private final String selectedTimeFrameDates;

    public PerformanceBenchmarkComparisonData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ PerformanceBenchmarkComparisonData copy$default(PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData, String str, InitialData initialData, String str2, String str3, Function1 function1, Map map, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 1) != 0) {
            str = performanceBenchmarkComparisonData.selectedTimeFrameDates;
        }
        if ((i & 2) != 0) {
            initialData = performanceBenchmarkComparisonData.initialData;
        }
        if ((i & 4) != 0) {
            str2 = performanceBenchmarkComparisonData.selectedBenchmarkCode;
        }
        if ((i & 8) != 0) {
            str3 = performanceBenchmarkComparisonData.defaultBenchmarkCode;
        }
        if ((i & 16) != 0) {
            function1 = performanceBenchmarkComparisonData.onSelectBenchmark;
        }
        if ((i & 32) != 0) {
            map = performanceBenchmarkComparisonData.benchmarkPerformanceHistory;
        }
        if ((i & 64) != 0) {
            function0 = performanceBenchmarkComparisonData.onFetchInitialData;
        }
        if ((i & 128) != 0) {
            function02 = performanceBenchmarkComparisonData.onFetchBenchmark;
        }
        Function0 function03 = function0;
        Function0 function04 = function02;
        Function1 function12 = function1;
        Map map2 = map;
        return performanceBenchmarkComparisonData.copy(str, initialData, str2, str3, function12, map2, function03, function04);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    /* renamed from: component2, reason: from getter */
    public final InitialData getInitialData() {
        return this.initialData;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSelectedBenchmarkCode() {
        return this.selectedBenchmarkCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDefaultBenchmarkCode() {
        return this.defaultBenchmarkCode;
    }

    public final Function1<String, Unit> component5() {
        return this.onSelectBenchmark;
    }

    public final Map<String, BenchmarkData> component6() {
        return this.benchmarkPerformanceHistory;
    }

    public final Function0<Unit> component7() {
        return this.onFetchInitialData;
    }

    public final Function0<Unit> component8() {
        return this.onFetchBenchmark;
    }

    public final PerformanceBenchmarkComparisonData copy(String selectedTimeFrameDates, InitialData initialData, String selectedBenchmarkCode, String defaultBenchmarkCode, Function1<? super String, Unit> onSelectBenchmark, Map<String, ? extends BenchmarkData> benchmarkPerformanceHistory, Function0<Unit> onFetchInitialData, Function0<Unit> onFetchBenchmark) {
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(selectedBenchmarkCode, "selectedBenchmarkCode");
        Intrinsics.checkNotNullParameter(defaultBenchmarkCode, "defaultBenchmarkCode");
        Intrinsics.checkNotNullParameter(onSelectBenchmark, "onSelectBenchmark");
        Intrinsics.checkNotNullParameter(benchmarkPerformanceHistory, "benchmarkPerformanceHistory");
        Intrinsics.checkNotNullParameter(onFetchInitialData, "onFetchInitialData");
        Intrinsics.checkNotNullParameter(onFetchBenchmark, "onFetchBenchmark");
        return new PerformanceBenchmarkComparisonData(selectedTimeFrameDates, initialData, selectedBenchmarkCode, defaultBenchmarkCode, onSelectBenchmark, benchmarkPerformanceHistory, onFetchInitialData, onFetchBenchmark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceBenchmarkComparisonData)) {
            return false;
        }
        PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData = (PerformanceBenchmarkComparisonData) other;
        return Intrinsics.areEqual(this.selectedTimeFrameDates, performanceBenchmarkComparisonData.selectedTimeFrameDates) && Intrinsics.areEqual(this.initialData, performanceBenchmarkComparisonData.initialData) && Intrinsics.areEqual(this.selectedBenchmarkCode, performanceBenchmarkComparisonData.selectedBenchmarkCode) && Intrinsics.areEqual(this.defaultBenchmarkCode, performanceBenchmarkComparisonData.defaultBenchmarkCode) && Intrinsics.areEqual(this.onSelectBenchmark, performanceBenchmarkComparisonData.onSelectBenchmark) && Intrinsics.areEqual(this.benchmarkPerformanceHistory, performanceBenchmarkComparisonData.benchmarkPerformanceHistory) && Intrinsics.areEqual(this.onFetchInitialData, performanceBenchmarkComparisonData.onFetchInitialData) && Intrinsics.areEqual(this.onFetchBenchmark, performanceBenchmarkComparisonData.onFetchBenchmark);
    }

    public int hashCode() {
        int hashCode = this.selectedTimeFrameDates.hashCode() * 31;
        InitialData initialData = this.initialData;
        return ((((((((((((hashCode + (initialData == null ? 0 : initialData.hashCode())) * 31) + this.selectedBenchmarkCode.hashCode()) * 31) + this.defaultBenchmarkCode.hashCode()) * 31) + this.onSelectBenchmark.hashCode()) * 31) + this.benchmarkPerformanceHistory.hashCode()) * 31) + this.onFetchInitialData.hashCode()) * 31) + this.onFetchBenchmark.hashCode();
    }

    public String toString() {
        return "PerformanceBenchmarkComparisonData(selectedTimeFrameDates=" + this.selectedTimeFrameDates + ", initialData=" + this.initialData + ", selectedBenchmarkCode=" + this.selectedBenchmarkCode + ", defaultBenchmarkCode=" + this.defaultBenchmarkCode + ", onSelectBenchmark=" + this.onSelectBenchmark + ", benchmarkPerformanceHistory=" + this.benchmarkPerformanceHistory + ", onFetchInitialData=" + this.onFetchInitialData + ", onFetchBenchmark=" + this.onFetchBenchmark + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PerformanceBenchmarkComparisonData(String selectedTimeFrameDates, InitialData initialData, String selectedBenchmarkCode, String defaultBenchmarkCode, Function1<? super String, Unit> onSelectBenchmark, Map<String, ? extends BenchmarkData> benchmarkPerformanceHistory, Function0<Unit> onFetchInitialData, Function0<Unit> onFetchBenchmark) {
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(selectedBenchmarkCode, "selectedBenchmarkCode");
        Intrinsics.checkNotNullParameter(defaultBenchmarkCode, "defaultBenchmarkCode");
        Intrinsics.checkNotNullParameter(onSelectBenchmark, "onSelectBenchmark");
        Intrinsics.checkNotNullParameter(benchmarkPerformanceHistory, "benchmarkPerformanceHistory");
        Intrinsics.checkNotNullParameter(onFetchInitialData, "onFetchInitialData");
        Intrinsics.checkNotNullParameter(onFetchBenchmark, "onFetchBenchmark");
        this.selectedTimeFrameDates = selectedTimeFrameDates;
        this.initialData = initialData;
        this.selectedBenchmarkCode = selectedBenchmarkCode;
        this.defaultBenchmarkCode = defaultBenchmarkCode;
        this.onSelectBenchmark = onSelectBenchmark;
        this.benchmarkPerformanceHistory = benchmarkPerformanceHistory;
        this.onFetchInitialData = onFetchInitialData;
        this.onFetchBenchmark = onFetchBenchmark;
    }

    public /* synthetic */ PerformanceBenchmarkComparisonData(String str, InitialData initialData, String str2, String str3, Function1 function1, Map map, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : initialData, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? new Function1() { // from class: com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = PerformanceBenchmarkComparisonData._init_$lambda$0((String) obj);
                return _init_$lambda$0;
            }
        } : function1, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? new Function0() { // from class: com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0, (i & 128) != 0 ? new Function0() { // from class: com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function02);
    }

    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    public final InitialData getInitialData() {
        return this.initialData;
    }

    public final String getSelectedBenchmarkCode() {
        return this.selectedBenchmarkCode;
    }

    public final String getDefaultBenchmarkCode() {
        return this.defaultBenchmarkCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getOnSelectBenchmark() {
        return this.onSelectBenchmark;
    }

    public final Map<String, BenchmarkData> getBenchmarkPerformanceHistory() {
        return this.benchmarkPerformanceHistory;
    }

    public final Function0<Unit> getOnFetchInitialData() {
        return this.onFetchInitialData;
    }

    public final Function0<Unit> getOnFetchBenchmark() {
        return this.onFetchBenchmark;
    }

    /* compiled from: PerformanceBenchmarkComparisonData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "", "Loading", "Error", "Data", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Data;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Error;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InitialData {

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Loading;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements InitialData {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -346281808;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Error;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements InitialData {
            public static final int $stable = 0;
            public static final Error INSTANCE = new Error();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1973197188;
            }

            public String toString() {
                return "Error";
            }

            private Error() {
            }
        }

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData$Data;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$InitialData;", "performanceGrossValueSeries", "", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "benchmarks", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPerformanceGrossValueSeries", "()Ljava/util/List;", "getBenchmarks", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Data implements InitialData {
            public static final int $stable = 8;
            private final List<BenchmarkEntity> benchmarks;
            private final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> performanceGrossValueSeries;

            /* JADX WARN: Multi-variable type inference failed */
            public Data() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Data copy$default(Data data, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = data.performanceGrossValueSeries;
                }
                if ((i & 2) != 0) {
                    list2 = data.benchmarks;
                }
                return data.copy(list, list2);
            }

            public final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> component1() {
                return this.performanceGrossValueSeries;
            }

            public final List<BenchmarkEntity> component2() {
                return this.benchmarks;
            }

            public final Data copy(List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> performanceGrossValueSeries, List<BenchmarkEntity> benchmarks) {
                Intrinsics.checkNotNullParameter(performanceGrossValueSeries, "performanceGrossValueSeries");
                Intrinsics.checkNotNullParameter(benchmarks, "benchmarks");
                return new Data(performanceGrossValueSeries, benchmarks);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Data)) {
                    return false;
                }
                Data data = (Data) other;
                return Intrinsics.areEqual(this.performanceGrossValueSeries, data.performanceGrossValueSeries) && Intrinsics.areEqual(this.benchmarks, data.benchmarks);
            }

            public int hashCode() {
                return (this.performanceGrossValueSeries.hashCode() * 31) + this.benchmarks.hashCode();
            }

            public String toString() {
                return "Data(performanceGrossValueSeries=" + this.performanceGrossValueSeries + ", benchmarks=" + this.benchmarks + ")";
            }

            public Data(List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> performanceGrossValueSeries, List<BenchmarkEntity> benchmarks) {
                Intrinsics.checkNotNullParameter(performanceGrossValueSeries, "performanceGrossValueSeries");
                Intrinsics.checkNotNullParameter(benchmarks, "benchmarks");
                this.performanceGrossValueSeries = performanceGrossValueSeries;
                this.benchmarks = benchmarks;
            }

            public /* synthetic */ Data(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
            }

            public final List<BenchmarkEntity> getBenchmarks() {
                return this.benchmarks;
            }

            public final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> getPerformanceGrossValueSeries() {
                return this.performanceGrossValueSeries;
            }
        }
    }

    /* compiled from: PerformanceBenchmarkComparisonData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData;", "", "Loading", "Error", "Data", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Data;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Error;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface BenchmarkData {

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Loading;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements BenchmarkData {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 722778089;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Error;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements BenchmarkData {
            public static final int $stable = 0;
            public static final Error INSTANCE = new Error();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1422364683;
            }

            public String toString() {
                return "Error";
            }

            private Error() {
            }
        }

        /* compiled from: PerformanceBenchmarkComparisonData.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData$Data;", "Lcom/moneyfarm/sections/portfolio/common/PerformanceBenchmarkComparisonData$BenchmarkData;", "items", "", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$Item;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Data implements BenchmarkData {
            public static final int $stable = 8;
            private final List<BenchmarkPerformanceHistoryEntity.Item> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Data copy$default(Data data, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = data.items;
                }
                return data.copy(list);
            }

            public final List<BenchmarkPerformanceHistoryEntity.Item> component1() {
                return this.items;
            }

            public final Data copy(List<BenchmarkPerformanceHistoryEntity.Item> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new Data(items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Data) && Intrinsics.areEqual(this.items, ((Data) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            public String toString() {
                return "Data(items=" + this.items + ")";
            }

            public Data(List<BenchmarkPerformanceHistoryEntity.Item> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.items = items;
            }

            public final List<BenchmarkPerformanceHistoryEntity.Item> getItems() {
                return this.items;
            }
        }
    }
}
