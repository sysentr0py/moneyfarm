package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.series.SeriesMapper;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.Series;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2 extends SuspendLambda implements Function1<Continuation<? super SeriesEntity>, Object> {
    final /* synthetic */ String $from;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ String $to;
    final /* synthetic */ PerformanceSeriesType $type;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* compiled from: PortfolioRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, PerformanceSeriesType performanceSeriesType, String str2, String str3, Continuation<? super PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$type = performanceSeriesType;
        this.$from = str2;
        this.$to = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2(this.this$0, this.$portfolioId, this.$type, this.$from, this.$to, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super SeriesEntity> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioHistoricalPerformanceSeries$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PerformanceType performanceType;
        SeriesMapper seriesMapper;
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
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioHistoricalPerformanceSeries(str, performanceType.getKey(), this.$from, this.$to, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        seriesMapper = this.this$0.seriesMapper;
        return seriesMapper.mapFrom((Series) obj);
    }
}
