package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolio.models.PortfolioCustomClickAction;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioQuickActionsUseCase.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\"\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0007J,\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\"\u0010\u0019\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J\u001a\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J$\u0010\u001c\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007J \u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010 \u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007JB\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007J\u001a\u0010\"\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010#\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010$\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\"\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007JZ\u0010&\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00070\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002JV\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002JR\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00070\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J:\u0010)\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00070\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007JS\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00070\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0086\u0002¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioQuickActionsUseCase;", "", "<init>", "()V", "topUpAction", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCustomClickAction;", "Lcom/moneyfarm/sections/portfolio/models/PortfolioQuickActionUIModel;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "disinvestments", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "paymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "xoDiscovery", "account", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "transfer", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "legacyPortfolioId", "", "transferAssets", "insights", "inviteToContributeJisa", "rename", "behaviour", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;", "review", "updateBeneficiary", "disinvest", "disinvestCash", "contactUs", "activities", "delete", "buildManagedActions", "buildXOActions", "buildIsaCashActions", "buildSippCrystalisedActions", "invoke", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioQuickActionsUseCase {
    public static final int $stable = 0;

    /* compiled from: PortfolioQuickActionsUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
            int[] iArr2 = new int[ProductEntity.values().length];
            try {
                iArr2[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ProductEntity.GiaAdvisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductEntity.GiaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProductEntity.IsaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProductEntity.JisaDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ProductEntity.PipDiscretionary.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ProductEntity.GiaAdviceAndExecution.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ProductEntity.GiaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ProductEntity.IsaExecutionOnly.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr3[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[PortfolioTypeEntity.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[PortfolioTypeEntity.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[PortfolioTypeEntity.SIPP.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[PortfolioTypeEntity.PIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private static final boolean topUpAction$isInitialFunding(PortfolioDefinition portfolioDefinition, List<? extends PortfolioDisinvestmentRequestEntity> list, PaymentEntity.Status status) {
        return (portfolioDefinition instanceof PortfolioEntity) && portfolioDefinition.getNetContribution().doubleValue() <= 0.0d && list.isEmpty() && !ArraysKt.contains(new PaymentEntity.Status[]{PaymentEntity.Status.Pending, PaymentEntity.Status.Clearing}, status) && !(portfolioDefinition.getPortfolioType() == PortfolioTypeEntity.SIPP && FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2()));
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> topUpAction(UserEntity user, PortfolioDefinition portfolio, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, PaymentEntity.Status paymentStatus) {
        QuickActionUIModel.ClickAction.GoToRoute goToRoute;
        TrackableEvent.InsuranceFundsSelected insuranceFundsSelected;
        QuickActionUIModel.ClickAction.GoToRoute goToRoute2;
        HugeIcons icon;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        if (portfolio.getPortfolioType() == PortfolioTypeEntity.LIFE_INSURANCE) {
            TrackableEvent.InsuranceFundsSelected insuranceFundsSelected2 = new TrackableEvent.InsuranceFundsSelected();
            goToRoute2 = new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToLifeInsuranceTopUp());
            insuranceFundsSelected = insuranceFundsSelected2;
        } else {
            if (topUpAction$isInitialFunding(portfolio, disinvestments, paymentStatus)) {
                goToRoute = new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInitialFunding(portfolio.getId()));
            } else {
                goToRoute = new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToAddMoneyTopUp(portfolio.getId(), null, null, null, null, null, 62, null));
            }
            insuranceFundsSelected = null;
            goToRoute2 = goToRoute;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[user.getPlatform().ordinal()];
        boolean z = true;
        if (i == 1) {
            icon = HugeIcons.INSTANCE.getIcon("coins-euro");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("coins-pound");
        }
        HugeIcons hugeIcons = icon;
        String m13452getDashboardQuickActionsTopUpTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13452getDashboardQuickActionsTopUpTitleJxLJQgU();
        String m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU();
        QuickActionUIModel.ClickAction.GoToRoute goToRoute3 = goToRoute2;
        if (!disinvestments.isEmpty() || (portfolio.getPortfolioType() == PortfolioTypeEntity.LIFE_INSURANCE && !FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceAddFunds()))) {
            z = false;
        }
        return new QuickActionUIModel<>(hugeIcons, m13452getDashboardQuickActionsTopUpTitleJxLJQgU, m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU, goToRoute3, z, null, null, insuranceFundsSelected, 96, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> xoDiscovery(AccountEntity account, PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("search-list-02"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToDiscoverXOPortfolio(account.getProduct().getId(), portfolio.getId(), null, 4, null)), false, null, null, new TrackableEvent.ShareInvestingSelectDiscoverInstruments(), b.p, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> transfer(PortfolioDefinition portfolio, ProductEntity product, String legacyPortfolioId) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(product, "product");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("arrow-down-02"), MfSSmithersKey.INSTANCE.m13455getDashboardQuickActionsTransferTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13454getDashboardQuickActionsTransferDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToAddMoneyTransfer(product, legacyPortfolioId)), portfolio.getStatus() == PortfolioDefinition.Status.Active, null, null, null, 224, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> transferAssets(PortfolioDefinition portfolio, UserEntity user) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(user, "user");
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("telegram");
        String m14963getPortfolioAssetTransferActionTitleJxLJQgU = MfSSmithersKey.INSTANCE.m14963getPortfolioAssetTransferActionTitleJxLJQgU();
        String m13453getDashboardQuickActionsTransferAssetsDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13453getDashboardQuickActionsTransferAssetsDescriptionJxLJQgU();
        String externalId = user.getExternalId();
        if (externalId == null) {
            externalId = "";
        }
        return new QuickActionUIModel<>(icon, m14963getPortfolioAssetTransferActionTitleJxLJQgU, m13453getDashboardQuickActionsTransferAssetsDescriptionJxLJQgU, new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToAssetTransfer(externalId, isNotAttached.getFullName(user))), portfolio.getStatus() == PortfolioDefinition.Status.Active, null, null, null, 224, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> insights(PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("pie-chart"), MfSSmithersKey.INSTANCE.m13425getDashboardQuickActionsAnalyseTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13424getDashboardQuickActionsAnalyseDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToPortfolioInsight(CollectionsKt.listOf(portfolio.getId()))), false, null, null, new TrackableEvent.PortfolioAnalyticsViewed(), b.p, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> inviteToContributeJisa(PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("money-add-01"), MfSSmithersKey.INSTANCE.m13444getDashboardQuickActionsInviteToContributeJisaTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13443xc6995236(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToJisaThirdPartyContributions(portfolio.getId(), portfolio.getName())), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public static /* synthetic */ QuickActionUIModel rename$default(PortfolioQuickActionsUseCase portfolioQuickActionsUseCase, PortfolioDefinition portfolioDefinition, QuickActionUIModel.Behaviour behaviour, int i, Object obj) {
        if ((i & 2) != 0) {
            behaviour = QuickActionUIModel.Behaviour.Default;
        }
        return portfolioQuickActionsUseCase.rename(portfolioDefinition, behaviour);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> rename(PortfolioDefinition portfolio, QuickActionUIModel.Behaviour behaviour) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(behaviour, "behaviour");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("pencil-edit-02"), MfSSmithersKey.INSTANCE.m13446getDashboardQuickActionsRenameTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13445getDashboardQuickActionsRenameDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToRenamePortfolio(portfolio.getId(), portfolio.getName())), false, behaviour, null, null, 208, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> review(AccountEntity account, PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        if (account.isEditable()) {
            return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("filter-vertical"), MfSSmithersKey.INSTANCE.m13450getDashboardQuickActionsReviewTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13449getDashboardQuickActionsReviewDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToRecommendationReview(portfolio.getId())), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
        }
        return null;
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> updateBeneficiary(PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("user-edit-01"), MfSSmithersKey.INSTANCE.m13448getDashboardQuickActionsReviewBeneficiaryTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13447getDashboardQuickActionsReviewBeneficiaryDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToJisaBeneficiaryUpdate(portfolio.getId())), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public static /* synthetic */ QuickActionUIModel disinvest$default(PortfolioQuickActionsUseCase portfolioQuickActionsUseCase, PortfolioDefinition portfolioDefinition, ProductEntity productEntity, List list, String str, QuickActionUIModel.Behaviour behaviour, int i, Object obj) {
        if ((i & 16) != 0) {
            behaviour = QuickActionUIModel.Behaviour.Default;
        }
        return portfolioQuickActionsUseCase.disinvest(portfolioDefinition, productEntity, list, str, behaviour);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> disinvest(PortfolioDefinition portfolio, ProductEntity product, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, String legacyPortfolioId, QuickActionUIModel.Behaviour behaviour) {
        Pair pair;
        InvestmentStyleEntity investmentStyleEntity;
        PortfolioEntity.Recommendation recommendation;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        Intrinsics.checkNotNullParameter(behaviour, "behaviour");
        if (portfolio.getMarketValue().doubleValue() <= 0.0d || !disinvestments.isEmpty()) {
            return null;
        }
        if (WhenMappings.$EnumSwitchMapping$1[product.ordinal()] == 1) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13436getDashboardQuickActionsDisinvestIsaCashTitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13435getDashboardQuickActionsDisinvestIsaCashDescriptionJxLJQgU()));
        } else {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13437getDashboardQuickActionsDisinvestTitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13434getDashboardQuickActionsDisinvestDescriptionJxLJQgU()));
        }
        String m12710unboximpl = ((MfSSmithersKey) pair.component1()).m12710unboximpl();
        String m12710unboximpl2 = ((MfSSmithersKey) pair.component2()).m12710unboximpl();
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("chart-decrease");
        String str = legacyPortfolioId == null ? "" : legacyPortfolioId;
        PortfolioEntity portfolioEntity = portfolio instanceof PortfolioEntity ? (PortfolioEntity) portfolio : null;
        if (portfolioEntity == null || (recommendation = portfolioEntity.getRecommendation()) == null || (investmentStyleEntity = recommendation.getInvestmentStyle()) == null) {
            investmentStyleEntity = InvestmentStyleEntity.Undefined;
        }
        return new QuickActionUIModel<>(icon, m12710unboximpl, m12710unboximpl2, new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToDisinvestment(str, investmentStyleEntity)), false, behaviour, null, new TrackableEvent.DecreaseInvestment(), 80, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> disinvestCash(PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("money-remove-01"), MfSSmithersKey.INSTANCE.m13433getDashboardQuickActionsDisinvestCashTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13432getDashboardQuickActionsDisinvestCashDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToTransferOutMoney(portfolio.getId())), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> contactUs(PortfolioDefinition portfolio) {
        PortfolioCustomClickAction.LaunchGenericContactUs launchGenericContactUs;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("customer-support");
        String m13429getDashboardQuickActionsContactUsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13429getDashboardQuickActionsContactUsTitleJxLJQgU();
        String m13428getDashboardQuickActionsContactUsDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13428getDashboardQuickActionsContactUsDescriptionJxLJQgU();
        if (portfolio.getPortfolioType() == PortfolioTypeEntity.LIFE_INSURANCE) {
            launchGenericContactUs = PortfolioCustomClickAction.LaunchLifeInsuranceContactUs.INSTANCE;
        } else {
            launchGenericContactUs = PortfolioCustomClickAction.LaunchGenericContactUs.INSTANCE;
        }
        return new QuickActionUIModel<>(icon, m13429getDashboardQuickActionsContactUsTitleJxLJQgU, m13428getDashboardQuickActionsContactUsDescriptionJxLJQgU, new QuickActionUIModel.ClickAction.Custom(launchGenericContactUs), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> activities(PortfolioDefinition portfolio) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("check-list"), MfSSmithersKey.INSTANCE.m13421getDashboardQuickActionsActivitiesTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13420getDashboardQuickActionsActivitiesDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToActivities(portfolio.getId())), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public static /* synthetic */ QuickActionUIModel delete$default(PortfolioQuickActionsUseCase portfolioQuickActionsUseCase, PortfolioDefinition portfolioDefinition, QuickActionUIModel.Behaviour behaviour, int i, Object obj) {
        if ((i & 2) != 0) {
            behaviour = QuickActionUIModel.Behaviour.Default;
        }
        return portfolioQuickActionsUseCase.delete(portfolioDefinition, behaviour);
    }

    public final QuickActionUIModel<PortfolioCustomClickAction> delete(PortfolioDefinition portfolio, QuickActionUIModel.Behaviour behaviour) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(behaviour, "behaviour");
        if (portfolio.getCanBeClosed()) {
            return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("delete-02"), MfSSmithersKey.INSTANCE.m13431getDashboardQuickActionsDeleteTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13430getDashboardQuickActionsDeleteDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.Custom(PortfolioCustomClickAction.DeletePortfolio.m20329boximpl(PortfolioCustomClickAction.DeletePortfolio.m20330constructorimpl(portfolio.getName()))), false, behaviour, null, null, 208, null);
        }
        return null;
    }

    private final List<QuickActionUIModel<PortfolioCustomClickAction>> buildManagedActions(UserEntity user, AccountEntity account, PortfolioDefinition portfolio, ProductEntity product, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, PaymentEntity.Status paymentStatus, String legacyPortfolioId) {
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(topUpAction(user, portfolio, disinvestments, paymentStatus));
        switch (WhenMappings.$EnumSwitchMapping$2[portfolio.getPortfolioType().ordinal()]) {
            case 1:
                createListBuilder.add(insights(portfolio));
                createListBuilder.add(rename$default(this, portfolio, null, 2, null));
                QuickActionUIModel<PortfolioCustomClickAction> review = review(account, portfolio);
                if (review != null) {
                    createListBuilder.add(review);
                }
                QuickActionUIModel disinvest$default = disinvest$default(this, portfolio, product, disinvestments, legacyPortfolioId, null, 16, null);
                if (disinvest$default != null) {
                    createListBuilder.add(disinvest$default);
                    break;
                }
                break;
            case 2:
                createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
                createListBuilder.add(insights(portfolio));
                createListBuilder.add(rename$default(this, portfolio, null, 2, null));
                QuickActionUIModel<PortfolioCustomClickAction> review2 = review(account, portfolio);
                if (review2 != null) {
                    createListBuilder.add(review2);
                }
                QuickActionUIModel disinvest$default2 = disinvest$default(this, portfolio, product, disinvestments, legacyPortfolioId, null, 16, null);
                if (disinvest$default2 != null) {
                    createListBuilder.add(disinvest$default2);
                    break;
                }
                break;
            case 3:
                createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
                createListBuilder.add(inviteToContributeJisa(portfolio));
                createListBuilder.add(insights(portfolio));
                QuickActionUIModel<PortfolioCustomClickAction> review3 = review(account, portfolio);
                if (review3 != null) {
                    createListBuilder.add(review3);
                }
                createListBuilder.add(updateBeneficiary(portfolio));
                break;
            case 4:
                createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
                createListBuilder.add(insights(portfolio));
                createListBuilder.add(rename$default(this, portfolio, null, 2, null));
                QuickActionUIModel<PortfolioCustomClickAction> review4 = review(account, portfolio);
                if (review4 != null) {
                    createListBuilder.add(review4);
                    break;
                }
                break;
            case 5:
            case 6:
                createListBuilder.add(rename$default(this, portfolio, null, 2, null));
                createListBuilder.add(contactUs(portfolio));
                QuickActionUIModel<PortfolioCustomClickAction> review5 = review(account, portfolio);
                if (review5 != null) {
                    createListBuilder.add(review5);
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        QuickActionUIModel delete$default = delete$default(this, portfolio, null, 2, null);
        if (delete$default != null) {
            createListBuilder.add(delete$default);
        }
        return CollectionsKt.build(createListBuilder);
    }

    private final List<QuickActionUIModel<PortfolioCustomClickAction>> buildXOActions(UserEntity user, AccountEntity account, PortfolioDefinition portfolio, ProductEntity product, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, PaymentEntity.Status paymentStatus, String legacyPortfolioId) {
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(xoDiscovery(account, portfolio));
        createListBuilder.add(topUpAction(user, portfolio, disinvestments, paymentStatus));
        if (portfolio.getPortfolioType() == PortfolioTypeEntity.ISA) {
            createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
        }
        if (portfolio.getPortfolioType() == PortfolioTypeEntity.GIA || portfolio.getPortfolioType() == PortfolioTypeEntity.ISA) {
            createListBuilder.add(transferAssets(portfolio, user));
        }
        createListBuilder.add(insights(portfolio));
        createListBuilder.add(rename$default(this, portfolio, null, 2, null));
        createListBuilder.add(disinvestCash(portfolio));
        createListBuilder.add(activities(portfolio));
        QuickActionUIModel delete$default = delete$default(this, portfolio, null, 2, null);
        if (delete$default != null) {
            createListBuilder.add(delete$default);
        }
        return CollectionsKt.build(createListBuilder);
    }

    public final List<QuickActionUIModel<PortfolioCustomClickAction>> buildIsaCashActions(UserEntity user, PortfolioDefinition portfolio, ProductEntity product, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, PaymentEntity.Status paymentStatus, String legacyPortfolioId) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(topUpAction(user, portfolio, disinvestments, paymentStatus));
        createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
        QuickActionUIModel<PortfolioCustomClickAction> disinvest = disinvest(portfolio, product, disinvestments, legacyPortfolioId, QuickActionUIModel.Behaviour.Collapsed);
        if (disinvest != null) {
            createListBuilder.add(disinvest);
        }
        createListBuilder.add(rename(portfolio, QuickActionUIModel.Behaviour.Collapsed));
        QuickActionUIModel<PortfolioCustomClickAction> delete = delete(portfolio, QuickActionUIModel.Behaviour.Collapsed);
        if (delete != null) {
            createListBuilder.add(delete);
        }
        return CollectionsKt.build(createListBuilder);
    }

    public final List<QuickActionUIModel<PortfolioCustomClickAction>> buildSippCrystalisedActions(AccountEntity account, PortfolioDefinition portfolio, ProductEntity product, String legacyPortfolioId) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(product, "product");
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(transfer(portfolio, product, legacyPortfolioId));
        createListBuilder.add(insights(portfolio));
        createListBuilder.add(rename$default(this, portfolio, null, 2, null));
        QuickActionUIModel<PortfolioCustomClickAction> review = review(account, portfolio);
        if (review != null) {
            createListBuilder.add(review);
        }
        QuickActionUIModel delete$default = delete$default(this, portfolio, null, 2, null);
        if (delete$default != null) {
            createListBuilder.add(delete$default);
        }
        return CollectionsKt.build(createListBuilder);
    }

    public final List<QuickActionUIModel<PortfolioCustomClickAction>> invoke(UserEntity user, AccountEntity account, PortfolioDefinition portfolio, List<? extends PortfolioDisinvestmentRequestEntity> disinvestments, PaymentEntity.Status paymentStatus, String legacyPortfolioId) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(disinvestments, "disinvestments");
        ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(account.getProduct());
        switch (WhenMappings.$EnumSwitchMapping$1[productEntity.ordinal()]) {
            case 1:
                return buildIsaCashActions(user, portfolio, productEntity, disinvestments, paymentStatus, legacyPortfolioId);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return buildManagedActions(user, account, portfolio, productEntity, disinvestments, paymentStatus, legacyPortfolioId);
            case 10:
            case 11:
            case 12:
                return buildXOActions(user, account, portfolio, productEntity, disinvestments, paymentStatus, legacyPortfolioId);
            case 13:
                return buildSippCrystalisedActions(account, portfolio, productEntity, legacyPortfolioId);
            case 14:
                return CollectionsKt.emptyList();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
