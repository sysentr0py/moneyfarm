package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$11$2", f = "PortfolioDetailViewModel.kt", i = {1}, l = {845, 851}, m = "invokeSuspend", n = {"performanceGrossValueSeries"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadChart$3$11$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ PerformanceType $performanceType;
    final /* synthetic */ PortfolioDefinition $portfolio;
    final /* synthetic */ boolean $retrievePerformanceHistory;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadChart$3$11$2(PortfolioDetailViewModel portfolioDetailViewModel, boolean z, PerformanceType performanceType, AccountEntity accountEntity, PortfolioDefinition portfolioDefinition, Continuation<? super PortfolioDetailViewModel$reloadChart$3$11$2> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$retrievePerformanceHistory = z;
        this.$performanceType = performanceType;
        this.$account = accountEntity;
        this.$portfolio = portfolioDefinition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadChart$3$11$2(this.this$0, this.$retrievePerformanceHistory, this.$performanceType, this.$account, this.$portfolio, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadChart$3$11$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0044, code lost:
    
        if (r2 == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object timeFramedSeriesSinceInception;
        Datamanager datamanager;
        Currency currency;
        Object benchmarks;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list;
        MutableLiveData mPortfolioChartLiveData;
        PortfolioChartViewHolderModel portfolioChartViewHolderModel;
        MutableLiveData mPortfolioChartLiveData2;
        MutableLiveData mutableLiveData;
        PortfolioChartViewHolderModel cloneWithParams$default;
        String str;
        String to;
        String code;
        PortfolioEntity.Recommendation recommendation;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            timeFramedSeriesSinceInception = this.this$0.getTimeFramedSeriesSinceInception(this.$retrievePerformanceHistory, this.$performanceType, PerformanceSeriesPerformanceType.YearNotCumulative, CollectionsKt.listOf(TimeFramedSeriesEntity.Exclusion.Taxes), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                benchmarks = obj;
                List list2 = (List) benchmarks;
                mPortfolioChartLiveData = this.this$0.getMPortfolioChartLiveData();
                T value = mPortfolioChartLiveData.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
                portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
                PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
                PortfolioDefinition portfolioDefinition = this.$portfolio;
                mPortfolioChartLiveData2 = portfolioDetailViewModel.getMPortfolioChartLiveData();
                if (list == null && list2 != null) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        List<Integer> comparableRiskLevels = ((BenchmarkEntity) next).getComparableRiskLevels();
                        PortfolioEntity portfolioEntity = portfolioDefinition instanceof PortfolioEntity ? (PortfolioEntity) portfolioDefinition : null;
                        if (comparableRiskLevels.contains(Boxing.boxInt((portfolioEntity == null || (recommendation = portfolioEntity.getRecommendation()) == null) ? 0 : recommendation.getRiskLevel()))) {
                            obj2 = next;
                            break;
                        }
                    }
                    BenchmarkEntity benchmarkEntity = (BenchmarkEntity) obj2;
                    String str2 = "";
                    String str3 = (benchmarkEntity == null || (code = benchmarkEntity.getCode()) == null) ? "" : code;
                    PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData = portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData();
                    PerformanceBenchmarkComparisonData.InitialData.Data data = new PerformanceBenchmarkComparisonData.InitialData.Data(list, list2);
                    TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity = (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) CollectionsKt.firstOrNull((List) list);
                    if (timeFramedSeriesItemEntity == null || (str = timeFramedSeriesItemEntity.getFrom()) == null) {
                        str = "";
                    }
                    TimeFramedSeriesEntity.TimeFramedSeriesItemEntity timeFramedSeriesItemEntity2 = (TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) CollectionsKt.lastOrNull((List) list);
                    if (timeFramedSeriesItemEntity2 != null && (to = timeFramedSeriesItemEntity2.getTo()) != null) {
                        str2 = to;
                    }
                    mutableLiveData = mPortfolioChartLiveData2;
                    cloneWithParams$default = PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(performanceBenchmarkComparisonData, portfolioDetailViewModel.formatTimeFrameDates(str, str2, TimeFrame.Preset.ALL), data, str3, str3, null, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), null, false, b.o, null);
                } else {
                    mutableLiveData = mPortfolioChartLiveData2;
                    cloneWithParams$default = PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, PerformanceBenchmarkComparisonData.InitialData.Error.INSTANCE, null, null, null, null, null, null, 253, null), null, false, b.o, null);
                }
                mutableLiveData.setValue(cloneWithParams$default);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            timeFramedSeriesSinceInception = obj;
        }
        TimeFramedSeriesEntity timeFramedSeriesEntity = (TimeFramedSeriesEntity) timeFramedSeriesSinceInception;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> series = timeFramedSeriesEntity != null ? timeFramedSeriesEntity.getSeries() : null;
        PortfolioDetailViewModel portfolioDetailViewModel2 = this.this$0;
        AccountProductEntity product = this.$account.getProduct();
        datamanager = this.this$0.dataManager;
        int i2 = WhenMappings.$EnumSwitchMapping$0[datamanager.getPlatform().ordinal()];
        if (i2 == 1) {
            currency = Currency.EUR;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            currency = Currency.GBP;
        }
        this.L$0 = series;
        this.label = 2;
        benchmarks = portfolioDetailViewModel2.getBenchmarks(product, currency, this);
        if (benchmarks != coroutine_suspended) {
            list = series;
            List list22 = (List) benchmarks;
            mPortfolioChartLiveData = this.this$0.getMPortfolioChartLiveData();
            T value2 = mPortfolioChartLiveData.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
            portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value2;
            PortfolioDetailViewModel portfolioDetailViewModel3 = this.this$0;
            PortfolioDefinition portfolioDefinition2 = this.$portfolio;
            mPortfolioChartLiveData2 = portfolioDetailViewModel3.getMPortfolioChartLiveData();
            if (list == null) {
            }
            mutableLiveData = mPortfolioChartLiveData2;
            cloneWithParams$default = PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, PerformanceBenchmarkComparisonData.InitialData.Error.INSTANCE, null, null, null, null, null, null, 253, null), null, false, b.o, null);
            mutableLiveData.setValue(cloneWithParams$default);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
