package com.moneyfarm.sections.portfolioanalytics.portfolioinsight;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.BreakdownDetail;
import com.moneyfarm.domain.entities.portfolio.BreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.BreakdownItemEntity;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.model.PortfolioFilterUIModel;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PortfolioInsightViewModel.kt */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010*\u001a\u00020\u001cH\u0002J\u000f\u0010+\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020(2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010/\u001a\u00020(2\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u00020(J\u0006\u00103\u001a\u000201J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000405J\u0016\u00106\u001a\b\u0012\u0004\u0012\u000207052\u0006\u0010*\u001a\u00020\u001cH\u0002J&\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:0!052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<05J(\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020>0!052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@05H\u0002Jd\u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020>0!052\f\u0010B\u001a\b\u0012\u0004\u0012\u000207052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020@052\u0006\u0010\u001b\u001a\u00020\u001c2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020E\u0018\u00010D¢\u0006\u0002\bF2\b\b\u0002\u0010G\u001a\u00020$H\u0002¢\u0006\u0002\u0010HJ\b\u0010I\u001a\u0004\u0018\u00010\u0004J\f\u0010J\u001a\u00020\u0004*\u00020KH\u0002J\u001c\u0010L\u001a\r\u0012\u0004\u0012\u00020E0D¢\u0006\u0002\bF*\u00020KH\u0002¢\u0006\u0002\u0010MJ\f\u0010N\u001a\u00020\u001c*\u000201H\u0002J\f\u0010O\u001a\u00020\u0004*\u00020\u001cH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00148F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\u001f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030!\u0012\u0004\u0012\u00020\u00120 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006P"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/PortfolioInsightViewModel;", "Landroidx/lifecycle/ViewModel;", "portfolioIds", "", "", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "portfolioRepository", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Ljava/util/Set;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/domain/repository/PortfolioRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "_resultFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "resultFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getResultFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_portfolioFilterUIModelFlow", "Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/model/PortfolioFilterUIModel;", "portfolioFilterUIModelFlow", "getPortfolioFilterUIModelFlow", "selectedCriteria", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "breakdownJob", "Lkotlinx/coroutines/Job;", "cachedBreakdown", "", "Lkotlin/Pair;", "privateModeFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getPrivateModeFlow", "()Lkotlinx/coroutines/flow/Flow;", "breakdown", "", "portfoliosId", "criteria", "refreshBreakdown", "()Lkotlin/Unit;", "setSelectedPortfolioIds", "ids", "setSelectedCriteria", "criteriaIndex", "", "onErrorRetry", "getSelectedCriteria", "supportedCriteria", "", "getCategory", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "getListByCategory", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "data", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownEntity;", "getListUIBreakdownAssetClass", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "listBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownItemEntity;", "getListUIBreakdownByCategory", "typeList", "categoryColor", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "showBorder", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/Criteria;Lkotlin/jvm/functions/Function2;Z)Ljava/util/List;", "getFooter", "toTitle", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "toColor", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;)Lkotlin/jvm/functions/Function2;", "toCriteria", "segmentTitle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioInsightViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PortfolioFilterUIModel> _portfolioFilterUIModelFlow;
    private final MutableStateFlow<LiveDataResult<PortfolioBreakdownEntity>> _resultFlow;
    private Job breakdownJob;
    private final Map<Pair<Criteria, Set<String>>, PortfolioBreakdownEntity> cachedBreakdown;
    private final PortfolioRepository portfolioRepository;
    private final PreferencesManager preferencesManager;
    private final StateFlow<LiveDataResult<PortfolioBreakdownEntity>> resultFlow;
    private Criteria selectedCriteria;
    private final UserDataSource userDataSource;

    /* compiled from: PortfolioInsightViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Criteria.values().length];
            try {
                iArr[Criteria.AssetClass.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Criteria.AssetType.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Criteria.Sector.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Criteria.Geography.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Criteria.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioCommons.Category.values().length];
            try {
                iArr2[PortfolioCommons.Category.Bonds.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioCommons.Category.Equity.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PortfolioCommons.Category.Other.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public PortfolioInsightViewModel(Set<String> portfolioIds, PreferencesManager preferencesManager, PortfolioRepository portfolioRepository, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(portfolioIds, "portfolioIds");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(portfolioRepository, "portfolioRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.preferencesManager = preferencesManager;
        this.portfolioRepository = portfolioRepository;
        this.userDataSource = userDataSource;
        MutableStateFlow<LiveDataResult<PortfolioBreakdownEntity>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._resultFlow = MutableStateFlow;
        this.resultFlow = FlowKt.asStateFlow(MutableStateFlow);
        this._portfolioFilterUIModelFlow = StateFlowKt.MutableStateFlow(null);
        this.selectedCriteria = Criteria.AssetType;
        this.cachedBreakdown = new LinkedHashMap();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(portfolioIds, null), 3, null);
    }

    public final StateFlow<LiveDataResult<PortfolioBreakdownEntity>> getResultFlow() {
        return this.resultFlow;
    }

    public final StateFlow<PortfolioFilterUIModel> getPortfolioFilterUIModelFlow() {
        return this._portfolioFilterUIModelFlow;
    }

    public final Flow<Boolean> getPrivateModeFlow() {
        return this.preferencesManager.getPrivateModeFlow();
    }

    /* compiled from: PortfolioInsightViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$1", f = "PortfolioInsightViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<String> $portfolioIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Set<String> set, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$portfolioIds = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$portfolioIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            Object value;
            PortfolioFilterUIModel portfolioFilterUIModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = PortfolioInsightViewModel.this.getUserDataSource().getAccounts(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<AccountEntity> list = (List) ((Either) obj).getOrNull();
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (AccountEntity accountEntity : list) {
                    CollectionsKt.addAll(arrayList2, accountEntity.getSupportsInsights() ? accountEntity.getPortfolioPreviews() : CollectionsKt.emptyList());
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            PortfolioInsightViewModel.this.selectedCriteria = Criteria.AssetType;
            MutableStateFlow mutableStateFlow = PortfolioInsightViewModel.this._portfolioFilterUIModelFlow;
            Set<String> set = this.$portfolioIds;
            do {
                value = mutableStateFlow.getValue();
                if (arrayList != null) {
                    ArrayList arrayList3 = arrayList;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((AccountEntity.PortfolioPreview) it.next()).getId());
                    }
                    portfolioFilterUIModel = new PortfolioFilterUIModel(CollectionsKt.intersect(arrayList4, set), arrayList);
                } else {
                    portfolioFilterUIModel = null;
                }
            } while (!mutableStateFlow.compareAndSet(value, portfolioFilterUIModel));
            PortfolioInsightViewModel.this.refreshBreakdown();
            return Unit.INSTANCE;
        }
    }

    private final void breakdown(Set<String> portfoliosId, Criteria criteria) {
        Job launch$default;
        Job job = this.breakdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Pair pair = TuplesKt.to(criteria, portfoliosId);
        PortfolioBreakdownEntity portfolioBreakdownEntity = this.cachedBreakdown.get(pair);
        if (portfolioBreakdownEntity == null) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioInsightViewModel$breakdown$2$1(this, portfoliosId, criteria, pair, null), 3, null);
            this.breakdownJob = launch$default;
        } else {
            this._resultFlow.tryEmit(new LiveDataResult.Success(portfolioBreakdownEntity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit refreshBreakdown() {
        PortfolioFilterUIModel value = this._portfolioFilterUIModelFlow.getValue();
        if (value == null) {
            return null;
        }
        breakdown(value.getActualSelectedIds(), this.selectedCriteria);
        return Unit.INSTANCE;
    }

    public final void setSelectedPortfolioIds(Set<String> ids) {
        PortfolioFilterUIModel value;
        PortfolioFilterUIModel portfolioFilterUIModel;
        Intrinsics.checkNotNullParameter(ids, "ids");
        MutableStateFlow<PortfolioFilterUIModel> mutableStateFlow = this._portfolioFilterUIModelFlow;
        do {
            value = mutableStateFlow.getValue();
            portfolioFilterUIModel = value;
        } while (!mutableStateFlow.compareAndSet(value, portfolioFilterUIModel != null ? PortfolioFilterUIModel.copy$default(portfolioFilterUIModel, ids, null, 2, null) : null));
        refreshBreakdown();
    }

    public final void setSelectedCriteria(int criteriaIndex) {
        if (this.selectedCriteria.ordinal() == criteriaIndex) {
            return;
        }
        this.selectedCriteria = toCriteria(criteriaIndex);
        refreshBreakdown();
    }

    public final void onErrorRetry() {
        refreshBreakdown();
    }

    public final int getSelectedCriteria() {
        return this.selectedCriteria.ordinal();
    }

    public final List<String> supportedCriteria() {
        EnumEntries<Criteria> entries = Criteria.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((Criteria) obj) != Criteria.Unknown) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(segmentTitle((Criteria) it.next()));
        }
        return arrayList3;
    }

    private final List<BreakdownIdType> getCategory(Criteria criteria) {
        EnumEntries<BreakdownIdType> entries = BreakdownIdType.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((BreakdownIdType) obj).filterByCriteria(criteria)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Pair<Double, BorderedListData>> getListByCategory(List<BreakdownEntity> data) {
        List<Pair<Double, BorderedListData.Item>> listUIBreakdownByCategory$default;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((BreakdownEntity) obj).getCriteriaId() == this.selectedCriteria) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((BreakdownEntity) it.next()).getBreakdown());
        }
        ArrayList arrayList3 = arrayList2;
        if (WhenMappings.$EnumSwitchMapping$0[this.selectedCriteria.ordinal()] == 1) {
            listUIBreakdownByCategory$default = getListUIBreakdownAssetClass(arrayList3);
        } else {
            listUIBreakdownByCategory$default = getListUIBreakdownByCategory$default(this, getCategory(this.selectedCriteria), arrayList3, this.selectedCriteria, null, false, 24, null);
        }
        List<Pair<Double, BorderedListData.Item>> list = listUIBreakdownByCategory$default;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            Object first = pair.getFirst();
            Function2<Composer, Integer, Color> borderColor = ((BorderedListData.Item) pair.getSecond()).getBorderColor();
            if (borderColor == null) {
                borderColor = PortfolioAnalyticsUtils.INSTANCE.getFALLBACK_COLOR();
            }
            arrayList4.add(TuplesKt.to(first, new BorderedListData.WrapperItem(borderColor, CollectionsKt.listOf(BorderedListData.Item.m12292copytmvHTy4$default((BorderedListData.Item) pair.getSecond(), BorderedListData.Item.Style.Primary, null, null, null, null, null, null, null, 246, null)))));
        }
        return arrayList4;
    }

    private final List<Pair<Double, BorderedListData.Item>> getListUIBreakdownAssetClass(List<BreakdownItemEntity> listBreakdown) {
        Object next;
        PortfolioInsightViewModel portfolioInsightViewModel = this;
        EnumEntries<PortfolioCommons.Category> entries = PortfolioCommons.Category.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (PortfolioCommons.Category category : entries) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listBreakdown) {
                if (PortfolioCommons.Asset.INSTANCE.asset(((BreakdownItemEntity) obj).getId().getKey()).getCategory() == category) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            List<BreakdownIdType> category2 = portfolioInsightViewModel.getCategory(portfolioInsightViewModel.selectedCriteria);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : category2) {
                if (PortfolioCommons.Asset.INSTANCE.asset(((BreakdownIdType) obj2).getKey()).getCategory() == category) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = arrayList3;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it = arrayList6.iterator();
            while (it.hasNext()) {
                arrayList7.add(Double.valueOf(((BreakdownItemEntity) it.next()).getMarketValuePercentage().doubleValue()));
            }
            Iterator it2 = arrayList7.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                while (it2.hasNext()) {
                    next = Double.valueOf(((Number) next).doubleValue() + ((Number) it2.next()).doubleValue());
                }
            } else {
                next = null;
            }
            Double d = (Double) next;
            double doubleValue = d != null ? d.doubleValue() : 0.0d;
            Function2<? super Composer, ? super Integer, Color> color = doubleValue > 0.0d ? portfolioInsightViewModel.toColor(category) : new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$getListUIBreakdownAssetClass$1$categoryColor$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m20449invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20449invokeWaAFU9c(Composer composer, int i) {
                    composer.startReplaceGroup(-295417680);
                    ComposerKt.sourceInformation(composer, "C165@7075L6:PortfolioInsightViewModel.kt#sztf3v");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-295417680, i, -1, "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel.getListUIBreakdownAssetClass.<anonymous>.<anonymous> (PortfolioInsightViewModel.kt:165)");
                    }
                    long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12585getLight0d7_KjU;
                }
            };
            Double valueOf = Double.valueOf(doubleValue);
            BorderedListData.Item.Style style = BorderedListData.Item.Style.Secondary;
            String title = portfolioInsightViewModel.toTitle(category);
            String formatPercentage$default = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(doubleValue), false, 2, null);
            List<Pair<Double, BorderedListData.Item>> listUIBreakdownByCategory = portfolioInsightViewModel.getListUIBreakdownByCategory(arrayList5, arrayList3, portfolioInsightViewModel.selectedCriteria, color, false);
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listUIBreakdownByCategory, 10));
            Iterator<T> it3 = listUIBreakdownByCategory.iterator();
            while (it3.hasNext()) {
                arrayList8.add((BorderedListData.Item) ((Pair) it3.next()).getSecond());
            }
            arrayList.add(TuplesKt.to(valueOf, new BorderedListData.Item(style, title, formatPercentage$default, color, null, null, null, arrayList8, b.p, null)));
            portfolioInsightViewModel = this;
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$getListUIBreakdownAssetClass$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t2).getFirst(), (Double) ((Pair) t).getFirst());
            }
        });
    }

    static /* synthetic */ List getListUIBreakdownByCategory$default(PortfolioInsightViewModel portfolioInsightViewModel, List list, List list2, Criteria criteria, Function2 function2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            function2 = null;
        }
        Function2 function22 = function2;
        if ((i & 16) != 0) {
            z = true;
        }
        return portfolioInsightViewModel.getListUIBreakdownByCategory(list, list2, criteria, function22, z);
    }

    private final List<Pair<Double, BorderedListData.Item>> getListUIBreakdownByCategory(List<? extends BreakdownIdType> typeList, List<BreakdownItemEntity> data, Criteria selectedCriteria, Function2<? super Composer, ? super Integer, Color> categoryColor, boolean showBorder) {
        Object next;
        Iterator it;
        Pair pair;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = typeList.iterator();
        while (it2.hasNext()) {
            BreakdownIdType breakdownIdType = (BreakdownIdType) it2.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : data) {
                if (((BreakdownItemEntity) obj).getId() == breakdownIdType) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.isEmpty()) {
                it = it2;
                pair = null;
            } else {
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Double.valueOf(((BreakdownItemEntity) it3.next()).getMarketValuePercentage().doubleValue()));
                }
                Iterator it4 = arrayList5.iterator();
                if (it4.hasNext()) {
                    next = it4.next();
                    while (it4.hasNext()) {
                        next = Double.valueOf(((Number) next).doubleValue() + ((Number) it4.next()).doubleValue());
                    }
                } else {
                    next = null;
                }
                Double d = (Double) next;
                double doubleValue = d != null ? d.doubleValue() : 0.0d;
                PortfolioInsightViewModel$getListUIBreakdownByCategory$1$color$1 color = categoryColor == null ? doubleValue == 0.0d ? new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$getListUIBreakdownByCategory$1$color$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20450invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20450invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(1591788520);
                        ComposerKt.sourceInformation(composer, "C198@8458L6:PortfolioInsightViewModel.kt#sztf3v");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1591788520, i, -1, "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel.getListUIBreakdownByCategory.<anonymous>.<anonymous> (PortfolioInsightViewModel.kt:198)");
                        }
                        long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12585getLight0d7_KjU;
                    }
                } : PortfolioAnalyticsUtils.INSTANCE.toColor(breakdownIdType, selectedCriteria) : categoryColor;
                ArrayList arrayList6 = new ArrayList();
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    List<BreakdownDetail> details = ((BreakdownItemEntity) it5.next()).getDetails();
                    if (details == null) {
                        details = CollectionsKt.emptyList();
                    }
                    CollectionsKt.addAll(arrayList6, details);
                }
                List<BreakdownDetail> sortedWith = CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$getListUIBreakdownByCategory$lambda$24$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((BreakdownDetail) t2).getWeight().doubleValue()), Double.valueOf(((BreakdownDetail) t).getWeight().doubleValue()));
                    }
                });
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
                for (BreakdownDetail breakdownDetail : sortedWith) {
                    arrayList7.add(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, breakdownDetail.getInstrument().getName(), MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(breakdownDetail.getWeight().doubleValue()), false, 2, null), null, Illustration.Url.m11306constructorimpl(breakdownDetail.getInstrument().getLogo()), Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(InstrumentUtilsKt.getLogoPlaceholderRes(breakdownDetail.getInstrument()))), null, null, 200, null));
                    it2 = it2;
                    color = color;
                }
                it = it2;
                pair = TuplesKt.to(Double.valueOf(doubleValue), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType, selectedCriteria), MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(doubleValue), false, 2, null), showBorder ? color : null, null, null, new BorderedListData.Action.Expandable(false), arrayList7, 48, null));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            it2 = it;
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$getListUIBreakdownByCategory$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t2).getFirst(), (Double) ((Pair) t).getFirst());
            }
        });
    }

    public final String getFooter() {
        Set<String> userSelectedIds;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15670getPortfolioInsightDisclaimerJxLJQgU(), new MfSParam[0]);
        PortfolioFilterUIModel value = this._portfolioFilterUIModelFlow.getValue();
        if (value == null || (userSelectedIds = value.getUserSelectedIds()) == null || !userSelectedIds.isEmpty()) {
            return null;
        }
        return m12700smithersCeaDx_A;
    }

    private final String toTitle(PortfolioCommons.Category category) {
        String m13043getAssetclassCategoryBondsTitleJxLJQgU;
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$1[category.ordinal()];
        if (i == 1) {
            m13043getAssetclassCategoryBondsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13043getAssetclassCategoryBondsTitleJxLJQgU();
        } else if (i == 2) {
            m13043getAssetclassCategoryBondsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13044getAssetclassCategoryEquityTitleJxLJQgU();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            m13043getAssetclassCategoryBondsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15666getPortfolioInsightAssetClassOtherJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m13043getAssetclassCategoryBondsTitleJxLJQgU, new MfSParam[0]);
    }

    private final Function2<Composer, Integer, Color> toColor(PortfolioCommons.Category category) {
        int i = WhenMappings.$EnumSwitchMapping$1[category.ordinal()];
        if (i == 1) {
            return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$toColor$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m20451invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20451invokeWaAFU9c(Composer composer, int i2) {
                    composer.startReplaceGroup(1620164712);
                    ComposerKt.sourceInformation(composer, "C236@10365L6:PortfolioInsightViewModel.kt#sztf3v");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1620164712, i2, -1, "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel.toColor.<anonymous> (PortfolioInsightViewModel.kt:236)");
                    }
                    long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12414getMain0d7_KjU;
                }
            };
        }
        if (i == 2) {
            return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$toColor$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                    return Color.m6094boximpl(m20452invokeWaAFU9c(composer, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20452invokeWaAFU9c(Composer composer, int i2) {
                    composer.startReplaceGroup(-886446433);
                    ComposerKt.sourceInformation(composer, "C240@10481L6:PortfolioInsightViewModel.kt#sztf3v");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-886446433, i2, -1, "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel.toColor.<anonymous> (PortfolioInsightViewModel.kt:240)");
                    }
                    long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return m12422getMain0d7_KjU;
                }
            };
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$toColor$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20453invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20453invokeWaAFU9c(Composer composer, int i2) {
                composer.startReplaceGroup(-86871904);
                ComposerKt.sourceInformation(composer, "C244@10598L6:PortfolioInsightViewModel.kt#sztf3v");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-86871904, i2, -1, "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel.toColor.<anonymous> (PortfolioInsightViewModel.kt:244)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Criteria toCriteria(int i) {
        return (Criteria) Criteria.getEntries().get(i);
    }

    private final String segmentTitle(Criteria criteria) {
        int i = WhenMappings.$EnumSwitchMapping$0[criteria.ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15698getPortfolioInsightSegmentAssetClassJxLJQgU(), new MfSParam[0]);
        }
        if (i == 2) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15701getPortfolioInsightSegmentTypeJxLJQgU(), new MfSParam[0]);
        }
        if (i == 3) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15700getPortfolioInsightSegmentSectorJxLJQgU(), new MfSParam[0]);
        }
        if (i == 4) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15699getPortfolioInsightSegmentGeographyJxLJQgU(), new MfSParam[0]);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
    }
}
