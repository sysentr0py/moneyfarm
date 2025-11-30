package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.investments.InvestmentsCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentsQuickActionsUseCase.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J2\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0002J\u0012\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0002J\u0012\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0002J\u0012\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0002J\u0012\u0010\u0018\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0002J?\u0010\u0019\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0086\u0002R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionsUseCase;", "", "<init>", "()V", "topUpAction", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsCustomClickAction;", "Lcom/moneyfarm/sections/dashboard/investments/InvestmentsQuickActionUIModel;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "xoProductTypes", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "[Lcom/moneyfarm/domain/entities/product/ProductEntity;", "adviceXProductTypes", "discover", "xoApplications", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "xoAccounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "insights", "createPortfolio", "inviteFriend", "withdraw", "invoke", "accounts", "applications", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentsQuickActionsUseCase {
    public static final int $stable = 8;
    private final ProductEntity[] xoProductTypes = {ProductEntity.GiaExecutionOnly, ProductEntity.IsaExecutionOnly};
    private final ProductEntity[] adviceXProductTypes = {ProductEntity.GiaAdviceAndExecution};

    /* compiled from: InvestmentsQuickActionsUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> topUpAction(UserEntity user) {
        HugeIcons icon;
        int i = WhenMappings.$EnumSwitchMapping$0[user.getPlatform().ordinal()];
        if (i == 1) {
            icon = HugeIcons.INSTANCE.getIcon("coins-euro");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("coins-pound");
        }
        return new QuickActionUIModel<>(icon, MfSSmithersKey.INSTANCE.m13452getDashboardQuickActionsTopUpTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToAddMoney()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> discover(List<PortfolioApplicationEntity> xoApplications, List<AccountEntity> xoAccounts) {
        AppRoute routeToDiscoverXOPortfolio;
        QuickActionUIModel.ClickAction.GoToRoute goToRoute;
        int size = xoApplications.size() + xoAccounts.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            AccountEntity accountEntity = (AccountEntity) CollectionsKt.firstOrNull((List) xoAccounts);
            if (accountEntity == null) {
                ProductEntity type = ((PortfolioApplicationEntity) CollectionsKt.first((List) xoApplications)).getProduct().getType();
                if (ArraysKt.contains(this.xoProductTypes, type)) {
                    XOProductEntity fromProductEntity = XOProductEntity.INSTANCE.fromProductEntity(type);
                    if (fromProductEntity != null) {
                        routeToDiscoverXOPortfolio = new AppRoute.RouteToDiscoverXOProduct(fromProductEntity, null, null, 6, null);
                    } else {
                        throw new IllegalArgumentException(("Invalid application product type " + type).toString());
                    }
                } else {
                    if (!ArraysKt.contains(this.adviceXProductTypes, type)) {
                        return null;
                    }
                    routeToDiscoverXOPortfolio = new AppRoute.RouteToDiscoverGSProduct(null, 1, null);
                }
            } else {
                routeToDiscoverXOPortfolio = new AppRoute.RouteToDiscoverXOPortfolio(accountEntity.getProduct().getId(), ((AccountEntity.PortfolioPreview) CollectionsKt.first((List) accountEntity.getPortfolioPreviews())).getId(), null, 4, null);
            }
            goToRoute = new QuickActionUIModel.ClickAction.GoToRoute(routeToDiscoverXOPortfolio);
        } else {
            goToRoute = new QuickActionUIModel.ClickAction.Custom(InvestmentsCustomClickAction.ShareInvestingDiscoveryPicker.INSTANCE);
        }
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("search-list-02"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), goToRoute, false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> insights() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("pie-chart"), MfSSmithersKey.INSTANCE.m13425getDashboardQuickActionsAnalyseTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13424getDashboardQuickActionsAnalyseDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToPortfolioInsight(null, 1, null)), false, null, null, new TrackableEvent.QuickActionsPortfolioInsightsSelected(), b.p, null);
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> createPortfolio() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("keyframes-double-add"), MfSSmithersKey.INSTANCE.m13423getDashboardQuickActionsAddAccountTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13422getDashboardQuickActionsAddAccountDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToExplore(false, 1, null)), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> inviteFriend() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("gift"), MfSSmithersKey.INSTANCE.m13442getDashboardQuickActionsInviteTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13440getDashboardQuickActionsInviteDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, new TrackableEvent.QuickActionsInviteFriendSelected(), b.p, null);
    }

    private final QuickActionUIModel<InvestmentsCustomClickAction> withdraw() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToWithdrawalRequest()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public final List<QuickActionUIModel<InvestmentsCustomClickAction>> invoke(UserEntity user, List<AccountEntity> accounts, List<PortfolioApplicationEntity> applications) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(applications, "applications");
        if (!isNotAttached.hasAccounts(user)) {
            return null;
        }
        if (isNotAttached.hasPortfolios(accounts) || !applications.isEmpty()) {
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(topUpAction(user));
            ProductEntity[] productEntityArr = (ProductEntity[]) ArraysKt.plus((Object[]) this.xoProductTypes, (Object[]) this.adviceXProductTypes);
            InvestmentStrategyEntity[] investmentStrategyEntityArr = {InvestmentStrategyEntity.XO, InvestmentStrategyEntity.AdviceAndExecution};
            ArrayList arrayList = new ArrayList();
            for (Object obj : applications) {
                if (ArraysKt.contains(productEntityArr, ((PortfolioApplicationEntity) obj).getProduct().getType())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : accounts) {
                AccountEntity accountEntity = (AccountEntity) obj2;
                if (ArraysKt.contains(investmentStrategyEntityArr, accountEntity.getProduct().getInvestmentStrategy()) && isNotAttached.hasPortfolios(accountEntity)) {
                    arrayList3.add(obj2);
                }
            }
            QuickActionUIModel<InvestmentsCustomClickAction> discover = discover(arrayList2, arrayList3);
            if (discover != null) {
                createListBuilder.add(discover);
            }
            createListBuilder.add(insights());
            createListBuilder.add(createPortfolio());
            createListBuilder.add(inviteFriend());
            createListBuilder.add(withdraw());
            return CollectionsKt.build(createListBuilder);
        }
        return CollectionsKt.listOf((Object[]) new QuickActionUIModel[]{createPortfolio(), topUpAction(user), insights(), inviteFriend(), withdraw()});
    }
}
