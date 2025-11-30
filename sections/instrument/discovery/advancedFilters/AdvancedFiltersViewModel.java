package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AdvancedFiltersViewModel.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0014J\"\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\u0016\u0010%\u001a\u00020\u00102\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190'J\u0010\u0010(\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010*J\u0006\u0010+\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "saveStateJob", "Lkotlinx/coroutines/Job;", "loadFilters", "", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "saveStateToHandle", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersState;", "debouncedSaveStateToHandle", "onCleared", "onFilterChanged", "filterId", "", "option", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "isSelected", "", "onRangeChanged", "groupId", "min", "", "max", "saveCurrentSelection", "onApplyFilters", "onResetFilters", "groupIds", "", "onOpenCta", "group", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "onScreenDismissed", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdvancedFiltersViewModel extends ViewModel {
    private static final String KEY_APPLIED_VALUES = "applied_values";
    private static final String KEY_WORKING_VALUES = "working_values";
    private final MutableStateFlow<AdvancedFilterViewState> _state;
    private Job saveStateJob;
    private final SavedStateHandle savedStateHandle;
    private final StateFlow<AdvancedFilterViewState> state;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<List<AdvancedFilterGroup>> ALL_FILTERS$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List ALL_FILTERS_delegate$lambda$7;
            ALL_FILTERS_delegate$lambda$7 = AdvancedFiltersViewModel.ALL_FILTERS_delegate$lambda$7();
            return ALL_FILTERS_delegate$lambda$7;
        }
    });
    private static final Lazy<List<AdvancedFilterGroup>> STOCK_FILTERS$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List STOCK_FILTERS_delegate$lambda$8;
            STOCK_FILTERS_delegate$lambda$8 = AdvancedFiltersViewModel.STOCK_FILTERS_delegate$lambda$8();
            return STOCK_FILTERS_delegate$lambda$8;
        }
    });
    private static final Lazy<List<AdvancedFilterGroup>> ETF_FILTERS$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List ETF_FILTERS_delegate$lambda$9;
            ETF_FILTERS_delegate$lambda$9 = AdvancedFiltersViewModel.ETF_FILTERS_delegate$lambda$9();
            return ETF_FILTERS_delegate$lambda$9;
        }
    });
    private static final Lazy<List<AdvancedFilterGroup>> BOND_FILTERS$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List BOND_FILTERS_delegate$lambda$12;
            BOND_FILTERS_delegate$lambda$12 = AdvancedFiltersViewModel.BOND_FILTERS_delegate$lambda$12();
            return BOND_FILTERS_delegate$lambda$12;
        }
    });

    public AdvancedFiltersViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        MutableStateFlow<AdvancedFilterViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(AdvancedFilterViewState.Loading.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* compiled from: AdvancedFiltersViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel$Companion;", "", "<init>", "()V", "KEY_WORKING_VALUES", "", "KEY_APPLIED_VALUES", "ALL_FILTERS", "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "getALL_FILTERS$app_playStoreRelease", "()Ljava/util/List;", "ALL_FILTERS$delegate", "Lkotlin/Lazy;", "STOCK_FILTERS", "getSTOCK_FILTERS$app_playStoreRelease", "STOCK_FILTERS$delegate", "ETF_FILTERS", "getETF_FILTERS$app_playStoreRelease", "ETF_FILTERS$delegate", "BOND_FILTERS", "getBOND_FILTERS$app_playStoreRelease", "BOND_FILTERS$delegate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<AdvancedFilterGroup> getALL_FILTERS$app_playStoreRelease() {
            return (List) AdvancedFiltersViewModel.ALL_FILTERS$delegate.getValue();
        }

        public final List<AdvancedFilterGroup> getSTOCK_FILTERS$app_playStoreRelease() {
            return (List) AdvancedFiltersViewModel.STOCK_FILTERS$delegate.getValue();
        }

        public final List<AdvancedFilterGroup> getETF_FILTERS$app_playStoreRelease() {
            return (List) AdvancedFiltersViewModel.ETF_FILTERS$delegate.getValue();
        }

        public final List<AdvancedFilterGroup> getBOND_FILTERS$app_playStoreRelease() {
            return (List) AdvancedFiltersViewModel.BOND_FILTERS$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ALL_FILTERS_delegate$lambda$7() {
        return CollectionsKt.listOf((Object[]) new AdvancedFilterGroup[]{new AdvancedFilterGroup.MarketCap(null, 1, null), new AdvancedFilterGroup.AssetClass(null, 1, null), new AdvancedFilterGroup.Sector(null, 1, null), new AdvancedFilterGroup.Region(null, 1, null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List STOCK_FILTERS_delegate$lambda$8() {
        return CollectionsKt.listOf((Object[]) new AdvancedFilterGroup[]{new AdvancedFilterGroup.MarketCap(null, 1, null), new AdvancedFilterGroup.DividendYeld(null, 1, null), new AdvancedFilterGroup.PeRatio(null, 1, null), new AdvancedFilterGroup.Beta(null, 1, null), new AdvancedFilterGroup.Sector(null, 1, null), new AdvancedFilterGroup.Region(null, 1, null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ETF_FILTERS_delegate$lambda$9() {
        return CollectionsKt.listOf((Object[]) new AdvancedFilterGroup[]{new AdvancedFilterGroup.Fees(null, 1, null), new AdvancedFilterGroup.EtfTypes(null, 1, null), new AdvancedFilterGroup.MarketCap(null, 1, null), new AdvancedFilterGroup.Ter(null, 1, null), new AdvancedFilterGroup.AssetClass(null, 1, null), new AdvancedFilterGroup.Issuer(null, 1, null), new AdvancedFilterGroup.Sector(null, 1, null), new AdvancedFilterGroup.Region(null, 1, null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List BOND_FILTERS_delegate$lambda$12() {
        AdvancedFilterGroup[] advancedFilterGroupArr = new AdvancedFilterGroup[9];
        advancedFilterGroupArr[0] = new AdvancedFilterGroup.BondType(null, 1, null);
        advancedFilterGroupArr[1] = new AdvancedFilterGroup.AnnualInterest(null, 1, null);
        advancedFilterGroupArr[2] = new AdvancedFilterGroup.YeldMaturity(null, 1, null);
        advancedFilterGroupArr[3] = new AdvancedFilterGroup.CouponType(null, 1, null);
        advancedFilterGroupArr[4] = new AdvancedFilterGroup.CouponFrequency(null, 1, null);
        advancedFilterGroupArr[5] = new AdvancedFilterGroup.BondMaturity(null, 1, null);
        advancedFilterGroupArr[6] = new AdvancedFilterGroup.BondIssuer(null, 1, null);
        List<BreakdownIdType> listOf = CollectionsKt.listOf((Object[]) new BreakdownIdType[]{BreakdownIdType.Finance, BreakdownIdType.NonCorporate});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        for (BreakdownIdType breakdownIdType : listOf) {
            arrayList.add(new AdvancedFilter.MultiChip(breakdownIdType, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType, Criteria.Sector)));
        }
        advancedFilterGroupArr[7] = new AdvancedFilterGroup.Sector(arrayList);
        List<BreakdownIdType> listOf2 = CollectionsKt.listOf(BreakdownIdType.Eurozone);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf2, 10));
        for (BreakdownIdType breakdownIdType2 : listOf2) {
            arrayList2.add(new AdvancedFilter.MultiChip(breakdownIdType2, PortfolioAnalyticsUtils.INSTANCE.toLabel(breakdownIdType2, Criteria.Geography)));
        }
        advancedFilterGroupArr[8] = new AdvancedFilterGroup.Region(arrayList2);
        return CollectionsKt.listOf((Object[]) advancedFilterGroupArr);
    }

    public final StateFlow<AdvancedFilterViewState> getState() {
        return this.state;
    }

    public final void loadFilters(AssetTypeEntity assetType) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AdvancedFiltersViewModel$loadFilters$1(this, assetType, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveStateToHandle(AdvancedFiltersState state) {
        this.savedStateHandle.set(KEY_WORKING_VALUES, state.getWorkingValues());
        this.savedStateHandle.set(KEY_APPLIED_VALUES, state.getAppliedValues());
    }

    private final void debouncedSaveStateToHandle(AdvancedFiltersState state) {
        Job launch$default;
        Job job = this.saveStateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AdvancedFiltersViewModel$debouncedSaveStateToHandle$1(this, state, null), 3, null);
        this.saveStateJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Job job = this.saveStateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void onFilterChanged(String filterId, AdvancedFilter<?> option, boolean isSelected) {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Intrinsics.checkNotNullParameter(option, "option");
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (!(filtersReady instanceof AdvancedFilterViewState.Loading) && !(filtersReady instanceof AdvancedFilterViewState.Error)) {
                if (!(filtersReady instanceof AdvancedFilterViewState.FiltersReady)) {
                    throw new NoWhenBranchMatchedException();
                }
                AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) filtersReady).getFilterState();
                AdvancedFiltersState copy$default = AdvancedFiltersState.copy$default(filterState, null, AdvancedFiltersViewModelKt.withSelection(filterState.getWorkingValues(), filterId, option.getId(), isSelected), null, 5, null);
                debouncedSaveStateToHandle(copy$default);
                filtersReady = new AdvancedFilterViewState.FiltersReady(copy$default, null, 2, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }

    public final void onRangeChanged(String groupId, float min, float max) {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (!(filtersReady instanceof AdvancedFilterViewState.Loading) && !(filtersReady instanceof AdvancedFilterViewState.Error)) {
                if (!(filtersReady instanceof AdvancedFilterViewState.FiltersReady)) {
                    throw new NoWhenBranchMatchedException();
                }
                AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) filtersReady).getFilterState();
                AdvancedFiltersState copy$default = AdvancedFiltersState.copy$default(filterState, null, AdvancedFiltersViewModelKt.withRange(filterState.getWorkingValues(), groupId, min, max), null, 5, null);
                debouncedSaveStateToHandle(copy$default);
                filtersReady = new AdvancedFilterViewState.FiltersReady(copy$default, null, 2, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }

    public final void saveCurrentSelection() {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        Job job = this.saveStateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (filtersReady instanceof AdvancedFilterViewState.FiltersReady) {
                AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) filtersReady).getFilterState();
                AdvancedFiltersState copy$default = AdvancedFiltersState.copy$default(filterState, null, null, filterState.getWorkingValues(), 3, null);
                saveStateToHandle(copy$default);
                filtersReady = new AdvancedFilterViewState.FiltersReady(copy$default, null, 2, null);
            } else if (!(filtersReady instanceof AdvancedFilterViewState.Loading) && !(filtersReady instanceof AdvancedFilterViewState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }

    public final void onApplyFilters() {
        saveCurrentSelection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onResetFilters$default(AdvancedFiltersViewModel advancedFiltersViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        advancedFiltersViewModel.onResetFilters(list);
    }

    public final void onResetFilters(List<String> groupIds) {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        LinkedHashMap emptyMap;
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (!(filtersReady instanceof AdvancedFilterViewState.Loading) && !(filtersReady instanceof AdvancedFilterViewState.Error)) {
                if (!(filtersReady instanceof AdvancedFilterViewState.FiltersReady)) {
                    throw new NoWhenBranchMatchedException();
                }
                AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) filtersReady).getFilterState();
                if (!groupIds.isEmpty()) {
                    Map<String, FilterValue> workingValues = filterState.getWorkingValues();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, FilterValue> entry : workingValues.entrySet()) {
                        if (!groupIds.contains(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    emptyMap = linkedHashMap;
                } else {
                    emptyMap = MapsKt.emptyMap();
                }
                AdvancedFiltersState copy$default = AdvancedFiltersState.copy$default(filterState, null, emptyMap, null, 5, null);
                saveStateToHandle(copy$default);
                filtersReady = new AdvancedFilterViewState.FiltersReady(copy$default, null, 2, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }

    public final void onOpenCta(AdvancedFilterGroup group) {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (filtersReady instanceof AdvancedFilterViewState.FiltersReady) {
                filtersReady = AdvancedFilterViewState.FiltersReady.copy$default((AdvancedFilterViewState.FiltersReady) filtersReady, null, group, 1, null);
            } else if (!(filtersReady instanceof AdvancedFilterViewState.Error) && !Intrinsics.areEqual(filtersReady, AdvancedFilterViewState.Loading.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }

    public final void onScreenDismissed() {
        AdvancedFilterViewState value;
        AdvancedFilterViewState.FiltersReady filtersReady;
        Job job = this.saveStateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<AdvancedFilterViewState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            filtersReady = value;
            if (filtersReady instanceof AdvancedFilterViewState.FiltersReady) {
                AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) filtersReady).getFilterState();
                if (filterState.getHasUnappliedChanges()) {
                    AdvancedFiltersState copy$default = AdvancedFiltersState.copy$default(filterState, null, filterState.getAppliedValues(), null, 5, null);
                    saveStateToHandle(copy$default);
                    filtersReady = new AdvancedFilterViewState.FiltersReady(copy$default, null, 2, null);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, filtersReady));
    }
}
