package com.moneyfarm.router;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import app.screeb.sdk.Screeb;
import arrow.core.Either;
import com.moneyfarm.MfApplication;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.scopes.MainCoroutineScope;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.data.publicApi.InvestmentType;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.delegators.Route;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.router.DeepLink;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import defpackage.isNotAttached;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AppRouterImpl.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J,\u0010%\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*²\u0006\n\u0010+\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010-X\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/router/AppRouterImpl;", "Lcom/moneyfarm/ds/delegators/AppRouter;", "thematicThresholdUseCase", "Lkotlin/Lazy;", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "pensionRepository", "Lcom/moneyfarm/domain/repository/PensionRepository;", "pensionsUseCase", "Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", "sfMessagingManager", "Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "mainCoroutineScope", "Lcom/moneyfarm/core/scopes/MainCoroutineScope;", "<init>", "(Lkotlin/Lazy;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PensionRepository;Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;Lcom/moneyfarm/core/scopes/MainCoroutineScope;)V", "getStoryDeeplinkRoute", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "deeplink", "Lcom/moneyfarm/router/DeepLink$Stories;", "fromExternalIntent", "", "(Lcom/moneyfarm/router/DeepLink$Stories;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigateTo", "", "context", "Landroid/content/Context;", "routeTo", "Lcom/moneyfarm/ds/delegators/Route;", "canHandleDeepLink", "url", "", "handleDeepLink", "Landroidx/fragment/app/FragmentActivity;", "deepLink", "Lcom/moneyfarm/router/DeepLink;", "handleUri", "uri", "Landroid/net/Uri;", "fallbackOnExternalBrowser", "Companion", "app_playStoreRelease", "isRecurring", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppRouterImpl implements AppRouter {
    private final MainCoroutineScope mainCoroutineScope;
    private final PensionRepository pensionRepository;
    private final PensionsUseCase pensionsUseCase;
    private final SalesForceMessagingManager sfMessagingManager;
    private final Lazy<ThematicThresholdUseCase> thematicThresholdUseCase;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AppRouterImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PortfolioType.values().length];
            try {
                iArr[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioType.LIFE_INSURANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PortfolioType.PIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PortfolioType.SIPPv2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PortfolioType.SIPP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductEntity.values().length];
            try {
                iArr2[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ProductEntity.GiaAdviceAndExecution.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentType.values().length];
            try {
                iArr3[InvestmentType.LIFE_INSURANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public AppRouterImpl(Lazy<ThematicThresholdUseCase> thematicThresholdUseCase, UserDataSource userDataSource, PensionRepository pensionRepository, PensionsUseCase pensionsUseCase, SalesForceMessagingManager sfMessagingManager, MainCoroutineScope mainCoroutineScope) {
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(pensionRepository, "pensionRepository");
        Intrinsics.checkNotNullParameter(pensionsUseCase, "pensionsUseCase");
        Intrinsics.checkNotNullParameter(sfMessagingManager, "sfMessagingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineScope, "mainCoroutineScope");
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        this.userDataSource = userDataSource;
        this.pensionRepository = pensionRepository;
        this.pensionsUseCase = pensionsUseCase;
        this.sfMessagingManager = sfMessagingManager;
        this.mainCoroutineScope = mainCoroutineScope;
    }

    /* compiled from: AppRouterImpl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/router/AppRouterImpl$Companion;", "", "<init>", "()V", "handleModalRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "modalRoute", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "handlePendingRoute", "Landroid/content/Context;", "routeTo", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "handleDashboardRoutes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void handleModalRoute(FragmentActivity context, AppRoute.ModalRoute modalRoute) {
            Intrinsics.checkNotNullParameter(modalRoute, "modalRoute");
            if (context != null) {
                modalRoute.onHandleRoute(context);
            }
        }

        public final void handlePendingRoute(Context context, AppRoute.RouteTo routeTo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(routeTo, "routeTo");
            if (context instanceof Activity) {
                Application application = ((Activity) context).getApplication();
                MfApplication mfApplication = application instanceof MfApplication ? (MfApplication) application : null;
                if (mfApplication != null) {
                    mfApplication.setPendingRoute(routeTo);
                }
            }
        }

        public final void handleDashboardRoutes(Context context, AppRoute.RouteTo routeTo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(routeTo, "routeTo");
            handlePendingRoute(context, routeTo);
            if (context instanceof DashboardActivity) {
                ((DashboardActivity) context).handlePendingRoute();
            } else {
                DashboardActivity.INSTANCE.launch(context);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getStoryDeeplinkRoute(DeepLink.Stories stories, boolean z, Continuation<? super AppRoute.ModalRoute> continuation) {
        AppRouterImpl$getStoryDeeplinkRoute$1 appRouterImpl$getStoryDeeplinkRoute$1;
        int i;
        PlatformEntity platform;
        ProductIntroType productIntroType;
        UserEntity cachedUser;
        PlatformEntity platform2;
        PortfolioType portfolioType;
        PlatformEntity platform3;
        if (continuation instanceof AppRouterImpl$getStoryDeeplinkRoute$1) {
            appRouterImpl$getStoryDeeplinkRoute$1 = (AppRouterImpl$getStoryDeeplinkRoute$1) continuation;
            if ((appRouterImpl$getStoryDeeplinkRoute$1.label & Integer.MIN_VALUE) != 0) {
                appRouterImpl$getStoryDeeplinkRoute$1.label -= Integer.MIN_VALUE;
                Object obj = appRouterImpl$getStoryDeeplinkRoute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = appRouterImpl$getStoryDeeplinkRoute$1.label;
                AppRoute.ModalRouteProductIntroStories modalRouteProductIntroStories = null;
                r4 = null;
                AppRoute.ModalRouteLiquidityPlusStories modalRouteLiquidityPlusStories = null;
                modalRouteProductIntroStories = null;
                modalRouteProductIntroStories = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String storyType = stories.getStoryType();
                    if (storyType == null) {
                        return null;
                    }
                    int i2 = 0;
                    switch (storyType.hashCode()) {
                        case -1538047132:
                            if (!storyType.equals(BookACallContext.KEY_PRODUCT_DETAILS)) {
                                return null;
                            }
                            UserEntity cachedUser2 = this.userDataSource.cachedUser();
                            if (cachedUser2 != null && (platform = cachedUser2.getPlatform()) != null) {
                                String productDetailsType = stories.getProductDetailsType();
                                ProductIntroType[] values = ProductIntroType.values();
                                int length = values.length;
                                while (true) {
                                    if (i2 < length) {
                                        productIntroType = values[i2];
                                        ProductIntroType productIntroType2 = productIntroType;
                                        if (productDetailsType == null || !StringsKt.equals(productDetailsType, productIntroType2.getKey(), true)) {
                                            i2++;
                                        }
                                    } else {
                                        productIntroType = null;
                                    }
                                }
                                ProductIntroType productIntroType3 = productIntroType;
                                if (productIntroType3 != null) {
                                    modalRouteProductIntroStories = new AppRoute.ModalRouteProductIntroStories(productIntroType3, platform);
                                }
                            }
                            return modalRouteProductIntroStories;
                        case -510350007:
                            if (storyType.equals("life-insurance")) {
                                return new AppRoute.ModalRouteLifeInsuranceStories(false, stories.getOpenFlow(), 1, null);
                            }
                            return null;
                        case -190786980:
                            if (!storyType.equals("mf-advantages") || (cachedUser = this.userDataSource.cachedUser()) == null || (platform2 = cachedUser.getPlatform()) == null) {
                                return null;
                            }
                            String product = stories.getProduct();
                            if (product == null) {
                                return new AppRoute.ModalRouteMfAdvantagesStories(platform2);
                            }
                            PortfolioType[] values2 = PortfolioType.values();
                            int length2 = values2.length;
                            while (true) {
                                if (i2 < length2) {
                                    portfolioType = values2[i2];
                                    PortfolioType portfolioType2 = portfolioType;
                                    if (product == null || !StringsKt.equals(product, portfolioType2.getKey(), true)) {
                                        i2++;
                                    }
                                } else {
                                    portfolioType = null;
                                }
                            }
                            PortfolioType portfolioType3 = portfolioType;
                            return portfolioType3 != null ? new AppRoute.ModalRouteMfProductAdvantagesStories(platform2, portfolioType3) : null;
                        case 100729:
                            if (storyType.equals(InvestmentStyleKt.ESG_KEY)) {
                                return new AppRoute.ModalRouteEsgStories(false, 1, null);
                            }
                            return null;
                        case 3262413:
                            if (storyType.equals(InvestmentTypeKt.JISA_KEY)) {
                                return new AppRoute.ModalRouteJisaStories(false, 1, null);
                            }
                            return null;
                        case 14638314:
                            if (!storyType.equals("thematics")) {
                                return null;
                            }
                            ThematicThresholdUseCase value = this.thematicThresholdUseCase.getValue();
                            appRouterImpl$getStoryDeeplinkRoute$1.L$0 = stories;
                            appRouterImpl$getStoryDeeplinkRoute$1.Z$0 = z;
                            appRouterImpl$getStoryDeeplinkRoute$1.label = 1;
                            obj = value.invoke(appRouterImpl$getStoryDeeplinkRoute$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 284197013:
                            if (!storyType.equals("liquidity-plus")) {
                                return null;
                            }
                            UserEntity cachedUser3 = this.userDataSource.cachedUser();
                            if (cachedUser3 != null && (platform3 = cachedUser3.getPlatform()) != null) {
                                modalRouteLiquidityPlusStories = new AppRoute.ModalRouteLiquidityPlusStories(platform3, z ? null : stories.getPortfolioId(), false, 4, null);
                            }
                            return modalRouteLiquidityPlusStories;
                        case 1202744861:
                            if (storyType.equals("cash-recurring-investment")) {
                                return new AppRoute.ModalRouteRecurringInvestmentStories(false, 1, null);
                            }
                            return null;
                        default:
                            return null;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = appRouterImpl$getStoryDeeplinkRoute$1.Z$0;
                    stories = (DeepLink.Stories) appRouterImpl$getStoryDeeplinkRoute$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                PortfolioConstraintAmountRange portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) ((Either) obj).getOrNull();
                return portfolioConstraintAmountRange != null ? new AppRoute.ModalRouteThematicStory(portfolioConstraintAmountRange, stories.getOpenFlow(), false, 4, null) : null;
            }
        }
        appRouterImpl$getStoryDeeplinkRoute$1 = new AppRouterImpl$getStoryDeeplinkRoute$1(this, continuation);
        Object obj2 = appRouterImpl$getStoryDeeplinkRoute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = appRouterImpl$getStoryDeeplinkRoute$1.label;
        AppRoute.ModalRouteProductIntroStories modalRouteProductIntroStories2 = null;
        modalRouteLiquidityPlusStories = null;
        AppRoute.ModalRouteLiquidityPlusStories modalRouteLiquidityPlusStories2 = null;
        modalRouteProductIntroStories2 = null;
        modalRouteProductIntroStories2 = null;
        if (i != 0) {
        }
        PortfolioConstraintAmountRange portfolioConstraintAmountRange2 = (PortfolioConstraintAmountRange) ((Either) obj2).getOrNull();
        return portfolioConstraintAmountRange2 != null ? new AppRoute.ModalRouteThematicStory(portfolioConstraintAmountRange2, stories.getOpenFlow(), false, 4, null) : null;
    }

    @Override // com.moneyfarm.ds.delegators.AppRouter
    public void navigateTo(Context context, Route routeTo, boolean fromExternalIntent) {
        Intrinsics.checkNotNullParameter(routeTo, "routeTo");
        if (context != null && (routeTo instanceof AppRoute.RouteTo)) {
            if (DevelopmentToolsKt.isFlavor(Flavor.QaStaging)) {
                Log.i("AppRouterImpl", "navigateTo: " + routeTo);
            }
            BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new AppRouterImpl$navigateTo$1(this, routeTo, context, fromExternalIntent, null), 3, null);
        }
    }

    @Override // com.moneyfarm.ds.delegators.AppRouter
    public boolean canHandleDeepLink(String url, boolean fromExternalIntent) {
        return DeepLink.INSTANCE.parse(url) != null;
    }

    private static final void handleDeepLink$handleDashboardWithPendingRoute(AppRouterImpl appRouterImpl, FragmentActivity fragmentActivity, boolean z, DeepLink deepLink) {
        AppRoute.RouteToPortfolioDetailAsync routeToPortfolioDetailAsync;
        AppRoute.RouteToDashboard.VariantType variantType;
        if (deepLink instanceof DeepLink.Dashboard) {
            DeepLink.Dashboard dashboard = (DeepLink.Dashboard) deepLink;
            String portfolioId = dashboard.getPortfolioId();
            if (portfolioId != null) {
                routeToPortfolioDetailAsync = new AppRoute.RouteToPortfolioDetailAsync(portfolioId);
            } else {
                String variant = dashboard.getVariant();
                if (variant != null) {
                    AppRoute.RouteToDashboard.VariantType[] values = AppRoute.RouteToDashboard.VariantType.values();
                    int length = values.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            variantType = null;
                            break;
                        }
                        variantType = values[i];
                        AppRoute.RouteToDashboard.VariantType variantType2 = variantType;
                        if (variant != null && StringsKt.equals(variant, variantType2.getKey(), true)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    AppRoute.RouteToDashboard.VariantType variantType3 = variantType;
                    if (variantType3 != null) {
                        routeToPortfolioDetailAsync = new AppRoute.RouteToDashboard(variantType3);
                    }
                }
                routeToPortfolioDetailAsync = null;
            }
        } else {
            if (deepLink instanceof DeepLink.PortfolioDetails) {
                String portfolioId2 = ((DeepLink.PortfolioDetails) deepLink).getPortfolioId();
                routeToPortfolioDetailAsync = portfolioId2 != null ? new AppRoute.RouteToPortfolioDetailAsync(portfolioId2) : null;
            }
            routeToPortfolioDetailAsync = null;
        }
        if (routeToPortfolioDetailAsync != null) {
            INSTANCE.handleDashboardRoutes(fragmentActivity, routeToPortfolioDetailAsync);
        } else {
            appRouterImpl.navigateTo(fragmentActivity, new AppRoute.RouteToDashboard(null, 1, null), z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [com.moneyfarm.sections.productintro.ProductIntroType[]] */
    /* JADX WARN: Type inference failed for: r0v96, types: [com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity$Section[]] */
    /* JADX WARN: Type inference failed for: r15v30, types: [com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab[]] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.moneyfarm.data.publicApi.InvestmentType[]] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r8v3 */
    private final void handleDeepLink(FragmentActivity context, final DeepLink deepLink, boolean fromExternalIntent) {
        ProductIntroType productIntroType;
        ProductIntroType productIntroType2;
        PortfolioType portfolioType;
        AppRoute.RouteToFundingDetails routeToFundingDetails;
        ProductEntity productEntity;
        XOProductEntity fromProductEntity;
        AppRoute.RouteToProductList.Variant variant;
        PortfolioType portfolioType2;
        AppRoute.RouteToCreatePipSkipIntro routeToNewProductIntroPage;
        boolean z;
        ProductEntity productEntity2;
        if (deepLink instanceof DeepLink.Account) {
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToAccount(), false, 4, null);
            Unit unit = Unit.INSTANCE;
            return;
        }
        ProductEntity productEntity3 = null;
        if (deepLink instanceof DeepLink.Activities) {
            navigateTo(context, new AppRoute.RouteToActivities(null, 1, null), fromExternalIntent);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.AdviceCentre) {
            navigateTo(context, new AppRoute.RouteToAdviceCentre(), fromExternalIntent);
            Unit unit3 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.ApplyPromo) {
            navigateTo(context, new AppRoute.RouteToApplyPromo(((DeepLink.ApplyPromo) deepLink).getPromoCode()), fromExternalIntent);
            Unit unit4 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Blog) {
            navigateTo(context, new AppRoute.RouteToBlog(), fromExternalIntent);
            Unit unit5 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.BookAppointment) {
            DeepLink.BookAppointment bookAppointment = (DeepLink.BookAppointment) deepLink;
            navigateTo(context, new AppRoute.RouteToBookAppointment(bookAppointment.getContext(), bookAppointment.getReason()), fromExternalIntent);
            Unit unit6 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Cart) {
            navigateTo(context, new AppRoute.RouteToAdvisoryCart(), fromExternalIntent);
            Unit unit7 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Chat) {
            navigateTo(context, new AppRoute.RouteToChat(), fromExternalIntent);
            Unit unit8 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.ContactUs) {
            INSTANCE.handleModalRoute(context, new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null));
            Unit unit9 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.CreatePortfolio) {
            FragmentActivity fragmentActivity = context;
            DeepLink.CreatePortfolio createPortfolio = (DeepLink.CreatePortfolio) deepLink;
            String path = createPortfolio.getPath();
            AppRoute.RouteToProductList.Variant[] values = AppRoute.RouteToProductList.Variant.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    variant = null;
                    break;
                }
                variant = values[i];
                AppRoute.RouteToProductList.Variant variant2 = variant;
                if (path != null && StringsKt.equals(path, variant2.getKey(), true)) {
                    break;
                } else {
                    i++;
                }
            }
            AppRoute.RouteToProductList.Variant variant3 = variant;
            if (variant3 != null) {
                routeToNewProductIntroPage = new AppRoute.RouteToProductList(variant3);
            } else {
                String path2 = createPortfolio.getPath();
                PortfolioType[] values2 = PortfolioType.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        portfolioType2 = null;
                        break;
                    }
                    portfolioType2 = values2[i2];
                    PortfolioType portfolioType3 = portfolioType2;
                    if (path2 != null && StringsKt.equals(path2, portfolioType3.getKey(), true)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                PortfolioType portfolioType4 = portfolioType2;
                if (portfolioType4 == null) {
                    String path3 = createPortfolio.getPath();
                    ProductEntity[] values3 = ProductEntity.values();
                    int length3 = values3.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length3) {
                            productEntity2 = null;
                            break;
                        }
                        productEntity2 = values3[i3];
                        if (path3 != null && StringsKt.equals(path3, productEntity2.getKey(), true)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    ProductEntity productEntity4 = productEntity2;
                    if ((productEntity4 != null ? WhenMappings.$EnumSwitchMapping$1[productEntity4.ordinal()] : -1) == 1) {
                        routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, null, null, null, 14, null);
                    } else {
                        routeToNewProductIntroPage = new AppRoute.RouteToExplore(false, 1, null);
                    }
                } else {
                    if (portfolioType4 == PortfolioType.PIP) {
                        Map<String, String> params = deepLink.getParams();
                        if (!params.isEmpty()) {
                            for (Map.Entry<String, String> entry : params.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), "skipIntro") && Intrinsics.areEqual(entry.getValue(), "true")) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                        if (z) {
                            routeToNewProductIntroPage = new AppRoute.RouteToCreatePipSkipIntro(false, 1, null);
                        }
                    }
                    routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(isNotAttached.toProductIntroType(portfolioType4), null, null, null, 14, null);
                }
            }
            navigateTo(fragmentActivity, routeToNewProductIntroPage, fromExternalIntent);
            Unit unit10 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.CreatePortfolioShareInvesting) {
            handleDeepLink$handleShareInvesting(this, context, fromExternalIntent, ((DeepLink.CreatePortfolioShareInvesting) deepLink).getPath());
            Unit unit11 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Dashboard) {
            handleDeepLink$handleDashboardWithPendingRoute(this, context, fromExternalIntent, deepLink);
            Unit unit12 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.DiscoverXoPortfolio) {
            navigateTo(context, new AppRoute.RouteToDiscoverXoPortfolioDeeplink(((DeepLink.DiscoverXoPortfolio) deepLink).getPortfolioId()), fromExternalIntent);
            Unit unit13 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.DiscoverXoProduct) {
            final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.AppRouterImpl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean handleDeepLink$lambda$15;
                    handleDeepLink$lambda$15 = AppRouterImpl.handleDeepLink$lambda$15(DeepLink.this);
                    return Boolean.valueOf(handleDeepLink$lambda$15);
                }
            });
            final Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.AppRouterImpl$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    XODiscoveryRootArgs.LaunchMode handleDeepLink$lambda$18;
                    handleDeepLink$lambda$18 = AppRouterImpl.handleDeepLink$lambda$18(DeepLink.this, lazy);
                    return handleDeepLink$lambda$18;
                }
            });
            Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.router.AppRouterImpl$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    AssetTypeEntity handleDeepLink$lambda$20;
                    handleDeepLink$lambda$20 = AppRouterImpl.handleDeepLink$lambda$20(DeepLink.this, lazy2);
                    return handleDeepLink$lambda$20;
                }
            });
            String productId = ((DeepLink.DiscoverXoProduct) deepLink).getProductId();
            if (productId != null) {
                ProductEntity[] values4 = ProductEntity.values();
                int length4 = values4.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length4) {
                        productEntity = null;
                        break;
                    }
                    productEntity = values4[i4];
                    ProductEntity productEntity5 = productEntity;
                    if (productId != null && StringsKt.equals(productId, productEntity5.getKey(), true)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                ProductEntity productEntity6 = productEntity;
                if ((productEntity6 != null ? WhenMappings.$EnumSwitchMapping$1[productEntity6.ordinal()] : -1) != 2) {
                    if (productEntity6 == null || (fromProductEntity = XOProductEntity.INSTANCE.fromProductEntity(productEntity6)) == null) {
                        return;
                    }
                    AppRouter.navigateTo$default(this, context, new AppRoute.RouteToDiscoverXOProduct(fromProductEntity, handleDeepLink$lambda$21(lazy3), handleDeepLink$lambda$19(lazy2)), false, 4, null);
                    Unit unit14 = Unit.INSTANCE;
                    Unit unit15 = Unit.INSTANCE;
                    return;
                }
                String str = deepLink.getParams().get("tab");
                ?? values5 = GSProductCategoryTab.values();
                int length5 = values5.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length5) {
                        break;
                    }
                    ?? r5 = values5[i5];
                    if (str != null && StringsKt.equals(str, ((KeyEnum) ((Enum) r5)).getKey(), true)) {
                        productEntity3 = r5;
                        break;
                    }
                    i5++;
                }
                AppRouter.navigateTo$default(this, context, new AppRoute.RouteToDiscoverGSProduct((GSProductCategoryTab) productEntity3), false, 4, null);
                Unit unit16 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (deepLink instanceof DeepLink.Documents) {
            navigateTo(context, new AppRoute.RouteToDocuments(), fromExternalIntent);
            Unit unit17 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Explore) {
            navigateTo(context, new AppRoute.RouteToExplore(false, 1, null), fromExternalIntent);
            Unit unit18 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FindCheckTransfer) {
            navigateTo(context, new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.FindCheckAndTransfer), fromExternalIntent);
            Unit unit19 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Funding) {
            navigateTo(context, new AppRoute.RouteToAddMoney(), fromExternalIntent);
            Unit unit20 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FundingCallback) {
            navigateTo(context, new AppRoute.RouteToAddMoneyCallback(((DeepLink.FundingCallback) deepLink).getQueryString()), fromExternalIntent);
            Unit unit21 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FundingDetails) {
            FragmentActivity fragmentActivity2 = context;
            String section = ((DeepLink.FundingDetails) deepLink).getSection();
            ?? values6 = FundingDetailsActivity.Section.values();
            int length6 = values6.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length6) {
                    break;
                }
                ?? r6 = values6[i6];
                if (section != null && StringsKt.equals(section, ((KeyEnum) ((Enum) r6)).getKey(), true)) {
                    productEntity3 = r6;
                    break;
                }
                i6++;
            }
            FundingDetailsActivity.Section section2 = (FundingDetailsActivity.Section) productEntity3;
            if (section2 != null) {
                routeToFundingDetails = new AppRoute.RouteToFundingDetailsSection(section2);
            } else {
                routeToFundingDetails = new AppRoute.RouteToFundingDetails();
            }
            navigateTo(fragmentActivity2, routeToFundingDetails, fromExternalIntent);
            Unit unit22 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FundingTopUp) {
            navigateTo(context, new AppRoute.RouteToAddMoneyTopUp(((DeepLink.FundingTopUp) deepLink).getDestinationId(), null, null, null, null, null, 62, null), fromExternalIntent);
            Unit unit23 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FundingTransfer) {
            DeepLink.FundingTransfer fundingTransfer = (DeepLink.FundingTransfer) deepLink;
            String portfolioType5 = fundingTransfer.getPortfolioType();
            PortfolioType[] values7 = PortfolioType.values();
            int length7 = values7.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length7) {
                    portfolioType = null;
                    break;
                }
                portfolioType = values7[i7];
                if (portfolioType5 != null && StringsKt.equals(portfolioType5, portfolioType.getKey(), true)) {
                    break;
                } else {
                    i7++;
                }
            }
            PortfolioType portfolioType6 = portfolioType;
            switch (portfolioType6 != null ? WhenMappings.$EnumSwitchMapping$0[portfolioType6.ordinal()] : -1) {
                case -1:
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    productEntity3 = ProductEntity.GiaDiscretionary;
                    break;
                case 2:
                    productEntity3 = ProductEntity.IsaDiscretionary;
                    break;
                case 3:
                    productEntity3 = ProductEntity.JisaDiscretionary;
                    break;
                case 4:
                    productEntity3 = ProductEntity.LifeInsuranceDiscretionary;
                    break;
                case 5:
                    productEntity3 = ProductEntity.PipDiscretionary;
                    break;
                case 6:
                    productEntity3 = ProductEntity.SIPPDiscretionaryV2;
                    break;
                case 7:
                    productEntity3 = ProductEntity.SIPPDiscretionary;
                    break;
            }
            navigateTo(context, new AppRoute.RouteToAddMoneyTransfer(productEntity3, fundingTransfer.getDestinationId()), fromExternalIntent);
            Unit unit24 = Unit.INSTANCE;
            Unit unit25 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.FundingTransferShareInvesting) {
            handleDeepLink$handleShareInvesting(this, context, fromExternalIntent, ((DeepLink.FundingTransferShareInvesting) deepLink).getPath());
            Unit unit26 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.GsProductSelection) {
            String instrumentId = ((DeepLink.GsProductSelection) deepLink).getInstrumentId();
            if (instrumentId != null) {
                AppRouter.navigateTo$default(this, context, new AppRoute.RouteToGsInstrumentDetails(instrumentId), false, 4, null);
                Unit unit27 = Unit.INSTANCE;
                Unit unit28 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (deepLink instanceof DeepLink.GsPurchase) {
            try {
                AppRouter.navigateTo$default(this, context, new AppRoute.RouteToGsPurchase(((DeepLink.GsPurchase) deepLink).getPortfolioId(), ((DeepLink.GsPurchase) deepLink).getInstrumentId()), false, 4, null);
            } catch (Exception unused) {
            }
            Unit unit29 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Inbox) {
            navigateTo(context, new AppRoute.RouteToInbox(), fromExternalIntent);
            Unit unit30 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.InternalUrl) {
            navigateTo(context, new AppRoute.RouteToInternalUrl(((DeepLink.InternalUrl) deepLink).getUrl()), fromExternalIntent);
            Unit unit31 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Invite) {
            navigateTo(context, new AppRoute.RouteToInvite(), fromExternalIntent);
            Unit unit32 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.MiniOnboarding) {
            navigateTo(context, new AppRoute.RouteToMiniOnboarding(), fromExternalIntent);
            Unit unit33 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Onboarding) {
            navigateTo(context, new AppRoute.RouteToOnBoarding(((DeepLink.Onboarding) deepLink).getQueryString()), fromExternalIntent);
            Unit unit34 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.OnboardingCallback) {
            navigateTo(context, new AppRoute.RouteToOnBoardingCallback(((DeepLink.OnboardingCallback) deepLink).getQueryString()), fromExternalIntent);
            Unit unit35 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.PensionInbox) {
            navigateTo(context, new AppRoute.RouteToPensionInbox(), fromExternalIntent);
            Unit unit36 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.PersonalDetailsUpdate) {
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToPersonalDetailsUpdate(null, 1, null), false, 4, null);
            Unit unit37 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.PortfolioApplication) {
            DeepLink.PortfolioApplication portfolioApplication = (DeepLink.PortfolioApplication) deepLink;
            String applicationId = portfolioApplication.getApplicationId();
            String applicationType = portfolioApplication.getApplicationType();
            ?? values8 = InvestmentType.values();
            int length8 = values8.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length8) {
                    break;
                }
                ?? r8 = values8[i8];
                if (applicationType != null && StringsKt.equals(applicationType, ((KeyEnum) ((Enum) r8)).getKey(), true)) {
                    productEntity3 = r8;
                    break;
                }
                i8++;
            }
            InvestmentType investmentType = (InvestmentType) productEntity3;
            int i9 = investmentType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[investmentType.ordinal()];
            if (i9 == 1) {
                String applicationId2 = portfolioApplication.getApplicationId();
                if (applicationId2 != null) {
                    AppRouter.navigateTo$default(this, context, new AppRoute.RouteToLifeInsurancePortfolioApplication(applicationId2), false, 4, null);
                    Unit unit38 = Unit.INSTANCE;
                    Unit unit39 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            if (i9 == -1 && applicationId != null) {
                AppRouter.navigateTo$default(this, context, new AppRoute.RouteToContinuePortfolioApplication(applicationId), false, 4, null);
                Unit unit40 = Unit.INSTANCE;
                return;
            } else {
                Unit unit41 = Unit.INSTANCE;
                return;
            }
        }
        if (deepLink instanceof DeepLink.PortfolioDetails) {
            handleDeepLink$handleDashboardWithPendingRoute(this, context, fromExternalIntent, deepLink);
            Unit unit42 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.PortfolioInsight) {
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToPortfolioInsight(((DeepLink.PortfolioInsight) deepLink).getPortfolioIds()), false, 4, null);
            Unit unit43 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Product) {
            String productId2 = ((DeepLink.Product) deepLink).getProductId();
            if (StringsKt.equals(productId2, "lifeinsurance", true)) {
                productIntroType2 = ProductIntroType.LIFE_INSURANCE;
            } else {
                ProductIntroType[] values9 = ProductIntroType.values();
                int length9 = values9.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length9) {
                        productIntroType = null;
                        break;
                    }
                    productIntroType = values9[i10];
                    if (productId2 != null && StringsKt.equals(productId2, productIntroType.getKey(), true)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                productIntroType2 = productIntroType;
            }
            ProductIntroType productIntroType3 = productIntroType2;
            if (productIntroType3 != null) {
                navigateTo(context, new AppRoute.RouteToNewProductIntroPage(productIntroType3, null, null, null, 14, null), fromExternalIntent);
                Unit unit44 = Unit.INSTANCE;
            } else {
                FragmentActivity fragmentActivity3 = context;
                ?? values10 = com.moneyfarm.sections.productintro.ProductIntroType.values();
                int length10 = values10.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length10) {
                        break;
                    }
                    ?? r62 = values10[i11];
                    if (productId2 != null && StringsKt.equals(productId2, ((KeyEnum) ((Enum) r62)).getKey(), true)) {
                        productEntity3 = r62;
                        break;
                    }
                    i11++;
                }
                navigateTo(fragmentActivity3, new AppRoute.RouteToProductIntroPage((com.moneyfarm.sections.productintro.ProductIntroType) productEntity3), fromExternalIntent);
            }
            Unit unit45 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.ProductShareInvesting) {
            handleDeepLink$handleShareInvesting(this, context, fromExternalIntent, ((DeepLink.ProductShareInvesting) deepLink).getProductId());
            Unit unit46 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.RecommendationReview) {
            navigateTo(context, new AppRoute.RouteToRecommendationReview(((DeepLink.RecommendationReview) deepLink).getPortfolioId()), fromExternalIntent);
            Unit unit47 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.RequiredActions) {
            navigateTo(context, new AppRoute.RouteToRequiredActions(), fromExternalIntent);
            Unit unit48 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Security) {
            navigateTo(context, new AppRoute.RouteToSecurityPage(), fromExternalIntent);
            Unit unit49 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.SignUp) {
            DeepLink.SignUp signUp = (DeepLink.SignUp) deepLink;
            String promoCode = signUp.getPromoCode();
            if (promoCode != null) {
                Datamanager.INSTANCE.setReferralCode(promoCode);
                Unit unit50 = Unit.INSTANCE;
                Unit unit51 = Unit.INSTANCE;
            }
            navigateTo(context, new AppRoute.RouteToSignUp(true, signUp.getIntent(), signUp.getJourney(), true), false);
            Unit unit52 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.SippTransferOnly) {
            navigateTo(context, new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), fromExternalIntent);
            Unit unit53 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.Stories) {
            if ((fromExternalIntent && !((DeepLink.Stories) deepLink).getIsInternal()) || (!fromExternalIntent && ((DeepLink.Stories) deepLink).getIsInternal())) {
                BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new AppRouterImpl$handleDeepLink$11(this, deepLink, fromExternalIntent, context, null), 3, null);
            }
            Unit unit54 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.TransferOnlyCart) {
            navigateTo(context, new AppRoute.RouteToTransferOnlyCart(), fromExternalIntent);
            Unit unit55 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.UpdateJisaBeneficiary) {
            navigateTo(context, new AppRoute.RouteToJisaBeneficiaryUpdate(((DeepLink.UpdateJisaBeneficiary) deepLink).getPortfolioId()), fromExternalIntent);
            Unit unit56 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.InstrumentCorporateAction) {
            DeepLink.InstrumentCorporateAction instrumentCorporateAction = (DeepLink.InstrumentCorporateAction) deepLink;
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToInstrumentCorporateActionsDetails(instrumentCorporateAction.getInstrumentId(), instrumentCorporateAction.getCorporateActionId(), null, 4, null), false, 4, null);
            Unit unit57 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.RegularInvestmentPlan) {
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToRecurringPlan(((DeepLink.RegularInvestmentPlan) deepLink).getProductId()), false, 4, null);
            Unit unit58 = Unit.INSTANCE;
            return;
        }
        if (deepLink instanceof DeepLink.WealthTiers) {
            navigateTo(context, new AppRoute.RouteToPackages(), fromExternalIntent);
            Unit unit59 = Unit.INSTANCE;
        } else if (deepLink instanceof DeepLink.PortfolioOrder) {
            DeepLink.PortfolioOrder portfolioOrder = (DeepLink.PortfolioOrder) deepLink;
            AppRouter.navigateTo$default(this, context, new AppRoute.RouteToOrderDetail(portfolioOrder.getPortfolioId(), portfolioOrder.getOrderId()), false, 4, null);
            Unit unit60 = Unit.INSTANCE;
        } else {
            if (!(deepLink instanceof DeepLink.Screeb)) {
                throw new NoWhenBranchMatchedException();
            }
            Screeb.INSTANCE.handleDeepLink(((DeepLink.Screeb) deepLink).getExtractUri());
            Unit unit61 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleDeepLink$lambda$15(DeepLink deepLink) {
        return Intrinsics.areEqual(((DeepLink.DiscoverXoProduct) deepLink).getOrderTarget(), "recurring");
    }

    private static final boolean handleDeepLink$lambda$16(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    private static final XODiscoveryRootArgs.LaunchMode handleDeepLink$lambda$19(Lazy<? extends XODiscoveryRootArgs.LaunchMode> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XODiscoveryRootArgs.LaunchMode handleDeepLink$lambda$18(DeepLink deepLink, Lazy lazy) {
        DeepLink.DiscoverXoProduct discoverXoProduct = (DeepLink.DiscoverXoProduct) deepLink;
        String destinationType = discoverXoProduct.getDestinationType();
        if (Intrinsics.areEqual(destinationType, "collections")) {
            String destinationId = discoverXoProduct.getDestinationId();
            String m19286constructorimpl = destinationId != null ? XODiscoveryRootArgs.LaunchMode.OpenCollectionInDiscovery.m19286constructorimpl(destinationId) : null;
            if (m19286constructorimpl != null) {
                return XODiscoveryRootArgs.LaunchMode.OpenCollectionInDiscovery.m19285boximpl(m19286constructorimpl);
            }
            return null;
        }
        if (Intrinsics.areEqual(destinationType, "instrument")) {
            String destinationId2 = discoverXoProduct.getDestinationId();
            return destinationId2 != null ? new XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery(destinationId2, handleDeepLink$lambda$16(lazy)) : null;
        }
        return handleDeepLink$lambda$16(lazy) ? XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE : null;
    }

    private static final AssetTypeEntity handleDeepLink$lambda$21(Lazy<? extends AssetTypeEntity> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetTypeEntity handleDeepLink$lambda$20(DeepLink deepLink, Lazy lazy) {
        AssetTypeEntity assetTypeEntity = null;
        if (handleDeepLink$lambda$19(lazy) != null) {
            return null;
        }
        String str = deepLink.getParams().get("assetType");
        AssetTypeEntity[] values = AssetTypeEntity.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AssetTypeEntity assetTypeEntity2 = values[i];
            AssetTypeEntity assetTypeEntity3 = assetTypeEntity2;
            if (str != null && StringsKt.equals(str, assetTypeEntity3.getKey(), true)) {
                assetTypeEntity = assetTypeEntity2;
                break;
            }
            i++;
        }
        return assetTypeEntity;
    }

    @Override // com.moneyfarm.ds.delegators.AppRouter
    public boolean handleUri(FragmentActivity context, Uri uri, boolean fallbackOnExternalBrowser, boolean fromExternalIntent) {
        String uri2;
        if (context == null || uri == null || (uri2 = uri.toString()) == null) {
            return true;
        }
        DeepLink parse = DeepLink.INSTANCE.parse(uri2);
        if (parse != null) {
            handleDeepLink(context, parse, fromExternalIntent);
            return true;
        }
        if (!fallbackOnExternalBrowser) {
            return false;
        }
        navigateTo(context, new AppRoute.RouteToExternalUri(uri), fromExternalIntent);
        return true;
    }

    private static final void handleDeepLink$handleShareInvesting(AppRouterImpl appRouterImpl, FragmentActivity fragmentActivity, boolean z, String str) {
        PortfolioType portfolioType;
        AppRoute.RouteToNewProductIntroPage routeToNewProductIntroPage;
        PortfolioType[] values = PortfolioType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                portfolioType = null;
                break;
            }
            portfolioType = values[i];
            PortfolioType portfolioType2 = portfolioType;
            if (str != null && StringsKt.equals(str, portfolioType2.getKey(), true)) {
                break;
            } else {
                i++;
            }
        }
        PortfolioType portfolioType3 = portfolioType;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        int i2 = portfolioType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[portfolioType3.ordinal()];
        if (i2 == 1) {
            routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, null, null, null, 14, null);
        } else if (i2 == 2) {
            routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_XO, null, null, null, 14, null);
        } else {
            routeToNewProductIntroPage = new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ShareInvesting);
        }
        appRouterImpl.navigateTo(fragmentActivity2, routeToNewProductIntroPage, z);
    }
}
