package com.moneyfarm.sections.thematics.fragments.portfolioSelector;

import android.view.View;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolioUnlock.UnlockPortfolioCtaAction;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.thematics.ThematicUtilsKt;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioSelectorModel;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.UIPortfolio;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PortfolioSelectorViewModel.kt */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002NOB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J4\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0\u00172\b\u0010.\u001a\u0004\u0018\u00010/2\b\b\u0002\u00100\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u00010$J@\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\b\u00102\u001a\u0004\u0018\u00010$H\u0002J\f\u00106\u001a\u000201*\u00020\u0011H\u0007J\u0010\u00107\u001a\u0002012\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u0002012\u0006\u00108\u001a\u000209H\u0002J \u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/H\u0002JP\u0010?\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00122\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u0002012\u0006\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020I2\u0006\u0010.\u001a\u00020/H\u0002J\u0006\u0010J\u001a\u00020,J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u0017H\u0002J\f\u0010G\u001a\u000201*\u00020MH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000e\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u000fj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006P"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "portfolioRecommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "additionalInformationUseCase", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase;", "monthlyContributionsUseCase", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/MonthlyContributionsUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase;Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/MonthlyContributionsUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "portfoliosComparator", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "Lkotlin/Comparator;", "mPortfolios", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioSelectorModel;", "portfoliosFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPortfoliosFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mRouteTo", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper;", "routeTo", "getRouteTo", "()Lcom/hadilq/liveevent/LiveEvent;", "getHeaderTitle", "", "getHeaderMarkdown", "lastSatellites", "getLastSatellites", "()Ljava/util/List;", "setLastSatellites", "(Ljava/util/List;)V", "fetchPortfolios", "", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "thematicThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "forceReload", "", "portfolioId", "filterPortfolios", "accounts", "portfolios", "isPortfolioEligibleToThemes", "portfolioHasThemes", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;", "portfolioIsCash", "createFakePortfolio", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio;", "portfolio", "account", "getUIPortfolio", "modelPortfolioWithThemes", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "recommendationWithThemes", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "performances", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio$UIPerformance;", "isEligible", "isSuitable", "performancesAfterRaw", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "navigateToExplore", "getSupportedTimeHorizons", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity$AvailablePortfolio;", "RoutingWrapper", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioSelectorViewModel extends MfViewModel {

    @Deprecated
    public static final int ESTIMATE_YEARS_IN_THE_FUTURE = 10;
    private final AdditionalInformationUseCase additionalInformationUseCase;
    private List<String> lastSatellites;
    private final MutableStateFlow<LiveDataResult<List<PortfolioSelectorModel>>> mPortfolios;
    private final LiveEvent<RoutingWrapper> mRouteTo;
    private final MonthlyContributionsUseCase monthlyContributionsUseCase;
    private final PortfolioRecommendationRepository portfolioRecommendationRepository;
    private final Comparator<Pair<PortfolioEntity, AccountEntity>> portfoliosComparator;
    private final Trackers trackers;
    private final UserDataSource userDataSource;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public PortfolioSelectorViewModel(UserDataSource userDataSource, PortfolioRecommendationRepository portfolioRecommendationRepository, AdditionalInformationUseCase additionalInformationUseCase, MonthlyContributionsUseCase monthlyContributionsUseCase, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(portfolioRecommendationRepository, "portfolioRecommendationRepository");
        Intrinsics.checkNotNullParameter(additionalInformationUseCase, "additionalInformationUseCase");
        Intrinsics.checkNotNullParameter(monthlyContributionsUseCase, "monthlyContributionsUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userDataSource = userDataSource;
        this.portfolioRecommendationRepository = portfolioRecommendationRepository;
        this.additionalInformationUseCase = additionalInformationUseCase;
        this.monthlyContributionsUseCase = monthlyContributionsUseCase;
        this.trackers = trackers;
        this.portfoliosComparator = ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable portfoliosComparator$lambda$0;
                portfoliosComparator$lambda$0 = PortfolioSelectorViewModel.portfoliosComparator$lambda$0(PortfolioSelectorViewModel.this, (Pair) obj);
                return portfoliosComparator$lambda$0;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable portfoliosComparator$lambda$1;
                portfoliosComparator$lambda$1 = PortfolioSelectorViewModel.portfoliosComparator$lambda$1((Pair) obj);
                return portfoliosComparator$lambda$1;
            }
        }, new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Comparable portfoliosComparator$lambda$2;
                portfoliosComparator$lambda$2 = PortfolioSelectorViewModel.portfoliosComparator$lambda$2((Pair) obj);
                return portfoliosComparator$lambda$2;
            }
        });
        this.mPortfolios = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this.mRouteTo = new LiveEvent<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable portfoliosComparator$lambda$0(PortfolioSelectorViewModel portfolioSelectorViewModel, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return Boolean.valueOf(!portfolioSelectorViewModel.isPortfolioEligibleToThemes((PortfolioEntity) pair.component1()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable portfoliosComparator$lambda$1(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return Integer.valueOf(((AccountEntity) pair.component2()).getProduct().getInvestmentType().getOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable portfoliosComparator$lambda$2(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((PortfolioEntity) pair.component1()).getName();
    }

    /* compiled from: PortfolioSelectorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper;", "", "FlowRouting", "AppRouting", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper$AppRouting;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper$FlowRouting;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface RoutingWrapper {

        /* compiled from: PortfolioSelectorViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper$FlowRouting;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper;", "route", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "<init>", "(Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;)V", "getRoute", "()Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class FlowRouting implements RoutingWrapper {
            public static final int $stable = 8;
            private final ThematicsAction route;

            public FlowRouting(ThematicsAction route) {
                Intrinsics.checkNotNullParameter(route, "route");
                this.route = route;
            }

            public final ThematicsAction getRoute() {
                return this.route;
            }
        }

        /* compiled from: PortfolioSelectorViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper$AppRouting;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$RoutingWrapper;", "route", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteTo;)V", "getRoute", "()Lcom/moneyfarm/router/AppRoute$RouteTo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class AppRouting implements RoutingWrapper {
            public static final int $stable = 0;
            private final AppRoute.RouteTo route;

            public AppRouting(AppRoute.RouteTo route) {
                Intrinsics.checkNotNullParameter(route, "route");
                this.route = route;
            }

            public final AppRoute.RouteTo getRoute() {
                return this.route;
            }
        }
    }

    public final StateFlow<LiveDataResult<List<PortfolioSelectorModel>>> getPortfoliosFlow() {
        return this.mPortfolios;
    }

    public final LiveEvent<RoutingWrapper> getRouteTo() {
        return this.mRouteTo;
    }

    public final String getHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17420getThematicsPageSelectPortfolioHeaderSubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeaderMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17419getThematicsPageSelectPortfolioHeaderMarkdownJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, 10));
    }

    public final List<String> getLastSatellites() {
        return this.lastSatellites;
    }

    public final void setLastSatellites(List<String> list) {
        this.lastSatellites = list;
    }

    public static /* synthetic */ void fetchPortfolios$default(PortfolioSelectorViewModel portfolioSelectorViewModel, List list, PortfolioConstraintAmountRange portfolioConstraintAmountRange, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        portfolioSelectorViewModel.fetchPortfolios(list, portfolioConstraintAmountRange, z, str);
    }

    public final void fetchPortfolios(List<String> satellites, PortfolioConstraintAmountRange thematicThreshold, boolean forceReload, String portfolioId) {
        Intrinsics.checkNotNullParameter(satellites, "satellites");
        if (!Intrinsics.areEqual(satellites, this.lastSatellites) || forceReload) {
            this.lastSatellites = CollectionsKt.toList(satellites);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PortfolioSelectorViewModel$fetchPortfolios$1(this, thematicThreshold, portfolioId, satellites, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Pair<PortfolioEntity, AccountEntity>> filterPortfolios(List<AccountEntity> accounts, List<PortfolioEntity> portfolios, String portfolioId) {
        Object obj;
        ArrayList<PortfolioEntity> arrayList = new ArrayList();
        for (Object obj2 : portfolios) {
            PortfolioEntity portfolioEntity = (PortfolioEntity) obj2;
            if (!portfolioHasThemes(portfolioEntity.getRecommendation()) && !portfolioIsCash(portfolioEntity.getRecommendation())) {
                if (portfolioId != null ? Intrinsics.areEqual(portfolioId, portfolioEntity.getId()) : true) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (PortfolioEntity portfolioEntity2 : arrayList) {
            Iterator<T> it = accounts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((AccountEntity) obj).getId(), portfolioEntity2.getAccount().getId())) {
                    break;
                }
            }
            AccountEntity accountEntity = (AccountEntity) obj;
            Pair pair = accountEntity != null ? TuplesKt.to(portfolioEntity2, accountEntity) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, this.portfoliosComparator);
    }

    public final boolean isPortfolioEligibleToThemes(PortfolioEntity portfolioEntity) {
        Intrinsics.checkNotNullParameter(portfolioEntity, "<this>");
        return portfolioEntity.getRecommendation().getRiskLevel() >= 3 && portfolioEntity.getRecommendation().getInvestmentAllocation() == InvestmentAllocationEntity.Managed && portfolioEntity.getSuitabilityStatus().isSuitable() && portfolioEntity.getTimeHorizonYears() >= 2;
    }

    private final boolean portfolioHasThemes(PortfolioEntity.Recommendation recommendation) {
        return !recommendation.getSatellites().isEmpty();
    }

    private final boolean portfolioIsCash(PortfolioEntity.Recommendation recommendation) {
        return recommendation.getInvestmentStyle() == InvestmentStyleEntity.Cash;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIPortfolio createFakePortfolio(PortfolioEntity portfolio, AccountEntity account, PortfolioConstraintAmountRange thematicThreshold) {
        return getUIPortfolio(portfolio, account, new ModelPortfolioEntity("", 1, 1, Double.valueOf(0.05d), Double.valueOf(0.1d), InvestmentAllocationEntity.Managed, InvestmentStyleEntity.Classic, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList()), new PortfolioRecommendationsEntity("recommendation-id", CollectionsKt.emptyList()), new UIPortfolio.UIPerformance(100000.0d, 100000.0d, 2000.0d, 0.22d, 5000.0d, 10000.0d), false, false, new ModelPortfolioEntity.ExpectedPerformances(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList()), thematicThreshold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIPortfolio getUIPortfolio(final PortfolioEntity portfolio, AccountEntity account, final ModelPortfolioEntity modelPortfolioWithThemes, final PortfolioRecommendationsEntity recommendationWithThemes, UIPortfolio.UIPerformance performances, boolean isEligible, final boolean isSuitable, final ModelPortfolioEntity.ExpectedPerformances performancesAfterRaw, final PortfolioConstraintAmountRange thematicThreshold) {
        String id = portfolio.getId();
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17431getThematicsPageSelectPortfolioPortfolioLevelJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, portfolio.getRecommendation().getRiskLevel()), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, portfolio.getMaxPortfolioLevels().intValue()), new MfSParam(MfSParam.Key.Name.INSTANCE, account.getProduct().getInvestmentType().name()));
        String name = portfolio.getName();
        float floatValue = thematicThreshold.getMin().floatValue();
        double max = Math.max(performances.getMarketValue(), thematicThreshold.getMin().doubleValue()) + (performances.getMonthlyContributions() * MenuKt.InTransitionDuration);
        MfS.Companion companion = MfS.INSTANCE;
        MfSSmithersKey.Companion companion2 = MfSSmithersKey.INSTANCE;
        return new UIPortfolio(id, m12700smithersCeaDx_A, name, floatValue, isEligible, performances, companion.m12700smithersCeaDx_A(isEligible ? companion2.m17425getThematicsPageSelectPortfolioPortfolioCtaNextJxLJQgU() : companion2.m17426getThematicsPageSelectPortfolioPortfolioCtaUnlockJxLJQgU(), new MfSParam[0]), isEligible ? new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioSelectorViewModel.getUIPortfolio$lambda$7(PortfolioSelectorViewModel.this, portfolio, thematicThreshold, recommendationWithThemes, modelPortfolioWithThemes, performancesAfterRaw, view);
            }
        } : new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioSelectorViewModel.getUIPortfolio$lambda$9(PortfolioSelectorViewModel.this, isSuitable, portfolio, thematicThreshold, view);
            }
        }, max, account.getProduct().getInvestmentType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUIPortfolio$lambda$7(PortfolioSelectorViewModel portfolioSelectorViewModel, PortfolioEntity portfolioEntity, PortfolioConstraintAmountRange portfolioConstraintAmountRange, PortfolioRecommendationsEntity portfolioRecommendationsEntity, ModelPortfolioEntity modelPortfolioEntity, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, View view) {
        portfolioSelectorViewModel.trackers.trackEvent(new TrackableEvent.ThematicPortfolioSelection(isNotAttached.bigDecimal(Double.valueOf(ThematicUtilsKt.getPortfolioValue(portfolioEntity))).compareTo(portfolioConstraintAmountRange.getMin()) >= 0));
        portfolioSelectorViewModel.mRouteTo.setValue(new RoutingWrapper.FlowRouting(new ThematicsAction.ConfirmPortfolio(portfolioEntity, portfolioRecommendationsEntity, modelPortfolioEntity, expectedPerformances)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUIPortfolio$lambda$9(PortfolioSelectorViewModel portfolioSelectorViewModel, boolean z, PortfolioEntity portfolioEntity, PortfolioConstraintAmountRange portfolioConstraintAmountRange, View view) {
        portfolioSelectorViewModel.trackers.trackEvent(new TrackableEvent.OpenPortfolioUnlock(z));
        portfolioSelectorViewModel.userDataSource.clearPortfolio(portfolioEntity.getId());
        LiveEvent<RoutingWrapper> liveEvent = portfolioSelectorViewModel.mRouteTo;
        String id = portfolioEntity.getId();
        double portfolioValue = ThematicUtilsKt.getPortfolioValue(portfolioEntity);
        int riskLevel = portfolioEntity.getRecommendation().getRiskLevel();
        InvestmentAllocationEntity investmentAllocation = portfolioEntity.getRecommendation().getInvestmentAllocation();
        for (TimeHorizonEntity timeHorizonEntity : portfolioSelectorViewModel.getSupportedTimeHorizons()) {
            if (timeHorizonEntity.getYearRange().contains(portfolioEntity.getTimeHorizonYears())) {
                liveEvent.setValue(new RoutingWrapper.AppRouting(new AppRoute.RouteToUnlockPortfolio(id, portfolioValue, riskLevel, z, investmentAllocation, timeHorizonEntity, UnlockPortfolioCtaAction.GO_TO_RECOMMENDATION_REVIEW, portfolioConstraintAmountRange)));
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void navigateToExplore() {
        this.mRouteTo.setValue(new RoutingWrapper.AppRouting(new AppRoute.RouteToExplore(false, 1, null)));
    }

    private final List<TimeHorizonEntity> getSupportedTimeHorizons() {
        return CollectionsKt.listOf((Object[]) new TimeHorizonEntity[]{new TimeHorizonEntity.Short(2, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getSHORT()), new TimeHorizonEntity.Medium(6, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getMEDIUM()), new TimeHorizonEntity.Long(10, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuitable(PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio) {
        return !CollectionsKt.listOf((Object[]) new PortfolioSuitabilityTypeEntity[]{PortfolioSuitabilityTypeEntity.SuitableAggressive, PortfolioSuitabilityTypeEntity.UnsuitableAggressive, PortfolioSuitabilityTypeEntity.UnsuitableConservative}).contains(availablePortfolio.getStatus());
    }

    /* compiled from: PortfolioSelectorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorViewModel$Companion;", "", "<init>", "()V", "ESTIMATE_YEARS_IN_THE_FUTURE", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
