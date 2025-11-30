package com.moneyfarm.sections.portfolio;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtilsKt;
import com.moneyfarm.sections.portfolio.common.PerformanceBenchmarkComparisonData;
import com.moneyfarm.sections.portfolio.common.PerformanceContributionImpactData;
import com.moneyfarm.sections.portfolio.common.PerformanceOverviewData;
import com.moneyfarm.sections.portfolio.common.PerformancePastAndFutureReturnsData;
import com.moneyfarm.sections.portfolio.common.PerformanceSectionData;
import com.moneyfarm.sections.portfolio.common.TimeFramesData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3", f = "PortfolioDetailViewModel.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {686, 687, 688, 708, 769}, m = "invokeSuspend", n = {"retrievePerformanceHistory", "series", "retrievePerformanceHistory", "series", "seriesSinceInceptionQuarter", "retrievePerformanceHistory", "series", "seriesSinceInceptionQuarter", "annualizedPerformance", "selectedPerformanceSection", "onPerformanceSectionSelected", "selectedTimeFrameDates", "retrievePerformanceHistory", "inceptionDateMillis", "lastPerformanceDateMillis", "series", "seriesSinceInceptionQuarter", "annualizedPerformance", "selectedPerformanceSection", "onPerformanceSectionSelected", "selectedTimeFrameDates", "promotionInterests", "timeFramesData", "retrievePerformanceHistory", "inceptionDateMillis", "lastPerformanceDateMillis"}, s = {"I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadChart$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ List<PortfolioDisinvestmentRequestEntity> $disinvestmentRequests;
    final /* synthetic */ PerformanceType $performanceType;
    final /* synthetic */ PortfolioDefinition $portfolio;
    final /* synthetic */ ProductEntity $product;
    final /* synthetic */ TimeFrame $selectedTimeFrame;
    final /* synthetic */ Set<PerformanceType> $supportedPerformanceTypes;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioDetailViewModel$reloadChart$3(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, Set<? extends PerformanceType> set, TimeFrame timeFrame, PerformanceType performanceType, ProductEntity productEntity, AccountEntity accountEntity, List<? extends PortfolioDisinvestmentRequestEntity> list, Continuation<? super PortfolioDetailViewModel$reloadChart$3> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolio = portfolioDefinition;
        this.$supportedPerformanceTypes = set;
        this.$selectedTimeFrame = timeFrame;
        this.$performanceType = performanceType;
        this.$product = productEntity;
        this.$account = accountEntity;
        this.$disinvestmentRequests = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadChart$3(this.this$0, this.$portfolio, this.$supportedPerformanceTypes, this.$selectedTimeFrame, this.$performanceType, this.$product, this.$account, this.$disinvestmentRequests, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadChart$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0267, code lost:
    
        if (r2 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0160, code lost:
    
        if (r2 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0608, code lost:
    
        if (r1 == null) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x05bd  */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mPortfolioChartLiveData;
        Object series;
        MutableLiveData mPortfolioChartLiveData2;
        ?? r11;
        Object timeFramedSeriesSinceInception$default;
        List<HistorySeries> list;
        int i;
        Object historicalAnnualizedPerformances;
        TimeFramedSeriesEntity timeFramedSeriesEntity;
        List<HistorySeries> list2;
        List list3;
        MutableLiveData mPortfolioChartLiveData3;
        PerformanceSectionData performanceSectionData;
        Function1 function1;
        HistorySeries historySeries;
        HistorySeries historySeries2;
        String formatTimeFrameDates;
        long time;
        long timeInMillis;
        int i2;
        String str;
        final PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity;
        UserDataSource userDataSource;
        String str2;
        Object portfolioPromotionInterests;
        String str3;
        MutableLiveData mPortfolioChartLiveData4;
        long j;
        PerformanceOverviewData.SecondaryValueData secondaryValueData;
        int i3;
        TimeFramesData timeFramesData;
        MutableLiveData mutableLiveData;
        List<PerformanceSectionData> list4;
        PerformanceType performanceType;
        View.OnClickListener onClickListener;
        String str4;
        Object valueBreakdown;
        PerformanceOverviewData.SecondaryValueData secondaryValueData2;
        View.OnClickListener onClickListener2;
        Function1 function12;
        List<HistorySeries> list5;
        PerformanceType performanceType2;
        TimeFramesData timeFramesData2;
        Function0 function0;
        List list6;
        List<HistorySeries> list7;
        MutableLiveData mutableLiveData2;
        List<PerformanceSectionData> list8;
        PerformanceSectionData performanceSectionData2;
        long j2;
        long j3;
        PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity2;
        int i4;
        int i5;
        int i6;
        UserEntity userEntity;
        List<QuickActionUIModel<PortfolioCustomClickAction>> emptyList;
        PreferencesManager preferencesManager;
        PortfolioQuickActionsUseCase portfolioQuickActionsUseCase;
        PaymentEntity.Status status;
        String str5;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> series2;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list9;
        Iterator it;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> series3;
        List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list10;
        Iterator it2;
        String formatTimeFrameDates2;
        String m12700smithersCeaDx_A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            mPortfolioChartLiveData = this.this$0.getMPortfolioChartLiveData();
            Object value = mPortfolioChartLiveData.getValue();
            PortfolioChartViewHolderModel portfolioChartViewHolderModel = value instanceof PortfolioChartViewHolderModel ? (PortfolioChartViewHolderModel) value : null;
            if (portfolioChartViewHolderModel != null) {
                mPortfolioChartLiveData2 = this.this$0.getMPortfolioChartLiveData();
                mPortfolioChartLiveData2.setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, null, null, true, 63, null));
                Unit unit = Unit.INSTANCE;
            }
            boolean z = this.$portfolio.getPortfolioType() != PortfolioTypeEntity.LIFE_INSURANCE || FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsurancePortfolioHistory());
            this.I$0 = z ? 1 : 0;
            this.label = 1;
            series = this.this$0.getSeries(this.$portfolio, z, this.$supportedPerformanceTypes, this.$selectedTimeFrame, this);
            r11 = z;
        } else if (i7 == 1) {
            int i8 = this.I$0;
            ResultKt.throwOnFailure(obj);
            r11 = i8;
            series = obj;
        } else {
            if (i7 == 2) {
                i = this.I$0;
                List<HistorySeries> list11 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list = list11;
                timeFramedSeriesSinceInception$default = obj;
                TimeFramedSeriesEntity timeFramedSeriesEntity2 = (TimeFramedSeriesEntity) timeFramedSeriesSinceInception$default;
                PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
                PortfolioDefinition portfolioDefinition = this.$portfolio;
                boolean z2 = i == 0;
                this.L$0 = list;
                this.L$1 = timeFramedSeriesEntity2;
                this.I$0 = i;
                this.label = 3;
                historicalAnnualizedPerformances = portfolioDetailViewModel.getHistoricalAnnualizedPerformances(portfolioDefinition, z2, this.$performanceType, this);
                if (historicalAnnualizedPerformances != coroutine_suspended) {
                    timeFramedSeriesEntity = timeFramedSeriesEntity2;
                    list2 = list;
                    list3 = (List) historicalAnnualizedPerformances;
                    mPortfolioChartLiveData3 = this.this$0.getMPortfolioChartLiveData();
                    Object value2 = mPortfolioChartLiveData3.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
                    PortfolioChartViewHolderModel portfolioChartViewHolderModel2 = (PortfolioChartViewHolderModel) value2;
                    Pair pair = TuplesKt.to(portfolioChartViewHolderModel2.getSelectedPerformanceSection(), portfolioChartViewHolderModel2.getOnPerformanceSectionSelected());
                    performanceSectionData = (PerformanceSectionData) pair.component1();
                    function1 = (Function1) pair.component2();
                    PortfolioDetailViewModel portfolioDetailViewModel2 = this.this$0;
                    historySeries = (HistorySeries) CollectionsKt.firstOrNull((List) list2);
                    if (historySeries != null) {
                    }
                    String str6 = "";
                    historySeries2 = (HistorySeries) CollectionsKt.lastOrNull((List) list2);
                    if (historySeries2 != null) {
                    }
                    String str7 = "";
                    formatTimeFrameDates = portfolioDetailViewModel2.formatTimeFrameDates(str6, str7, this.$selectedTimeFrame);
                    Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(this.$portfolio.getFirstInvestmentOn());
                    if (parseServerDate == null) {
                    }
                    Calendar calendar = Calendar.getInstance();
                    if (this.$portfolio instanceof PortfolioEntity) {
                    }
                    timeInMillis = calendar.getTimeInMillis();
                    if (WhenMappings.$EnumSwitchMapping$0[this.$product.ordinal()] != 1) {
                    }
                }
                return coroutine_suspended;
            }
            if (i7 != 3) {
                if (i7 == 4) {
                    timeInMillis = this.J$1;
                    time = this.J$0;
                    int i9 = this.I$0;
                    formatTimeFrameDates = (String) this.L$5;
                    function1 = (Function1) this.L$4;
                    performanceSectionData = (PerformanceSectionData) this.L$3;
                    list3 = (List) this.L$2;
                    timeFramedSeriesEntity = (TimeFramedSeriesEntity) this.L$1;
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i9;
                    str = "";
                    portfolioPromotionInterests = obj;
                    portfolioPromotionInterestsEntity = (PortfolioPromotionInterestsEntity) ((Either) portfolioPromotionInterests).getOrNull();
                    long j4 = timeInMillis;
                    String str8 = formatTimeFrameDates;
                    long j5 = time;
                    int i10 = i2;
                    TimeFramesData timeFramesData3 = new TimeFramesData(PortfolioDetailViewModel.INSTANCE.getSUPPORTED_TIME_FRAMES(), this.$selectedTimeFrame, str8, j5, j4, new PortfolioDetailViewModel$reloadChart$3$timeFramesData$1(this.this$0));
                    str3 = str8;
                    mPortfolioChartLiveData4 = this.this$0.getMPortfolioChartLiveData();
                    List<PerformanceSectionData> performanceSections = this.this$0.getPerformanceSections();
                    if (DomainmodelExtensionsKt.toProductEntity(this.$account.getProduct()) != ProductEntity.IsaCash) {
                        j = j5;
                        list4 = performanceSections;
                        i3 = i10;
                        timeFramesData = timeFramesData3;
                        mutableLiveData = mPortfolioChartLiveData4;
                        secondaryValueData = new PerformanceOverviewData.SecondaryValueData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13930getHeadlineFiguresEarningsJxLJQgU(), new MfSParam[0]), this.this$0.getEarnings(list2), null, null, 12, null);
                    } else {
                        j = j5;
                        i3 = i10;
                        timeFramesData = timeFramesData3;
                        mutableLiveData = mPortfolioChartLiveData4;
                        list4 = performanceSections;
                        secondaryValueData = new PerformanceOverviewData.SecondaryValueData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13927getHeadlineFiguresAverageTotalMarketValueJxLJQgU(), new MfSParam[0]), this.this$0.getAvgTotalMarketValue(list2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13929getHeadlineFiguresAverageTotalMarketValueInfoTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13928getHeadlineFiguresAverageTotalMarketValueInfoDescriptionJxLJQgU(), new MfSParam[0]));
                    }
                    performanceType = this.$performanceType;
                    if (performanceType != null || this.$supportedPerformanceTypes.size() <= 1) {
                        onClickListener = null;
                    } else {
                        final PortfolioDetailViewModel portfolioDetailViewModel3 = this.this$0;
                        final PerformanceType performanceType3 = this.$performanceType;
                        onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                PortfolioDetailViewModel.this.showBottomSheetPerformanceType(performanceType3);
                            }
                        };
                    }
                    Function0 function02 = WhenMappings.$EnumSwitchMapping$0[this.$product.ordinal()] != 1 ? new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String invokeSuspend$lambda$5;
                            invokeSuspend$lambda$5 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$5(PortfolioPromotionInterestsEntity.this);
                            return invokeSuspend$lambda$5;
                        }
                    } : null;
                    PortfolioDetailViewModel portfolioDetailViewModel4 = this.this$0;
                    str4 = portfolioDetailViewModel4.portfolioId;
                    InvestmentStrategyEntity investmentStrategy = this.$account.getProduct().getInvestmentStrategy();
                    ProductEntity productEntity = this.$product;
                    HistorySeries historySeries3 = (HistorySeries) CollectionsKt.firstOrNull((List) list2);
                    String date = historySeries3 == null ? historySeries3.getDate() : null;
                    HistorySeries historySeries4 = (HistorySeries) CollectionsKt.lastOrNull((List) list2);
                    String date2 = historySeries4 == null ? historySeries4.getDate() : null;
                    this.L$0 = list2;
                    this.L$1 = timeFramedSeriesEntity;
                    this.L$2 = list3;
                    this.L$3 = performanceSectionData;
                    this.L$4 = function1;
                    this.L$5 = str3;
                    this.L$6 = portfolioPromotionInterestsEntity;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(timeFramesData);
                    List<PerformanceSectionData> list12 = list4;
                    this.L$8 = list12;
                    MutableLiveData mutableLiveData3 = mutableLiveData;
                    this.L$9 = mutableLiveData3;
                    PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity3 = portfolioPromotionInterestsEntity;
                    this.L$10 = timeFramesData;
                    this.L$11 = list2;
                    this.L$12 = secondaryValueData;
                    this.L$13 = performanceType;
                    this.L$14 = onClickListener;
                    this.L$15 = function02;
                    int i11 = i3;
                    this.I$0 = i11;
                    this.J$0 = j;
                    this.J$1 = j4;
                    this.I$1 = i11;
                    this.label = 5;
                    valueBreakdown = portfolioDetailViewModel4.getValueBreakdown(str4, investmentStrategy, productEntity, date, date2, timeFramesData, this);
                    if (valueBreakdown != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secondaryValueData2 = secondaryValueData;
                    onClickListener2 = onClickListener;
                    function12 = function1;
                    list5 = list2;
                    performanceType2 = performanceType;
                    timeFramesData2 = timeFramesData;
                    function0 = function02;
                    list6 = list3;
                    list7 = list5;
                    mutableLiveData2 = mutableLiveData3;
                    long j6 = j;
                    list8 = list12;
                    performanceSectionData2 = performanceSectionData;
                    j2 = j6;
                    j3 = j4;
                    portfolioPromotionInterestsEntity2 = portfolioPromotionInterestsEntity3;
                    i4 = i3;
                    PerformanceOverviewData performanceOverviewData = new PerformanceOverviewData(timeFramesData2, list5, secondaryValueData2, performanceType2, onClickListener2, i4 == 0, function0, (ValueBreakdownData) valueBreakdown, this.this$0.getIsaCashBreakdown(this.$product, portfolioPromotionInterestsEntity2));
                    PerformanceContributionImpactData performanceContributionImpactData = new PerformanceContributionImpactData(PortfolioDetailViewModel.INSTANCE.getSUPPORTED_TIME_FRAMES(), this.$selectedTimeFrame, str3, new AnonymousClass5(this.this$0), list7, j2, j3);
                    String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15775xd8a0ba6d(), new MfSParam[0]);
                    List<HistoricalAnnualizedPerformanceEntity> list13 = list6;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list13, 10));
                    while (r1.hasNext()) {
                    }
                    ArrayList arrayList2 = arrayList;
                    String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15782x1bab067(), new MfSParam[0]);
                    if (timeFramedSeriesEntity != null) {
                    }
                    List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> emptyList2 = CollectionsKt.emptyList();
                    List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list14 = emptyList2;
                    if (timeFramedSeriesEntity != null) {
                    }
                    MfS.Companion companion = MfS.INSTANCE;
                    String m15781x88250183 = MfSSmithersKey.INSTANCE.m15781x88250183();
                    MfSParam[] mfSParamArr = new MfSParam[1];
                    MfSParam.Key.Value value3 = MfSParam.Key.Value.INSTANCE;
                    if (timeFramedSeriesEntity != null) {
                        list10 = series3;
                        if (list10 instanceof Collection) {
                        }
                        it2 = list10.iterator();
                        i5 = 0;
                        while (it2.hasNext()) {
                        }
                        mfSParamArr[0] = new MfSParam((MfSParam.Key) value3, i5);
                        String m12700smithersCeaDx_A4 = companion.m12700smithersCeaDx_A(m15781x88250183, mfSParamArr);
                        MfS.Companion companion2 = MfS.INSTANCE;
                        String m15780x37f177bf = MfSSmithersKey.INSTANCE.m15780x37f177bf();
                        MfSParam[] mfSParamArr2 = new MfSParam[1];
                        MfSParam.Key.Value value4 = MfSParam.Key.Value.INSTANCE;
                        if (timeFramedSeriesEntity != null) {
                        }
                        i6 = 0;
                        mfSParamArr2[0] = new MfSParam((MfSParam.Key) value4, i6);
                        PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A2, arrayList2, m12700smithersCeaDx_A3, list14, r33, m12700smithersCeaDx_A4, companion2.m12700smithersCeaDx_A(m15780x37f177bf, mfSParamArr2));
                        final PortfolioDetailViewModel portfolioDetailViewModel5 = this.this$0;
                        Function1 function13 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$12;
                                invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                                return invokeSuspend$lambda$12;
                            }
                        };
                        final PortfolioDetailViewModel portfolioDetailViewModel6 = this.this$0;
                        if (i3 == 0) {
                        }
                        final PerformanceType performanceType4 = this.$performanceType;
                        final AccountEntity accountEntity = this.$account;
                        final PortfolioDefinition portfolioDefinition2 = this.$portfolio;
                        Function0 function03 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$14;
                                invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, r2, performanceType4, accountEntity, portfolioDefinition2);
                                return invokeSuspend$lambda$14;
                            }
                        };
                        final PortfolioDetailViewModel portfolioDetailViewModel7 = this.this$0;
                        PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData = new PerformanceBenchmarkComparisonData(null, null, null, null, function13, null, function03, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$16;
                                invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                                return invokeSuspend$lambda$16;
                            }
                        }, 47, null);
                        userEntity = this.this$0.mUser;
                        if (userEntity != null) {
                        }
                        emptyList = CollectionsKt.emptyList();
                        List<QuickActionUIModel<PortfolioCustomClickAction>> list15 = emptyList;
                        preferencesManager = this.this$0.preferencesManager;
                        mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData, performanceContributionImpactData, performancePastAndFutureReturnsData, performanceBenchmarkComparisonData, list15, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                        return Unit.INSTANCE;
                    }
                    i5 = 0;
                    mfSParamArr[0] = new MfSParam((MfSParam.Key) value3, i5);
                    String m12700smithersCeaDx_A42 = companion.m12700smithersCeaDx_A(m15781x88250183, mfSParamArr);
                    MfS.Companion companion22 = MfS.INSTANCE;
                    String m15780x37f177bf2 = MfSSmithersKey.INSTANCE.m15780x37f177bf();
                    MfSParam[] mfSParamArr22 = new MfSParam[1];
                    MfSParam.Key.Value value42 = MfSParam.Key.Value.INSTANCE;
                    if (timeFramedSeriesEntity != null) {
                    }
                    i6 = 0;
                    mfSParamArr22[0] = new MfSParam((MfSParam.Key) value42, i6);
                    PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData2 = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A2, arrayList2, m12700smithersCeaDx_A3, list14, r33, m12700smithersCeaDx_A42, companion22.m12700smithersCeaDx_A(m15780x37f177bf2, mfSParamArr22));
                    final PortfolioDetailViewModel portfolioDetailViewModel52 = this.this$0;
                    Function1 function132 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit invokeSuspend$lambda$12;
                            invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                            return invokeSuspend$lambda$12;
                        }
                    };
                    final PortfolioDetailViewModel portfolioDetailViewModel62 = this.this$0;
                    if (i3 == 0) {
                    }
                    final PerformanceType performanceType42 = this.$performanceType;
                    final AccountEntity accountEntity2 = this.$account;
                    final PortfolioDefinition portfolioDefinition22 = this.$portfolio;
                    Function0 function032 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$14;
                            invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, r2, performanceType42, accountEntity2, portfolioDefinition22);
                            return invokeSuspend$lambda$14;
                        }
                    };
                    final PortfolioDetailViewModel portfolioDetailViewModel72 = this.this$0;
                    PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData2 = new PerformanceBenchmarkComparisonData(null, null, null, null, function132, null, function032, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$16;
                            invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                            return invokeSuspend$lambda$16;
                        }
                    }, 47, null);
                    userEntity = this.this$0.mUser;
                    if (userEntity != null) {
                    }
                    emptyList = CollectionsKt.emptyList();
                    List<QuickActionUIModel<PortfolioCustomClickAction>> list152 = emptyList;
                    preferencesManager = this.this$0.preferencesManager;
                    mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData, performanceContributionImpactData, performancePastAndFutureReturnsData2, performanceBenchmarkComparisonData2, list152, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                    return Unit.INSTANCE;
                }
                if (i7 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = this.I$1;
                long j7 = this.J$1;
                long j8 = this.J$0;
                int i13 = this.I$0;
                Function0 function04 = (Function0) this.L$15;
                View.OnClickListener onClickListener3 = (View.OnClickListener) this.L$14;
                PerformanceType performanceType5 = (PerformanceType) this.L$13;
                PerformanceOverviewData.SecondaryValueData secondaryValueData3 = (PerformanceOverviewData.SecondaryValueData) this.L$12;
                List<HistorySeries> list16 = (List) this.L$11;
                TimeFramesData timeFramesData4 = (TimeFramesData) this.L$10;
                MutableLiveData mutableLiveData4 = (MutableLiveData) this.L$9;
                List<PerformanceSectionData> list17 = (List) this.L$8;
                i4 = i12;
                PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity4 = (PortfolioPromotionInterestsEntity) this.L$6;
                String str9 = (String) this.L$5;
                Function1 function14 = (Function1) this.L$4;
                PerformanceSectionData performanceSectionData3 = (PerformanceSectionData) this.L$3;
                list6 = (List) this.L$2;
                TimeFramedSeriesEntity timeFramedSeriesEntity3 = (TimeFramedSeriesEntity) this.L$1;
                List<HistorySeries> list18 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                function0 = function04;
                list8 = list17;
                onClickListener2 = onClickListener3;
                performanceType2 = performanceType5;
                secondaryValueData2 = secondaryValueData3;
                list5 = list16;
                timeFramesData2 = timeFramesData4;
                function12 = function14;
                performanceSectionData2 = performanceSectionData3;
                timeFramedSeriesEntity = timeFramedSeriesEntity3;
                list7 = list18;
                j3 = j7;
                i3 = i13;
                mutableLiveData2 = mutableLiveData4;
                portfolioPromotionInterestsEntity2 = portfolioPromotionInterestsEntity4;
                str3 = str9;
                valueBreakdown = obj;
                j2 = j8;
                str = "";
                PerformanceOverviewData performanceOverviewData2 = new PerformanceOverviewData(timeFramesData2, list5, secondaryValueData2, performanceType2, onClickListener2, i4 == 0, function0, (ValueBreakdownData) valueBreakdown, this.this$0.getIsaCashBreakdown(this.$product, portfolioPromotionInterestsEntity2));
                PerformanceContributionImpactData performanceContributionImpactData2 = new PerformanceContributionImpactData(PortfolioDetailViewModel.INSTANCE.getSUPPORTED_TIME_FRAMES(), this.$selectedTimeFrame, str3, new AnonymousClass5(this.this$0), list7, j2, j3);
                String m12700smithersCeaDx_A22 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15775xd8a0ba6d(), new MfSParam[0]);
                List<HistoricalAnnualizedPerformanceEntity> list132 = list6;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list132, 10));
                for (HistoricalAnnualizedPerformanceEntity historicalAnnualizedPerformanceEntity : list132) {
                    HistoricalAnnualizedPerformanceEntity.Period period = historicalAnnualizedPerformanceEntity.getPeriod();
                    if (Intrinsics.areEqual(period, HistoricalAnnualizedPerformanceEntity.Period.All.INSTANCE)) {
                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15774x62eda876(), new MfSParam[0]);
                    } else {
                        if (!(period instanceof HistoricalAnnualizedPerformanceEntity.Period.Years)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15776x2ae6b9eb(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, ((HistoricalAnnualizedPerformanceEntity.Period.Years) period).getValue()));
                    }
                    arrayList3.add(new PerformancePastAndFutureReturnsData.AnnualizedPastPerformanceData(m12700smithersCeaDx_A, historicalAnnualizedPerformanceEntity.getValue().doubleValue()));
                }
                ArrayList arrayList22 = arrayList3;
                String m12700smithersCeaDx_A32 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15782x1bab067(), new MfSParam[0]);
                if (timeFramedSeriesEntity != null || (emptyList2 = timeFramedSeriesEntity.getSeries()) == null) {
                    List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> emptyList22 = CollectionsKt.emptyList();
                }
                List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> list142 = emptyList22;
                String str10 = (timeFramedSeriesEntity != null || (formatTimeFrameDates2 = this.this$0.formatTimeFrameDates(timeFramedSeriesEntity.getFrom(), timeFramedSeriesEntity.getTo(), TimeFrame.Preset.ALL)) == null) ? str : formatTimeFrameDates2;
                MfS.Companion companion3 = MfS.INSTANCE;
                String m15781x882501832 = MfSSmithersKey.INSTANCE.m15781x88250183();
                MfSParam[] mfSParamArr3 = new MfSParam[1];
                MfSParam.Key.Value value32 = MfSParam.Key.Value.INSTANCE;
                if (timeFramedSeriesEntity != null && (series3 = timeFramedSeriesEntity.getSeries()) != null) {
                    list10 = series3;
                    if ((list10 instanceof Collection) || !list10.isEmpty()) {
                        it2 = list10.iterator();
                        i5 = 0;
                        while (it2.hasNext()) {
                            if (((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it2.next()).getValue() > 0.0d && (i5 = i5 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                        mfSParamArr3[0] = new MfSParam((MfSParam.Key) value32, i5);
                        String m12700smithersCeaDx_A422 = companion3.m12700smithersCeaDx_A(m15781x882501832, mfSParamArr3);
                        MfS.Companion companion222 = MfS.INSTANCE;
                        String m15780x37f177bf22 = MfSSmithersKey.INSTANCE.m15780x37f177bf();
                        MfSParam[] mfSParamArr222 = new MfSParam[1];
                        MfSParam.Key.Value value422 = MfSParam.Key.Value.INSTANCE;
                        if (timeFramedSeriesEntity != null && (series2 = timeFramedSeriesEntity.getSeries()) != null) {
                            list9 = series2;
                            if ((list9 instanceof Collection) || !list9.isEmpty()) {
                                it = list9.iterator();
                                int i14 = 0;
                                while (it.hasNext()) {
                                    if (((TimeFramedSeriesEntity.TimeFramedSeriesItemEntity) it.next()).getValue() < 0.0d && (i14 = i14 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                                i6 = i14;
                                mfSParamArr222[0] = new MfSParam((MfSParam.Key) value422, i6);
                                PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData22 = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A22, arrayList22, m12700smithersCeaDx_A32, list142, str10, m12700smithersCeaDx_A422, companion222.m12700smithersCeaDx_A(m15780x37f177bf22, mfSParamArr222));
                                final PortfolioDetailViewModel portfolioDetailViewModel522 = this.this$0;
                                Function1 function1322 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        Unit invokeSuspend$lambda$12;
                                        invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                                        return invokeSuspend$lambda$12;
                                    }
                                };
                                final PortfolioDetailViewModel portfolioDetailViewModel622 = this.this$0;
                                final boolean z3 = i3 == 0;
                                final PerformanceType performanceType422 = this.$performanceType;
                                final AccountEntity accountEntity22 = this.$account;
                                final PortfolioDefinition portfolioDefinition222 = this.$portfolio;
                                Function0 function0322 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$14;
                                        invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, z3, performanceType422, accountEntity22, portfolioDefinition222);
                                        return invokeSuspend$lambda$14;
                                    }
                                };
                                final PortfolioDetailViewModel portfolioDetailViewModel722 = this.this$0;
                                PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData22 = new PerformanceBenchmarkComparisonData(null, null, null, null, function1322, null, function0322, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$16;
                                        invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                                        return invokeSuspend$lambda$16;
                                    }
                                }, 47, null);
                                userEntity = this.this$0.mUser;
                                if (userEntity != null) {
                                    PortfolioDetailViewModel portfolioDetailViewModel8 = this.this$0;
                                    AccountEntity accountEntity3 = this.$account;
                                    PortfolioDefinition portfolioDefinition3 = this.$portfolio;
                                    List<PortfolioDisinvestmentRequestEntity> list19 = this.$disinvestmentRequests;
                                    portfolioQuickActionsUseCase = portfolioDetailViewModel8.portfolioQuickActionsUseCase;
                                    status = portfolioDetailViewModel8.paymentStatus;
                                    str5 = portfolioDetailViewModel8.mLegacyId;
                                    emptyList = portfolioQuickActionsUseCase.invoke(userEntity, accountEntity3, portfolioDefinition3, list19, status, str5);
                                }
                                emptyList = CollectionsKt.emptyList();
                                List<QuickActionUIModel<PortfolioCustomClickAction>> list1522 = emptyList;
                                preferencesManager = this.this$0.preferencesManager;
                                mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData2, performanceContributionImpactData2, performancePastAndFutureReturnsData22, performanceBenchmarkComparisonData22, list1522, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                                return Unit.INSTANCE;
                            }
                        }
                        i6 = 0;
                        mfSParamArr222[0] = new MfSParam((MfSParam.Key) value422, i6);
                        PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData222 = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A22, arrayList22, m12700smithersCeaDx_A32, list142, str10, m12700smithersCeaDx_A422, companion222.m12700smithersCeaDx_A(m15780x37f177bf22, mfSParamArr222));
                        final PortfolioDetailViewModel portfolioDetailViewModel5222 = this.this$0;
                        Function1 function13222 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$12;
                                invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                                return invokeSuspend$lambda$12;
                            }
                        };
                        final PortfolioDetailViewModel portfolioDetailViewModel6222 = this.this$0;
                        if (i3 == 0) {
                        }
                        final PerformanceType performanceType4222 = this.$performanceType;
                        final AccountEntity accountEntity222 = this.$account;
                        final PortfolioDefinition portfolioDefinition2222 = this.$portfolio;
                        Function0 function03222 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$14;
                                invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, z3, performanceType4222, accountEntity222, portfolioDefinition2222);
                                return invokeSuspend$lambda$14;
                            }
                        };
                        final PortfolioDetailViewModel portfolioDetailViewModel7222 = this.this$0;
                        PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData222 = new PerformanceBenchmarkComparisonData(null, null, null, null, function13222, null, function03222, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$16;
                                invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                                return invokeSuspend$lambda$16;
                            }
                        }, 47, null);
                        userEntity = this.this$0.mUser;
                        if (userEntity != null) {
                        }
                        emptyList = CollectionsKt.emptyList();
                        List<QuickActionUIModel<PortfolioCustomClickAction>> list15222 = emptyList;
                        preferencesManager = this.this$0.preferencesManager;
                        mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData2, performanceContributionImpactData2, performancePastAndFutureReturnsData222, performanceBenchmarkComparisonData222, list15222, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                        return Unit.INSTANCE;
                    }
                }
                i5 = 0;
                mfSParamArr3[0] = new MfSParam((MfSParam.Key) value32, i5);
                String m12700smithersCeaDx_A4222 = companion3.m12700smithersCeaDx_A(m15781x882501832, mfSParamArr3);
                MfS.Companion companion2222 = MfS.INSTANCE;
                String m15780x37f177bf222 = MfSSmithersKey.INSTANCE.m15780x37f177bf();
                MfSParam[] mfSParamArr2222 = new MfSParam[1];
                MfSParam.Key.Value value4222 = MfSParam.Key.Value.INSTANCE;
                if (timeFramedSeriesEntity != null) {
                    list9 = series2;
                    if (list9 instanceof Collection) {
                    }
                    it = list9.iterator();
                    int i142 = 0;
                    while (it.hasNext()) {
                    }
                    i6 = i142;
                    mfSParamArr2222[0] = new MfSParam((MfSParam.Key) value4222, i6);
                    PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData2222 = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A22, arrayList22, m12700smithersCeaDx_A32, list142, str10, m12700smithersCeaDx_A4222, companion2222.m12700smithersCeaDx_A(m15780x37f177bf222, mfSParamArr2222));
                    final PortfolioDetailViewModel portfolioDetailViewModel52222 = this.this$0;
                    Function1 function132222 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit invokeSuspend$lambda$12;
                            invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                            return invokeSuspend$lambda$12;
                        }
                    };
                    final PortfolioDetailViewModel portfolioDetailViewModel62222 = this.this$0;
                    if (i3 == 0) {
                    }
                    final PerformanceType performanceType42222 = this.$performanceType;
                    final AccountEntity accountEntity2222 = this.$account;
                    final PortfolioDefinition portfolioDefinition22222 = this.$portfolio;
                    Function0 function032222 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$14;
                            invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, z3, performanceType42222, accountEntity2222, portfolioDefinition22222);
                            return invokeSuspend$lambda$14;
                        }
                    };
                    final PortfolioDetailViewModel portfolioDetailViewModel72222 = this.this$0;
                    PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData2222 = new PerformanceBenchmarkComparisonData(null, null, null, null, function132222, null, function032222, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$16;
                            invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                            return invokeSuspend$lambda$16;
                        }
                    }, 47, null);
                    userEntity = this.this$0.mUser;
                    if (userEntity != null) {
                    }
                    emptyList = CollectionsKt.emptyList();
                    List<QuickActionUIModel<PortfolioCustomClickAction>> list152222 = emptyList;
                    preferencesManager = this.this$0.preferencesManager;
                    mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData2, performanceContributionImpactData2, performancePastAndFutureReturnsData2222, performanceBenchmarkComparisonData2222, list152222, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                    return Unit.INSTANCE;
                }
                i6 = 0;
                mfSParamArr2222[0] = new MfSParam((MfSParam.Key) value4222, i6);
                PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData22222 = new PerformancePastAndFutureReturnsData(m12700smithersCeaDx_A22, arrayList22, m12700smithersCeaDx_A32, list142, str10, m12700smithersCeaDx_A4222, companion2222.m12700smithersCeaDx_A(m15780x37f177bf222, mfSParamArr2222));
                final PortfolioDetailViewModel portfolioDetailViewModel522222 = this.this$0;
                Function1 function1322222 = new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit invokeSuspend$lambda$12;
                        invokeSuspend$lambda$12 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$12(PortfolioDetailViewModel.this, (String) obj2);
                        return invokeSuspend$lambda$12;
                    }
                };
                final PortfolioDetailViewModel portfolioDetailViewModel622222 = this.this$0;
                if (i3 == 0) {
                }
                final PerformanceType performanceType422222 = this.$performanceType;
                final AccountEntity accountEntity22222 = this.$account;
                final PortfolioDefinition portfolioDefinition222222 = this.$portfolio;
                Function0 function0322222 = new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$14;
                        invokeSuspend$lambda$14 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$14(PortfolioDetailViewModel.this, z3, performanceType422222, accountEntity22222, portfolioDefinition222222);
                        return invokeSuspend$lambda$14;
                    }
                };
                final PortfolioDetailViewModel portfolioDetailViewModel722222 = this.this$0;
                PerformanceBenchmarkComparisonData performanceBenchmarkComparisonData22222 = new PerformanceBenchmarkComparisonData(null, null, null, null, function1322222, null, function0322222, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$16;
                        invokeSuspend$lambda$16 = PortfolioDetailViewModel$reloadChart$3.invokeSuspend$lambda$16(PortfolioDetailViewModel.this);
                        return invokeSuspend$lambda$16;
                    }
                }, 47, null);
                userEntity = this.this$0.mUser;
                if (userEntity != null) {
                }
                emptyList = CollectionsKt.emptyList();
                List<QuickActionUIModel<PortfolioCustomClickAction>> list1522222 = emptyList;
                preferencesManager = this.this$0.preferencesManager;
                mutableLiveData2.setValue(new PortfolioChartViewHolderModel(list8, performanceSectionData2, function12, performanceOverviewData2, performanceContributionImpactData2, performancePastAndFutureReturnsData22222, performanceBenchmarkComparisonData22222, list1522222, new AnonymousClass14(this.this$0), preferencesManager.getPrivateModeEnabled(), ViewHolderState.READY));
                return Unit.INSTANCE;
            }
            i = this.I$0;
            TimeFramedSeriesEntity timeFramedSeriesEntity4 = (TimeFramedSeriesEntity) this.L$1;
            List<HistorySeries> list20 = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            timeFramedSeriesEntity = timeFramedSeriesEntity4;
            list2 = list20;
            historicalAnnualizedPerformances = obj;
            list3 = (List) historicalAnnualizedPerformances;
            mPortfolioChartLiveData3 = this.this$0.getMPortfolioChartLiveData();
            Object value22 = mPortfolioChartLiveData3.getValue();
            Intrinsics.checkNotNull(value22, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
            PortfolioChartViewHolderModel portfolioChartViewHolderModel22 = (PortfolioChartViewHolderModel) value22;
            Pair pair2 = TuplesKt.to(portfolioChartViewHolderModel22.getSelectedPerformanceSection(), portfolioChartViewHolderModel22.getOnPerformanceSectionSelected());
            performanceSectionData = (PerformanceSectionData) pair2.component1();
            function1 = (Function1) pair2.component2();
            PortfolioDetailViewModel portfolioDetailViewModel22 = this.this$0;
            historySeries = (HistorySeries) CollectionsKt.firstOrNull((List) list2);
            if (historySeries != null || (str6 = historySeries.getDate()) == null) {
                String str62 = "";
            }
            historySeries2 = (HistorySeries) CollectionsKt.lastOrNull((List) list2);
            if (historySeries2 != null || (str7 = historySeries2.getDate()) == null) {
                String str72 = "";
            }
            formatTimeFrameDates = portfolioDetailViewModel22.formatTimeFrameDates(str62, str72, this.$selectedTimeFrame);
            Date parseServerDate2 = MfStringUtils.INSTANCE.parseServerDate(this.$portfolio.getFirstInvestmentOn());
            time = parseServerDate2 == null ? parseServerDate2.getTime() : 0L;
            Calendar calendar2 = Calendar.getInstance();
            if (this.$portfolio instanceof PortfolioEntity) {
                calendar2.add(6, -1);
            }
            timeInMillis = calendar2.getTimeInMillis();
            if (WhenMappings.$EnumSwitchMapping$0[this.$product.ordinal()] != 1) {
                userDataSource = this.this$0.userDataSource;
                str2 = this.this$0.portfolioId;
                str = "";
                this.L$0 = list2;
                this.L$1 = timeFramedSeriesEntity;
                this.L$2 = list3;
                this.L$3 = performanceSectionData;
                this.L$4 = function1;
                this.L$5 = formatTimeFrameDates;
                this.I$0 = i;
                this.J$0 = time;
                this.J$1 = timeInMillis;
                i2 = i;
                this.label = 4;
                portfolioPromotionInterests = userDataSource.getPortfolioPromotionInterests(str2, this);
            } else {
                i2 = i;
                str = "";
                portfolioPromotionInterestsEntity = null;
                long j42 = timeInMillis;
                String str82 = formatTimeFrameDates;
                long j52 = time;
                int i102 = i2;
                TimeFramesData timeFramesData32 = new TimeFramesData(PortfolioDetailViewModel.INSTANCE.getSUPPORTED_TIME_FRAMES(), this.$selectedTimeFrame, str82, j52, j42, new PortfolioDetailViewModel$reloadChart$3$timeFramesData$1(this.this$0));
                str3 = str82;
                mPortfolioChartLiveData4 = this.this$0.getMPortfolioChartLiveData();
                List<PerformanceSectionData> performanceSections2 = this.this$0.getPerformanceSections();
                if (DomainmodelExtensionsKt.toProductEntity(this.$account.getProduct()) != ProductEntity.IsaCash) {
                }
                performanceType = this.$performanceType;
                if (performanceType != null) {
                }
                onClickListener = null;
                if (WhenMappings.$EnumSwitchMapping$0[this.$product.ordinal()] != 1) {
                }
                PortfolioDetailViewModel portfolioDetailViewModel42 = this.this$0;
                str4 = portfolioDetailViewModel42.portfolioId;
                InvestmentStrategyEntity investmentStrategy2 = this.$account.getProduct().getInvestmentStrategy();
                ProductEntity productEntity2 = this.$product;
                HistorySeries historySeries32 = (HistorySeries) CollectionsKt.firstOrNull((List) list2);
                if (historySeries32 == null) {
                }
                HistorySeries historySeries42 = (HistorySeries) CollectionsKt.lastOrNull((List) list2);
                if (historySeries42 == null) {
                }
                this.L$0 = list2;
                this.L$1 = timeFramedSeriesEntity;
                this.L$2 = list3;
                this.L$3 = performanceSectionData;
                this.L$4 = function1;
                this.L$5 = str3;
                this.L$6 = portfolioPromotionInterestsEntity;
                this.L$7 = SpillingKt.nullOutSpilledVariable(timeFramesData);
                List<PerformanceSectionData> list122 = list4;
                this.L$8 = list122;
                MutableLiveData mutableLiveData32 = mutableLiveData;
                this.L$9 = mutableLiveData32;
                PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity32 = portfolioPromotionInterestsEntity;
                this.L$10 = timeFramesData;
                this.L$11 = list2;
                this.L$12 = secondaryValueData;
                this.L$13 = performanceType;
                this.L$14 = onClickListener;
                this.L$15 = function02;
                int i112 = i3;
                this.I$0 = i112;
                this.J$0 = j;
                this.J$1 = j42;
                this.I$1 = i112;
                this.label = 5;
                valueBreakdown = portfolioDetailViewModel42.getValueBreakdown(str4, investmentStrategy2, productEntity2, date, date2, timeFramesData, this);
                if (valueBreakdown != coroutine_suspended) {
                }
            }
        }
        List<HistorySeries> list21 = (List) series;
        PortfolioDetailViewModel portfolioDetailViewModel9 = this.this$0;
        boolean z4 = r11 != 0;
        this.L$0 = list21;
        this.I$0 = r11;
        this.label = 2;
        timeFramedSeriesSinceInception$default = PortfolioDetailViewModel.getTimeFramedSeriesSinceInception$default(portfolioDetailViewModel9, z4, this.$performanceType, PerformanceSeriesPerformanceType.QuarterNotCumulative, null, this, 8, null);
        if (timeFramedSeriesSinceInception$default != coroutine_suspended) {
            list = list21;
            i = r11;
            TimeFramedSeriesEntity timeFramedSeriesEntity22 = (TimeFramedSeriesEntity) timeFramedSeriesSinceInception$default;
            PortfolioDetailViewModel portfolioDetailViewModel10 = this.this$0;
            PortfolioDefinition portfolioDefinition4 = this.$portfolio;
            if (i == 0) {
            }
            this.L$0 = list;
            this.L$1 = timeFramedSeriesEntity22;
            this.I$0 = i;
            this.label = 3;
            historicalAnnualizedPerformances = portfolioDetailViewModel10.getHistoricalAnnualizedPerformances(portfolioDefinition4, z2, this.$performanceType, this);
            if (historicalAnnualizedPerformances != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$5(PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity) {
        if (portfolioPromotionInterestsEntity != null) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15756xfc252409(), new MfSParam(MfSParam.Key.Value.INSTANCE, PortfolioApplicationUtilsKt.getIsaCashTotalInterestsRate(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]), portfolioPromotionInterestsEntity, MfStringUtils.INSTANCE.parseServerDate(Calendar.getInstance()))));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$5, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<TimeFrame, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, PortfolioDetailViewModel.class, "onChartTimeFrameChange", "onChartTimeFrameChange(Lcom/moneyfarm/ui/models/TimeFrame;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TimeFrame timeFrame) {
            invoke2(timeFrame);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(TimeFrame p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((PortfolioDetailViewModel) this.receiver).onChartTimeFrameChange(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invokeSuspend$lambda$12(PortfolioDetailViewModel portfolioDetailViewModel, String str) {
        MutableLiveData mPortfolioChartLiveData;
        MutableLiveData mPortfolioChartLiveData2;
        mPortfolioChartLiveData = portfolioDetailViewModel.getMPortfolioChartLiveData();
        T value = mPortfolioChartLiveData.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
        mPortfolioChartLiveData2 = portfolioDetailViewModel.getMPortfolioChartLiveData();
        mPortfolioChartLiveData2.setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, null, str, null, null, null, null, null, 251, null), null, false, b.o, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invokeSuspend$lambda$14(PortfolioDetailViewModel portfolioDetailViewModel, boolean z, PerformanceType performanceType, AccountEntity accountEntity, PortfolioDefinition portfolioDefinition) {
        MutableLiveData mPortfolioChartLiveData;
        MutableLiveData mPortfolioChartLiveData2;
        mPortfolioChartLiveData = portfolioDetailViewModel.getMPortfolioChartLiveData();
        T value = mPortfolioChartLiveData.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        PortfolioChartViewHolderModel portfolioChartViewHolderModel = (PortfolioChartViewHolderModel) value;
        mPortfolioChartLiveData2 = portfolioDetailViewModel.getMPortfolioChartLiveData();
        mPortfolioChartLiveData2.setValue(PortfolioChartViewHolderModel.cloneWithParams$default(portfolioChartViewHolderModel, null, null, null, null, PerformanceBenchmarkComparisonData.copy$default(portfolioChartViewHolderModel.getPerformanceBenchmarkComparisonData(), null, PerformanceBenchmarkComparisonData.InitialData.Loading.INSTANCE, null, null, null, null, null, null, 253, null), null, false, b.o, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(portfolioDetailViewModel), null, null, new PortfolioDetailViewModel$reloadChart$3$11$2(portfolioDetailViewModel, z, performanceType, accountEntity, portfolioDefinition, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invokeSuspend$lambda$16(PortfolioDetailViewModel portfolioDetailViewModel) {
        MutableLiveData mPortfolioChartLiveData;
        mPortfolioChartLiveData = portfolioDetailViewModel.getMPortfolioChartLiveData();
        T value = mPortfolioChartLiveData.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioChartViewHolderModel");
        portfolioDetailViewModel.fetchBenchmark(((PortfolioChartViewHolderModel) value).getPerformanceBenchmarkComparisonData().getSelectedBenchmarkCode());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadChart$3$14, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
        AnonymousClass14(Object obj) {
            super(2, obj, PortfolioDetailViewModel.class, "showInfoBottomSheet", "showInfoBottomSheet(Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke2(str, str2);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((PortfolioDetailViewModel) this.receiver).showInfoBottomSheet(p0, p1);
        }
    }
}
