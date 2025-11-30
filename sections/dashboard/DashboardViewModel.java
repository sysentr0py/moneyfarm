package com.moneyfarm.sections.dashboard;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.mappers.user.PlatformMapper;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import com.prof18.rssparser.RssParser;
import com.prof18.rssparser.model.RssItem;
import defpackage.isNotAttached;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: DashboardViewModel.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u0002002\b\b\u0001\u00102\u001a\u00020\u0011J\r\u00103\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u00104J\u0006\u00105\u001a\u000200J\u0006\u00106\u001a\u000200J\u0006\u00107\u001a\u00020\u0014J\u0006\u00108\u001a\u000200J\u0006\u00109\u001a\u000200J\u0006\u0010:\u001a\u000200J\u0006\u0010;\u001a\u00020<J\u0016\u0010=\u001a\u00020\u00142\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0?H\u0002J\u0006\u0010@\u001a\u000200J\u001e\u0010A\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u00010C2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002000EJ\u000e\u0010F\u001a\u0002002\u0006\u0010G\u001a\u00020*J\u0012\u0010H\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020I0?H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00198F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00198F¢\u0006\u0006\u001a\u0004\b'\u0010\u001bR\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006K"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "rssParser", "Lcom/prof18/rssparser/RssParser;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "platformMapper", "Lcom/moneyfarm/data/mappers/user/PlatformMapper;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/Datamanager;Lcom/prof18/rssparser/RssParser;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/data/mappers/user/PlatformMapper;)V", "mLatestArticle", "Lcom/prof18/rssparser/model/RssItem;", "mCurrentItemId", "", "Ljava/lang/Integer;", "mThemeVariantChanged", "", "mUserLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "userLiveData", "Landroidx/lifecycle/LiveData;", "getUserLiveData", "()Landroidx/lifecycle/LiveData;", "mBlogNotificationStatusLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "blogNotificationStatusLivaData", "getBlogNotificationStatusLivaData", "mCanAskForReviewLiveData", "canAskForReviewLiveData", "getCanAskForReviewLiveData", "mShowAdvisoryCartLiveEvent", "Lcom/hadilq/liveevent/LiveEvent;", "", "showAdvisoryCartLiveEvent", "getShowAdvisoryCartLiveEvent", "_dashboardVariantFlow", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;", "dashboardVariantFlow", "Lkotlinx/coroutines/flow/Flow;", "getDashboardVariantFlow", "()Lkotlinx/coroutines/flow/Flow;", "checkNewBlogArticles", "", "setCurrentItemId", "id", "getCurrentItemId", "()Ljava/lang/Integer;", "setThemeVariantChanged", "resetThemeVariantChanged", "isThemeVariantChanged", "setBlogOpen", "showAdvisoryCartModal", "getUser", "getPlatform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "hasNewArticles", "articles", "", "canAskForReview", "checkForJustSignedUp", "landingRoute", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "continuation", "Lkotlin/Function0;", "onDashboardVariantReceived", "variant", "listHasOverallPositivePerformance", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DashboardViewModel extends MfViewModel {
    public static final String BLOG_LIMIT_PARAMS = "&start=0&items=1";
    private final Channel<AppRoute.RouteToDashboard.VariantType> _dashboardVariantFlow;
    private final Flow<AppRoute.RouteToDashboard.VariantType> dashboardVariantFlow;
    private final Datamanager dataManager;
    private final MutableLiveData<LiveDataResult<Boolean>> mBlogNotificationStatusLiveData;
    private final MutableLiveData<Boolean> mCanAskForReviewLiveData;
    private Integer mCurrentItemId;
    private RssItem mLatestArticle;
    private final LiveEvent<String> mShowAdvisoryCartLiveEvent;
    private boolean mThemeVariantChanged;
    private final MutableLiveData<UserEntity> mUserLiveData;
    private final PlatformMapper platformMapper;
    private final PreferencesManager preferencesManager;
    private final RssParser rssParser;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    public DashboardViewModel(UserDataSource userDataSource, Datamanager dataManager, RssParser rssParser, PreferencesManager preferencesManager, PlatformMapper platformMapper) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(rssParser, "rssParser");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(platformMapper, "platformMapper");
        this.userDataSource = userDataSource;
        this.dataManager = dataManager;
        this.rssParser = rssParser;
        this.preferencesManager = preferencesManager;
        this.platformMapper = platformMapper;
        this.mUserLiveData = new MutableLiveData<>();
        this.mBlogNotificationStatusLiveData = new MutableLiveData<>();
        this.mCanAskForReviewLiveData = new MutableLiveData<>();
        this.mShowAdvisoryCartLiveEvent = new LiveEvent<>();
        Channel<AppRoute.RouteToDashboard.VariantType> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._dashboardVariantFlow = Channel$default;
        this.dashboardVariantFlow = FlowKt.receiveAsFlow(Channel$default);
    }

    public final LiveData<UserEntity> getUserLiveData() {
        return this.mUserLiveData;
    }

    public final LiveData<LiveDataResult<Boolean>> getBlogNotificationStatusLivaData() {
        return this.mBlogNotificationStatusLiveData;
    }

    public final LiveData<Boolean> getCanAskForReviewLiveData() {
        return this.mCanAskForReviewLiveData;
    }

    public final LiveData<String> getShowAdvisoryCartLiveEvent() {
        return this.mShowAdvisoryCartLiveEvent;
    }

    public final Flow<AppRoute.RouteToDashboard.VariantType> getDashboardVariantFlow() {
        return this.dashboardVariantFlow;
    }

    public final void checkNewBlogArticles() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DashboardViewModel$checkNewBlogArticles$1(this, null), 3, null);
    }

    public final void setCurrentItemId(int id) {
        Integer num = this.mCurrentItemId;
        if (num == null || num.intValue() != id) {
            resetThemeVariantChanged();
        }
        this.mCurrentItemId = Integer.valueOf(id);
    }

    /* renamed from: getCurrentItemId, reason: from getter */
    public final Integer getMCurrentItemId() {
        return this.mCurrentItemId;
    }

    public final void setThemeVariantChanged() {
        this.mThemeVariantChanged = true;
    }

    public final void resetThemeVariantChanged() {
        this.mThemeVariantChanged = false;
    }

    /* renamed from: isThemeVariantChanged, reason: from getter */
    public final boolean getMThemeVariantChanged() {
        return this.mThemeVariantChanged;
    }

    public final void setBlogOpen() {
        Date publicationDate;
        RssItem rssItem = this.mLatestArticle;
        if (rssItem != null && (publicationDate = isNotAttached.getPublicationDate(rssItem)) != null) {
            this.preferencesManager.setDateLatestArticleWatched(publicationDate);
        }
        this.mBlogNotificationStatusLiveData.postValue(new LiveDataResult.Success(false));
    }

    public final void showAdvisoryCartModal() {
        String str;
        LiveEvent<String> liveEvent = this.mShowAdvisoryCartLiveEvent;
        if (DevelopmentToolsKt.isFlavor(Flavor.QaDev, Flavor.QaStaging, Flavor.Staging)) {
            str = "https://app-test.moneyfarm.com/it/cart";
        } else {
            str = "https://app.moneyfarm.com/it/cart";
        }
        liveEvent.setValue(str);
    }

    public final void getUser() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DashboardViewModel$getUser$1(this, null), 3, null);
    }

    public final PlatformEntity getPlatform() {
        return this.platformMapper.mapFrom(this.dataManager.getPlatform());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasNewArticles(List<RssItem> articles) {
        RssItem rssItem = (RssItem) CollectionsKt.firstOrNull((List) articles);
        if (rssItem != null) {
            this.mLatestArticle = rssItem;
            Date dateLatestArticleWatched = this.preferencesManager.getDateLatestArticleWatched();
            Date publicationDate = isNotAttached.getPublicationDate(rssItem);
            if ((publicationDate != null ? publicationDate.getTime() : 0L) > (dateLatestArticleWatched != null ? dateLatestArticleWatched.getTime() : 0L)) {
                return true;
            }
        }
        return false;
    }

    public final void canAskForReview() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DashboardViewModel$canAskForReview$1(this, null), 3, null);
    }

    public final void checkForJustSignedUp(AppRoute.RouteTo landingRoute, Function0<Unit> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        if (this.preferencesManager.getJustSignedUp()) {
            this.preferencesManager.removeJustSignedUp();
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DashboardViewModel$checkForJustSignedUp$1(this, landingRoute, null), 3, null);
        } else {
            continuation.invoke();
        }
    }

    public final void onDashboardVariantReceived(AppRoute.RouteToDashboard.VariantType variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardDeeplink())) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DashboardViewModel$onDashboardVariantReceived$1(this, variant, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean listHasOverallPositivePerformance(List<? extends PortfolioDefinition> list) {
        if (list.isEmpty()) {
            return false;
        }
        List<? extends PortfolioDefinition> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        for (PortfolioDefinition portfolioDefinition : list2) {
            if (portfolioDefinition.getNetContribution().doubleValue() < 500.0d || portfolioDefinition.getMarketValue().doubleValue() <= portfolioDefinition.getNetContribution().doubleValue()) {
                return false;
            }
        }
        return true;
    }
}
