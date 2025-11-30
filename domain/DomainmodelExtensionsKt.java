package com.moneyfarm.domain;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.domain.entities.payment.LegacyPaymentMethodEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DomainmodelExtensions.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010$\u001a\u00020\u001b*\u00020%\u001a\u001a\u0010+\u001a\u00020,*\u00020-2\u0006\u0010.\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010/\u001a\u001a\u0010+\u001a\u00020,*\u00020-2\u0006\u0010.\u001a\u000200H\u0086@¢\u0006\u0002\u00101\u001a\u001a\u00102\u001a\u00020,*\u00020-2\u0006\u0010.\u001a\u000200H\u0086@¢\u0006\u0002\u00101\u001a&\u00102\u001a\u00020,*\u00020-2\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b03\"\u00020\u001bH\u0086@¢\u0006\u0002\u00104\u001a\u0014\u0010>\u001a\u0004\u0018\u00010?*\u00020@2\u0006\u0010A\u001a\u00020\u0006\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\b\u001a\u00020\t*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0011\u001a\u00020\t*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0015\"\u0015\u0010\u0011\u001a\u00020\t*\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00168G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018\"\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d\"\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001d\"\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u001b\u00105\u001a\b\u0012\u0004\u0012\u0002060\u001a*\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0015\u0010:\u001a\u00020\t*\u0002068F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0014\u0010=\u001a\b\u0012\u0004\u0012\u0002060\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"notificationLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "getNotificationLabel", "(Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;)Ljava/lang/String;", "getPaymentMethodLabel", "", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "assetColorRes", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "getAssetColorRes", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;)I", "composeColor", "Landroidx/compose/ui/graphics/Color;", "getComposeColor", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;Landroidx/compose/runtime/Composer;I)J", "colorRes", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;", "getColorRes", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;)I", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Asset;Landroidx/compose/runtime/Composer;I)J", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;)I", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;Landroidx/compose/runtime/Composer;I)J", "portfolioApplicationsEnabledProducts", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getPortfolioApplicationsEnabledProducts", "()Ljava/util/List;", "managedProductIds", "getManagedProductIds", "shareInvestingProductIds", "getShareInvestingProductIds", "savingsProductIds", "getSavingsProductIds", "toProductEntity", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "supportedPerformanceTypes", "", "Lcom/moneyfarm/data/enum/PerformanceType;", "getSupportedPerformanceTypes", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;)Ljava/util/Set;", "hasPortfolio", "", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "product", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/entities/product/ProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNoPortfolio", "", "(Lcom/moneyfarm/domain/datasource/UserDataSource;[Lcom/moneyfarm/domain/entities/product/ProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$Companion;", "getEntries", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$Companion;)Ljava/util/List;", "ordinal", "getOrdinal", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;)I", "multiBranchAllEntries", "fromModelPortfolioId", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$Companion;", "id", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DomainmodelExtensionsKt {
    private static final List<String> managedProductIds;
    private static final List<LifeInsuranceLine.MultiBranch> multiBranchAllEntries;
    private static final List<String> savingsProductIds;
    private static final List<String> shareInvestingProductIds;

    /* compiled from: DomainmodelExtensions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[PaymentEntity.Status.values().length];
            try {
                iArr[PaymentEntity.Status.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentEntity.Status.Clearing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LegacyPaymentMethodEntity.values().length];
            try {
                iArr2[LegacyPaymentMethodEntity.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LegacyPaymentMethodEntity.WireTransfer.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LegacyPaymentMethodEntity.DirectDebit.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LegacyPaymentMethodEntity.PSD2.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LegacyPaymentMethodEntity.IsaTransfer.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioCommons.Asset.values().length];
            try {
                iArr3[PortfolioCommons.Asset.CashAndShortTermGovernmentBonds.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[PortfolioCommons.Asset.DevelopedMarketsGovernmentBonds.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[PortfolioCommons.Asset.InflationLinkedBonds.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PortfolioCommons.Asset.InvestmentGradeCorporateBonds.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PortfolioCommons.Asset.HighYieldAndEmergingMarketsBonds.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[PortfolioCommons.Asset.DevelopedMarketsEquity.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[PortfolioCommons.Asset.EmergingMarketsEquity.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[PortfolioCommons.Asset.CommoditiesAndRealEstate.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[PortfolioCommons.Asset.Cash.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[PortfolioCommons.Asset.Other.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[PortfolioCommons.Asset.MultiAsset.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[PortfolioCommons.Asset.IndividualBonds.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[PortfolioCommons.Asset.Certificate.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PortfolioCommons.Category.values().length];
            try {
                iArr4[PortfolioCommons.Category.Bonds.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[PortfolioCommons.Category.Equity.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[PortfolioCommons.Category.Other.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ProductEntity.values().length];
            try {
                iArr5[ProductEntity.GiaAdviceAndExecution.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[ProductEntity.GiaAdvisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[ProductEntity.GiaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[ProductEntity.GiaExecutionOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[ProductEntity.IsaCash.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr5[ProductEntity.IsaDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr5[ProductEntity.IsaExecutionOnly.ordinal()] = 7;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr5[ProductEntity.JisaDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr5[ProductEntity.PipDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr5[ProductEntity.SIPPDiscretionary.ordinal()] = 10;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr5[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 11;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr5[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 12;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr5[ProductEntity.Unknown.ordinal()] = 13;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr5[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 14;
            } catch (NoSuchFieldError unused37) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    public static final String getNotificationLabel(PaymentEntity.Status status) {
        Intrinsics.checkNotNullParameter(status, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m13399getDashboardPortfolioCardPendingDdTransferJxLJQgU();
        }
        if (i != 2) {
            return null;
        }
        return MfSSmithersKey.INSTANCE.m13386getDashboardPortfolioCardClearingDdTransferJxLJQgU();
    }

    public static final String getPaymentMethodLabel(RecurringPaymentEntity recurringPaymentEntity) {
        Intrinsics.checkNotNullParameter(recurringPaymentEntity, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[recurringPaymentEntity.getPaymentMethod().ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16834getRecurringContributionsItemMethodCashJxLJQgU(), new MfSParam[0]);
        }
        if (i == 2) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16838getRecurringContributionsItemMethodWireTransferJxLJQgU(), new MfSParam[0]);
        }
        if (i == 3) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16835getRecurringContributionsItemMethodDirectDebitJxLJQgU(), new MfSParam[0]);
        }
        if (i == 4) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16837getRecurringContributionsItemMethodPsd2JxLJQgU(), new MfSParam[0]);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16836getRecurringContributionsItemMethodIsaTransferJxLJQgU(), new MfSParam[0]);
    }

    public static final int getAssetColorRes(PortfolioCompositionEntity.Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        return getColorRes(PortfolioCommons.Asset.INSTANCE.asset(asset.getId()));
    }

    public static final long getComposeColor(PortfolioCompositionEntity.Asset asset, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -1774833166, "C(<get-composeColor>)58@3504L12:DomainmodelExtensions.kt#590u4p");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1774833166, i, -1, "com.moneyfarm.domain.<get-composeColor> (DomainmodelExtensions.kt:58)");
        }
        long composeColor = getComposeColor(PortfolioCommons.Asset.INSTANCE.asset(asset.getId()), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return composeColor;
    }

    public static final int getColorRes(PortfolioCommons.Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[asset.ordinal()]) {
            case 1:
                return com.moneyfarm.designSystem.R.color.AllocationBondChild01;
            case 2:
                return com.moneyfarm.designSystem.R.color.AllocationBondChild02;
            case 3:
                return com.moneyfarm.designSystem.R.color.AllocationBondChild03;
            case 4:
                return com.moneyfarm.designSystem.R.color.AllocationBondChild04;
            case 5:
                return com.moneyfarm.designSystem.R.color.AllocationBondChild05;
            case 6:
                return com.moneyfarm.designSystem.R.color.AllocationEquityChild01;
            case 7:
                return com.moneyfarm.designSystem.R.color.AllocationEquityChild02;
            case 8:
                return com.moneyfarm.designSystem.R.color.AllocationOtherChild01;
            case 9:
                return com.moneyfarm.designSystem.R.color.AllocationOtherChild02;
            case 10:
                return com.moneyfarm.designSystem.R.color.AllocationOtherMain;
            case 11:
                return com.moneyfarm.designSystem.R.color.AllocationOtherMain;
            case 12:
                return com.moneyfarm.designSystem.R.color.AllocationOtherMain;
            case 13:
                return com.moneyfarm.designSystem.R.color.AllocationOtherMain;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final long getComposeColor(PortfolioCommons.Asset asset, Composer composer, int i) {
        long m12409getChild010d7_KjU;
        Intrinsics.checkNotNullParameter(asset, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -1774833166, "C(<get-composeColor>):DomainmodelExtensions.kt#590u4p");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1774833166, i, -1, "com.moneyfarm.domain.<get-composeColor> (DomainmodelExtensions.kt:79)");
        }
        switch (WhenMappings.$EnumSwitchMapping$2[asset.ordinal()]) {
            case 1:
                composer.startReplaceGroup(-512651463);
                ComposerKt.sourceInformation(composer, "80@4873L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12409getChild010d7_KjU();
                composer.endReplaceGroup();
                break;
            case 2:
                composer.startReplaceGroup(-512647879);
                ComposerKt.sourceInformation(composer, "81@4985L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12410getChild020d7_KjU();
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(-512644647);
                ComposerKt.sourceInformation(composer, "82@5086L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12411getChild030d7_KjU();
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(-512641127);
                ComposerKt.sourceInformation(composer, "83@5196L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12412getChild040d7_KjU();
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(-512637511);
                ComposerKt.sourceInformation(composer, "84@5309L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12413getChild050d7_KjU();
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(-512634151);
                ComposerKt.sourceInformation(composer, "85@5412L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12420getChild010d7_KjU();
                composer.endReplaceGroup();
                break;
            case 7:
                composer.startReplaceGroup(-512630823);
                ComposerKt.sourceInformation(composer, "86@5516L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12421getChild020d7_KjU();
                composer.endReplaceGroup();
                break;
            case 8:
                composer.startReplaceGroup(-512627431);
                ComposerKt.sourceInformation(composer, "87@5623L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12428getChild010d7_KjU();
                composer.endReplaceGroup();
                break;
            case 9:
                composer.startReplaceGroup(-512624679);
                ComposerKt.sourceInformation(composer, "88@5709L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12429getChild020d7_KjU();
                composer.endReplaceGroup();
                break;
            case 10:
                composer.startReplaceGroup(-512621898);
                ComposerKt.sourceInformation(composer, "89@5796L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 11:
                composer.startReplaceGroup(-512619050);
                ComposerKt.sourceInformation(composer, "90@5885L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 12:
                composer.startReplaceGroup(-512616042);
                ComposerKt.sourceInformation(composer, "91@5979L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 13:
                composer.startReplaceGroup(-512613162);
                ComposerKt.sourceInformation(composer, "92@6069L6");
                m12409getChild010d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-512653921);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12409getChild010d7_KjU;
    }

    public static final int getColorRes(PortfolioCommons.Category category) {
        Intrinsics.checkNotNullParameter(category, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$3[PortfolioCommons.Category.INSTANCE.category(category.getId()).ordinal()];
        if (i == 1) {
            return com.moneyfarm.designSystem.R.color.AllocationBondMain;
        }
        if (i == 2) {
            return com.moneyfarm.designSystem.R.color.AllocationEquityMain;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return com.moneyfarm.designSystem.R.color.AllocationOtherMain;
    }

    public static final long getComposeColor(PortfolioCommons.Category category, Composer composer, int i) {
        long m12414getMain0d7_KjU;
        Intrinsics.checkNotNullParameter(category, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, 1188996892, "C(<get-composeColor>):DomainmodelExtensions.kt#590u4p");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1188996892, i, -1, "com.moneyfarm.domain.<get-composeColor> (DomainmodelExtensions.kt:104)");
        }
        int i2 = WhenMappings.$EnumSwitchMapping$3[PortfolioCommons.Category.INSTANCE.category(category.getId()).ordinal()];
        if (i2 == 1) {
            composer.startReplaceGroup(164717376);
            ComposerKt.sourceInformation(composer, "105@6617L6");
            m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
            composer.endReplaceGroup();
        } else if (i2 == 2) {
            composer.startReplaceGroup(164720224);
            ComposerKt.sourceInformation(composer, "106@6704L6");
            m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
            composer.endReplaceGroup();
        } else {
            if (i2 != 3) {
                composer.startReplaceGroup(164713559);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(164723008);
            ComposerKt.sourceInformation(composer, "107@6792L6");
            m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12414getMain0d7_KjU;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003c, code lost:
    
        if (com.moneyfarm.core.facilities.featureproviding.FeatureProviders.INSTANCE.isEnabled(new com.moneyfarm.core.facilities.featureproviding.Feature.LifeInsuranceEnabled()) != false) goto L13;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0026. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<ProductEntity> getPortfolioApplicationsEnabledProducts() {
        EnumEntries<ProductEntity> entries = ProductEntity.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ProductEntity productEntity : entries) {
            switch (WhenMappings.$EnumSwitchMapping$4[productEntity.ordinal()]) {
                case 12:
                case 13:
                    productEntity = null;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    if (productEntity != null) {
                        arrayList.add(productEntity);
                    }
                case 14:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    public static final List<String> getManagedProductIds() {
        return managedProductIds;
    }

    static {
        List listOf = CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.GiaAdvisory, ProductEntity.GiaDiscretionary, ProductEntity.IsaDiscretionary, ProductEntity.JisaDiscretionary, ProductEntity.LifeInsuranceDiscretionary, ProductEntity.PipDiscretionary, ProductEntity.SIPPDiscretionaryV2, ProductEntity.SIPPDiscretionaryV2FAD, ProductEntity.SIPPDiscretionary});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductEntity) it.next()).getKey());
        }
        managedProductIds = arrayList;
        List listOf2 = CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.GiaAdviceAndExecution, ProductEntity.GiaExecutionOnly, ProductEntity.IsaExecutionOnly});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf2, 10));
        Iterator it2 = listOf2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ProductEntity) it2.next()).getKey());
        }
        shareInvestingProductIds = arrayList2;
        List listOf3 = CollectionsKt.listOf(ProductEntity.IsaCash);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf3, 10));
        Iterator it3 = listOf3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((ProductEntity) it3.next()).getKey());
        }
        savingsProductIds = arrayList3;
        multiBranchAllEntries = CollectionsKt.listOf((Object[]) new LifeInsuranceLine.MultiBranch[]{LifeInsuranceLine.MultiBranch.LineA.INSTANCE, LifeInsuranceLine.MultiBranch.LineB.INSTANCE, LifeInsuranceLine.MultiBranch.LineC.INSTANCE, LifeInsuranceLine.MultiBranch.LineD.INSTANCE, LifeInsuranceLine.MultiBranch.LineE.INSTANCE});
    }

    public static final List<String> getShareInvestingProductIds() {
        return shareInvestingProductIds;
    }

    public static final List<String> getSavingsProductIds() {
        return savingsProductIds;
    }

    public static final ProductEntity toProductEntity(AccountProductEntity accountProductEntity) {
        ProductEntity productEntity;
        Intrinsics.checkNotNullParameter(accountProductEntity, "<this>");
        String id = accountProductEntity.getId();
        ProductEntity[] values = ProductEntity.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                productEntity = null;
                break;
            }
            productEntity = values[i];
            ProductEntity productEntity2 = productEntity;
            if (id != null && StringsKt.equals(id, productEntity2.getKey(), true)) {
                break;
            }
            i++;
        }
        ProductEntity productEntity3 = productEntity;
        return productEntity3 == null ? ProductEntity.Unknown : productEntity3;
    }

    public static final Set<PerformanceType> getSupportedPerformanceTypes(ProductEntity productEntity) {
        Intrinsics.checkNotNullParameter(productEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$4[productEntity.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
                return SetsKt.setOf((Object[]) new PerformanceType[]{PerformanceType.MoneyWeighted, PerformanceType.TimeWeighted});
            case 5:
            case 13:
            case 14:
                return SetsKt.emptySet();
            case 9:
                return SetsKt.setOf(PerformanceType.MoneyWeighted);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object hasPortfolio(UserDataSource userDataSource, ProductEntity productEntity, Continuation<? super Boolean> continuation) {
        DomainmodelExtensionsKt$hasPortfolio$1 domainmodelExtensionsKt$hasPortfolio$1;
        int i;
        List list;
        if (continuation instanceof DomainmodelExtensionsKt$hasPortfolio$1) {
            domainmodelExtensionsKt$hasPortfolio$1 = (DomainmodelExtensionsKt$hasPortfolio$1) continuation;
            if ((domainmodelExtensionsKt$hasPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                domainmodelExtensionsKt$hasPortfolio$1.label -= Integer.MIN_VALUE;
                Object obj = domainmodelExtensionsKt$hasPortfolio$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = domainmodelExtensionsKt$hasPortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    domainmodelExtensionsKt$hasPortfolio$1.L$0 = SpillingKt.nullOutSpilledVariable(userDataSource);
                    domainmodelExtensionsKt$hasPortfolio$1.L$1 = productEntity;
                    domainmodelExtensionsKt$hasPortfolio$1.label = 1;
                    obj = userDataSource.getAccounts(domainmodelExtensionsKt$hasPortfolio$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    productEntity = (ProductEntity) domainmodelExtensionsKt$hasPortfolio$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                boolean z = false;
                if (list != null) {
                    z = isNotAttached.countFor((List<AccountEntity>) list, productEntity) > 0;
                }
                return Boxing.boxBoolean(z);
            }
        }
        domainmodelExtensionsKt$hasPortfolio$1 = new DomainmodelExtensionsKt$hasPortfolio$1(continuation);
        Object obj2 = domainmodelExtensionsKt$hasPortfolio$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = domainmodelExtensionsKt$hasPortfolio$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        boolean z2 = false;
        if (list != null) {
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object hasPortfolio(UserDataSource userDataSource, PortfolioTypeEntity portfolioTypeEntity, Continuation<? super Boolean> continuation) {
        DomainmodelExtensionsKt$hasPortfolio$3 domainmodelExtensionsKt$hasPortfolio$3;
        int i;
        List list;
        if (continuation instanceof DomainmodelExtensionsKt$hasPortfolio$3) {
            domainmodelExtensionsKt$hasPortfolio$3 = (DomainmodelExtensionsKt$hasPortfolio$3) continuation;
            if ((domainmodelExtensionsKt$hasPortfolio$3.label & Integer.MIN_VALUE) != 0) {
                domainmodelExtensionsKt$hasPortfolio$3.label -= Integer.MIN_VALUE;
                Object obj = domainmodelExtensionsKt$hasPortfolio$3.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = domainmodelExtensionsKt$hasPortfolio$3.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    domainmodelExtensionsKt$hasPortfolio$3.L$0 = SpillingKt.nullOutSpilledVariable(userDataSource);
                    domainmodelExtensionsKt$hasPortfolio$3.L$1 = portfolioTypeEntity;
                    domainmodelExtensionsKt$hasPortfolio$3.label = 1;
                    obj = userDataSource.getAccounts(domainmodelExtensionsKt$hasPortfolio$3);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    portfolioTypeEntity = (PortfolioTypeEntity) domainmodelExtensionsKt$hasPortfolio$3.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                boolean z = false;
                if (list != null) {
                    z = isNotAttached.countFor((List<AccountEntity>) list, portfolioTypeEntity) > 0;
                }
                return Boxing.boxBoolean(z);
            }
        }
        domainmodelExtensionsKt$hasPortfolio$3 = new DomainmodelExtensionsKt$hasPortfolio$3(continuation);
        Object obj2 = domainmodelExtensionsKt$hasPortfolio$3.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = domainmodelExtensionsKt$hasPortfolio$3.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        boolean z2 = false;
        if (list != null) {
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object hasNoPortfolio(UserDataSource userDataSource, PortfolioTypeEntity portfolioTypeEntity, Continuation<? super Boolean> continuation) {
        DomainmodelExtensionsKt$hasNoPortfolio$1 domainmodelExtensionsKt$hasNoPortfolio$1;
        int i;
        boolean z;
        List list;
        if (continuation instanceof DomainmodelExtensionsKt$hasNoPortfolio$1) {
            domainmodelExtensionsKt$hasNoPortfolio$1 = (DomainmodelExtensionsKt$hasNoPortfolio$1) continuation;
            if ((domainmodelExtensionsKt$hasNoPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                domainmodelExtensionsKt$hasNoPortfolio$1.label -= Integer.MIN_VALUE;
                Object obj = domainmodelExtensionsKt$hasNoPortfolio$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = domainmodelExtensionsKt$hasNoPortfolio$1.label;
                z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    domainmodelExtensionsKt$hasNoPortfolio$1.L$0 = SpillingKt.nullOutSpilledVariable(userDataSource);
                    domainmodelExtensionsKt$hasNoPortfolio$1.L$1 = portfolioTypeEntity;
                    domainmodelExtensionsKt$hasNoPortfolio$1.label = 1;
                    obj = userDataSource.getAccounts(domainmodelExtensionsKt$hasNoPortfolio$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    portfolioTypeEntity = (PortfolioTypeEntity) domainmodelExtensionsKt$hasNoPortfolio$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                if (list != null && isNotAttached.countFor((List<AccountEntity>) list, portfolioTypeEntity) != 0) {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }
        }
        domainmodelExtensionsKt$hasNoPortfolio$1 = new DomainmodelExtensionsKt$hasNoPortfolio$1(continuation);
        Object obj2 = domainmodelExtensionsKt$hasNoPortfolio$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = domainmodelExtensionsKt$hasNoPortfolio$1.label;
        z = true;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        if (list != null) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object hasNoPortfolio(UserDataSource userDataSource, ProductEntity[] productEntityArr, Continuation<? super Boolean> continuation) {
        DomainmodelExtensionsKt$hasNoPortfolio$3 domainmodelExtensionsKt$hasNoPortfolio$3;
        int i;
        List list;
        if (continuation instanceof DomainmodelExtensionsKt$hasNoPortfolio$3) {
            domainmodelExtensionsKt$hasNoPortfolio$3 = (DomainmodelExtensionsKt$hasNoPortfolio$3) continuation;
            if ((domainmodelExtensionsKt$hasNoPortfolio$3.label & Integer.MIN_VALUE) != 0) {
                domainmodelExtensionsKt$hasNoPortfolio$3.label -= Integer.MIN_VALUE;
                Object obj = domainmodelExtensionsKt$hasNoPortfolio$3.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = domainmodelExtensionsKt$hasNoPortfolio$3.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    domainmodelExtensionsKt$hasNoPortfolio$3.L$0 = SpillingKt.nullOutSpilledVariable(userDataSource);
                    domainmodelExtensionsKt$hasNoPortfolio$3.L$1 = productEntityArr;
                    domainmodelExtensionsKt$hasNoPortfolio$3.label = 1;
                    obj = userDataSource.getAccounts(domainmodelExtensionsKt$hasNoPortfolio$3);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    productEntityArr = (ProductEntity[]) domainmodelExtensionsKt$hasNoPortfolio$3.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                if (list != null) {
                    int length = productEntityArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (isNotAttached.countFor((List<AccountEntity>) list, productEntityArr[i2]) != 0) {
                                z = false;
                                break;
                            }
                            i2++;
                        } else {
                            break;
                        }
                    }
                }
                return Boxing.boxBoolean(z);
            }
        }
        domainmodelExtensionsKt$hasNoPortfolio$3 = new DomainmodelExtensionsKt$hasNoPortfolio$3(continuation);
        Object obj2 = domainmodelExtensionsKt$hasNoPortfolio$3.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = domainmodelExtensionsKt$hasNoPortfolio$3.label;
        boolean z2 = true;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        if (list != null) {
        }
        return Boxing.boxBoolean(z2);
    }

    public static final List<LifeInsuranceLine.MultiBranch> getEntries(LifeInsuranceLine.MultiBranch.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        LifeInsuranceLine.MultiBranch[] multiBranchArr = new LifeInsuranceLine.MultiBranch[5];
        LifeInsuranceLine.MultiBranch.LineA lineA = LifeInsuranceLine.MultiBranch.LineA.INSTANCE;
        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceLineA())) {
            lineA = null;
        }
        multiBranchArr[0] = lineA;
        multiBranchArr[1] = LifeInsuranceLine.MultiBranch.LineB.INSTANCE;
        multiBranchArr[2] = LifeInsuranceLine.MultiBranch.LineC.INSTANCE;
        multiBranchArr[3] = LifeInsuranceLine.MultiBranch.LineD.INSTANCE;
        multiBranchArr[4] = LifeInsuranceLine.MultiBranch.LineE.INSTANCE;
        return CollectionsKt.listOfNotNull((Object[]) multiBranchArr);
    }

    public static final int getOrdinal(LifeInsuranceLine.MultiBranch multiBranch) {
        Intrinsics.checkNotNullParameter(multiBranch, "<this>");
        return getEntries(LifeInsuranceLine.MultiBranch.INSTANCE).indexOf(multiBranch);
    }

    public static final LifeInsuranceLine fromModelPortfolioId(LifeInsuranceLine.Companion companion, String id) {
        Object obj;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, LifeInsuranceLine.FirstBranch.INSTANCE.getModelPortfolioId())) {
            return LifeInsuranceLine.FirstBranch.INSTANCE;
        }
        Iterator<T> it = multiBranchAllEntries.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((LifeInsuranceLine.MultiBranch) obj).getModelPortfolioId(), id)) {
                break;
            }
        }
        return (LifeInsuranceLine) obj;
    }
}
