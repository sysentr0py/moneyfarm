package com.moneyfarm.sections.discoverisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.discoverisa.UiState;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: DiscoverIsaViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/DiscoverIsaViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/discoverisa/UiState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "SortedEntries", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DiscoverIsaViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UiState> _uiStateFlow;
    private final StateFlow<UiState> uiStateFlow;

    /* compiled from: DiscoverIsaViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SortedEntries.values().length];
            try {
                iArr[SortedEntries.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SortedEntries.ManagedPortfolios.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SortedEntries.ShareInvesting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DiscoverIsaViewModel() {
        UiState.Entry entry;
        Iterator it;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13625getDiscoverIsaTitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13624getDiscoverIsaSubtitleJxLJQgU(), new MfSParam[0]);
        EnumEntries<SortedEntries> entries = SortedEntries.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator it2 = entries.iterator();
        while (it2.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((SortedEntries) it2.next()).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    entry = new UiState.Entry(HugeIcons.INSTANCE.getIcon("user-account"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13620getDiscoverIsaEntryManagedPortfoliosTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13619getDiscoverIsaEntryManagedPortfoliosSubtitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaViewModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit _uiStateFlow$lambda$3$lambda$1;
                            _uiStateFlow$lambda$3$lambda$1 = DiscoverIsaViewModel._uiStateFlow$lambda$3$lambda$1(DiscoverIsaViewModel.this);
                            return _uiStateFlow$lambda$3$lambda$1;
                        }
                    });
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    entry = new UiState.Entry(HugeIcons.INSTANCE.getIcon("filter-vertical"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13622getDiscoverIsaEntryShareInvestingTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13621getDiscoverIsaEntryShareInvestingSubtitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaViewModel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit _uiStateFlow$lambda$3$lambda$2;
                            _uiStateFlow$lambda$3$lambda$2 = DiscoverIsaViewModel._uiStateFlow$lambda$3$lambda$2(DiscoverIsaViewModel.this);
                            return _uiStateFlow$lambda$3$lambda$2;
                        }
                    });
                }
                it = it2;
            } else {
                it = it2;
                entry = new UiState.Entry(HugeIcons.INSTANCE.getIcon("coins-01"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13618getDiscoverIsaEntryIsaCashTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13617getDiscoverIsaEntryIsaCashSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit _uiStateFlow$lambda$3$lambda$0;
                        _uiStateFlow$lambda$3$lambda$0 = DiscoverIsaViewModel._uiStateFlow$lambda$3$lambda$0(DiscoverIsaViewModel.this);
                        return _uiStateFlow$lambda$3$lambda$0;
                    }
                });
            }
            arrayList.add(entry);
            it2 = it;
        }
        ArrayList arrayList2 = arrayList;
        Date dateWithServerTimeStamp = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17354getTaxYearEndDateJxLJQgU(), new MfSParam[0]));
        UiState.Alert alert = null;
        if (dateWithServerTimeStamp != null) {
            dateWithServerTimeStamp = (dateWithServerTimeStamp.getTime() <= Calendar.getInstance().getTimeInMillis() || !FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardISABanner())) ? null : dateWithServerTimeStamp;
            if (dateWithServerTimeStamp != null) {
                alert = new UiState.Alert(new AlertStyle.Tip(null, 1, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13616getDiscoverIsaAlertCountdownJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Days.INSTANCE, MfTimeUtil.getCountDownValues$default(MfTimeUtil.INSTANCE, dateWithServerTimeStamp, null, 2, null).getDays())));
            }
        }
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, arrayList2, alert));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DiscoverIsaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/DiscoverIsaViewModel$SortedEntries;", "", "<init>", "(Ljava/lang/String;I)V", "ManagedPortfolios", "IsaCash", "ShareInvesting", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class SortedEntries {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SortedEntries[] $VALUES;
        public static final SortedEntries ManagedPortfolios = new SortedEntries("ManagedPortfolios", 0);
        public static final SortedEntries IsaCash = new SortedEntries("IsaCash", 1);
        public static final SortedEntries ShareInvesting = new SortedEntries("ShareInvesting", 2);

        private static final /* synthetic */ SortedEntries[] $values() {
            return new SortedEntries[]{ManagedPortfolios, IsaCash, ShareInvesting};
        }

        public static EnumEntries<SortedEntries> getEntries() {
            return $ENTRIES;
        }

        public static SortedEntries valueOf(String str) {
            return (SortedEntries) Enum.valueOf(SortedEntries.class, str);
        }

        public static SortedEntries[] values() {
            return (SortedEntries[]) $VALUES.clone();
        }

        private SortedEntries(String str, int i) {
        }

        static {
            SortedEntries[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _uiStateFlow$lambda$3$lambda$0(DiscoverIsaViewModel discoverIsaViewModel) {
        discoverIsaViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _uiStateFlow$lambda$3$lambda$1(DiscoverIsaViewModel discoverIsaViewModel) {
        discoverIsaViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _uiStateFlow$lambda$3$lambda$2(DiscoverIsaViewModel discoverIsaViewModel) {
        discoverIsaViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_XO, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    public final StateFlow<UiState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13623getDiscoverIsaSectionTitleJxLJQgU(), new MfSParam[0]);
    }
}
