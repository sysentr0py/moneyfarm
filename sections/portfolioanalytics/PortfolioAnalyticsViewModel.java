package com.moneyfarm.sections.portfolioanalytics;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute;
import com.moneyfarm.sections.portfolioanalytics.models.PortfolioAnalyticsChipsUiState;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PortfolioAnalyticsViewModel.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001=B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\"\u001a\u00020#2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u000e\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*J&\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0018\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/0,J\f\u00102\u001a\u00020\u001f*\u000203H\u0002J\u0014\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020#07J\u0016\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d¨\u0006>"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel;", "Landroidx/lifecycle/ViewModel;", "portfolioIds", "", "", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Ljava/util/Set;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "title", "getTitle", "()Ljava/lang/String;", "filterSheetTitle", "getFilterSheetTitle", "filterSheetApplyCtaLabel", "getFilterSheetApplyCtaLabel", "filterSheetResetCtaLabel", "getFilterSheetResetCtaLabel", "_selectedPortfolioIdsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedPortfolioIdsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedPortfolioIdsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_chipsUiStateFlow", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState;", "chipsUiStateFlow", "getChipsUiStateFlow", "setSelectedPortfolioIds", "", "togglePortfolioSelection", "id", "clearFilters", "trackScreenInsights", "onChipSelected", "chipIndex", "", "getPieChartData", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "data", "Lkotlin/Pair;", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "initialState", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$Companion;", "getExploreCardData", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "onClick", "Lkotlin/Function0;", "onAction", "context", "Landroid/content/Context;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel$PortfolioAnalyticsAction;", "PortfolioAnalyticsAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAnalyticsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PortfolioAnalyticsChipsUiState> _chipsUiStateFlow;
    private final MutableStateFlow<Set<String>> _selectedPortfolioIdsFlow;
    private final AppRouter appRouter;
    private final StateFlow<PortfolioAnalyticsChipsUiState> chipsUiStateFlow;
    private final StateFlow<Set<String>> selectedPortfolioIdsFlow;
    private final Trackers trackers;

    public PortfolioAnalyticsViewModel(Set<String> portfolioIds, AppRouter appRouter, Trackers trackers) {
        Intrinsics.checkNotNullParameter(portfolioIds, "portfolioIds");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.appRouter = appRouter;
        this.trackers = trackers;
        MutableStateFlow<Set<String>> MutableStateFlow = StateFlowKt.MutableStateFlow(portfolioIds);
        this._selectedPortfolioIdsFlow = MutableStateFlow;
        this.selectedPortfolioIdsFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<PortfolioAnalyticsChipsUiState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState(PortfolioAnalyticsChipsUiState.INSTANCE));
        this._chipsUiStateFlow = MutableStateFlow2;
        this.chipsUiStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        trackers.trackEvent(new TrackableEvent.PortfolioAnalyticsViewed());
    }

    public final AppRouter getAppRouter() {
        return this.appRouter;
    }

    public final Trackers getTrackers() {
        return this.trackers;
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15702getPortfolioInsightTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getFilterSheetTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15676getPortfolioInsightFilterTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getFilterSheetApplyCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15672getPortfolioInsightFilterButtonApplyJxLJQgU(), new MfSParam[0]);
    }

    public final String getFilterSheetResetCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15673getPortfolioInsightFilterButtonResetFilterJxLJQgU(), new MfSParam[0]);
    }

    public final StateFlow<Set<String>> getSelectedPortfolioIdsFlow() {
        return this.selectedPortfolioIdsFlow;
    }

    public final StateFlow<PortfolioAnalyticsChipsUiState> getChipsUiStateFlow() {
        return this.chipsUiStateFlow;
    }

    public final void setSelectedPortfolioIds(Set<String> portfolioIds) {
        Intrinsics.checkNotNullParameter(portfolioIds, "portfolioIds");
        MutableStateFlow<Set<String>> mutableStateFlow = this._selectedPortfolioIdsFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), portfolioIds));
    }

    public final void togglePortfolioSelection(String id) {
        Set<String> value;
        Set<String> plus;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<Set<String>> mutableStateFlow = this._selectedPortfolioIdsFlow;
        do {
            value = mutableStateFlow.getValue();
            Set<String> set = value;
            if (set.contains(id)) {
                plus = SetsKt.minus(set, id);
            } else {
                plus = SetsKt.plus(set, id);
            }
        } while (!mutableStateFlow.compareAndSet(value, plus));
    }

    public final void clearFilters() {
        MutableStateFlow<Set<String>> mutableStateFlow = this._selectedPortfolioIdsFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), SetsKt.emptySet()));
    }

    public final void trackScreenInsights() {
        Trackers.trackScreen$default(this.trackers, TrackableScreen.Insights, null, null, null, 8, null);
    }

    public final void onChipSelected(int chipIndex) {
        PortfolioAnalyticsChipsUiState value;
        PortfolioAnalyticsChipsUiState portfolioAnalyticsChipsUiState;
        PortfolioAnalyticsChipsUiState.PreviousSelected previousSelected;
        MutableStateFlow<PortfolioAnalyticsChipsUiState> mutableStateFlow = this._chipsUiStateFlow;
        do {
            value = mutableStateFlow.getValue();
            portfolioAnalyticsChipsUiState = value;
            Iterator<PortfolioAnalyticsChipsUiState.ChipUiState> it = portfolioAnalyticsChipsUiState.getChips().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().getSelected()) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != chipIndex) {
                if (chipIndex > i) {
                    previousSelected = PortfolioAnalyticsChipsUiState.PreviousSelected.Left;
                } else {
                    previousSelected = PortfolioAnalyticsChipsUiState.PreviousSelected.Right;
                }
                PortfolioAnalyticsChipsUiState.PreviousSelected previousSelected2 = previousSelected;
                List<PortfolioAnalyticsChipsUiState.ChipUiState> chips = portfolioAnalyticsChipsUiState.getChips();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chips, 10));
                int i2 = 0;
                for (Object obj : chips) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(PortfolioAnalyticsChipsUiState.ChipUiState.copy$default((PortfolioAnalyticsChipsUiState.ChipUiState) obj, null, chipIndex == i2, previousSelected2, null, null, 25, null));
                    i2 = i3;
                }
                portfolioAnalyticsChipsUiState = portfolioAnalyticsChipsUiState.copy(arrayList);
            }
        } while (!mutableStateFlow.compareAndSet(value, portfolioAnalyticsChipsUiState));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.moneyfarm.ds.composables.models.PieChartData] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<PieChartData> getPieChartData(List<? extends Pair<Double, ? extends BorderedListData>> data) {
        Pair pair;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it = data.iterator();
        while (true) {
            if (it.hasNext()) {
                Pair pair2 = (Pair) it.next();
                if (((Number) pair2.getFirst()).doubleValue() > 0.0d) {
                    BorderedListData borderedListData = (BorderedListData) pair2.getSecond();
                    if (borderedListData instanceof BorderedListData.WrapperItem) {
                        BorderedListData.WrapperItem wrapperItem = (BorderedListData.WrapperItem) borderedListData;
                        BorderedListData.Item item = (BorderedListData.Item) CollectionsKt.firstOrNull((List) wrapperItem.getItems());
                        if (item != null) {
                            pair = TuplesKt.to(item, wrapperItem.getBorderColor());
                            if (pair != null) {
                                BorderedListData.Item item2 = (BorderedListData.Item) pair.component1();
                                r2 = new PieChartData(item2.getLabel(), "", item2.getValue(), ((Number) pair2.getFirst()).doubleValue(), (Function2) pair.component2());
                            }
                        }
                        pair = null;
                        if (pair != null) {
                        }
                    } else {
                        if (!(borderedListData instanceof BorderedListData.Item)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Function2<Composer, Integer, Color> borderColor = ((BorderedListData.Item) borderedListData).getBorderColor();
                        if (borderColor != null) {
                            pair = TuplesKt.to(borderedListData, borderColor);
                            if (pair != null) {
                            }
                        }
                        pair = null;
                        if (pair != null) {
                        }
                    }
                }
                if (r2 != null) {
                    arrayList.add(r2);
                }
            } else {
                ArrayList arrayList2 = arrayList;
                r2 = arrayList2.isEmpty() ? null : arrayList2;
                return r2 == null ? PortfolioAnalyticsUtils.INSTANCE.getEMPTY_PIE_CHART_DATA() : r2;
            }
        }
    }

    private final PortfolioAnalyticsChipsUiState initialState(PortfolioAnalyticsChipsUiState.Companion companion) {
        return new PortfolioAnalyticsChipsUiState(CollectionsKt.listOf((Object[]) new PortfolioAnalyticsChipsUiState.ChipUiState[]{new PortfolioAnalyticsChipsUiState.ChipUiState(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13362getDashboardInvestmentBreakdownTitleJxLJQgU(), new MfSParam[0]), true, null, PortfolioAnalyticsRoute.ProductDistribution.INSTANCE, CollectionsKt.emptyList()), new PortfolioAnalyticsChipsUiState.ChipUiState(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15686getPortfolioInsightPortfolioBreakdownJxLJQgU(), new MfSParam[0]), false, null, PortfolioAnalyticsRoute.PortfolioInsight.INSTANCE, CollectionsKt.listOf(PortfolioAnalyticsChipsUiState.Action.PortfolioInsightFilters))}));
    }

    public final ActionCardRow getExploreCardData(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new ActionCardRow(new ActionCardInteraction.Chevron(onClick), new ActionCardImage.Left(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("coins-01"))), false, 2, null), new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13894getGenericActionExploreTitleJxLJQgU(), new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13893getGenericActionExploreTextJxLJQgU(), new MfSParam[0]), null, null, null, b.p, null);
    }

    public final void onAction(Context context, PortfolioAnalyticsAction action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof PortfolioAnalyticsAction.NavigateToExplore)) {
            throw new NoWhenBranchMatchedException();
        }
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.RouteToExplore(false, 1, null), false, 4, null);
    }

    /* compiled from: PortfolioAnalyticsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel$PortfolioAnalyticsAction;", "Landroid/os/Parcelable;", "NavigateToExplore", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel$PortfolioAnalyticsAction$NavigateToExplore;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface PortfolioAnalyticsAction extends Parcelable {

        /* compiled from: PortfolioAnalyticsViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel$PortfolioAnalyticsAction$NavigateToExplore;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel$PortfolioAnalyticsAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToExplore implements PortfolioAnalyticsAction {
            public static final int $stable = 0;
            public static final NavigateToExplore INSTANCE = new NavigateToExplore();
            public static final Parcelable.Creator<NavigateToExplore> CREATOR = new Creator();

            /* compiled from: PortfolioAnalyticsViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToExplore> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToExplore.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToExplore[] newArray(int i) {
                    return new NavigateToExplore[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToExplore)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -942561814;
            }

            public String toString() {
                return "NavigateToExplore";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToExplore() {
            }
        }
    }
}
