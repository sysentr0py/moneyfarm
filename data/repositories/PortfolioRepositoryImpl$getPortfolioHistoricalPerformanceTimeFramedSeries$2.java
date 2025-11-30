package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.series.TimeFramedSeriesMapper;
import com.moneyfarm.data.p002enum.PerformancePeriodType;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.TimeFramedSeries;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2 extends SuspendLambda implements Function1<Continuation<? super TimeFramedSeriesEntity>, Object> {
    final /* synthetic */ List<TimeFramedSeriesEntity.Exclusion> $exclusions;
    final /* synthetic */ String $from;
    final /* synthetic */ PerformanceSeriesPerformanceType $performanceType;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ PerformanceSeriesType $type;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* compiled from: PortfolioRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PerformanceSeriesType.values().length];
            try {
                iArr[PerformanceSeriesType.MoneyWeighted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceSeriesType.TimeWeighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PerformanceSeriesPerformanceType.values().length];
            try {
                iArr2[PerformanceSeriesPerformanceType.DayCumulative.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PerformanceSeriesPerformanceType.QuarterNotCumulative.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PerformanceSeriesPerformanceType.YearNotCumulative.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TimeFramedSeriesEntity.Exclusion.values().length];
            try {
                iArr3[TimeFramedSeriesEntity.Exclusion.Taxes.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, PerformanceSeriesType performanceSeriesType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, String str2, List<? extends TimeFramedSeriesEntity.Exclusion> list, Continuation<? super PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$type = performanceSeriesType;
        this.$performanceType = performanceSeriesPerformanceType;
        this.$from = str2;
        this.$exclusions = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2(this.this$0, this.$portfolioId, this.$type, this.$performanceType, this.$from, this.$exclusions, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TimeFramedSeriesEntity> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PerformanceType performanceType;
        PerformancePeriodType performancePeriodType;
        ArrayList arrayList;
        TimeFramedSeriesMapper timeFramedSeriesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$portfolioId;
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
            if (i2 == 1) {
                performanceType = PerformanceType.MoneyWeighted;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                performanceType = PerformanceType.TimeWeighted;
            }
            String key = performanceType.getKey();
            int i3 = WhenMappings.$EnumSwitchMapping$1[this.$performanceType.ordinal()];
            if (i3 == 1) {
                performancePeriodType = PerformancePeriodType.DayCumulative;
            } else if (i3 == 2) {
                performancePeriodType = PerformancePeriodType.QuarterNotCumulative;
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                performancePeriodType = PerformancePeriodType.YearNotCumulative;
            }
            String key2 = performancePeriodType.getKey();
            String str2 = this.$from;
            List<TimeFramedSeriesEntity.Exclusion> list = this.$exclusions;
            if (list != null) {
                List<TimeFramedSeriesEntity.Exclusion> list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (WhenMappings.$EnumSwitchMapping$2[((TimeFramedSeriesEntity.Exclusion) it.next()).ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList2.add(TimeFramedSeries.Exclusion.Taxes);
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioHistoricalPerformanceTimeFramedSeries(str, key, key2, str2, arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        timeFramedSeriesMapper = this.this$0.timeFramedSeriesMapper;
        return timeFramedSeriesMapper.mapFrom((TimeFramedSeries) obj);
    }
}
