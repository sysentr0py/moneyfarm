package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.activities.models.Category;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.models.FilterCategory;
import com.rudderstack.android.sdk.core.MessageType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: GetActivitiesUseCase.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jp\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u0086B¢\u0006\u0002\u0010\u0018Jh\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0082@¢\u0006\u0002\u0010\u001cJ>\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u0082@¢\u0006\u0002\u0010\u001eJ,\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000b0 H\u0082@¢\u0006\u0002\u0010!J*\u0010\"\u001a\u00020#2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010$\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010%\u001a\u00020#H\u0002J\u001e\u0010&\u001a\u00020#2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\u0006\u0010'\u001a\u00020\u0017H\u0002J$\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010)\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010%\u001a\u00020#H\u0082@¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010,J\f\u0010-\u001a\u00020.*\u00020\u001bH\u0002J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0082@¢\u0006\u0002\u00100J\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u000b*\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0002J\u0010\u0010-\u001a\u0004\u0018\u000101*\u0004\u0018\u000102H\u0002J\f\u0010-\u001a\u000203*\u000204H\u0002J\f\u0010-\u001a\u000205*\u000206H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/moneyfarm/core/interactors/activities/GetActivitiesUseCase;", "", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/sections/activities/models/Entry;", MessageType.PAGE, "", "itemsPerPage", "startDate", "", "cashFlowMetadataTypes", "", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "destinationFilters", "categoryFilters", "Lcom/moneyfarm/sections/activities/models/FilterCategory;", "(IILjava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Lcom/moneyfarm/data/publicApi/Activities$Entry;", "(IILjava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEntries", "(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entriesGroupedByReason", "", "(Ljava/util/Map$Entry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDestinationEnabled", "", "destinationId", "revertToAvailableCash", "isCategoryEnabled", "category", "destinationName", "portfolioId", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convert", "Lcom/moneyfarm/sections/activities/models/ActivityData;", "buildCorporateActionsEntries", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/moneyfarm/sections/activities/models/ActivityData$Side;", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Side;", "Lcom/moneyfarm/sections/activities/models/ActivityData$Reason;", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;", "Lcom/moneyfarm/sections/activities/models/ActivityData$SubReason;", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase {
    public static final String AVAILABLE_CASH = "AvailableCash";
    private final Datamanager dataManager;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    /* compiled from: GetActivitiesUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[Activities.Entry.Metadata.Type.values().length];
            try {
                iArr[Activities.Entry.Metadata.Type.AdvisoryFee.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BeStockExchangeTax012.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BeStockExchangeTax035.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BeStockExchangeTax132.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BondAccruedInterest.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BondCoupon.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.BonusPayment.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CapitalGainTax.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CapitalGainTaxRefund.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CorporateActionsCompensation.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CorporateActionsFractions.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CurrencyConversionFee.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.CustodyFee.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Deposit.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Disinvestment.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.GiroOut.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Dividend.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.DividendTax.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.DividendTaxRefund.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Fee.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.FeeRefund.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.ItFinancialTransactionTax.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.EsFinancialTransactionTax.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.FrFinancialTransactionTax.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Investment.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.GiroIn.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Maturity.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.MyStampDuty.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.IEStampDuty.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.IEIrishPTML.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.HKStampDuty.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.GBStampDuty.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.GBPTMLevy.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.GlobalCustodyFee.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.StampDutyTax.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.StampDutyTaxRefund.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.TradingFee.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.UpFrontFee.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WealthPlatformFee.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.Withdrawal.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxAccruedInterestCredit.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxAccruedInterestDebit.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxCouponCredit.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxCouponDebit.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxIssueDiscountCredit.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.WithholdingTaxIssueDiscountDebit.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[Activities.Entry.Metadata.Type.ZASecurityTransferTax.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Activities.Entry.Type.values().length];
            try {
                iArr2[Activities.Entry.Type.CashFlow.ordinal()] = 1;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr2[Activities.Entry.Type.Trade.ordinal()] = 2;
            } catch (NoSuchFieldError unused49) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Activities.Entry.Metadata.Side.values().length];
            try {
                iArr3[Activities.Entry.Metadata.Side.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr3[Activities.Entry.Metadata.Side.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused51) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[Activities.Entry.Metadata.ReasonType.values().length];
            try {
                iArr4[Activities.Entry.Metadata.ReasonType.MarketOrder.ordinal()] = 1;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr4[Activities.Entry.Metadata.ReasonType.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr4[Activities.Entry.Metadata.ReasonType.AssetTransfer.ordinal()] = 3;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr4[Activities.Entry.Metadata.ReasonType.CorporateAction.ordinal()] = 4;
            } catch (NoSuchFieldError unused55) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[Activities.Entry.Metadata.PriceUnit.values().length];
            try {
                iArr5[Activities.Entry.Metadata.PriceUnit.Percentage.ordinal()] = 1;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr5[Activities.Entry.Metadata.PriceUnit.Amount.ordinal()] = 2;
            } catch (NoSuchFieldError unused57) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[Activities.Entry.Metadata.SubReasonType.values().length];
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.Maturity.ordinal()] = 1;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.PartialMaturity.ordinal()] = 2;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.EarlyMaturity.ordinal()] = 3;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.StockSplit.ordinal()] = 4;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.ReverseStockSplit.ordinal()] = 5;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.Merger.ordinal()] = 6;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.CapitalIncrease.ordinal()] = 7;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.Delisting.ordinal()] = 8;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.RepurchaseOffer.ordinal()] = 9;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.TenderOffer.ordinal()] = 10;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr6[Activities.Entry.Metadata.SubReasonType.BonusIssue.ordinal()] = 11;
            } catch (NoSuchFieldError unused68) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    public GetActivitiesUseCase(Datamanager dataManager, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.dataManager = dataManager;
        this.userDataSource = userDataSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(int i, int i2, String str, Set<? extends Activities.Entry.Metadata.Type> set, Set<String> set2, Set<? extends FilterCategory> set3, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends Entry>>> continuation) {
        GetActivitiesUseCase$invoke$1 getActivitiesUseCase$invoke$1;
        int i3;
        if (continuation instanceof GetActivitiesUseCase$invoke$1) {
            getActivitiesUseCase$invoke$1 = (GetActivitiesUseCase$invoke$1) continuation;
            if ((getActivitiesUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$invoke$1.label -= Integer.MIN_VALUE;
                GetActivitiesUseCase$invoke$1 getActivitiesUseCase$invoke$12 = getActivitiesUseCase$invoke$1;
                Object obj = getActivitiesUseCase$invoke$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = getActivitiesUseCase$invoke$12.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Activities.Entry> emptyList = CollectionsKt.emptyList();
                    getActivitiesUseCase$invoke$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    getActivitiesUseCase$invoke$12.L$1 = SpillingKt.nullOutSpilledVariable(set);
                    getActivitiesUseCase$invoke$12.L$2 = SpillingKt.nullOutSpilledVariable(set2);
                    getActivitiesUseCase$invoke$12.L$3 = SpillingKt.nullOutSpilledVariable(set3);
                    getActivitiesUseCase$invoke$12.I$0 = i;
                    getActivitiesUseCase$invoke$12.I$1 = i2;
                    getActivitiesUseCase$invoke$12.label = 1;
                    obj = fetchEntries(i, i2, str, set, set2, set3, emptyList, getActivitiesUseCase$invoke$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = getActivitiesUseCase$invoke$12.I$1;
                    int i5 = getActivitiesUseCase$invoke$12.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                return list == null ? new Either.Right(list) : new Either.Left(MfErrorEntity.EmptyError.INSTANCE);
            }
        }
        getActivitiesUseCase$invoke$1 = new GetActivitiesUseCase$invoke$1(this, continuation);
        GetActivitiesUseCase$invoke$1 getActivitiesUseCase$invoke$122 = getActivitiesUseCase$invoke$1;
        Object obj2 = getActivitiesUseCase$invoke$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = getActivitiesUseCase$invoke$122.label;
        if (i3 != 0) {
        }
        List list2 = (List) obj2;
        if (list2 == null) {
        }
    }

    public static /* synthetic */ Object invoke$default(GetActivitiesUseCase getActivitiesUseCase, int i, int i2, String str, Set set, Set set2, Set set3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 1000;
        }
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        if ((i3 & 16) != 0) {
            set2 = SetsKt.emptySet();
        }
        if ((i3 & 32) != 0) {
            set3 = SetsKt.emptySet();
        }
        Set set4 = set3;
        Set set5 = set2;
        String str2 = str;
        return getActivitiesUseCase.invoke(i, i2, str2, set, set5, set4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0160, code lost:
    
        if (r1 == r9) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchEntries(int i, int i2, String str, Set<? extends Activities.Entry.Metadata.Type> set, Set<String> set2, Set<? extends FilterCategory> set3, List<Activities.Entry> list, Continuation<? super List<? extends Entry>> continuation) {
        GetActivitiesUseCase$fetchEntries$1 getActivitiesUseCase$fetchEntries$1;
        int i3;
        Set<? extends Activities.Entry.Metadata.Type> set4;
        Set<String> set5;
        Set<? extends FilterCategory> set6;
        Object obj;
        List<Activities.Entry> list2;
        int i4;
        int i5;
        String str2;
        ApiResult apiResult;
        if (continuation instanceof GetActivitiesUseCase$fetchEntries$1) {
            getActivitiesUseCase$fetchEntries$1 = (GetActivitiesUseCase$fetchEntries$1) continuation;
            if ((getActivitiesUseCase$fetchEntries$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$fetchEntries$1.label -= Integer.MIN_VALUE;
                GetActivitiesUseCase$fetchEntries$1 getActivitiesUseCase$fetchEntries$12 = getActivitiesUseCase$fetchEntries$1;
                Object obj2 = getActivitiesUseCase$fetchEntries$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = getActivitiesUseCase$fetchEntries$12.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Datamanager datamanager = this.dataManager;
                    getActivitiesUseCase$fetchEntries$12.L$0 = str;
                    getActivitiesUseCase$fetchEntries$12.L$1 = set;
                    getActivitiesUseCase$fetchEntries$12.L$2 = set2;
                    getActivitiesUseCase$fetchEntries$12.L$3 = set3;
                    getActivitiesUseCase$fetchEntries$12.L$4 = list;
                    getActivitiesUseCase$fetchEntries$12.I$0 = i;
                    getActivitiesUseCase$fetchEntries$12.I$1 = i2;
                    getActivitiesUseCase$fetchEntries$12.label = 1;
                    Object activities = datamanager.getActivities(i, i2, str, set, getActivitiesUseCase$fetchEntries$12);
                    if (activities != coroutine_suspended) {
                        set4 = set;
                        set5 = set2;
                        set6 = set3;
                        obj = activities;
                        list2 = list;
                        i4 = i;
                        i5 = i2;
                        str2 = str;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i6 = getActivitiesUseCase$fetchEntries$12.I$2;
                        int i7 = getActivitiesUseCase$fetchEntries$12.I$1;
                        int i8 = getActivitiesUseCase$fetchEntries$12.I$0;
                        ResultKt.throwOnFailure(obj2);
                        return (List) obj2;
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = getActivitiesUseCase$fetchEntries$12.I$2;
                    int i10 = getActivitiesUseCase$fetchEntries$12.I$1;
                    int i11 = getActivitiesUseCase$fetchEntries$12.I$0;
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                i5 = getActivitiesUseCase$fetchEntries$12.I$1;
                i4 = getActivitiesUseCase$fetchEntries$12.I$0;
                List<Activities.Entry> list3 = (List) getActivitiesUseCase$fetchEntries$12.L$4;
                Set<? extends FilterCategory> set7 = (Set) getActivitiesUseCase$fetchEntries$12.L$3;
                Set<String> set8 = (Set) getActivitiesUseCase$fetchEntries$12.L$2;
                Set<? extends Activities.Entry.Metadata.Type> set9 = (Set) getActivitiesUseCase$fetchEntries$12.L$1;
                str2 = (String) getActivitiesUseCase$fetchEntries$12.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
                list2 = list3;
                set4 = set9;
                set6 = set7;
                set5 = set8;
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    List<Activities.Entry> list4 = list2;
                    ApiResult.Success success = (ApiResult.Success) apiResult;
                    List<Activities.Entry> items = ((Activities) success.getValue()).getItems();
                    if (items == null) {
                        items = CollectionsKt.emptyList();
                    }
                    List<Activities.Entry> plus = CollectionsKt.plus((Collection) list4, (Iterable) items);
                    int size = plus.size();
                    Integer totalItems = ((Activities) success.getValue()).getTotalItems();
                    int i12 = size >= (totalItems != null ? totalItems.intValue() : 0) ? 1 : 0;
                    if (i12 != 0) {
                        getActivitiesUseCase$fetchEntries$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        getActivitiesUseCase$fetchEntries$12.L$1 = SpillingKt.nullOutSpilledVariable(set4);
                        getActivitiesUseCase$fetchEntries$12.L$2 = SpillingKt.nullOutSpilledVariable(set5);
                        getActivitiesUseCase$fetchEntries$12.L$3 = SpillingKt.nullOutSpilledVariable(set6);
                        getActivitiesUseCase$fetchEntries$12.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                        getActivitiesUseCase$fetchEntries$12.L$5 = SpillingKt.nullOutSpilledVariable(apiResult);
                        getActivitiesUseCase$fetchEntries$12.L$6 = SpillingKt.nullOutSpilledVariable(plus);
                        getActivitiesUseCase$fetchEntries$12.I$0 = i4;
                        getActivitiesUseCase$fetchEntries$12.I$1 = i5;
                        getActivitiesUseCase$fetchEntries$12.I$2 = i12;
                        getActivitiesUseCase$fetchEntries$12.label = 2;
                        obj2 = buildEntries(plus, set5, set6, getActivitiesUseCase$fetchEntries$12);
                    } else {
                        getActivitiesUseCase$fetchEntries$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        getActivitiesUseCase$fetchEntries$12.L$1 = SpillingKt.nullOutSpilledVariable(set4);
                        getActivitiesUseCase$fetchEntries$12.L$2 = SpillingKt.nullOutSpilledVariable(set5);
                        getActivitiesUseCase$fetchEntries$12.L$3 = SpillingKt.nullOutSpilledVariable(set6);
                        getActivitiesUseCase$fetchEntries$12.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                        getActivitiesUseCase$fetchEntries$12.L$5 = SpillingKt.nullOutSpilledVariable(apiResult);
                        getActivitiesUseCase$fetchEntries$12.L$6 = SpillingKt.nullOutSpilledVariable(plus);
                        getActivitiesUseCase$fetchEntries$12.I$0 = i4;
                        getActivitiesUseCase$fetchEntries$12.I$1 = i5;
                        getActivitiesUseCase$fetchEntries$12.I$2 = i12;
                        getActivitiesUseCase$fetchEntries$12.label = 3;
                        Object fetchEntries = fetchEntries(i4 + 1, i5, str2, set4, set5, set6, plus, getActivitiesUseCase$fetchEntries$12);
                        if (fetchEntries != coroutine_suspended) {
                            return fetchEntries;
                        }
                    }
                    return coroutine_suspended;
                }
                if (apiResult instanceof ApiResult.Error) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        getActivitiesUseCase$fetchEntries$1 = new GetActivitiesUseCase$fetchEntries$1(this, continuation);
        GetActivitiesUseCase$fetchEntries$1 getActivitiesUseCase$fetchEntries$122 = getActivitiesUseCase$fetchEntries$1;
        Object obj22 = getActivitiesUseCase$fetchEntries$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = getActivitiesUseCase$fetchEntries$122.label;
        if (i3 != 0) {
        }
        apiResult = (ApiResult) obj;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x1e72. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0025. Please report as an issue. */
    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 7265 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1d22  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x3ddf  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x3ef5  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x4ad4  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x1c95  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x4afb  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x1bea  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x4b41 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:533:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0b91  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0cd5  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0d77  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0e19  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0ebb  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0f5d  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0fff  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x10a1  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x1143  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x11e5  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x1287  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x1329  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x13cb  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x146d  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x150f  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x15d5  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x1678  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x171a  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x17bc  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x185e  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x1900  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x19a2  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x1a45  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x1ae7  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x1b89  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r12v280, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1019, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v119, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1326, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v143, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v167, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v191, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v215, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v254, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v277, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v301, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v325, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v349, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v373, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v397, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v421, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v445, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v469, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v493, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v517, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v541, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v565, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v589, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v613, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v637, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v661, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v685, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v709, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v733, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v757, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v781, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v805, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v829, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v853, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v877, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v901, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v925, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v949, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v95, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v973, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v997, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:334:0x3ebe -> B:327:0x3ef1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:335:0x3ef5 -> B:13:0x4ab0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:437:0x4a58 -> B:12:0x4a68). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:440:0x4ab3 -> B:14:0x4aca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:453:0x1ced -> B:15:0x1d1c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:480:0x1c70 -> B:442:0x4af7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x487a -> B:13:0x4ab0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildEntries(List<Activities.Entry> list, Set<String> set, Set<? extends FilterCategory> set2, Continuation<? super List<? extends Entry>> continuation) {
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$1;
        int i;
        int i2;
        List list2;
        Map.Entry<String, ? extends List<Activities.Entry>> entry;
        Set<String> set3;
        Map map;
        Set<? extends FilterCategory> set4;
        Map.Entry entry2;
        ArrayList arrayList;
        Map map2;
        Iterator it;
        int i3;
        int i4;
        int i5;
        Object obj;
        Map.Entry entry3;
        List<Activities.Entry> list3;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$12;
        Object obj2;
        Iterator it2;
        Object obj3;
        Ref.BooleanRef booleanRef;
        Map.Entry entry4;
        Map.Entry entry5;
        Iterator it3;
        Ref.BooleanRef booleanRef2;
        int i6;
        List list4;
        Map.Entry<String, ? extends List<Activities.Entry>> entry6;
        Set<String> set5;
        int i7;
        int i8;
        int i9;
        List<Activities.Entry> list5;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$13;
        Object obj4;
        Object obj5;
        List<Activities.Entry> list6;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$14;
        int i10;
        int i11;
        Ref.BooleanRef booleanRef3;
        Iterator it4;
        Iterator it5;
        Set<String> set6;
        Object obj6;
        int i12;
        int i13;
        int i14;
        List list7;
        Map.Entry<String, ? extends List<Activities.Entry>> entry7;
        Set<String> set7;
        int i15;
        int i16;
        int i17;
        List<Activities.Entry> list8;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$15;
        Object obj7;
        Object obj8;
        int i18;
        List list9;
        Map.Entry<String, ? extends List<Activities.Entry>> entry8;
        Set<String> set8;
        int i19;
        int i20;
        int i21;
        List<Activities.Entry> list10;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$16;
        Object obj9;
        Object obj10;
        int i22;
        List list11;
        Map.Entry<String, ? extends List<Activities.Entry>> entry9;
        Set<String> set9;
        int i23;
        int i24;
        int i25;
        List<Activities.Entry> list12;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$17;
        Object obj11;
        Object obj12;
        int i26;
        List list13;
        Map.Entry<String, ? extends List<Activities.Entry>> entry10;
        Set<String> set10;
        int i27;
        int i28;
        int i29;
        List<Activities.Entry> list14;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$18;
        Object obj13;
        Object obj14;
        int i30;
        List list15;
        Map.Entry<String, ? extends List<Activities.Entry>> entry11;
        Set<String> set11;
        int i31;
        int i32;
        int i33;
        List<Activities.Entry> list16;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$19;
        Object obj15;
        Object obj16;
        int i34;
        int i35;
        List list17;
        Set<String> set12;
        Object obj17;
        Map.Entry<String, ? extends List<Activities.Entry>> entry12;
        int i36;
        Map map3;
        int i37;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$110;
        List<Activities.Entry> list18;
        Iterator it6;
        Object obj18;
        Object obj19;
        int i38;
        int i39;
        List list19;
        Iterator it7;
        Map.Entry<String, ? extends List<Activities.Entry>> entry13;
        Map.Entry entry14;
        Map.Entry entry15;
        Iterator it8;
        Object obj20;
        ArrayList arrayList2;
        int i40;
        Activities.Entry entry16;
        int i41;
        Iterator it9;
        Ref.BooleanRef booleanRef4;
        Iterator it10;
        int i42;
        Map.Entry entry17;
        Set<String> set13;
        Iterable iterable;
        Activities.Entry entry18;
        Set<? extends FilterCategory> set14;
        int i43;
        int i44;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$111;
        Object obj21;
        int i45;
        Map.Entry<String, ? extends List<Activities.Entry>> entry19;
        List<Activities.Entry> list20;
        int i46;
        List list21;
        Map.Entry<String, ? extends List<Activities.Entry>> entry20;
        Set<String> set15;
        int i47;
        int i48;
        int i49;
        List<Activities.Entry> list22;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$112;
        Object obj22;
        Object obj23;
        int i50;
        List list23;
        Map.Entry<String, ? extends List<Activities.Entry>> entry21;
        Set<String> set16;
        int i51;
        int i52;
        int i53;
        List<Activities.Entry> list24;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$113;
        Object obj24;
        Object obj25;
        int i54;
        List list25;
        Map.Entry<String, ? extends List<Activities.Entry>> entry22;
        Set<String> set17;
        int i55;
        int i56;
        int i57;
        List<Activities.Entry> list26;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$114;
        Object obj26;
        Object obj27;
        int i58;
        List list27;
        Map.Entry<String, ? extends List<Activities.Entry>> entry23;
        Set<String> set18;
        int i59;
        int i60;
        int i61;
        List<Activities.Entry> list28;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$115;
        Object obj28;
        Object obj29;
        int i62;
        List list29;
        Map.Entry<String, ? extends List<Activities.Entry>> entry24;
        Set<String> set19;
        int i63;
        int i64;
        int i65;
        List<Activities.Entry> list30;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$116;
        Object obj30;
        Object obj31;
        int i66;
        List list31;
        Map.Entry<String, ? extends List<Activities.Entry>> entry25;
        Set<String> set20;
        int i67;
        int i68;
        int i69;
        List<Activities.Entry> list32;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$117;
        Object obj32;
        Object obj33;
        int i70;
        List list33;
        Map.Entry<String, ? extends List<Activities.Entry>> entry26;
        Set<String> set21;
        int i71;
        int i72;
        int i73;
        List<Activities.Entry> list34;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$118;
        Object obj34;
        Object obj35;
        int i74;
        List list35;
        Map.Entry<String, ? extends List<Activities.Entry>> entry27;
        Set<String> set22;
        int i75;
        int i76;
        int i77;
        List<Activities.Entry> list36;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$119;
        Object obj36;
        Object obj37;
        int i78;
        List list37;
        Map.Entry<String, ? extends List<Activities.Entry>> entry28;
        Set<String> set23;
        int i79;
        int i80;
        int i81;
        List<Activities.Entry> list38;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$120;
        Object obj38;
        Object obj39;
        int i82;
        List list39;
        Map.Entry<String, ? extends List<Activities.Entry>> entry29;
        Set<String> set24;
        int i83;
        int i84;
        int i85;
        List<Activities.Entry> list40;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$121;
        Object obj40;
        Object obj41;
        int i86;
        List list41;
        Map.Entry<String, ? extends List<Activities.Entry>> entry30;
        Set<String> set25;
        int i87;
        int i88;
        int i89;
        List<Activities.Entry> list42;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$122;
        Object obj42;
        Object obj43;
        int i90;
        List list43;
        Map.Entry<String, ? extends List<Activities.Entry>> entry31;
        Set<String> set26;
        int i91;
        int i92;
        int i93;
        List<Activities.Entry> list44;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$123;
        Object obj44;
        Object obj45;
        int i94;
        List list45;
        Map.Entry<String, ? extends List<Activities.Entry>> entry32;
        Set<String> set27;
        int i95;
        int i96;
        int i97;
        List<Activities.Entry> list46;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$124;
        Object obj46;
        Object obj47;
        int i98;
        List list47;
        Map.Entry<String, ? extends List<Activities.Entry>> entry33;
        Set<String> set28;
        int i99;
        int i100;
        int i101;
        List<Activities.Entry> list48;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$125;
        Object obj48;
        Object obj49;
        int i102;
        List list49;
        Map.Entry<String, ? extends List<Activities.Entry>> entry34;
        Set<String> set29;
        int i103;
        int i104;
        int i105;
        List<Activities.Entry> list50;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$126;
        Object obj50;
        Object obj51;
        int i106;
        List list51;
        Map.Entry<String, ? extends List<Activities.Entry>> entry35;
        Set<String> set30;
        int i107;
        int i108;
        int i109;
        List<Activities.Entry> list52;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$127;
        Object obj52;
        Object obj53;
        int i110;
        List list53;
        Map.Entry<String, ? extends List<Activities.Entry>> entry36;
        Set<String> set31;
        int i111;
        int i112;
        int i113;
        List<Activities.Entry> list54;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$128;
        Object obj54;
        Object obj55;
        int i114;
        List list55;
        Map.Entry<String, ? extends List<Activities.Entry>> entry37;
        Set<String> set32;
        int i115;
        int i116;
        int i117;
        List<Activities.Entry> list56;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$129;
        Object obj56;
        Object obj57;
        int i118;
        List list57;
        Map.Entry<String, ? extends List<Activities.Entry>> entry38;
        Set<String> set33;
        int i119;
        int i120;
        int i121;
        List<Activities.Entry> list58;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$130;
        Object obj58;
        Object obj59;
        int i122;
        List list59;
        Map.Entry<String, ? extends List<Activities.Entry>> entry39;
        Set<String> set34;
        int i123;
        int i124;
        int i125;
        List<Activities.Entry> list60;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$131;
        Object obj60;
        Object obj61;
        int i126;
        List list61;
        Map.Entry<String, ? extends List<Activities.Entry>> entry40;
        Set<String> set35;
        int i127;
        int i128;
        int i129;
        List<Activities.Entry> list62;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$132;
        Object obj62;
        Object obj63;
        int i130;
        List list63;
        Map.Entry<String, ? extends List<Activities.Entry>> entry41;
        Set<String> set36;
        int i131;
        int i132;
        int i133;
        List<Activities.Entry> list64;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$133;
        Object obj64;
        Object obj65;
        int i134;
        List list65;
        Map.Entry<String, ? extends List<Activities.Entry>> entry42;
        Set<String> set37;
        int i135;
        int i136;
        int i137;
        List<Activities.Entry> list66;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$134;
        Object obj66;
        Object obj67;
        int i138;
        List list67;
        Map.Entry<String, ? extends List<Activities.Entry>> entry43;
        Set<String> set38;
        int i139;
        int i140;
        List<Activities.Entry> list68;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$135;
        Object obj68;
        Object obj69;
        int i141;
        List list69;
        Map.Entry<String, ? extends List<Activities.Entry>> entry44;
        Set<String> set39;
        int i142;
        int i143;
        int i144;
        List<Activities.Entry> list70;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$136;
        Object obj70;
        Object obj71;
        int i145;
        List list71;
        Map.Entry<String, ? extends List<Activities.Entry>> entry45;
        Set<String> set40;
        int i146;
        int i147;
        int i148;
        List<Activities.Entry> list72;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$137;
        Object obj72;
        Object obj73;
        int i149;
        List list73;
        Map.Entry<String, ? extends List<Activities.Entry>> entry46;
        Set<String> set41;
        int i150;
        int i151;
        int i152;
        List<Activities.Entry> list74;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$138;
        Object obj74;
        Object obj75;
        int i153;
        List list75;
        Map.Entry<String, ? extends List<Activities.Entry>> entry47;
        Set<String> set42;
        int i154;
        int i155;
        int i156;
        List<Activities.Entry> list76;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$139;
        Object obj76;
        Object obj77;
        int i157;
        List list77;
        Map.Entry<String, ? extends List<Activities.Entry>> entry48;
        Set<String> set43;
        int i158;
        int i159;
        int i160;
        List<Activities.Entry> list78;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$140;
        Object obj78;
        Object obj79;
        int i161;
        List list79;
        Map.Entry<String, ? extends List<Activities.Entry>> entry49;
        Set<String> set44;
        int i162;
        int i163;
        int i164;
        List<Activities.Entry> list80;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$141;
        Object obj80;
        Object obj81;
        int i165;
        List list81;
        Map.Entry<String, ? extends List<Activities.Entry>> entry50;
        Set<String> set45;
        int i166;
        int i167;
        int i168;
        List<Activities.Entry> list82;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$142;
        Object obj82;
        Object obj83;
        Object type;
        Set<String> set46;
        int i169;
        Set<? extends FilterCategory> set47;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$143;
        int i170;
        Iterator it11;
        int i171;
        Iterable iterable2;
        Object obj84;
        int i172;
        Set<String> set48;
        Activities.Entry entry51;
        int i173;
        int i174;
        Set<String> set49;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$144;
        int i175;
        int i176;
        int i177;
        Set<String> set50;
        int i178;
        int i179;
        Object destinationName$default;
        Object obj85;
        Map.Entry<String, ? extends List<Activities.Entry>> entry52;
        Map.Entry entry53;
        Iterator it12;
        int i180;
        Map.Entry entry54;
        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$145;
        ArrayList arrayList3;
        int i181;
        List<Activities.Entry> list83;
        Set<String> set51;
        GetActivitiesUseCase getActivitiesUseCase = this;
        if (continuation instanceof GetActivitiesUseCase$buildEntries$1) {
            getActivitiesUseCase$buildEntries$1 = (GetActivitiesUseCase$buildEntries$1) continuation;
            if ((getActivitiesUseCase$buildEntries$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$buildEntries$1.label -= Integer.MIN_VALUE;
                Object obj86 = getActivitiesUseCase$buildEntries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (getActivitiesUseCase$buildEntries$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj86);
                        ArrayList arrayList4 = new ArrayList();
                        Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj87 : list) {
                            String date = ((Activities.Entry) obj87).getDate();
                            Object obj88 = linkedHashMap.get(date);
                            if (obj88 == null) {
                                obj88 = (List) new ArrayList();
                                linkedHashMap.put(date, obj88);
                            }
                            ((List) obj88).add(obj87);
                        }
                        Ref.BooleanRef booleanRef6 = booleanRef5;
                        Iterator it13 = linkedHashMap.entrySet().iterator();
                        Object obj89 = linkedHashMap;
                        int i182 = 0;
                        Set<? extends FilterCategory> set52 = set2;
                        ArrayList arrayList5 = arrayList4;
                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$146 = getActivitiesUseCase$buildEntries$1;
                        List<Activities.Entry> list84 = list;
                        Set<String> set53 = set;
                        if (!it13.hasNext()) {
                            Map.Entry entry55 = (Map.Entry) it13.next();
                            arrayList5.add(new Entry.Header(MfStringUtils.INSTANCE.formatPrettyDate((String) entry55.getKey())));
                            Ref.BooleanRef booleanRef7 = new Ref.BooleanRef();
                            List sortedWith = CollectionsKt.sortedWith((Iterable) entry55.getValue(), new Comparator() { // from class: com.moneyfarm.core.interactors.activities.GetActivitiesUseCase$buildEntries$lambda$11$$inlined$sortedBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    Enum type2;
                                    Enum type3;
                                    Activities.Entry entry56 = (Activities.Entry) t;
                                    Activities.Entry.Metadata metadata = entry56.getMetadata();
                                    if (metadata == null || (type2 = metadata.getType()) == null) {
                                        type2 = entry56.getType();
                                    }
                                    Boolean valueOf = Boolean.valueOf(type2 == Activities.Entry.Metadata.Type.Fee);
                                    Activities.Entry entry57 = (Activities.Entry) t2;
                                    Activities.Entry.Metadata metadata2 = entry57.getMetadata();
                                    if (metadata2 == null || (type3 = metadata2.getType()) == null) {
                                        type3 = entry57.getType();
                                    }
                                    return ComparisonsKt.compareValues(valueOf, Boolean.valueOf(type3 == Activities.Entry.Metadata.Type.Fee));
                                }
                            });
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Object obj90 : sortedWith) {
                                Activities.Entry entry56 = (Activities.Entry) obj90;
                                Activities.Entry.Metadata metadata = entry56.getMetadata();
                                if (metadata == null || (type = metadata.getType()) == null) {
                                    type = entry56.getType();
                                }
                                List<Activities.Entry> list85 = list84;
                                Object obj91 = type;
                                Object obj92 = linkedHashMap2.get(obj91);
                                if (obj92 == null) {
                                    set46 = set53;
                                    ArrayList arrayList6 = new ArrayList();
                                    linkedHashMap2.put(obj91, arrayList6);
                                    obj92 = arrayList6;
                                } else {
                                    set46 = set53;
                                }
                                ((List) obj92).add(obj90);
                                list84 = list85;
                                set53 = set46;
                            }
                            list20 = list84;
                            Iterator it14 = linkedHashMap2.entrySet().iterator();
                            Map.Entry entry57 = entry55;
                            Map map4 = linkedHashMap2;
                            int i183 = 0;
                            int i184 = 0;
                            int i185 = i182;
                            Ref.BooleanRef booleanRef8 = booleanRef7;
                            Object obj93 = obj89;
                            Map.Entry entry58 = entry57;
                            Iterator it15 = it13;
                            Ref.BooleanRef booleanRef9 = booleanRef6;
                            GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$147 = getActivitiesUseCase$buildEntries$146;
                            ArrayList arrayList7 = arrayList5;
                            Set<? extends FilterCategory> set54 = set52;
                            Set<String> set55 = set53;
                            List<Activities.Entry> list86 = list20;
                            if (!it14.hasNext()) {
                                entry2 = (Map.Entry) it14.next();
                                Iterable iterable3 = (Iterable) entry2.getValue();
                                Iterator it16 = it14;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                for (Object obj94 : iterable3) {
                                    List<Activities.Entry> list87 = list86;
                                    Set<String> set56 = set55;
                                    String portfolioId = ((Activities.Entry) obj94).getPortfolioId();
                                    Object obj95 = linkedHashMap3.get(portfolioId);
                                    if (obj95 == null) {
                                        set47 = set54;
                                        ArrayList arrayList8 = new ArrayList();
                                        linkedHashMap3.put(portfolioId, arrayList8);
                                        obj95 = arrayList8;
                                    } else {
                                        set47 = set54;
                                    }
                                    ((List) obj95).add(obj94);
                                    list86 = list87;
                                    set55 = set56;
                                    set54 = set47;
                                }
                                List<Activities.Entry> list88 = list86;
                                Set<String> set57 = set55;
                                Set<? extends FilterCategory> set58 = set54;
                                map = linkedHashMap3;
                                it4 = linkedHashMap3.entrySet().iterator();
                                i11 = i185;
                                entry3 = entry58;
                                entry4 = entry57;
                                booleanRef3 = booleanRef8;
                                set4 = set58;
                                i12 = 0;
                                set6 = set57;
                                arrayList = arrayList7;
                                booleanRef = booleanRef9;
                                map2 = map4;
                                i = i183;
                                entry5 = entry2;
                                getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$147;
                                it = it15;
                                i169 = i184;
                                it5 = it16;
                                list20 = list88;
                                obj = obj93;
                                i13 = 0;
                                if (it4.hasNext()) {
                                    obj6 = coroutine_suspended;
                                    Map.Entry<String, ? extends List<Activities.Entry>> entry59 = (Map.Entry) it4.next();
                                    int i186 = i13;
                                    Activities.Entry entry60 = (Activities.Entry) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(entry59.getValue(), new Comparator() { // from class: com.moneyfarm.core.interactors.activities.GetActivitiesUseCase$buildEntries$lambda$11$lambda$9$lambda$8$$inlined$sortedBy$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t, T t2) {
                                            String key;
                                            Activities.Entry.Metadata.Type type2;
                                            String key2;
                                            Activities.Entry.Metadata.Type type3;
                                            Activities.Entry entry61 = (Activities.Entry) t;
                                            Activities.Entry.Metadata metadata2 = entry61.getMetadata();
                                            String str = null;
                                            if (metadata2 == null || (type3 = metadata2.getType()) == null || (key = type3.getKey()) == null) {
                                                Activities.Entry.Type type4 = entry61.getType();
                                                key = type4 != null ? type4.getKey() : null;
                                            }
                                            String str2 = key;
                                            Activities.Entry entry62 = (Activities.Entry) t2;
                                            Activities.Entry.Metadata metadata3 = entry62.getMetadata();
                                            if (metadata3 == null || (type2 = metadata3.getType()) == null || (key2 = type2.getKey()) == null) {
                                                Activities.Entry.Type type5 = entry62.getType();
                                                if (type5 != null) {
                                                    str = type5.getKey();
                                                }
                                            } else {
                                                str = key2;
                                            }
                                            return ComparisonsKt.compareValues(str2, str);
                                        }
                                    }));
                                    if (entry60 == null) {
                                        i10 = i169;
                                        it4 = it4;
                                        i12 = i12;
                                        i13 = i186;
                                        list6 = list20;
                                        getActivitiesUseCase = this;
                                        list20 = list6;
                                        coroutine_suspended = obj6;
                                        i169 = i10;
                                        if (it4.hasNext()) {
                                            Set<String> set59 = set6;
                                            Ref.BooleanRef booleanRef10 = booleanRef3;
                                            int i187 = i;
                                            GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$148 = getActivitiesUseCase$buildEntries$14;
                                            int i188 = i169;
                                            getActivitiesUseCase = this;
                                            it14 = it5;
                                            set54 = set4;
                                            arrayList7 = arrayList;
                                            booleanRef9 = booleanRef;
                                            entry58 = entry3;
                                            entry57 = entry4;
                                            i183 = i187;
                                            getActivitiesUseCase$buildEntries$147 = getActivitiesUseCase$buildEntries$148;
                                            i185 = i11;
                                            booleanRef8 = booleanRef10;
                                            it15 = it;
                                            obj93 = obj;
                                            map4 = map2;
                                            set55 = set59;
                                            i184 = i188;
                                            List<Activities.Entry> list862 = list20;
                                            if (!it14.hasNext()) {
                                                Set<String> set60 = set55;
                                                Set<? extends FilterCategory> set61 = set54;
                                                Object obj96 = coroutine_suspended;
                                                Iterator it17 = it15;
                                                if (booleanRef8.element && !booleanRef9.element) {
                                                    arrayList7.add(new Entry.InviteAFriendDiscount());
                                                    booleanRef9.element = true;
                                                }
                                                Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) arrayList7);
                                                Entry.Header header = lastOrNull instanceof Entry.Header ? (Entry.Header) lastOrNull : null;
                                                if (header != null) {
                                                    arrayList7.remove(header);
                                                    Unit unit = Unit.INSTANCE;
                                                }
                                                getActivitiesUseCase = this;
                                                list84 = list862;
                                                set53 = set60;
                                                arrayList5 = arrayList7;
                                                getActivitiesUseCase$buildEntries$146 = getActivitiesUseCase$buildEntries$147;
                                                booleanRef6 = booleanRef9;
                                                obj89 = obj93;
                                                i182 = i185;
                                                it13 = it17;
                                                set52 = set61;
                                                coroutine_suspended = obj96;
                                                if (!it13.hasNext()) {
                                                    return arrayList5;
                                                }
                                            }
                                        }
                                    } else {
                                        Activities.Entry.Type type2 = entry60.getType();
                                        int i189 = type2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type2.ordinal()];
                                        if (i189 != -1) {
                                            i175 = i12;
                                            if (i189 == 1) {
                                                Iterator it18 = it4;
                                                Activities.Entry.Metadata metadata2 = entry60.getMetadata();
                                                Activities.Entry.Metadata.Type type3 = metadata2 != null ? metadata2.getType() : null;
                                                switch (type3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type3.ordinal()]) {
                                                    case -1:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$149 = getActivitiesUseCase$buildEntries$14;
                                                        int i190 = i169;
                                                        it3 = it18;
                                                        i173 = i11;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set62 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.Default)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$149;
                                                            set49 = set62;
                                                            i10 = i190;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId2 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$149.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$149.L$1 = set62;
                                                            getActivitiesUseCase$buildEntries$149.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$149.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$149.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$149.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$149.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$149.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$149.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$149.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$149.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$149.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$149.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$149.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$149.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$149.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$149.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$149.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$149.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$149.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$149.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$149.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$149.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$149.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$149.I$0 = i173;
                                                            getActivitiesUseCase$buildEntries$149.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$149.I$2 = i190;
                                                            getActivitiesUseCase$buildEntries$149.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$149.I$4 = i186;
                                                            set45 = set62;
                                                            getActivitiesUseCase$buildEntries$149.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$149.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$149.label = 41;
                                                            getActivitiesUseCase = this;
                                                            i167 = i190;
                                                            i166 = i175;
                                                            i168 = i186;
                                                            obj83 = destinationName$default(getActivitiesUseCase, portfolioId2, false, getActivitiesUseCase$buildEntries$149, 2, null);
                                                            obj82 = obj6;
                                                            if (obj83 == obj82) {
                                                                return obj82;
                                                            }
                                                            getActivitiesUseCase$buildEntries$142 = getActivitiesUseCase$buildEntries$149;
                                                            i = i174;
                                                            it2 = it5;
                                                            i165 = i173;
                                                            list82 = list20;
                                                            entry50 = entry59;
                                                            list81 = arrayList;
                                                            list81.add(new Entry.EntriesGroup.Default((CharSequence) obj83, getActivitiesUseCase.convert(entry50.getValue())));
                                                            obj6 = obj82;
                                                            list6 = list82;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$142;
                                                            i11 = i165;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set45;
                                                            i10 = i167;
                                                            i12 = i166;
                                                            i13 = i168;
                                                            it5 = it2;
                                                            Unit unit2 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 0:
                                                    default:
                                                        throw new NoWhenBranchMatchedException();
                                                    case 1:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$150 = getActivitiesUseCase$buildEntries$14;
                                                        int i191 = i169;
                                                        it3 = it18;
                                                        i173 = i11;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set63 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$150;
                                                            set49 = set63;
                                                            i10 = i191;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId3 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$150.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$150.L$1 = set63;
                                                            getActivitiesUseCase$buildEntries$150.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$150.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$150.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$150.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$150.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$150.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$150.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$150.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$150.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$150.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$150.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$150.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$150.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$150.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$150.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$150.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$150.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$150.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$150.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$150.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$150.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$150.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$150.I$0 = i173;
                                                            getActivitiesUseCase$buildEntries$150.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$150.I$2 = i191;
                                                            getActivitiesUseCase$buildEntries$150.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$150.I$4 = i186;
                                                            set3 = set63;
                                                            getActivitiesUseCase$buildEntries$150.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$150.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$150.label = 1;
                                                            getActivitiesUseCase = this;
                                                            i4 = i191;
                                                            i3 = i175;
                                                            i5 = i186;
                                                            obj3 = destinationName$default(getActivitiesUseCase, portfolioId3, false, getActivitiesUseCase$buildEntries$150, 2, null);
                                                            obj2 = obj6;
                                                            if (obj3 == obj2) {
                                                                return obj2;
                                                            }
                                                            getActivitiesUseCase$buildEntries$12 = getActivitiesUseCase$buildEntries$150;
                                                            i = i174;
                                                            it2 = it5;
                                                            i2 = i173;
                                                            list3 = list20;
                                                            entry = entry59;
                                                            list2 = arrayList;
                                                            list2.add(new Entry.EntriesGroup.AdvisoryFee((CharSequence) obj3, getActivitiesUseCase.convert(entry.getValue())));
                                                            obj6 = obj2;
                                                            list6 = list3;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$12;
                                                            i11 = i2;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set3;
                                                            i10 = i4;
                                                            i12 = i3;
                                                            i13 = i5;
                                                            it5 = it2;
                                                            Unit unit22 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 2:
                                                        Set<String> set64 = set6;
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$151 = getActivitiesUseCase$buildEntries$14;
                                                        int i192 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        i173 = i11;
                                                        set51 = set64;
                                                        if (!isDestinationEnabled$default(this, set64, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$151;
                                                            i10 = i192;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            set49 = set51;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                            i11 = i173;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set49;
                                                            i = i174;
                                                            i12 = i175;
                                                            i13 = i176;
                                                            list6 = list20;
                                                            Unit unit222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        } else {
                                                            String portfolioId4 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$151.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$151.L$1 = set51;
                                                            getActivitiesUseCase$buildEntries$151.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$151.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$151.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$151.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$151.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$151.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$151.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$151.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$151.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$151.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$151.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$151.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$151.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$151.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$151.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$151.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$151.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$151.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$151.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$151.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$151.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$151.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$151.I$0 = i173;
                                                            getActivitiesUseCase$buildEntries$151.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$151.I$2 = i192;
                                                            getActivitiesUseCase$buildEntries$151.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$151.I$4 = i186;
                                                            set5 = set51;
                                                            getActivitiesUseCase$buildEntries$151.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$151.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$151.label = 2;
                                                            getActivitiesUseCase = this;
                                                            i8 = i192;
                                                            i7 = i175;
                                                            i9 = i186;
                                                            obj5 = destinationName$default(getActivitiesUseCase, portfolioId4, false, getActivitiesUseCase$buildEntries$151, 2, null);
                                                            obj4 = obj6;
                                                            if (obj5 == obj4) {
                                                                return obj4;
                                                            }
                                                            getActivitiesUseCase$buildEntries$13 = getActivitiesUseCase$buildEntries$151;
                                                            i = i174;
                                                            it2 = it5;
                                                            i6 = i173;
                                                            list5 = list20;
                                                            entry6 = entry59;
                                                            list4 = arrayList;
                                                            obj6 = obj4;
                                                            list4.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj5, Category.BeStockExchangeTax012, getActivitiesUseCase.convert(entry6.getValue())));
                                                            list6 = list5;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$13;
                                                            i11 = i6;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set5;
                                                            i10 = i8;
                                                            i12 = i7;
                                                            i13 = i9;
                                                            it5 = it2;
                                                            Unit unit2222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                        }
                                                        break;
                                                    case 3:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$152 = getActivitiesUseCase$buildEntries$14;
                                                        int i193 = i11;
                                                        int i194 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set65 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$152;
                                                            set49 = set65;
                                                            i173 = i193;
                                                            i10 = i194;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId5 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$152.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$152.L$1 = set65;
                                                            getActivitiesUseCase$buildEntries$152.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$152.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$152.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$152.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$152.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$152.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$152.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$152.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$152.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$152.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$152.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$152.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$152.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$152.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$152.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$152.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$152.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$152.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$152.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$152.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$152.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$152.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$152.I$0 = i193;
                                                            getActivitiesUseCase$buildEntries$152.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$152.I$2 = i194;
                                                            getActivitiesUseCase$buildEntries$152.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$152.I$4 = i186;
                                                            getActivitiesUseCase$buildEntries$152.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$152.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$152.label = 3;
                                                            Object destinationName$default2 = destinationName$default(this, portfolioId5, false, getActivitiesUseCase$buildEntries$152, 2, null);
                                                            if (destinationName$default2 == obj6) {
                                                                return obj6;
                                                            }
                                                            Map map5 = map2;
                                                            Iterator it19 = it5;
                                                            i = i174;
                                                            List<Activities.Entry> list89 = list20;
                                                            arrayList.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) destinationName$default2, Category.BeStockExchangeTax035, convert(entry59.getValue())));
                                                            list6 = list89;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$152;
                                                            i10 = i194;
                                                            i11 = i193;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            it5 = it19;
                                                            set6 = set65;
                                                            map2 = map5;
                                                            obj6 = obj6;
                                                            i12 = i175;
                                                            i13 = i186;
                                                            Unit unit22222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 4:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$153 = getActivitiesUseCase$buildEntries$14;
                                                        int i195 = i11;
                                                        int i196 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set66 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$153;
                                                            set49 = set66;
                                                            i173 = i195;
                                                            i10 = i196;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId6 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$153.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$153.L$1 = set66;
                                                            getActivitiesUseCase$buildEntries$153.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$153.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$153.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$153.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$153.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$153.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$153.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$153.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$153.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$153.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$153.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$153.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$153.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$153.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$153.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$153.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$153.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$153.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$153.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$153.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$153.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$153.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$153.I$0 = i195;
                                                            getActivitiesUseCase$buildEntries$153.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$153.I$2 = i196;
                                                            getActivitiesUseCase$buildEntries$153.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$153.I$4 = i186;
                                                            set7 = set66;
                                                            getActivitiesUseCase$buildEntries$153.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$153.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$153.label = 4;
                                                            getActivitiesUseCase = this;
                                                            i16 = i196;
                                                            i15 = i175;
                                                            i17 = i186;
                                                            obj8 = destinationName$default(getActivitiesUseCase, portfolioId6, false, getActivitiesUseCase$buildEntries$153, 2, null);
                                                            obj7 = obj6;
                                                            if (obj8 == obj7) {
                                                                return obj7;
                                                            }
                                                            Iterator it20 = it5;
                                                            i14 = i195;
                                                            it2 = it20;
                                                            getActivitiesUseCase$buildEntries$15 = getActivitiesUseCase$buildEntries$153;
                                                            i = i174;
                                                            list8 = list20;
                                                            entry7 = entry59;
                                                            list7 = arrayList;
                                                            obj6 = obj7;
                                                            list7.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj8, Category.BeStockExchangeTax132, getActivitiesUseCase.convert(entry7.getValue())));
                                                            list6 = list8;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$15;
                                                            i11 = i14;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set7;
                                                            i10 = i16;
                                                            i12 = i15;
                                                            i13 = i17;
                                                            it5 = it2;
                                                            Unit unit222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 5:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$154 = getActivitiesUseCase$buildEntries$14;
                                                        int i197 = i11;
                                                        int i198 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set67 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.Dividends)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$154;
                                                            set49 = set67;
                                                            i173 = i197;
                                                            i10 = i198;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId7 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$154.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$154.L$1 = set67;
                                                            getActivitiesUseCase$buildEntries$154.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$154.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$154.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$154.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$154.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$154.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$154.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$154.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$154.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$154.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$154.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$154.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$154.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$154.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$154.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$154.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$154.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$154.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$154.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$154.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$154.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$154.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$154.I$0 = i197;
                                                            getActivitiesUseCase$buildEntries$154.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$154.I$2 = i198;
                                                            getActivitiesUseCase$buildEntries$154.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$154.I$4 = i186;
                                                            set8 = set67;
                                                            getActivitiesUseCase$buildEntries$154.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$154.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$154.label = 5;
                                                            getActivitiesUseCase = this;
                                                            i20 = i198;
                                                            i19 = i175;
                                                            i21 = i186;
                                                            obj10 = destinationName$default(getActivitiesUseCase, portfolioId7, false, getActivitiesUseCase$buildEntries$154, 2, null);
                                                            obj9 = obj6;
                                                            if (obj10 == obj9) {
                                                                return obj9;
                                                            }
                                                            Iterator it21 = it5;
                                                            i18 = i197;
                                                            it2 = it21;
                                                            getActivitiesUseCase$buildEntries$16 = getActivitiesUseCase$buildEntries$154;
                                                            i = i174;
                                                            list10 = list20;
                                                            entry8 = entry59;
                                                            list9 = arrayList;
                                                            list9.add(new Entry.EntriesGroup.BondAccruedInterest((CharSequence) obj10, getActivitiesUseCase.convert(entry8.getValue())));
                                                            obj6 = obj9;
                                                            list6 = list10;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$16;
                                                            i11 = i18;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set8;
                                                            i10 = i20;
                                                            i12 = i19;
                                                            i13 = i21;
                                                            it5 = it2;
                                                            Unit unit2222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 6:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$155 = getActivitiesUseCase$buildEntries$14;
                                                        int i199 = i11;
                                                        int i200 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set68 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.Dividends)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$155;
                                                            set49 = set68;
                                                            i173 = i199;
                                                            i10 = i200;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId8 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$155.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$155.L$1 = set68;
                                                            getActivitiesUseCase$buildEntries$155.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$155.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$155.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$155.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$155.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$155.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$155.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$155.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$155.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$155.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$155.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$155.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$155.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$155.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$155.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$155.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$155.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$155.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$155.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$155.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$155.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$155.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$155.I$0 = i199;
                                                            getActivitiesUseCase$buildEntries$155.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$155.I$2 = i200;
                                                            getActivitiesUseCase$buildEntries$155.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$155.I$4 = i186;
                                                            set9 = set68;
                                                            getActivitiesUseCase$buildEntries$155.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$155.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$155.label = 6;
                                                            getActivitiesUseCase = this;
                                                            i24 = i200;
                                                            i23 = i175;
                                                            i25 = i186;
                                                            obj12 = destinationName$default(getActivitiesUseCase, portfolioId8, false, getActivitiesUseCase$buildEntries$155, 2, null);
                                                            obj11 = obj6;
                                                            if (obj12 == obj11) {
                                                                return obj11;
                                                            }
                                                            Iterator it22 = it5;
                                                            i22 = i199;
                                                            it2 = it22;
                                                            getActivitiesUseCase$buildEntries$17 = getActivitiesUseCase$buildEntries$155;
                                                            i = i174;
                                                            list12 = list20;
                                                            entry9 = entry59;
                                                            list11 = arrayList;
                                                            list11.add(new Entry.EntriesGroup.BondCoupon((CharSequence) obj12, getActivitiesUseCase.convert(entry9.getValue())));
                                                            obj6 = obj11;
                                                            list6 = list12;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$17;
                                                            i11 = i22;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set9;
                                                            i10 = i24;
                                                            i12 = i23;
                                                            i13 = i25;
                                                            it5 = it2;
                                                            Unit unit22222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 7:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$156 = getActivitiesUseCase$buildEntries$14;
                                                        int i201 = i11;
                                                        int i202 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set69 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.CreditsAndBonuses)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$156;
                                                            set49 = set69;
                                                            i173 = i201;
                                                            i10 = i202;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId9 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$156.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$156.L$1 = set69;
                                                            getActivitiesUseCase$buildEntries$156.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$156.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$156.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$156.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$156.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$156.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$156.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$156.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$156.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$156.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$156.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$156.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$156.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$156.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$156.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$156.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$156.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$156.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$156.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$156.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$156.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$156.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$156.I$0 = i201;
                                                            getActivitiesUseCase$buildEntries$156.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$156.I$2 = i202;
                                                            getActivitiesUseCase$buildEntries$156.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$156.I$4 = i186;
                                                            set10 = set69;
                                                            getActivitiesUseCase$buildEntries$156.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$156.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$156.label = 7;
                                                            getActivitiesUseCase = this;
                                                            i28 = i202;
                                                            i27 = i175;
                                                            i29 = i186;
                                                            obj14 = destinationName$default(getActivitiesUseCase, portfolioId9, false, getActivitiesUseCase$buildEntries$156, 2, null);
                                                            obj13 = obj6;
                                                            if (obj14 == obj13) {
                                                                return obj13;
                                                            }
                                                            Iterator it23 = it5;
                                                            i26 = i201;
                                                            it2 = it23;
                                                            getActivitiesUseCase$buildEntries$18 = getActivitiesUseCase$buildEntries$156;
                                                            i = i174;
                                                            list14 = list20;
                                                            entry10 = entry59;
                                                            list13 = arrayList;
                                                            list13.add(new Entry.EntriesGroup.BonusPayment((CharSequence) obj14, getActivitiesUseCase.convert(entry10.getValue())));
                                                            obj6 = obj13;
                                                            list6 = list14;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$18;
                                                            i11 = i26;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set10;
                                                            i10 = i28;
                                                            i12 = i27;
                                                            i13 = i29;
                                                            it5 = it2;
                                                            Unit unit222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 8:
                                                        int i203 = i11;
                                                        int i204 = i;
                                                        int i205 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$157 = getActivitiesUseCase$buildEntries$14;
                                                        obj6 = obj6;
                                                        Set<String> set70 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$157;
                                                            set49 = set70;
                                                            i173 = i203;
                                                            i174 = i204;
                                                            i10 = i205;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            break;
                                                        } else {
                                                            String portfolioId10 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$157.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$157.L$1 = set70;
                                                            getActivitiesUseCase$buildEntries$157.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$157.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$157.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$157.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$157.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$157.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$157.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$157.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$157.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$157.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$157.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$157.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$157.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$157.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$157.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$157.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$157.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$157.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$157.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$157.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$157.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$157.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$157.I$0 = i203;
                                                            getActivitiesUseCase$buildEntries$157.I$1 = i204;
                                                            getActivitiesUseCase$buildEntries$157.I$2 = i205;
                                                            getActivitiesUseCase$buildEntries$157.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$157.I$4 = i186;
                                                            set11 = set70;
                                                            getActivitiesUseCase$buildEntries$157.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$157.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$157.label = 8;
                                                            getActivitiesUseCase = this;
                                                            i32 = i205;
                                                            i31 = i175;
                                                            i33 = i186;
                                                            obj16 = destinationName$default(getActivitiesUseCase, portfolioId10, false, getActivitiesUseCase$buildEntries$157, 2, null);
                                                            obj15 = obj6;
                                                            if (obj16 == obj15) {
                                                                return obj15;
                                                            }
                                                            Iterator it24 = it5;
                                                            i30 = i203;
                                                            it2 = it24;
                                                            getActivitiesUseCase$buildEntries$19 = getActivitiesUseCase$buildEntries$157;
                                                            i = i204;
                                                            list16 = list20;
                                                            entry11 = entry59;
                                                            list15 = arrayList;
                                                            obj6 = obj15;
                                                            list15.add(new Entry.EntriesGroup.Tax.CapitalGainsTax((CharSequence) obj16, Category.CapitalGainTax, getActivitiesUseCase.convert(entry11.getValue())));
                                                            list6 = list16;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$19;
                                                            i11 = i30;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set11;
                                                            i10 = i32;
                                                            i12 = i31;
                                                            i13 = i33;
                                                            it5 = it2;
                                                            Unit unit2222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 9:
                                                        int i206 = i11;
                                                        i174 = i;
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$158 = getActivitiesUseCase$buildEntries$14;
                                                        int i207 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        obj17 = obj6;
                                                        set51 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$158;
                                                            obj6 = obj17;
                                                            i173 = i206;
                                                            i10 = i207;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            set49 = set51;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                            i11 = i173;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set49;
                                                            i = i174;
                                                            i12 = i175;
                                                            i13 = i176;
                                                            list6 = list20;
                                                            Unit unit22222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        } else {
                                                            String portfolioId11 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$158.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$158.L$1 = set51;
                                                            getActivitiesUseCase$buildEntries$158.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$158.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$158.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$158.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$158.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$158.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$158.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$158.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$158.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$158.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$158.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$158.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$158.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$158.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$158.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$158.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$158.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$158.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$158.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$158.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$158.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$158.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$158.I$0 = i206;
                                                            getActivitiesUseCase$buildEntries$158.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$158.I$2 = i207;
                                                            getActivitiesUseCase$buildEntries$158.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$158.I$4 = i186;
                                                            getActivitiesUseCase$buildEntries$158.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$158.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$158.label = 9;
                                                            getActivitiesUseCase = this;
                                                            getActivitiesUseCase$buildEntries$110 = getActivitiesUseCase$buildEntries$158;
                                                            set12 = set51;
                                                            i36 = i175;
                                                            i37 = i186;
                                                            obj18 = destinationName$default(getActivitiesUseCase, portfolioId11, false, getActivitiesUseCase$buildEntries$110, 2, null);
                                                            if (obj18 == obj17) {
                                                                return obj17;
                                                            }
                                                            list18 = list20;
                                                            map3 = map2;
                                                            i = i174;
                                                            i34 = i207;
                                                            it6 = it5;
                                                            i35 = i206;
                                                            entry12 = entry59;
                                                            list17 = arrayList;
                                                            List<Activities.Entry> list90 = list18;
                                                            list17.add(new Entry.EntriesGroup.Tax.CapitalGainsTax((CharSequence) obj18, Category.CapitalGainTaxRefund, getActivitiesUseCase.convert(entry12.getValue())));
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$110;
                                                            i10 = i34;
                                                            i11 = i35;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            it5 = it6;
                                                            set6 = set12;
                                                            map2 = map3;
                                                            i12 = i36;
                                                            i13 = i37;
                                                            obj6 = obj17;
                                                            list6 = list90;
                                                            Unit unit222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                        }
                                                        break;
                                                    case 10:
                                                    case 11:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$159 = getActivitiesUseCase$buildEntries$14;
                                                        int i208 = i11;
                                                        i40 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.Trade)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$159;
                                                            obj6 = obj6;
                                                            i173 = i208;
                                                            i10 = i40;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            set49 = set6;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                            i11 = i173;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set49;
                                                            i = i174;
                                                            i12 = i175;
                                                            i13 = i176;
                                                            list6 = list20;
                                                            Unit unit2222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        } else {
                                                            List<Activities.Entry> value = entry59.getValue();
                                                            Iterator it25 = value.iterator();
                                                            iterable2 = value;
                                                            entry13 = entry59;
                                                            obj84 = obj6;
                                                            i = i174;
                                                            i172 = i175;
                                                            i171 = 0;
                                                            i44 = 0;
                                                            i41 = 0;
                                                            entry51 = entry60;
                                                            it11 = it25;
                                                            getActivitiesUseCase$buildEntries$143 = getActivitiesUseCase$buildEntries$159;
                                                            it9 = it5;
                                                            i45 = i208;
                                                            set48 = set6;
                                                            entry19 = entry13;
                                                            i170 = i186;
                                                            int i209 = i40;
                                                            if (it11.hasNext()) {
                                                                Object next = it11.next();
                                                                i42 = i171;
                                                                Activities.Entry entry61 = (Activities.Entry) next;
                                                                String portfolioId12 = entry51.getPortfolioId();
                                                                int i210 = i44;
                                                                getActivitiesUseCase$buildEntries$143.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                                getActivitiesUseCase$buildEntries$143.L$1 = set48;
                                                                getActivitiesUseCase$buildEntries$143.L$2 = set4;
                                                                getActivitiesUseCase$buildEntries$143.L$3 = arrayList;
                                                                getActivitiesUseCase$buildEntries$143.L$4 = booleanRef;
                                                                getActivitiesUseCase$buildEntries$143.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                                getActivitiesUseCase$buildEntries$143.L$6 = it;
                                                                getActivitiesUseCase$buildEntries$143.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                                getActivitiesUseCase$buildEntries$143.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                                getActivitiesUseCase$buildEntries$143.L$9 = booleanRef2;
                                                                getActivitiesUseCase$buildEntries$143.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                                getActivitiesUseCase$buildEntries$143.L$11 = it9;
                                                                getActivitiesUseCase$buildEntries$143.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                                getActivitiesUseCase$buildEntries$143.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                                getActivitiesUseCase$buildEntries$143.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                                getActivitiesUseCase$buildEntries$143.L$15 = it3;
                                                                getActivitiesUseCase$buildEntries$143.L$16 = SpillingKt.nullOutSpilledVariable(entry13);
                                                                getActivitiesUseCase$buildEntries$143.L$17 = SpillingKt.nullOutSpilledVariable(entry19);
                                                                Activities.Entry entry62 = entry51;
                                                                getActivitiesUseCase$buildEntries$143.L$18 = entry62;
                                                                set13 = set48;
                                                                getActivitiesUseCase$buildEntries$143.L$19 = SpillingKt.nullOutSpilledVariable(iterable2);
                                                                Iterator it26 = it11;
                                                                getActivitiesUseCase$buildEntries$143.L$20 = it26;
                                                                getActivitiesUseCase$buildEntries$143.L$21 = SpillingKt.nullOutSpilledVariable(next);
                                                                getActivitiesUseCase$buildEntries$143.L$22 = entry61;
                                                                getActivitiesUseCase$buildEntries$143.L$23 = arrayList;
                                                                getActivitiesUseCase$buildEntries$143.I$0 = i45;
                                                                getActivitiesUseCase$buildEntries$143.I$1 = i;
                                                                getActivitiesUseCase$buildEntries$143.I$2 = i209;
                                                                getActivitiesUseCase$buildEntries$143.I$3 = i172;
                                                                getActivitiesUseCase$buildEntries$143.I$4 = i170;
                                                                getActivitiesUseCase$buildEntries$143.I$5 = i210;
                                                                getActivitiesUseCase$buildEntries$143.I$6 = i42;
                                                                int i211 = i172;
                                                                int i212 = i41;
                                                                getActivitiesUseCase$buildEntries$143.I$7 = i212;
                                                                getActivitiesUseCase$buildEntries$143.I$8 = 0;
                                                                getActivitiesUseCase$buildEntries$143.label = 10;
                                                                i40 = i209;
                                                                i43 = i;
                                                                int i213 = i170;
                                                                getActivitiesUseCase = this;
                                                                Object destinationName$default3 = destinationName$default(getActivitiesUseCase, portfolioId12, false, getActivitiesUseCase$buildEntries$143, 2, null);
                                                                obj21 = obj84;
                                                                if (destinationName$default3 == obj21) {
                                                                    return obj21;
                                                                }
                                                                Object obj97 = obj;
                                                                booleanRef4 = booleanRef;
                                                                entry18 = entry61;
                                                                obj20 = obj97;
                                                                getActivitiesUseCase$buildEntries$111 = getActivitiesUseCase$buildEntries$143;
                                                                entry16 = entry62;
                                                                it8 = it;
                                                                i41 = i212;
                                                                i38 = i213;
                                                                i44 = i210;
                                                                it10 = it3;
                                                                arrayList2 = arrayList;
                                                                i39 = i211;
                                                                set14 = set4;
                                                                list19 = arrayList2;
                                                                it7 = it26;
                                                                iterable = iterable2;
                                                                entry15 = entry4;
                                                                entry17 = entry3;
                                                                entry14 = entry5;
                                                                obj19 = destinationName$default3;
                                                                Map.Entry<String, ? extends List<Activities.Entry>> entry63 = entry13;
                                                                list19.add(new Entry.EntriesGroup.CorporateActionCashFlow((CharSequence) obj19, getActivitiesUseCase.convert(entry18)));
                                                                entry13 = entry63;
                                                                getActivitiesUseCase$buildEntries$143 = getActivitiesUseCase$buildEntries$111;
                                                                i170 = i38;
                                                                set4 = set14;
                                                                it11 = it7;
                                                                it3 = it10;
                                                                booleanRef = booleanRef4;
                                                                entry5 = entry14;
                                                                entry3 = entry17;
                                                                entry4 = entry15;
                                                                it = it8;
                                                                obj = obj20;
                                                                i171 = i42;
                                                                arrayList = arrayList2;
                                                                i = i43;
                                                                iterable2 = iterable;
                                                                obj84 = obj21;
                                                                i172 = i39;
                                                                set48 = set13;
                                                                entry51 = entry16;
                                                                int i2092 = i40;
                                                                if (it11.hasNext()) {
                                                                    int i214 = i170;
                                                                    int i215 = i172;
                                                                    Set<String> set71 = set48;
                                                                    list6 = list20;
                                                                    i11 = i45;
                                                                    it5 = it9;
                                                                    booleanRef3 = booleanRef2;
                                                                    set6 = set71;
                                                                    obj6 = obj84;
                                                                    i10 = i2092;
                                                                    i13 = i214;
                                                                    getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$143;
                                                                    it4 = it3;
                                                                    i12 = i215;
                                                                    Unit unit22222222222222 = Unit.INSTANCE;
                                                                    getActivitiesUseCase = this;
                                                                    list20 = list6;
                                                                    coroutine_suspended = obj6;
                                                                    i169 = i10;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 12:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$160 = getActivitiesUseCase$buildEntries$14;
                                                        int i216 = i11;
                                                        int i217 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set72 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$160;
                                                            set49 = set72;
                                                            i173 = i216;
                                                            i10 = i217;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId13 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$160.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$160.L$1 = set72;
                                                            getActivitiesUseCase$buildEntries$160.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$160.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$160.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$160.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$160.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$160.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$160.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$160.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$160.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$160.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$160.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$160.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$160.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$160.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$160.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$160.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$160.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$160.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$160.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$160.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$160.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$160.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$160.I$0 = i216;
                                                            getActivitiesUseCase$buildEntries$160.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$160.I$2 = i217;
                                                            getActivitiesUseCase$buildEntries$160.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$160.I$4 = i186;
                                                            set15 = set72;
                                                            getActivitiesUseCase$buildEntries$160.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$160.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$160.label = 11;
                                                            getActivitiesUseCase = this;
                                                            i48 = i217;
                                                            i47 = i175;
                                                            i49 = i186;
                                                            obj23 = destinationName$default(getActivitiesUseCase, portfolioId13, false, getActivitiesUseCase$buildEntries$160, 2, null);
                                                            obj22 = obj6;
                                                            if (obj23 == obj22) {
                                                                return obj22;
                                                            }
                                                            Iterator it27 = it5;
                                                            i46 = i216;
                                                            it2 = it27;
                                                            getActivitiesUseCase$buildEntries$112 = getActivitiesUseCase$buildEntries$160;
                                                            i = i174;
                                                            list22 = list20;
                                                            entry20 = entry59;
                                                            list21 = arrayList;
                                                            list21.add(new Entry.EntriesGroup.CurrencyConversionFee((CharSequence) obj23, getActivitiesUseCase.convert(entry20.getValue())));
                                                            obj6 = obj22;
                                                            list6 = list22;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$112;
                                                            i11 = i46;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set15;
                                                            i10 = i48;
                                                            i12 = i47;
                                                            i13 = i49;
                                                            it5 = it2;
                                                            Unit unit222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 13:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$161 = getActivitiesUseCase$buildEntries$14;
                                                        int i218 = i11;
                                                        int i219 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set73 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$161;
                                                            set49 = set73;
                                                            i173 = i218;
                                                            i10 = i219;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId14 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$161.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$161.L$1 = set73;
                                                            getActivitiesUseCase$buildEntries$161.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$161.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$161.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$161.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$161.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$161.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$161.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$161.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$161.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$161.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$161.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$161.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$161.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$161.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$161.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$161.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$161.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$161.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$161.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$161.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$161.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$161.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$161.I$0 = i218;
                                                            getActivitiesUseCase$buildEntries$161.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$161.I$2 = i219;
                                                            getActivitiesUseCase$buildEntries$161.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$161.I$4 = i186;
                                                            set16 = set73;
                                                            getActivitiesUseCase$buildEntries$161.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$161.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$161.label = 12;
                                                            getActivitiesUseCase = this;
                                                            i52 = i219;
                                                            i51 = i175;
                                                            i53 = i186;
                                                            obj25 = destinationName$default(getActivitiesUseCase, portfolioId14, false, getActivitiesUseCase$buildEntries$161, 2, null);
                                                            obj24 = obj6;
                                                            if (obj25 == obj24) {
                                                                return obj24;
                                                            }
                                                            Iterator it28 = it5;
                                                            i50 = i218;
                                                            it2 = it28;
                                                            getActivitiesUseCase$buildEntries$113 = getActivitiesUseCase$buildEntries$161;
                                                            i = i174;
                                                            list24 = list20;
                                                            entry21 = entry59;
                                                            list23 = arrayList;
                                                            list23.add(new Entry.EntriesGroup.CustodyFee((CharSequence) obj25, getActivitiesUseCase.convert(entry21.getValue())));
                                                            obj6 = obj24;
                                                            list6 = list24;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$113;
                                                            i11 = i50;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set16;
                                                            i10 = i52;
                                                            i12 = i51;
                                                            i13 = i53;
                                                            it5 = it2;
                                                            Unit unit2222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 14:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$162 = getActivitiesUseCase$buildEntries$14;
                                                        int i220 = i11;
                                                        int i221 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set74 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.DepositAndWithdrawal)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$162;
                                                            set49 = set74;
                                                            i173 = i220;
                                                            i10 = i221;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId15 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$162.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$162.L$1 = set74;
                                                            getActivitiesUseCase$buildEntries$162.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$162.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$162.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$162.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$162.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$162.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$162.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$162.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$162.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$162.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$162.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$162.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$162.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$162.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$162.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$162.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$162.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$162.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$162.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$162.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$162.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$162.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$162.I$0 = i220;
                                                            getActivitiesUseCase$buildEntries$162.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$162.I$2 = i221;
                                                            getActivitiesUseCase$buildEntries$162.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$162.I$4 = i186;
                                                            set17 = set74;
                                                            getActivitiesUseCase$buildEntries$162.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$162.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$162.label = 13;
                                                            getActivitiesUseCase = this;
                                                            i56 = i221;
                                                            i55 = i175;
                                                            i57 = i186;
                                                            obj27 = destinationName$default(getActivitiesUseCase, portfolioId15, false, getActivitiesUseCase$buildEntries$162, 2, null);
                                                            obj26 = obj6;
                                                            if (obj27 == obj26) {
                                                                return obj26;
                                                            }
                                                            Iterator it29 = it5;
                                                            i54 = i220;
                                                            it2 = it29;
                                                            getActivitiesUseCase$buildEntries$114 = getActivitiesUseCase$buildEntries$162;
                                                            i = i174;
                                                            list26 = list20;
                                                            entry22 = entry59;
                                                            list25 = arrayList;
                                                            list25.add(new Entry.EntriesGroup.Deposit((CharSequence) obj27, getActivitiesUseCase.convert(entry22.getValue())));
                                                            obj6 = obj26;
                                                            list6 = list26;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$114;
                                                            i11 = i54;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set17;
                                                            i10 = i56;
                                                            i12 = i55;
                                                            i13 = i57;
                                                            it5 = it2;
                                                            Unit unit22222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 15:
                                                    case 16:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$163 = getActivitiesUseCase$buildEntries$14;
                                                        int i222 = i11;
                                                        int i223 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set75 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.InvestmentAndDisinvestment)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$163;
                                                            set49 = set75;
                                                            i173 = i222;
                                                            i10 = i223;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId16 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$163.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$163.L$1 = set75;
                                                            getActivitiesUseCase$buildEntries$163.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$163.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$163.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$163.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$163.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$163.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$163.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$163.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$163.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$163.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$163.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$163.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$163.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$163.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$163.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$163.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$163.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$163.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$163.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$163.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$163.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$163.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$163.I$0 = i222;
                                                            getActivitiesUseCase$buildEntries$163.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$163.I$2 = i223;
                                                            getActivitiesUseCase$buildEntries$163.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$163.I$4 = i186;
                                                            set18 = set75;
                                                            getActivitiesUseCase$buildEntries$163.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$163.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$163.label = 14;
                                                            getActivitiesUseCase = this;
                                                            i60 = i223;
                                                            i59 = i175;
                                                            i61 = i186;
                                                            obj29 = destinationName$default(getActivitiesUseCase, portfolioId16, false, getActivitiesUseCase$buildEntries$163, 2, null);
                                                            obj28 = obj6;
                                                            if (obj29 == obj28) {
                                                                return obj28;
                                                            }
                                                            Iterator it30 = it5;
                                                            i58 = i222;
                                                            it2 = it30;
                                                            getActivitiesUseCase$buildEntries$115 = getActivitiesUseCase$buildEntries$163;
                                                            i = i174;
                                                            list28 = list20;
                                                            entry23 = entry59;
                                                            list27 = arrayList;
                                                            list27.add(new Entry.EntriesGroup.Disinvestment((CharSequence) obj29, getActivitiesUseCase.convert(entry23.getValue())));
                                                            obj6 = obj28;
                                                            list6 = list28;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$115;
                                                            i11 = i58;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set18;
                                                            i10 = i60;
                                                            i12 = i59;
                                                            i13 = i61;
                                                            it5 = it2;
                                                            Unit unit222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 17:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$164 = getActivitiesUseCase$buildEntries$14;
                                                        int i224 = i11;
                                                        int i225 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set76 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.Dividends)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$164;
                                                            set49 = set76;
                                                            i173 = i224;
                                                            i10 = i225;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId17 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$164.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$164.L$1 = set76;
                                                            getActivitiesUseCase$buildEntries$164.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$164.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$164.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$164.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$164.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$164.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$164.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$164.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$164.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$164.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$164.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$164.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$164.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$164.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$164.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$164.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$164.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$164.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$164.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$164.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$164.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$164.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$164.I$0 = i224;
                                                            getActivitiesUseCase$buildEntries$164.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$164.I$2 = i225;
                                                            getActivitiesUseCase$buildEntries$164.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$164.I$4 = i186;
                                                            set19 = set76;
                                                            getActivitiesUseCase$buildEntries$164.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$164.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$164.label = 15;
                                                            getActivitiesUseCase = this;
                                                            i64 = i225;
                                                            i63 = i175;
                                                            i65 = i186;
                                                            obj31 = destinationName$default(getActivitiesUseCase, portfolioId17, false, getActivitiesUseCase$buildEntries$164, 2, null);
                                                            obj30 = obj6;
                                                            if (obj31 == obj30) {
                                                                return obj30;
                                                            }
                                                            Iterator it31 = it5;
                                                            i62 = i224;
                                                            it2 = it31;
                                                            getActivitiesUseCase$buildEntries$116 = getActivitiesUseCase$buildEntries$164;
                                                            i = i174;
                                                            list30 = list20;
                                                            entry24 = entry59;
                                                            list29 = arrayList;
                                                            list29.add(new Entry.EntriesGroup.Dividend((CharSequence) obj31, getActivitiesUseCase.convert(entry24.getValue())));
                                                            obj6 = obj30;
                                                            list6 = list30;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$116;
                                                            i11 = i62;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set19;
                                                            i10 = i64;
                                                            i12 = i63;
                                                            i13 = i65;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 18:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$165 = getActivitiesUseCase$buildEntries$14;
                                                        int i226 = i11;
                                                        int i227 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set77 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$165;
                                                            set49 = set77;
                                                            i173 = i226;
                                                            i10 = i227;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId18 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$165.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$165.L$1 = set77;
                                                            getActivitiesUseCase$buildEntries$165.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$165.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$165.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$165.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$165.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$165.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$165.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$165.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$165.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$165.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$165.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$165.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$165.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$165.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$165.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$165.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$165.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$165.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$165.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$165.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$165.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$165.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$165.I$0 = i226;
                                                            getActivitiesUseCase$buildEntries$165.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$165.I$2 = i227;
                                                            getActivitiesUseCase$buildEntries$165.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$165.I$4 = i186;
                                                            set20 = set77;
                                                            getActivitiesUseCase$buildEntries$165.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$165.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$165.label = 16;
                                                            getActivitiesUseCase = this;
                                                            i68 = i227;
                                                            i67 = i175;
                                                            i69 = i186;
                                                            obj33 = destinationName$default(getActivitiesUseCase, portfolioId18, false, getActivitiesUseCase$buildEntries$165, 2, null);
                                                            obj32 = obj6;
                                                            if (obj33 == obj32) {
                                                                return obj32;
                                                            }
                                                            Iterator it32 = it5;
                                                            i66 = i226;
                                                            it2 = it32;
                                                            getActivitiesUseCase$buildEntries$117 = getActivitiesUseCase$buildEntries$165;
                                                            i = i174;
                                                            list32 = list20;
                                                            entry25 = entry59;
                                                            list31 = arrayList;
                                                            obj6 = obj32;
                                                            list31.add(new Entry.EntriesGroup.Tax.DividendTax((CharSequence) obj33, Category.DividendsTax, getActivitiesUseCase.convert(entry25.getValue())));
                                                            list6 = list32;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$117;
                                                            i11 = i66;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set20;
                                                            i10 = i68;
                                                            i12 = i67;
                                                            i13 = i69;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 19:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$166 = getActivitiesUseCase$buildEntries$14;
                                                        int i228 = i11;
                                                        int i229 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set78 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$166;
                                                            set49 = set78;
                                                            i173 = i228;
                                                            i10 = i229;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId19 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$166.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$166.L$1 = set78;
                                                            getActivitiesUseCase$buildEntries$166.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$166.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$166.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$166.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$166.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$166.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$166.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$166.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$166.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$166.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$166.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$166.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$166.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$166.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$166.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$166.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$166.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$166.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$166.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$166.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$166.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$166.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$166.I$0 = i228;
                                                            getActivitiesUseCase$buildEntries$166.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$166.I$2 = i229;
                                                            getActivitiesUseCase$buildEntries$166.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$166.I$4 = i186;
                                                            set21 = set78;
                                                            getActivitiesUseCase$buildEntries$166.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$166.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$166.label = 17;
                                                            getActivitiesUseCase = this;
                                                            i72 = i229;
                                                            i71 = i175;
                                                            i73 = i186;
                                                            obj35 = destinationName$default(getActivitiesUseCase, portfolioId19, false, getActivitiesUseCase$buildEntries$166, 2, null);
                                                            obj34 = obj6;
                                                            if (obj35 == obj34) {
                                                                return obj34;
                                                            }
                                                            Iterator it33 = it5;
                                                            i70 = i228;
                                                            it2 = it33;
                                                            getActivitiesUseCase$buildEntries$118 = getActivitiesUseCase$buildEntries$166;
                                                            i = i174;
                                                            list34 = list20;
                                                            entry26 = entry59;
                                                            list33 = arrayList;
                                                            obj6 = obj34;
                                                            list33.add(new Entry.EntriesGroup.Tax.DividendTax((CharSequence) obj35, Category.DividendsTaxRefund, getActivitiesUseCase.convert(entry26.getValue())));
                                                            list6 = list34;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$118;
                                                            i11 = i70;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set21;
                                                            i10 = i72;
                                                            i12 = i71;
                                                            i13 = i73;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 20:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$167 = getActivitiesUseCase$buildEntries$14;
                                                        int i230 = i11;
                                                        int i231 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set79 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$167;
                                                            set49 = set79;
                                                            i173 = i230;
                                                            i10 = i231;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId20 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$167.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$167.L$1 = set79;
                                                            getActivitiesUseCase$buildEntries$167.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$167.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$167.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$167.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$167.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$167.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$167.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$167.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$167.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$167.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$167.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$167.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$167.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$167.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$167.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$167.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$167.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$167.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$167.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$167.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$167.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$167.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$167.I$0 = i230;
                                                            getActivitiesUseCase$buildEntries$167.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$167.I$2 = i231;
                                                            getActivitiesUseCase$buildEntries$167.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$167.I$4 = i186;
                                                            set22 = set79;
                                                            getActivitiesUseCase$buildEntries$167.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$167.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$167.label = 18;
                                                            getActivitiesUseCase = this;
                                                            i76 = i231;
                                                            i75 = i175;
                                                            i77 = i186;
                                                            obj37 = destinationName$default(getActivitiesUseCase, portfolioId20, false, getActivitiesUseCase$buildEntries$167, 2, null);
                                                            obj36 = obj6;
                                                            if (obj37 == obj36) {
                                                                return obj36;
                                                            }
                                                            Iterator it34 = it5;
                                                            i74 = i230;
                                                            it2 = it34;
                                                            getActivitiesUseCase$buildEntries$119 = getActivitiesUseCase$buildEntries$167;
                                                            i = i174;
                                                            list36 = list20;
                                                            entry27 = entry59;
                                                            list35 = arrayList;
                                                            obj6 = obj36;
                                                            list35.add(new Entry.EntriesGroup.Fee((CharSequence) obj37, Category.Fee, getActivitiesUseCase.convert(entry27.getValue())));
                                                            booleanRef2.element = true;
                                                            list6 = list36;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$119;
                                                            i11 = i74;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set22;
                                                            i10 = i76;
                                                            i12 = i75;
                                                            i13 = i77;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 21:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$168 = getActivitiesUseCase$buildEntries$14;
                                                        int i232 = i11;
                                                        int i233 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set80 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$168;
                                                            set49 = set80;
                                                            i173 = i232;
                                                            i10 = i233;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId21 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$168.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$168.L$1 = set80;
                                                            getActivitiesUseCase$buildEntries$168.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$168.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$168.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$168.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$168.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$168.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$168.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$168.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$168.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$168.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$168.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$168.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$168.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$168.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$168.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$168.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$168.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$168.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$168.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$168.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$168.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$168.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$168.I$0 = i232;
                                                            getActivitiesUseCase$buildEntries$168.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$168.I$2 = i233;
                                                            getActivitiesUseCase$buildEntries$168.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$168.I$4 = i186;
                                                            set23 = set80;
                                                            getActivitiesUseCase$buildEntries$168.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$168.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$168.label = 19;
                                                            getActivitiesUseCase = this;
                                                            i80 = i233;
                                                            i79 = i175;
                                                            i81 = i186;
                                                            obj39 = destinationName$default(getActivitiesUseCase, portfolioId21, false, getActivitiesUseCase$buildEntries$168, 2, null);
                                                            obj38 = obj6;
                                                            if (obj39 == obj38) {
                                                                return obj38;
                                                            }
                                                            Iterator it35 = it5;
                                                            i78 = i232;
                                                            it2 = it35;
                                                            getActivitiesUseCase$buildEntries$120 = getActivitiesUseCase$buildEntries$168;
                                                            i = i174;
                                                            list38 = list20;
                                                            entry28 = entry59;
                                                            list37 = arrayList;
                                                            obj6 = obj38;
                                                            list37.add(new Entry.EntriesGroup.Fee((CharSequence) obj39, Category.FeeRefund, getActivitiesUseCase.convert(entry28.getValue())));
                                                            list6 = list38;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$120;
                                                            i11 = i78;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set23;
                                                            i10 = i80;
                                                            i12 = i79;
                                                            i13 = i81;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 22:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$169 = getActivitiesUseCase$buildEntries$14;
                                                        int i234 = i11;
                                                        int i235 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set81 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$169;
                                                            set49 = set81;
                                                            i173 = i234;
                                                            i10 = i235;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId22 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$169.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$169.L$1 = set81;
                                                            getActivitiesUseCase$buildEntries$169.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$169.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$169.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$169.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$169.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$169.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$169.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$169.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$169.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$169.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$169.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$169.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$169.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$169.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$169.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$169.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$169.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$169.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$169.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$169.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$169.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$169.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$169.I$0 = i234;
                                                            getActivitiesUseCase$buildEntries$169.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$169.I$2 = i235;
                                                            getActivitiesUseCase$buildEntries$169.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$169.I$4 = i186;
                                                            set24 = set81;
                                                            getActivitiesUseCase$buildEntries$169.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$169.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$169.label = 20;
                                                            getActivitiesUseCase = this;
                                                            i84 = i235;
                                                            i83 = i175;
                                                            i85 = i186;
                                                            obj41 = destinationName$default(getActivitiesUseCase, portfolioId22, false, getActivitiesUseCase$buildEntries$169, 2, null);
                                                            obj40 = obj6;
                                                            if (obj41 == obj40) {
                                                                return obj40;
                                                            }
                                                            Iterator it36 = it5;
                                                            i82 = i234;
                                                            it2 = it36;
                                                            getActivitiesUseCase$buildEntries$121 = getActivitiesUseCase$buildEntries$169;
                                                            i = i174;
                                                            list40 = list20;
                                                            entry29 = entry59;
                                                            list39 = arrayList;
                                                            obj6 = obj40;
                                                            list39.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj41, Category.ItFinancialTransactionTax, getActivitiesUseCase.convert(entry29.getValue())));
                                                            list6 = list40;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$121;
                                                            i11 = i82;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set24;
                                                            i10 = i84;
                                                            i12 = i83;
                                                            i13 = i85;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 23:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$170 = getActivitiesUseCase$buildEntries$14;
                                                        int i236 = i11;
                                                        int i237 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set82 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$170;
                                                            set49 = set82;
                                                            i173 = i236;
                                                            i10 = i237;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId23 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$170.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$170.L$1 = set82;
                                                            getActivitiesUseCase$buildEntries$170.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$170.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$170.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$170.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$170.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$170.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$170.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$170.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$170.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$170.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$170.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$170.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$170.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$170.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$170.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$170.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$170.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$170.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$170.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$170.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$170.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$170.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$170.I$0 = i236;
                                                            getActivitiesUseCase$buildEntries$170.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$170.I$2 = i237;
                                                            getActivitiesUseCase$buildEntries$170.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$170.I$4 = i186;
                                                            set25 = set82;
                                                            getActivitiesUseCase$buildEntries$170.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$170.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$170.label = 21;
                                                            getActivitiesUseCase = this;
                                                            i88 = i237;
                                                            i87 = i175;
                                                            i89 = i186;
                                                            obj43 = destinationName$default(getActivitiesUseCase, portfolioId23, false, getActivitiesUseCase$buildEntries$170, 2, null);
                                                            obj42 = obj6;
                                                            if (obj43 == obj42) {
                                                                return obj42;
                                                            }
                                                            Iterator it37 = it5;
                                                            i86 = i236;
                                                            it2 = it37;
                                                            getActivitiesUseCase$buildEntries$122 = getActivitiesUseCase$buildEntries$170;
                                                            i = i174;
                                                            list42 = list20;
                                                            entry30 = entry59;
                                                            list41 = arrayList;
                                                            obj6 = obj42;
                                                            list41.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj43, Category.EsFinancialTransactionTax, getActivitiesUseCase.convert(entry30.getValue())));
                                                            list6 = list42;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$122;
                                                            i11 = i86;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set25;
                                                            i10 = i88;
                                                            i12 = i87;
                                                            i13 = i89;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 24:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$171 = getActivitiesUseCase$buildEntries$14;
                                                        int i238 = i11;
                                                        int i239 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set83 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$171;
                                                            set49 = set83;
                                                            i173 = i238;
                                                            i10 = i239;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId24 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$171.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$171.L$1 = set83;
                                                            getActivitiesUseCase$buildEntries$171.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$171.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$171.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$171.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$171.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$171.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$171.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$171.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$171.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$171.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$171.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$171.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$171.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$171.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$171.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$171.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$171.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$171.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$171.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$171.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$171.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$171.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$171.I$0 = i238;
                                                            getActivitiesUseCase$buildEntries$171.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$171.I$2 = i239;
                                                            getActivitiesUseCase$buildEntries$171.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$171.I$4 = i186;
                                                            set26 = set83;
                                                            getActivitiesUseCase$buildEntries$171.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$171.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$171.label = 22;
                                                            getActivitiesUseCase = this;
                                                            i92 = i239;
                                                            i91 = i175;
                                                            i93 = i186;
                                                            obj45 = destinationName$default(getActivitiesUseCase, portfolioId24, false, getActivitiesUseCase$buildEntries$171, 2, null);
                                                            obj44 = obj6;
                                                            if (obj45 == obj44) {
                                                                return obj44;
                                                            }
                                                            Iterator it38 = it5;
                                                            i90 = i238;
                                                            it2 = it38;
                                                            getActivitiesUseCase$buildEntries$123 = getActivitiesUseCase$buildEntries$171;
                                                            i = i174;
                                                            list44 = list20;
                                                            entry31 = entry59;
                                                            list43 = arrayList;
                                                            obj6 = obj44;
                                                            list43.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj45, Category.FrFinancialTransactionTax, getActivitiesUseCase.convert(entry31.getValue())));
                                                            list6 = list44;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$123;
                                                            i11 = i90;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set26;
                                                            i10 = i92;
                                                            i12 = i91;
                                                            i13 = i93;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 25:
                                                    case 26:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$172 = getActivitiesUseCase$buildEntries$14;
                                                        int i240 = i11;
                                                        int i241 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set84 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.InvestmentAndDisinvestment)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$172;
                                                            set49 = set84;
                                                            i173 = i240;
                                                            i10 = i241;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId25 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$172.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$172.L$1 = set84;
                                                            getActivitiesUseCase$buildEntries$172.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$172.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$172.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$172.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$172.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$172.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$172.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$172.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$172.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$172.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$172.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$172.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$172.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$172.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$172.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$172.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$172.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$172.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$172.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$172.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$172.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$172.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$172.I$0 = i240;
                                                            getActivitiesUseCase$buildEntries$172.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$172.I$2 = i241;
                                                            getActivitiesUseCase$buildEntries$172.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$172.I$4 = i186;
                                                            set27 = set84;
                                                            getActivitiesUseCase$buildEntries$172.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$172.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$172.label = 23;
                                                            getActivitiesUseCase = this;
                                                            i96 = i241;
                                                            i95 = i175;
                                                            i97 = i186;
                                                            obj47 = destinationName$default(getActivitiesUseCase, portfolioId25, false, getActivitiesUseCase$buildEntries$172, 2, null);
                                                            obj46 = obj6;
                                                            if (obj47 == obj46) {
                                                                return obj46;
                                                            }
                                                            Iterator it39 = it5;
                                                            i94 = i240;
                                                            it2 = it39;
                                                            getActivitiesUseCase$buildEntries$124 = getActivitiesUseCase$buildEntries$172;
                                                            i = i174;
                                                            list46 = list20;
                                                            entry32 = entry59;
                                                            list45 = arrayList;
                                                            list45.add(new Entry.EntriesGroup.Investment((CharSequence) obj47, getActivitiesUseCase.convert(entry32.getValue())));
                                                            obj6 = obj46;
                                                            list6 = list46;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$124;
                                                            i11 = i94;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set27;
                                                            i10 = i96;
                                                            i12 = i95;
                                                            i13 = i97;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 27:
                                                        obj6 = obj6;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        set49 = set6;
                                                        i174 = i;
                                                        getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$14;
                                                        i10 = i169;
                                                        i175 = i175;
                                                        i176 = i186;
                                                        i173 = i11;
                                                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                        i11 = i173;
                                                        booleanRef3 = booleanRef2;
                                                        it4 = it3;
                                                        set6 = set49;
                                                        i = i174;
                                                        i12 = i175;
                                                        i13 = i176;
                                                        list6 = list20;
                                                        Unit unit2222222222222222222222222222 = Unit.INSTANCE;
                                                        getActivitiesUseCase = this;
                                                        list20 = list6;
                                                        coroutine_suspended = obj6;
                                                        i169 = i10;
                                                        break;
                                                    case 28:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$173 = getActivitiesUseCase$buildEntries$14;
                                                        int i242 = i11;
                                                        int i243 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set85 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$173;
                                                            set49 = set85;
                                                            i173 = i242;
                                                            i10 = i243;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId26 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$173.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$173.L$1 = set85;
                                                            getActivitiesUseCase$buildEntries$173.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$173.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$173.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$173.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$173.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$173.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$173.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$173.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$173.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$173.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$173.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$173.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$173.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$173.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$173.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$173.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$173.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$173.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$173.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$173.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$173.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$173.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$173.I$0 = i242;
                                                            getActivitiesUseCase$buildEntries$173.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$173.I$2 = i243;
                                                            getActivitiesUseCase$buildEntries$173.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$173.I$4 = i186;
                                                            set28 = set85;
                                                            getActivitiesUseCase$buildEntries$173.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$173.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$173.label = 24;
                                                            getActivitiesUseCase = this;
                                                            i100 = i243;
                                                            i99 = i175;
                                                            i101 = i186;
                                                            obj49 = destinationName$default(getActivitiesUseCase, portfolioId26, false, getActivitiesUseCase$buildEntries$173, 2, null);
                                                            obj48 = obj6;
                                                            if (obj49 == obj48) {
                                                                return obj48;
                                                            }
                                                            Iterator it40 = it5;
                                                            i98 = i242;
                                                            it2 = it40;
                                                            getActivitiesUseCase$buildEntries$125 = getActivitiesUseCase$buildEntries$173;
                                                            i = i174;
                                                            list48 = list20;
                                                            entry33 = entry59;
                                                            list47 = arrayList;
                                                            obj6 = obj48;
                                                            list47.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj49, Category.MyStampDuty, getActivitiesUseCase.convert(entry33.getValue())));
                                                            list6 = list48;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$125;
                                                            i11 = i98;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set28;
                                                            i10 = i100;
                                                            i12 = i99;
                                                            i13 = i101;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 29:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$174 = getActivitiesUseCase$buildEntries$14;
                                                        int i244 = i11;
                                                        int i245 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set86 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$174;
                                                            set49 = set86;
                                                            i173 = i244;
                                                            i10 = i245;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId27 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$174.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$174.L$1 = set86;
                                                            getActivitiesUseCase$buildEntries$174.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$174.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$174.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$174.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$174.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$174.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$174.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$174.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$174.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$174.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$174.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$174.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$174.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$174.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$174.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$174.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$174.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$174.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$174.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$174.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$174.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$174.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$174.I$0 = i244;
                                                            getActivitiesUseCase$buildEntries$174.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$174.I$2 = i245;
                                                            getActivitiesUseCase$buildEntries$174.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$174.I$4 = i186;
                                                            set29 = set86;
                                                            getActivitiesUseCase$buildEntries$174.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$174.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$174.label = 25;
                                                            getActivitiesUseCase = this;
                                                            i104 = i245;
                                                            i103 = i175;
                                                            i105 = i186;
                                                            obj51 = destinationName$default(getActivitiesUseCase, portfolioId27, false, getActivitiesUseCase$buildEntries$174, 2, null);
                                                            obj50 = obj6;
                                                            if (obj51 == obj50) {
                                                                return obj50;
                                                            }
                                                            Iterator it41 = it5;
                                                            i102 = i244;
                                                            it2 = it41;
                                                            getActivitiesUseCase$buildEntries$126 = getActivitiesUseCase$buildEntries$174;
                                                            i = i174;
                                                            list50 = list20;
                                                            entry34 = entry59;
                                                            list49 = arrayList;
                                                            obj6 = obj50;
                                                            list49.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj51, Category.IEStampDuty, getActivitiesUseCase.convert(entry34.getValue())));
                                                            list6 = list50;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$126;
                                                            i11 = i102;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set29;
                                                            i10 = i104;
                                                            i12 = i103;
                                                            i13 = i105;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 30:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$175 = getActivitiesUseCase$buildEntries$14;
                                                        int i246 = i11;
                                                        int i247 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set87 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$175;
                                                            set49 = set87;
                                                            i173 = i246;
                                                            i10 = i247;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId28 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$175.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$175.L$1 = set87;
                                                            getActivitiesUseCase$buildEntries$175.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$175.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$175.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$175.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$175.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$175.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$175.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$175.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$175.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$175.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$175.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$175.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$175.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$175.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$175.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$175.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$175.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$175.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$175.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$175.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$175.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$175.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$175.I$0 = i246;
                                                            getActivitiesUseCase$buildEntries$175.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$175.I$2 = i247;
                                                            getActivitiesUseCase$buildEntries$175.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$175.I$4 = i186;
                                                            set30 = set87;
                                                            getActivitiesUseCase$buildEntries$175.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$175.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$175.label = 26;
                                                            getActivitiesUseCase = this;
                                                            i108 = i247;
                                                            i107 = i175;
                                                            i109 = i186;
                                                            obj53 = destinationName$default(getActivitiesUseCase, portfolioId28, false, getActivitiesUseCase$buildEntries$175, 2, null);
                                                            obj52 = obj6;
                                                            if (obj53 == obj52) {
                                                                return obj52;
                                                            }
                                                            Iterator it42 = it5;
                                                            i106 = i246;
                                                            it2 = it42;
                                                            getActivitiesUseCase$buildEntries$127 = getActivitiesUseCase$buildEntries$175;
                                                            i = i174;
                                                            list52 = list20;
                                                            entry35 = entry59;
                                                            list51 = arrayList;
                                                            obj6 = obj52;
                                                            list51.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj53, Category.IEIrishPTML, getActivitiesUseCase.convert(entry35.getValue())));
                                                            list6 = list52;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$127;
                                                            i11 = i106;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set30;
                                                            i10 = i108;
                                                            i12 = i107;
                                                            i13 = i109;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 31:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$176 = getActivitiesUseCase$buildEntries$14;
                                                        int i248 = i11;
                                                        int i249 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set88 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$176;
                                                            set49 = set88;
                                                            i173 = i248;
                                                            i10 = i249;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId29 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$176.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$176.L$1 = set88;
                                                            getActivitiesUseCase$buildEntries$176.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$176.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$176.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$176.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$176.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$176.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$176.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$176.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$176.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$176.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$176.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$176.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$176.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$176.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$176.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$176.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$176.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$176.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$176.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$176.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$176.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$176.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$176.I$0 = i248;
                                                            getActivitiesUseCase$buildEntries$176.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$176.I$2 = i249;
                                                            getActivitiesUseCase$buildEntries$176.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$176.I$4 = i186;
                                                            set31 = set88;
                                                            getActivitiesUseCase$buildEntries$176.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$176.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$176.label = 27;
                                                            getActivitiesUseCase = this;
                                                            i112 = i249;
                                                            i111 = i175;
                                                            i113 = i186;
                                                            obj55 = destinationName$default(getActivitiesUseCase, portfolioId29, false, getActivitiesUseCase$buildEntries$176, 2, null);
                                                            obj54 = obj6;
                                                            if (obj55 == obj54) {
                                                                return obj54;
                                                            }
                                                            Iterator it43 = it5;
                                                            i110 = i248;
                                                            it2 = it43;
                                                            getActivitiesUseCase$buildEntries$128 = getActivitiesUseCase$buildEntries$176;
                                                            i = i174;
                                                            list54 = list20;
                                                            entry36 = entry59;
                                                            list53 = arrayList;
                                                            obj6 = obj54;
                                                            list53.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj55, Category.HKStampDuty, getActivitiesUseCase.convert(entry36.getValue())));
                                                            list6 = list54;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$128;
                                                            i11 = i110;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set31;
                                                            i10 = i112;
                                                            i12 = i111;
                                                            i13 = i113;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 32:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$177 = getActivitiesUseCase$buildEntries$14;
                                                        int i250 = i11;
                                                        int i251 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set89 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$177;
                                                            set49 = set89;
                                                            i173 = i250;
                                                            i10 = i251;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId30 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$177.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$177.L$1 = set89;
                                                            getActivitiesUseCase$buildEntries$177.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$177.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$177.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$177.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$177.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$177.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$177.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$177.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$177.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$177.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$177.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$177.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$177.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$177.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$177.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$177.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$177.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$177.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$177.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$177.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$177.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$177.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$177.I$0 = i250;
                                                            getActivitiesUseCase$buildEntries$177.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$177.I$2 = i251;
                                                            getActivitiesUseCase$buildEntries$177.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$177.I$4 = i186;
                                                            set32 = set89;
                                                            getActivitiesUseCase$buildEntries$177.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$177.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$177.label = 28;
                                                            getActivitiesUseCase = this;
                                                            i116 = i251;
                                                            i115 = i175;
                                                            i117 = i186;
                                                            obj57 = destinationName$default(getActivitiesUseCase, portfolioId30, false, getActivitiesUseCase$buildEntries$177, 2, null);
                                                            obj56 = obj6;
                                                            if (obj57 == obj56) {
                                                                return obj56;
                                                            }
                                                            Iterator it44 = it5;
                                                            i114 = i250;
                                                            it2 = it44;
                                                            getActivitiesUseCase$buildEntries$129 = getActivitiesUseCase$buildEntries$177;
                                                            i = i174;
                                                            list56 = list20;
                                                            entry37 = entry59;
                                                            list55 = arrayList;
                                                            obj6 = obj56;
                                                            list55.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj57, Category.GBStampDuty, getActivitiesUseCase.convert(entry37.getValue())));
                                                            list6 = list56;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$129;
                                                            i11 = i114;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set32;
                                                            i10 = i116;
                                                            i12 = i115;
                                                            i13 = i117;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 33:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$178 = getActivitiesUseCase$buildEntries$14;
                                                        int i252 = i11;
                                                        int i253 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set90 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$178;
                                                            set49 = set90;
                                                            i173 = i252;
                                                            i10 = i253;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId31 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$178.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$178.L$1 = set90;
                                                            getActivitiesUseCase$buildEntries$178.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$178.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$178.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$178.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$178.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$178.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$178.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$178.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$178.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$178.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$178.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$178.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$178.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$178.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$178.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$178.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$178.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$178.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$178.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$178.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$178.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$178.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$178.I$0 = i252;
                                                            getActivitiesUseCase$buildEntries$178.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$178.I$2 = i253;
                                                            getActivitiesUseCase$buildEntries$178.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$178.I$4 = i186;
                                                            set33 = set90;
                                                            getActivitiesUseCase$buildEntries$178.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$178.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$178.label = 29;
                                                            getActivitiesUseCase = this;
                                                            i120 = i253;
                                                            i119 = i175;
                                                            i121 = i186;
                                                            obj59 = destinationName$default(getActivitiesUseCase, portfolioId31, false, getActivitiesUseCase$buildEntries$178, 2, null);
                                                            obj58 = obj6;
                                                            if (obj59 == obj58) {
                                                                return obj58;
                                                            }
                                                            Iterator it45 = it5;
                                                            i118 = i252;
                                                            it2 = it45;
                                                            getActivitiesUseCase$buildEntries$130 = getActivitiesUseCase$buildEntries$178;
                                                            i = i174;
                                                            list58 = list20;
                                                            entry38 = entry59;
                                                            list57 = arrayList;
                                                            obj6 = obj58;
                                                            list57.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj59, Category.GBPTMLevy, getActivitiesUseCase.convert(entry38.getValue())));
                                                            list6 = list58;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$130;
                                                            i11 = i118;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set33;
                                                            i10 = i120;
                                                            i12 = i119;
                                                            i13 = i121;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 34:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$179 = getActivitiesUseCase$buildEntries$14;
                                                        int i254 = i11;
                                                        int i255 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set91 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$179;
                                                            set49 = set91;
                                                            i173 = i254;
                                                            i10 = i255;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId32 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$179.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$179.L$1 = set91;
                                                            getActivitiesUseCase$buildEntries$179.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$179.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$179.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$179.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$179.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$179.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$179.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$179.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$179.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$179.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$179.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$179.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$179.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$179.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$179.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$179.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$179.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$179.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$179.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$179.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$179.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$179.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$179.I$0 = i254;
                                                            getActivitiesUseCase$buildEntries$179.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$179.I$2 = i255;
                                                            getActivitiesUseCase$buildEntries$179.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$179.I$4 = i186;
                                                            set34 = set91;
                                                            getActivitiesUseCase$buildEntries$179.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$179.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$179.label = 30;
                                                            getActivitiesUseCase = this;
                                                            i124 = i255;
                                                            i123 = i175;
                                                            i125 = i186;
                                                            obj61 = destinationName$default(getActivitiesUseCase, portfolioId32, false, getActivitiesUseCase$buildEntries$179, 2, null);
                                                            obj60 = obj6;
                                                            if (obj61 == obj60) {
                                                                return obj60;
                                                            }
                                                            Iterator it46 = it5;
                                                            i122 = i254;
                                                            it2 = it46;
                                                            getActivitiesUseCase$buildEntries$131 = getActivitiesUseCase$buildEntries$179;
                                                            i = i174;
                                                            list60 = list20;
                                                            entry39 = entry59;
                                                            list59 = arrayList;
                                                            obj6 = obj60;
                                                            list59.add(new Entry.EntriesGroup.DefaultFee((CharSequence) obj61, Category.GlobalCustodyFee, getActivitiesUseCase.convert(entry39.getValue())));
                                                            list6 = list60;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$131;
                                                            i11 = i122;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set34;
                                                            i10 = i124;
                                                            i12 = i123;
                                                            i13 = i125;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 35:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$180 = getActivitiesUseCase$buildEntries$14;
                                                        int i256 = i11;
                                                        int i257 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set92 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$180;
                                                            set49 = set92;
                                                            i173 = i256;
                                                            i10 = i257;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId33 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$180.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$180.L$1 = set92;
                                                            getActivitiesUseCase$buildEntries$180.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$180.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$180.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$180.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$180.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$180.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$180.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$180.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$180.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$180.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$180.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$180.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$180.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$180.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$180.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$180.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$180.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$180.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$180.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$180.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$180.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$180.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$180.I$0 = i256;
                                                            getActivitiesUseCase$buildEntries$180.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$180.I$2 = i257;
                                                            getActivitiesUseCase$buildEntries$180.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$180.I$4 = i186;
                                                            set35 = set92;
                                                            getActivitiesUseCase$buildEntries$180.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$180.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$180.label = 31;
                                                            getActivitiesUseCase = this;
                                                            i128 = i257;
                                                            i127 = i175;
                                                            i129 = i186;
                                                            obj63 = destinationName$default(getActivitiesUseCase, portfolioId33, false, getActivitiesUseCase$buildEntries$180, 2, null);
                                                            obj62 = obj6;
                                                            if (obj63 == obj62) {
                                                                return obj62;
                                                            }
                                                            Iterator it47 = it5;
                                                            i126 = i256;
                                                            it2 = it47;
                                                            getActivitiesUseCase$buildEntries$132 = getActivitiesUseCase$buildEntries$180;
                                                            i = i174;
                                                            list62 = list20;
                                                            entry40 = entry59;
                                                            list61 = arrayList;
                                                            obj6 = obj62;
                                                            list61.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj63, Category.StampDutyTax, getActivitiesUseCase.convert(entry40.getValue())));
                                                            list6 = list62;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$132;
                                                            i11 = i126;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set35;
                                                            i10 = i128;
                                                            i12 = i127;
                                                            i13 = i129;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 36:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$181 = getActivitiesUseCase$buildEntries$14;
                                                        int i258 = i11;
                                                        int i259 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set93 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$181;
                                                            set49 = set93;
                                                            i173 = i258;
                                                            i10 = i259;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId34 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$181.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$181.L$1 = set93;
                                                            getActivitiesUseCase$buildEntries$181.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$181.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$181.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$181.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$181.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$181.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$181.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$181.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$181.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$181.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$181.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$181.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$181.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$181.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$181.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$181.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$181.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$181.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$181.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$181.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$181.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$181.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$181.I$0 = i258;
                                                            getActivitiesUseCase$buildEntries$181.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$181.I$2 = i259;
                                                            getActivitiesUseCase$buildEntries$181.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$181.I$4 = i186;
                                                            set36 = set93;
                                                            getActivitiesUseCase$buildEntries$181.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$181.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$181.label = 32;
                                                            getActivitiesUseCase = this;
                                                            i132 = i259;
                                                            i131 = i175;
                                                            i133 = i186;
                                                            obj65 = destinationName$default(getActivitiesUseCase, portfolioId34, false, getActivitiesUseCase$buildEntries$181, 2, null);
                                                            obj64 = obj6;
                                                            if (obj65 == obj64) {
                                                                return obj64;
                                                            }
                                                            Iterator it48 = it5;
                                                            i130 = i258;
                                                            it2 = it48;
                                                            getActivitiesUseCase$buildEntries$133 = getActivitiesUseCase$buildEntries$181;
                                                            i = i174;
                                                            list64 = list20;
                                                            entry41 = entry59;
                                                            list63 = arrayList;
                                                            obj6 = obj64;
                                                            list63.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj65, Category.StampDutyTaxRefund, getActivitiesUseCase.convert(entry41.getValue())));
                                                            list6 = list64;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$133;
                                                            i11 = i130;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set36;
                                                            i10 = i132;
                                                            i12 = i131;
                                                            i13 = i133;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 37:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$182 = getActivitiesUseCase$buildEntries$14;
                                                        int i260 = i11;
                                                        i10 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set94 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$182;
                                                            set49 = set94;
                                                            i173 = i260;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId35 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$182.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$182.L$1 = set94;
                                                            getActivitiesUseCase$buildEntries$182.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$182.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$182.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$182.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$182.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$182.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$182.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$182.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$182.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$182.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$182.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$182.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$182.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$182.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$182.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$182.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$182.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$182.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$182.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$182.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$182.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$182.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$182.I$0 = i260;
                                                            getActivitiesUseCase$buildEntries$182.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$182.I$2 = i10;
                                                            getActivitiesUseCase$buildEntries$182.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$182.I$4 = i186;
                                                            set37 = set94;
                                                            getActivitiesUseCase$buildEntries$182.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$182.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$182.label = 33;
                                                            getActivitiesUseCase = this;
                                                            i136 = i10;
                                                            i135 = i175;
                                                            i137 = i186;
                                                            obj67 = destinationName$default(getActivitiesUseCase, portfolioId35, false, getActivitiesUseCase$buildEntries$182, 2, null);
                                                            obj66 = obj6;
                                                            if (obj67 == obj66) {
                                                                return obj66;
                                                            }
                                                            Iterator it49 = it5;
                                                            i134 = i260;
                                                            it2 = it49;
                                                            getActivitiesUseCase$buildEntries$134 = getActivitiesUseCase$buildEntries$182;
                                                            i = i174;
                                                            list66 = list20;
                                                            entry42 = entry59;
                                                            list65 = arrayList;
                                                            list65.add(new Entry.EntriesGroup.TradingFees((CharSequence) obj67, getActivitiesUseCase.convert(entry42.getValue())));
                                                            obj6 = obj66;
                                                            list6 = list66;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$134;
                                                            i11 = i134;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set37;
                                                            i10 = i136;
                                                            i12 = i135;
                                                            i13 = i137;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 38:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$183 = getActivitiesUseCase$buildEntries$14;
                                                        int i261 = i11;
                                                        int i262 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set95 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$183;
                                                            set49 = set95;
                                                            i173 = i261;
                                                            i10 = i262;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId36 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$183.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$183.L$1 = set95;
                                                            getActivitiesUseCase$buildEntries$183.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$183.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$183.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$183.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$183.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$183.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$183.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$183.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$183.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$183.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$183.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$183.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$183.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$183.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$183.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$183.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$183.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$183.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$183.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$183.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$183.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$183.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$183.I$0 = i261;
                                                            getActivitiesUseCase$buildEntries$183.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$183.I$2 = i262;
                                                            getActivitiesUseCase$buildEntries$183.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$183.I$4 = i186;
                                                            set38 = set95;
                                                            getActivitiesUseCase$buildEntries$183.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$183.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$183.label = 34;
                                                            getActivitiesUseCase = this;
                                                            i10 = i262;
                                                            i139 = i175;
                                                            i140 = i186;
                                                            obj69 = destinationName$default(getActivitiesUseCase, portfolioId36, false, getActivitiesUseCase$buildEntries$183, 2, null);
                                                            obj68 = obj6;
                                                            if (obj69 == obj68) {
                                                                return obj68;
                                                            }
                                                            Iterator it50 = it5;
                                                            i138 = i261;
                                                            it2 = it50;
                                                            getActivitiesUseCase$buildEntries$135 = getActivitiesUseCase$buildEntries$183;
                                                            i = i174;
                                                            list68 = list20;
                                                            entry43 = entry59;
                                                            list67 = arrayList;
                                                            obj6 = obj68;
                                                            list67.add(new Entry.EntriesGroup.Fee((CharSequence) obj69, Category.UpFrontFee, getActivitiesUseCase.convert(entry43.getValue())));
                                                            list6 = list68;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$135;
                                                            i11 = i138;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set38;
                                                            i12 = i139;
                                                            i13 = i140;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 39:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$184 = getActivitiesUseCase$buildEntries$14;
                                                        int i263 = i11;
                                                        int i264 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set96 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$184;
                                                            set49 = set96;
                                                            i173 = i263;
                                                            i10 = i264;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId37 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$184.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$184.L$1 = set96;
                                                            getActivitiesUseCase$buildEntries$184.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$184.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$184.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$184.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$184.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$184.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$184.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$184.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$184.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$184.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$184.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$184.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$184.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$184.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$184.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$184.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$184.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$184.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$184.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$184.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$184.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$184.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$184.I$0 = i263;
                                                            getActivitiesUseCase$buildEntries$184.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$184.I$2 = i264;
                                                            getActivitiesUseCase$buildEntries$184.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$184.I$4 = i186;
                                                            set39 = set96;
                                                            getActivitiesUseCase$buildEntries$184.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$184.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$184.label = 35;
                                                            getActivitiesUseCase = this;
                                                            i143 = i264;
                                                            i142 = i175;
                                                            i144 = i186;
                                                            obj71 = destinationName$default(getActivitiesUseCase, portfolioId37, false, getActivitiesUseCase$buildEntries$184, 2, null);
                                                            obj70 = obj6;
                                                            if (obj71 == obj70) {
                                                                return obj70;
                                                            }
                                                            Iterator it51 = it5;
                                                            i141 = i263;
                                                            it2 = it51;
                                                            getActivitiesUseCase$buildEntries$136 = getActivitiesUseCase$buildEntries$184;
                                                            i = i174;
                                                            list70 = list20;
                                                            entry44 = entry59;
                                                            list69 = arrayList;
                                                            obj6 = obj70;
                                                            list69.add(new Entry.EntriesGroup.DefaultFee((CharSequence) obj71, Category.WealthPlatformFee, getActivitiesUseCase.convert(entry44.getValue())));
                                                            list6 = list70;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$136;
                                                            i11 = i141;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set39;
                                                            i10 = i143;
                                                            i12 = i142;
                                                            i13 = i144;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 40:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$185 = getActivitiesUseCase$buildEntries$14;
                                                        int i265 = i11;
                                                        int i266 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set97 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.DepositAndWithdrawal)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$185;
                                                            set49 = set97;
                                                            i173 = i265;
                                                            i10 = i266;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId38 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$185.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$185.L$1 = set97;
                                                            getActivitiesUseCase$buildEntries$185.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$185.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$185.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$185.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$185.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$185.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$185.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$185.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$185.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$185.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$185.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$185.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$185.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$185.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$185.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$185.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$185.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$185.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$185.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$185.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$185.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$185.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$185.I$0 = i265;
                                                            getActivitiesUseCase$buildEntries$185.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$185.I$2 = i266;
                                                            getActivitiesUseCase$buildEntries$185.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$185.I$4 = i186;
                                                            set40 = set97;
                                                            getActivitiesUseCase$buildEntries$185.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$185.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$185.label = 36;
                                                            getActivitiesUseCase = this;
                                                            i147 = i266;
                                                            i146 = i175;
                                                            i148 = i186;
                                                            obj73 = destinationName$default(getActivitiesUseCase, portfolioId38, false, getActivitiesUseCase$buildEntries$185, 2, null);
                                                            obj72 = obj6;
                                                            if (obj73 == obj72) {
                                                                return obj72;
                                                            }
                                                            Iterator it52 = it5;
                                                            i145 = i265;
                                                            it2 = it52;
                                                            getActivitiesUseCase$buildEntries$137 = getActivitiesUseCase$buildEntries$185;
                                                            i = i174;
                                                            list72 = list20;
                                                            entry45 = entry59;
                                                            list71 = arrayList;
                                                            list71.add(new Entry.EntriesGroup.Withdrawal((CharSequence) obj73, getActivitiesUseCase.convert(entry45.getValue())));
                                                            obj6 = obj72;
                                                            list6 = list72;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$137;
                                                            i11 = i145;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set40;
                                                            i10 = i147;
                                                            i12 = i146;
                                                            i13 = i148;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 41:
                                                    case 42:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$186 = getActivitiesUseCase$buildEntries$14;
                                                        int i267 = i11;
                                                        int i268 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set98 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$186;
                                                            set49 = set98;
                                                            i173 = i267;
                                                            i10 = i268;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId39 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$186.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$186.L$1 = set98;
                                                            getActivitiesUseCase$buildEntries$186.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$186.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$186.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$186.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$186.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$186.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$186.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$186.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$186.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$186.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$186.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$186.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$186.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$186.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$186.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$186.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$186.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$186.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$186.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$186.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$186.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$186.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$186.I$0 = i267;
                                                            getActivitiesUseCase$buildEntries$186.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$186.I$2 = i268;
                                                            getActivitiesUseCase$buildEntries$186.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$186.I$4 = i186;
                                                            set41 = set98;
                                                            getActivitiesUseCase$buildEntries$186.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$186.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$186.label = 37;
                                                            getActivitiesUseCase = this;
                                                            i151 = i268;
                                                            i150 = i175;
                                                            i152 = i186;
                                                            obj75 = destinationName$default(getActivitiesUseCase, portfolioId39, false, getActivitiesUseCase$buildEntries$186, 2, null);
                                                            obj74 = obj6;
                                                            if (obj75 == obj74) {
                                                                return obj74;
                                                            }
                                                            Iterator it53 = it5;
                                                            i149 = i267;
                                                            it2 = it53;
                                                            getActivitiesUseCase$buildEntries$138 = getActivitiesUseCase$buildEntries$186;
                                                            i = i174;
                                                            list74 = list20;
                                                            entry46 = entry59;
                                                            list73 = arrayList;
                                                            list73.add(new Entry.EntriesGroup.Tax.WithholdingAccruedInterestTax((CharSequence) obj75, getActivitiesUseCase.convert(entry46.getValue())));
                                                            obj6 = obj74;
                                                            list6 = list74;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$138;
                                                            i11 = i149;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set41;
                                                            i10 = i151;
                                                            i12 = i150;
                                                            i13 = i152;
                                                            it5 = it2;
                                                            Unit unit222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 43:
                                                    case 44:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$187 = getActivitiesUseCase$buildEntries$14;
                                                        int i269 = i11;
                                                        int i270 = i169;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set99 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$187;
                                                            set49 = set99;
                                                            i173 = i269;
                                                            i10 = i270;
                                                            i175 = i175;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId40 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$187.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$187.L$1 = set99;
                                                            getActivitiesUseCase$buildEntries$187.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$187.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$187.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$187.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$187.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$187.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$187.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$187.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$187.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$187.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$187.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$187.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$187.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$187.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$187.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$187.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$187.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$187.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$187.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$187.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$187.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$187.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$187.I$0 = i269;
                                                            getActivitiesUseCase$buildEntries$187.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$187.I$2 = i270;
                                                            getActivitiesUseCase$buildEntries$187.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$187.I$4 = i186;
                                                            set42 = set99;
                                                            getActivitiesUseCase$buildEntries$187.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$187.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$187.label = 38;
                                                            getActivitiesUseCase = this;
                                                            i155 = i270;
                                                            i154 = i175;
                                                            i156 = i186;
                                                            obj77 = destinationName$default(getActivitiesUseCase, portfolioId40, false, getActivitiesUseCase$buildEntries$187, 2, null);
                                                            obj76 = obj6;
                                                            if (obj77 == obj76) {
                                                                return obj76;
                                                            }
                                                            Iterator it54 = it5;
                                                            i153 = i269;
                                                            it2 = it54;
                                                            getActivitiesUseCase$buildEntries$139 = getActivitiesUseCase$buildEntries$187;
                                                            i = i174;
                                                            list76 = list20;
                                                            entry47 = entry59;
                                                            list75 = arrayList;
                                                            list75.add(new Entry.EntriesGroup.Tax.WithholdingCouponTax((CharSequence) obj77, getActivitiesUseCase.convert(entry47.getValue())));
                                                            obj6 = obj76;
                                                            list6 = list76;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$139;
                                                            i11 = i153;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set42;
                                                            i10 = i155;
                                                            i12 = i154;
                                                            i13 = i156;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                    case 45:
                                                    case 46:
                                                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$188 = getActivitiesUseCase$buildEntries$14;
                                                        int i271 = i11;
                                                        int i272 = i169;
                                                        i176 = i186;
                                                        it3 = it18;
                                                        booleanRef2 = booleanRef3;
                                                        i174 = i;
                                                        Set<String> set100 = set6;
                                                        if (!isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) || !isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$188;
                                                            set49 = set100;
                                                            i173 = i271;
                                                            i10 = i272;
                                                            i175 = i175;
                                                            obj6 = obj6;
                                                            break;
                                                        } else {
                                                            String portfolioId41 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$188.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$188.L$1 = set100;
                                                            getActivitiesUseCase$buildEntries$188.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$188.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$188.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$188.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$188.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$188.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$188.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$188.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$188.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$188.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$188.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$188.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$188.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$188.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$188.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$188.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$188.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$188.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$188.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$188.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$188.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$188.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$188.I$0 = i271;
                                                            getActivitiesUseCase$buildEntries$188.I$1 = i174;
                                                            getActivitiesUseCase$buildEntries$188.I$2 = i272;
                                                            getActivitiesUseCase$buildEntries$188.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$188.I$4 = i176;
                                                            set43 = set100;
                                                            getActivitiesUseCase$buildEntries$188.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$188.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$188.label = 39;
                                                            getActivitiesUseCase = this;
                                                            i159 = i272;
                                                            i158 = i175;
                                                            i160 = i176;
                                                            obj79 = destinationName$default(getActivitiesUseCase, portfolioId41, false, getActivitiesUseCase$buildEntries$188, 2, null);
                                                            obj78 = obj6;
                                                            if (obj79 == obj78) {
                                                                return obj78;
                                                            }
                                                            Iterator it55 = it5;
                                                            i157 = i271;
                                                            it2 = it55;
                                                            getActivitiesUseCase$buildEntries$140 = getActivitiesUseCase$buildEntries$188;
                                                            i = i174;
                                                            list78 = list20;
                                                            entry48 = entry59;
                                                            list77 = arrayList;
                                                            list77.add(new Entry.EntriesGroup.Tax.WithholdingIssueDiscountTax((CharSequence) obj79, getActivitiesUseCase.convert(entry48.getValue())));
                                                            obj6 = obj78;
                                                            list6 = list78;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$140;
                                                            i11 = i157;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set43;
                                                            i10 = i159;
                                                            i12 = i158;
                                                            i13 = i160;
                                                            it5 = it2;
                                                            Unit unit22222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        }
                                                        break;
                                                    case 47:
                                                        int i273 = i11;
                                                        int i274 = i;
                                                        i175 = i175;
                                                        booleanRef2 = booleanRef3;
                                                        int i275 = i169;
                                                        it3 = it18;
                                                        boolean isDestinationEnabled$default = isDestinationEnabled$default(getActivitiesUseCase, set6, entry60.getPortfolioId(), false, 4, null);
                                                        Set<String> set101 = set6;
                                                        GetActivitiesUseCase getActivitiesUseCase2 = getActivitiesUseCase;
                                                        if (!isDestinationEnabled$default || !getActivitiesUseCase2.isCategoryEnabled(set4, FilterCategory.FeesAndChangers)) {
                                                            getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$14;
                                                            i10 = i275;
                                                            i176 = i186;
                                                            obj6 = obj6;
                                                            set49 = set101;
                                                            i174 = i274;
                                                            i173 = i273;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                            i11 = i173;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set49;
                                                            i = i174;
                                                            i12 = i175;
                                                            i13 = i176;
                                                            list6 = list20;
                                                            Unit unit222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                            break;
                                                        } else {
                                                            String portfolioId42 = entry60.getPortfolioId();
                                                            getActivitiesUseCase$buildEntries$14.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                            getActivitiesUseCase$buildEntries$14.L$1 = set101;
                                                            getActivitiesUseCase$buildEntries$14.L$2 = set4;
                                                            getActivitiesUseCase$buildEntries$14.L$3 = arrayList;
                                                            getActivitiesUseCase$buildEntries$14.L$4 = booleanRef;
                                                            getActivitiesUseCase$buildEntries$14.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                            getActivitiesUseCase$buildEntries$14.L$6 = it;
                                                            getActivitiesUseCase$buildEntries$14.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                            getActivitiesUseCase$buildEntries$14.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                            getActivitiesUseCase$buildEntries$14.L$9 = booleanRef2;
                                                            getActivitiesUseCase$buildEntries$14.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                            getActivitiesUseCase$buildEntries$14.L$11 = it5;
                                                            getActivitiesUseCase$buildEntries$14.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                            getActivitiesUseCase$buildEntries$14.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                            getActivitiesUseCase$buildEntries$14.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                            getActivitiesUseCase$buildEntries$14.L$15 = it3;
                                                            getActivitiesUseCase$buildEntries$14.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                            getActivitiesUseCase$buildEntries$14.L$17 = entry59;
                                                            getActivitiesUseCase$buildEntries$14.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                            getActivitiesUseCase$buildEntries$14.L$19 = arrayList;
                                                            getActivitiesUseCase$buildEntries$14.L$20 = null;
                                                            getActivitiesUseCase$buildEntries$14.L$21 = null;
                                                            getActivitiesUseCase$buildEntries$14.L$22 = null;
                                                            getActivitiesUseCase$buildEntries$14.L$23 = null;
                                                            getActivitiesUseCase$buildEntries$14.I$0 = i273;
                                                            getActivitiesUseCase$buildEntries$14.I$1 = i274;
                                                            getActivitiesUseCase$buildEntries$14.I$2 = i275;
                                                            getActivitiesUseCase$buildEntries$14.I$3 = i175;
                                                            getActivitiesUseCase$buildEntries$14.I$4 = i186;
                                                            set44 = set101;
                                                            getActivitiesUseCase$buildEntries$14.I$5 = 0;
                                                            getActivitiesUseCase$buildEntries$14.I$6 = 0;
                                                            getActivitiesUseCase$buildEntries$14.label = 40;
                                                            getActivitiesUseCase = this;
                                                            i163 = i275;
                                                            GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$189 = getActivitiesUseCase$buildEntries$14;
                                                            i164 = i186;
                                                            i162 = i175;
                                                            obj81 = destinationName$default(getActivitiesUseCase, portfolioId42, false, getActivitiesUseCase$buildEntries$189, 2, null);
                                                            obj80 = obj6;
                                                            if (obj81 == obj80) {
                                                                return obj80;
                                                            }
                                                            Iterator it56 = it5;
                                                            i161 = i273;
                                                            it2 = it56;
                                                            getActivitiesUseCase$buildEntries$141 = getActivitiesUseCase$buildEntries$189;
                                                            i = i274;
                                                            list80 = list20;
                                                            entry49 = entry59;
                                                            list79 = arrayList;
                                                            obj6 = obj80;
                                                            list79.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj81, Category.ZASecurityTransferTax, getActivitiesUseCase.convert(entry49.getValue())));
                                                            list6 = list80;
                                                            getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$141;
                                                            i11 = i161;
                                                            booleanRef3 = booleanRef2;
                                                            it4 = it3;
                                                            set6 = set44;
                                                            i10 = i163;
                                                            i12 = i162;
                                                            i13 = i164;
                                                            it5 = it2;
                                                            Unit unit2222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                            getActivitiesUseCase = this;
                                                            list20 = list6;
                                                            coroutine_suspended = obj6;
                                                            i169 = i10;
                                                        }
                                                        break;
                                                }
                                            } else {
                                                if (i189 != 2) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (getActivitiesUseCase.isDestinationEnabled(set6, entry60.getPortfolioId(), false) && getActivitiesUseCase.isCategoryEnabled(set4, FilterCategory.Trade)) {
                                                    getActivitiesUseCase$buildEntries$14.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                    getActivitiesUseCase$buildEntries$14.L$1 = set6;
                                                    getActivitiesUseCase$buildEntries$14.L$2 = set4;
                                                    getActivitiesUseCase$buildEntries$14.L$3 = arrayList;
                                                    getActivitiesUseCase$buildEntries$14.L$4 = booleanRef;
                                                    getActivitiesUseCase$buildEntries$14.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                    getActivitiesUseCase$buildEntries$14.L$6 = it;
                                                    getActivitiesUseCase$buildEntries$14.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                    getActivitiesUseCase$buildEntries$14.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                    getActivitiesUseCase$buildEntries$14.L$9 = booleanRef3;
                                                    getActivitiesUseCase$buildEntries$14.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                    getActivitiesUseCase$buildEntries$14.L$11 = it5;
                                                    getActivitiesUseCase$buildEntries$14.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                    getActivitiesUseCase$buildEntries$14.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                    getActivitiesUseCase$buildEntries$14.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                    getActivitiesUseCase$buildEntries$14.L$15 = it4;
                                                    getActivitiesUseCase$buildEntries$14.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                    getActivitiesUseCase$buildEntries$14.L$17 = SpillingKt.nullOutSpilledVariable(entry59);
                                                    getActivitiesUseCase$buildEntries$14.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                    getActivitiesUseCase$buildEntries$14.L$19 = arrayList;
                                                    getActivitiesUseCase$buildEntries$14.L$20 = null;
                                                    getActivitiesUseCase$buildEntries$14.L$21 = null;
                                                    getActivitiesUseCase$buildEntries$14.L$22 = null;
                                                    getActivitiesUseCase$buildEntries$14.L$23 = null;
                                                    getActivitiesUseCase$buildEntries$14.I$0 = i11;
                                                    getActivitiesUseCase$buildEntries$14.I$1 = i;
                                                    getActivitiesUseCase$buildEntries$14.I$2 = i169;
                                                    getActivitiesUseCase$buildEntries$14.I$3 = i175;
                                                    getActivitiesUseCase$buildEntries$14.I$4 = i186;
                                                    getActivitiesUseCase$buildEntries$14.I$5 = 0;
                                                    getActivitiesUseCase$buildEntries$14.I$6 = 0;
                                                    getActivitiesUseCase$buildEntries$14.label = 42;
                                                    Object entriesGroupedByReason = getActivitiesUseCase.entriesGroupedByReason(entry59, getActivitiesUseCase$buildEntries$14);
                                                    Iterator it57 = it4;
                                                    if (entriesGroupedByReason == obj6) {
                                                        return obj6;
                                                    }
                                                    Ref.BooleanRef booleanRef11 = booleanRef3;
                                                    Iterator it58 = it5;
                                                    int i276 = i169;
                                                    Map map6 = map2;
                                                    int i277 = i11;
                                                    Map.Entry entry64 = entry2;
                                                    List<Activities.Entry> list91 = list20;
                                                    Map.Entry entry65 = entry5;
                                                    Map map7 = map;
                                                    Set<String> set102 = set6;
                                                    arrayList.addAll((Collection) entriesGroupedByReason);
                                                    i12 = i175;
                                                    i13 = i186;
                                                    i10 = i276;
                                                    set6 = set102;
                                                    booleanRef3 = booleanRef11;
                                                    map = map7;
                                                    entry5 = entry65;
                                                    entry2 = entry64;
                                                    map2 = map6;
                                                    obj6 = obj6;
                                                    it4 = it57;
                                                    list6 = list91;
                                                    i11 = i277;
                                                    it5 = it58;
                                                    Unit unit22222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                    getActivitiesUseCase = this;
                                                    list20 = list6;
                                                    coroutine_suspended = obj6;
                                                    i169 = i10;
                                                } else {
                                                    set49 = set6;
                                                    it3 = it4;
                                                    booleanRef2 = booleanRef3;
                                                    getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$14;
                                                    i10 = i169;
                                                    i176 = i186;
                                                    i173 = i11;
                                                    i174 = i;
                                                    getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                                    i11 = i173;
                                                    booleanRef3 = booleanRef2;
                                                    it4 = it3;
                                                    set6 = set49;
                                                    i = i174;
                                                    i12 = i175;
                                                    i13 = i176;
                                                    list6 = list20;
                                                    Unit unit222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                    getActivitiesUseCase = this;
                                                    list20 = list6;
                                                    coroutine_suspended = obj6;
                                                    i169 = i10;
                                                }
                                            }
                                            if (it4.hasNext()) {
                                            }
                                        } else {
                                            booleanRef2 = booleanRef3;
                                            int i278 = i169;
                                            int i279 = i12;
                                            i173 = i11;
                                            it3 = it4;
                                            GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$190 = getActivitiesUseCase$buildEntries$14;
                                            i174 = i;
                                            Set<String> set103 = set6;
                                            if (isDestinationEnabled$default(this, set6, entry60.getPortfolioId(), false, 4, null) && isCategoryEnabled(set4, FilterCategory.Default)) {
                                                String portfolioId43 = entry60.getPortfolioId();
                                                getActivitiesUseCase$buildEntries$190.L$0 = SpillingKt.nullOutSpilledVariable(list20);
                                                getActivitiesUseCase$buildEntries$190.L$1 = set103;
                                                getActivitiesUseCase$buildEntries$190.L$2 = set4;
                                                getActivitiesUseCase$buildEntries$190.L$3 = arrayList;
                                                getActivitiesUseCase$buildEntries$190.L$4 = booleanRef;
                                                getActivitiesUseCase$buildEntries$190.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                                getActivitiesUseCase$buildEntries$190.L$6 = it;
                                                getActivitiesUseCase$buildEntries$190.L$7 = SpillingKt.nullOutSpilledVariable(entry3);
                                                getActivitiesUseCase$buildEntries$190.L$8 = SpillingKt.nullOutSpilledVariable(entry4);
                                                getActivitiesUseCase$buildEntries$190.L$9 = booleanRef2;
                                                getActivitiesUseCase$buildEntries$190.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                                                getActivitiesUseCase$buildEntries$190.L$11 = it5;
                                                getActivitiesUseCase$buildEntries$190.L$12 = SpillingKt.nullOutSpilledVariable(entry2);
                                                getActivitiesUseCase$buildEntries$190.L$13 = SpillingKt.nullOutSpilledVariable(entry5);
                                                getActivitiesUseCase$buildEntries$190.L$14 = SpillingKt.nullOutSpilledVariable(map);
                                                getActivitiesUseCase$buildEntries$190.L$15 = it3;
                                                getActivitiesUseCase$buildEntries$190.L$16 = SpillingKt.nullOutSpilledVariable(entry59);
                                                getActivitiesUseCase$buildEntries$190.L$17 = entry59;
                                                getActivitiesUseCase$buildEntries$190.L$18 = SpillingKt.nullOutSpilledVariable(entry60);
                                                getActivitiesUseCase$buildEntries$190.L$19 = arrayList;
                                                getActivitiesUseCase$buildEntries$190.L$20 = null;
                                                getActivitiesUseCase$buildEntries$190.L$21 = null;
                                                getActivitiesUseCase$buildEntries$190.L$22 = null;
                                                getActivitiesUseCase$buildEntries$190.L$23 = null;
                                                getActivitiesUseCase$buildEntries$190.I$0 = i173;
                                                getActivitiesUseCase$buildEntries$190.I$1 = i174;
                                                getActivitiesUseCase$buildEntries$190.I$2 = i278;
                                                getActivitiesUseCase$buildEntries$190.I$3 = i279;
                                                getActivitiesUseCase$buildEntries$190.I$4 = i186;
                                                getActivitiesUseCase$buildEntries$190.I$5 = 0;
                                                getActivitiesUseCase$buildEntries$190.I$6 = 0;
                                                getActivitiesUseCase$buildEntries$190.label = 43;
                                                i177 = i279;
                                                set50 = set103;
                                                i178 = i186;
                                                getActivitiesUseCase = this;
                                                i179 = i174;
                                                destinationName$default = destinationName$default(getActivitiesUseCase, portfolioId43, false, getActivitiesUseCase$buildEntries$190, 2, null);
                                                obj85 = obj6;
                                                if (destinationName$default == obj85) {
                                                    return obj85;
                                                }
                                                Map.Entry entry66 = entry5;
                                                entry52 = entry59;
                                                entry53 = entry2;
                                                it12 = it3;
                                                i180 = i173;
                                                entry54 = entry66;
                                                getActivitiesUseCase$buildEntries$145 = getActivitiesUseCase$buildEntries$190;
                                                arrayList3 = arrayList;
                                                i181 = i278;
                                                list83 = list20;
                                                obj6 = obj85;
                                                arrayList3.add(new Entry.EntriesGroup.Default((CharSequence) destinationName$default, getActivitiesUseCase.convert(entry52.getValue())));
                                                i10 = i181;
                                                entry5 = entry54;
                                                i11 = i180;
                                                set6 = set50;
                                                i = i179;
                                                i12 = i177;
                                                list6 = list83;
                                                it4 = it12;
                                                entry2 = entry53;
                                                getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$145;
                                                booleanRef3 = booleanRef2;
                                                i13 = i178;
                                                Unit unit2222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                                getActivitiesUseCase = this;
                                                list20 = list6;
                                                coroutine_suspended = obj6;
                                                i169 = i10;
                                                if (it4.hasNext()) {
                                                }
                                            } else {
                                                set49 = set103;
                                                getActivitiesUseCase$buildEntries$144 = getActivitiesUseCase$buildEntries$190;
                                                i10 = i278;
                                                i175 = i279;
                                                i176 = i186;
                                                obj6 = obj6;
                                            }
                                        }
                                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$144;
                                        i11 = i173;
                                        booleanRef3 = booleanRef2;
                                        it4 = it3;
                                        set6 = set49;
                                        i = i174;
                                        i12 = i175;
                                        i13 = i176;
                                        list6 = list20;
                                        Unit unit22222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                                        getActivitiesUseCase = this;
                                        list20 = list6;
                                        coroutine_suspended = obj6;
                                        i169 = i10;
                                        if (it4.hasNext()) {
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                        int i280 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i281 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i282 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i283 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i284 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i2 = getActivitiesUseCase$buildEntries$1.I$0;
                        list2 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it59 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map8 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry67 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry68 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it60 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map9 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef12 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry69 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry70 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it61 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj98 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef13 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r1 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set104 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set3 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list92 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map8;
                        set4 = set104;
                        entry2 = entry68;
                        arrayList = r1;
                        map2 = map9;
                        it = it61;
                        i3 = i283;
                        i4 = i284;
                        i5 = i282;
                        obj = obj98;
                        entry3 = entry70;
                        list3 = list92;
                        getActivitiesUseCase$buildEntries$12 = getActivitiesUseCase$buildEntries$1;
                        obj2 = coroutine_suspended;
                        it2 = it60;
                        obj3 = obj86;
                        booleanRef = booleanRef13;
                        entry4 = entry69;
                        entry5 = entry67;
                        it3 = it59;
                        booleanRef2 = booleanRef12;
                        list2.add(new Entry.EntriesGroup.AdvisoryFee((CharSequence) obj3, getActivitiesUseCase.convert(entry.getValue())));
                        obj6 = obj2;
                        list6 = list3;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$12;
                        i11 = i2;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set3;
                        i10 = i4;
                        i12 = i3;
                        i13 = i5;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 2:
                        int i285 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i286 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i287 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i288 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i289 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i6 = getActivitiesUseCase$buildEntries$1.I$0;
                        list4 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry6 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it62 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map10 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry71 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry72 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it63 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map11 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef14 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry73 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry74 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it64 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj99 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef15 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r12 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set105 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set5 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list93 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map10;
                        set4 = set105;
                        entry2 = entry72;
                        arrayList = r12;
                        map2 = map11;
                        it = it64;
                        i7 = i288;
                        i8 = i289;
                        i9 = i287;
                        obj = obj99;
                        entry3 = entry74;
                        list5 = list93;
                        getActivitiesUseCase$buildEntries$13 = getActivitiesUseCase$buildEntries$1;
                        obj4 = coroutine_suspended;
                        it2 = it63;
                        obj5 = obj86;
                        booleanRef = booleanRef15;
                        entry4 = entry73;
                        entry5 = entry71;
                        it3 = it62;
                        booleanRef2 = booleanRef14;
                        obj6 = obj4;
                        list4.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj5, Category.BeStockExchangeTax012, getActivitiesUseCase.convert(entry6.getValue())));
                        list6 = list5;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$13;
                        i11 = i6;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set5;
                        i10 = i8;
                        i12 = i7;
                        i13 = i9;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 3:
                        int i290 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i291 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i292 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i293 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i294 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        int i295 = getActivitiesUseCase$buildEntries$1.I$0;
                        List list94 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        Map.Entry entry75 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it65 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map12 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry76 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry77 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it66 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map13 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef16 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry78 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry79 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it67 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj100 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef17 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r13 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set106 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        Set<String> set107 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list95 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        GetActivitiesUseCase$buildEntries$1 getActivitiesUseCase$buildEntries$191 = getActivitiesUseCase$buildEntries$1;
                        map = map12;
                        set4 = set106;
                        it = it67;
                        obj = obj100;
                        entry3 = entry79;
                        entry2 = entry77;
                        arrayList = r13;
                        entry5 = entry76;
                        booleanRef = booleanRef17;
                        entry4 = entry78;
                        list94.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj86, Category.BeStockExchangeTax035, getActivitiesUseCase.convert((List<Activities.Entry>) entry75.getValue())));
                        list6 = list95;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$191;
                        i10 = i294;
                        i11 = i295;
                        booleanRef3 = booleanRef16;
                        it4 = it65;
                        it5 = it66;
                        set6 = set107;
                        map2 = map13;
                        obj6 = coroutine_suspended;
                        i12 = i293;
                        i13 = i292;
                        Unit unit22222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 4:
                        int i296 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i297 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i298 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i299 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i300 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i14 = getActivitiesUseCase$buildEntries$1.I$0;
                        list7 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry7 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it68 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map14 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry80 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry81 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it69 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map15 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef18 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry82 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry83 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it70 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj101 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef19 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r14 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set108 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set7 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list96 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map14;
                        set4 = set108;
                        entry2 = entry81;
                        arrayList = r14;
                        map2 = map15;
                        it = it70;
                        i15 = i299;
                        i16 = i300;
                        i17 = i298;
                        obj = obj101;
                        entry3 = entry83;
                        list8 = list96;
                        getActivitiesUseCase$buildEntries$15 = getActivitiesUseCase$buildEntries$1;
                        obj7 = coroutine_suspended;
                        it2 = it69;
                        obj8 = obj86;
                        booleanRef = booleanRef19;
                        entry4 = entry82;
                        entry5 = entry80;
                        it3 = it68;
                        booleanRef2 = booleanRef18;
                        obj6 = obj7;
                        list7.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj8, Category.BeStockExchangeTax132, getActivitiesUseCase.convert(entry7.getValue())));
                        list6 = list8;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$15;
                        i11 = i14;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set7;
                        i10 = i16;
                        i12 = i15;
                        i13 = i17;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 5:
                        int i301 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i302 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i303 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i304 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i305 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i18 = getActivitiesUseCase$buildEntries$1.I$0;
                        list9 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry8 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it71 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map16 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry84 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry85 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it72 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map17 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef20 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry86 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry87 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it73 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj102 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef21 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r15 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set109 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set8 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list97 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map16;
                        set4 = set109;
                        entry2 = entry85;
                        arrayList = r15;
                        map2 = map17;
                        it = it73;
                        i19 = i304;
                        i20 = i305;
                        i21 = i303;
                        obj = obj102;
                        entry3 = entry87;
                        list10 = list97;
                        getActivitiesUseCase$buildEntries$16 = getActivitiesUseCase$buildEntries$1;
                        obj9 = coroutine_suspended;
                        it2 = it72;
                        obj10 = obj86;
                        booleanRef = booleanRef21;
                        entry4 = entry86;
                        entry5 = entry84;
                        it3 = it71;
                        booleanRef2 = booleanRef20;
                        list9.add(new Entry.EntriesGroup.BondAccruedInterest((CharSequence) obj10, getActivitiesUseCase.convert(entry8.getValue())));
                        obj6 = obj9;
                        list6 = list10;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$16;
                        i11 = i18;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set8;
                        i10 = i20;
                        i12 = i19;
                        i13 = i21;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 6:
                        int i306 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i307 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i308 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i309 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i310 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i22 = getActivitiesUseCase$buildEntries$1.I$0;
                        list11 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry9 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it74 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map18 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry88 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry89 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it75 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map19 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef22 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry90 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry91 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it76 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj103 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef23 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r16 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set110 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set9 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list98 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map18;
                        set4 = set110;
                        entry2 = entry89;
                        arrayList = r16;
                        map2 = map19;
                        it = it76;
                        i23 = i309;
                        i24 = i310;
                        i25 = i308;
                        obj = obj103;
                        entry3 = entry91;
                        list12 = list98;
                        getActivitiesUseCase$buildEntries$17 = getActivitiesUseCase$buildEntries$1;
                        obj11 = coroutine_suspended;
                        it2 = it75;
                        obj12 = obj86;
                        booleanRef = booleanRef23;
                        entry4 = entry90;
                        entry5 = entry88;
                        it3 = it74;
                        booleanRef2 = booleanRef22;
                        list11.add(new Entry.EntriesGroup.BondCoupon((CharSequence) obj12, getActivitiesUseCase.convert(entry9.getValue())));
                        obj6 = obj11;
                        list6 = list12;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$17;
                        i11 = i22;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set9;
                        i10 = i24;
                        i12 = i23;
                        i13 = i25;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 7:
                        int i311 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i312 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i313 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i314 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i315 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i26 = getActivitiesUseCase$buildEntries$1.I$0;
                        list13 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry10 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it77 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map20 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry92 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry93 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it78 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map21 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef24 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry94 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry95 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it79 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj104 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef25 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r17 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set111 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set10 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list99 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map20;
                        set4 = set111;
                        entry2 = entry93;
                        arrayList = r17;
                        map2 = map21;
                        it = it79;
                        i27 = i314;
                        i28 = i315;
                        i29 = i313;
                        obj = obj104;
                        entry3 = entry95;
                        list14 = list99;
                        getActivitiesUseCase$buildEntries$18 = getActivitiesUseCase$buildEntries$1;
                        obj13 = coroutine_suspended;
                        it2 = it78;
                        obj14 = obj86;
                        booleanRef = booleanRef25;
                        entry4 = entry94;
                        entry5 = entry92;
                        it3 = it77;
                        booleanRef2 = booleanRef24;
                        list13.add(new Entry.EntriesGroup.BonusPayment((CharSequence) obj14, getActivitiesUseCase.convert(entry10.getValue())));
                        obj6 = obj13;
                        list6 = list14;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$18;
                        i11 = i26;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set10;
                        i10 = i28;
                        i12 = i27;
                        i13 = i29;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 8:
                        int i316 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i317 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i318 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i319 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i320 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i30 = getActivitiesUseCase$buildEntries$1.I$0;
                        list15 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry11 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it80 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map22 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry96 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry97 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it81 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map23 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef26 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry98 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry99 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it82 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj105 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef27 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r18 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set112 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set11 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list100 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map22;
                        set4 = set112;
                        entry2 = entry97;
                        arrayList = r18;
                        map2 = map23;
                        it = it82;
                        i31 = i319;
                        i32 = i320;
                        i33 = i318;
                        obj = obj105;
                        entry3 = entry99;
                        list16 = list100;
                        getActivitiesUseCase$buildEntries$19 = getActivitiesUseCase$buildEntries$1;
                        obj15 = coroutine_suspended;
                        it2 = it81;
                        obj16 = obj86;
                        booleanRef = booleanRef27;
                        entry4 = entry98;
                        entry5 = entry96;
                        it3 = it80;
                        booleanRef2 = booleanRef26;
                        obj6 = obj15;
                        list15.add(new Entry.EntriesGroup.Tax.CapitalGainsTax((CharSequence) obj16, Category.CapitalGainTax, getActivitiesUseCase.convert(entry11.getValue())));
                        list6 = list16;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$19;
                        i11 = i30;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set11;
                        i10 = i32;
                        i12 = i31;
                        i13 = i33;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 9:
                        int i321 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i322 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i323 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i324 = getActivitiesUseCase$buildEntries$1.I$3;
                        i34 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i35 = getActivitiesUseCase$buildEntries$1.I$0;
                        list17 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        Map.Entry<String, ? extends List<Activities.Entry>> entry100 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it83 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map24 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry101 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry102 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it84 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map25 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef28 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry103 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry104 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it85 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj106 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef29 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r19 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set113 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set12 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list101 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        obj17 = coroutine_suspended;
                        entry12 = entry100;
                        map = map24;
                        set4 = set113;
                        i36 = i324;
                        map3 = map25;
                        i37 = i323;
                        it = it85;
                        obj = obj106;
                        entry3 = entry104;
                        getActivitiesUseCase$buildEntries$110 = getActivitiesUseCase$buildEntries$1;
                        entry2 = entry102;
                        arrayList = r19;
                        list18 = list101;
                        it6 = it84;
                        obj18 = obj86;
                        booleanRef = booleanRef29;
                        entry4 = entry103;
                        entry5 = entry101;
                        it3 = it83;
                        booleanRef2 = booleanRef28;
                        List<Activities.Entry> list902 = list18;
                        list17.add(new Entry.EntriesGroup.Tax.CapitalGainsTax((CharSequence) obj18, Category.CapitalGainTaxRefund, getActivitiesUseCase.convert(entry12.getValue())));
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$110;
                        i10 = i34;
                        i11 = i35;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        it5 = it6;
                        set6 = set12;
                        map2 = map3;
                        i12 = i36;
                        i13 = i37;
                        obj6 = obj17;
                        list6 = list902;
                        Unit unit22222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 10:
                        obj19 = obj86;
                        int i325 = getActivitiesUseCase$buildEntries$1.I$8;
                        int i326 = getActivitiesUseCase$buildEntries$1.I$7;
                        int i327 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i328 = getActivitiesUseCase$buildEntries$1.I$5;
                        i38 = getActivitiesUseCase$buildEntries$1.I$4;
                        i39 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i329 = getActivitiesUseCase$buildEntries$1.I$2;
                        int i330 = getActivitiesUseCase$buildEntries$1.I$1;
                        int i331 = getActivitiesUseCase$buildEntries$1.I$0;
                        list19 = (List) getActivitiesUseCase$buildEntries$1.L$23;
                        Activities.Entry entry105 = (Activities.Entry) getActivitiesUseCase$buildEntries$1.L$22;
                        Object obj107 = getActivitiesUseCase$buildEntries$1.L$21;
                        it7 = (Iterator) getActivitiesUseCase$buildEntries$1.L$20;
                        Iterable iterable4 = (Iterable) getActivitiesUseCase$buildEntries$1.L$19;
                        Activities.Entry entry106 = (Activities.Entry) getActivitiesUseCase$buildEntries$1.L$18;
                        Map.Entry<String, ? extends List<Activities.Entry>> entry107 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        entry13 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$16;
                        Iterator it86 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map26 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        entry14 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry108 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it87 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map27 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef30 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        entry15 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry109 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        it8 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        obj20 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef31 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        arrayList2 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set114 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        Set<String> set115 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list102 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj19);
                        i40 = i329;
                        entry16 = entry106;
                        i41 = i326;
                        it9 = it87;
                        map2 = map27;
                        booleanRef4 = booleanRef31;
                        it10 = it86;
                        i42 = i327;
                        map = map26;
                        entry2 = entry108;
                        entry17 = entry109;
                        set13 = set115;
                        iterable = iterable4;
                        entry18 = entry105;
                        set14 = set114;
                        i43 = i330;
                        i44 = i328;
                        getActivitiesUseCase$buildEntries$111 = getActivitiesUseCase$buildEntries$1;
                        obj21 = coroutine_suspended;
                        i45 = i331;
                        booleanRef2 = booleanRef30;
                        entry19 = entry107;
                        list20 = list102;
                        Map.Entry<String, ? extends List<Activities.Entry>> entry632 = entry13;
                        list19.add(new Entry.EntriesGroup.CorporateActionCashFlow((CharSequence) obj19, getActivitiesUseCase.convert(entry18)));
                        entry13 = entry632;
                        getActivitiesUseCase$buildEntries$143 = getActivitiesUseCase$buildEntries$111;
                        i170 = i38;
                        set4 = set14;
                        it11 = it7;
                        it3 = it10;
                        booleanRef = booleanRef4;
                        entry5 = entry14;
                        entry3 = entry17;
                        entry4 = entry15;
                        it = it8;
                        obj = obj20;
                        i171 = i42;
                        arrayList = arrayList2;
                        i = i43;
                        iterable2 = iterable;
                        obj84 = obj21;
                        i172 = i39;
                        set48 = set13;
                        entry51 = entry16;
                        int i20922 = i40;
                        if (it11.hasNext()) {
                        }
                        break;
                    case 11:
                        int i332 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i333 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i334 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i335 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i336 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i46 = getActivitiesUseCase$buildEntries$1.I$0;
                        list21 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry20 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it88 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map28 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry110 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry111 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it89 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map29 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef32 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry112 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry113 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it90 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj108 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef33 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r110 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set116 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set15 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list103 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map28;
                        set4 = set116;
                        entry2 = entry111;
                        arrayList = r110;
                        map2 = map29;
                        it = it90;
                        i47 = i335;
                        i48 = i336;
                        i49 = i334;
                        obj = obj108;
                        entry3 = entry113;
                        list22 = list103;
                        getActivitiesUseCase$buildEntries$112 = getActivitiesUseCase$buildEntries$1;
                        obj22 = coroutine_suspended;
                        it2 = it89;
                        obj23 = obj86;
                        booleanRef = booleanRef33;
                        entry4 = entry112;
                        entry5 = entry110;
                        it3 = it88;
                        booleanRef2 = booleanRef32;
                        list21.add(new Entry.EntriesGroup.CurrencyConversionFee((CharSequence) obj23, getActivitiesUseCase.convert(entry20.getValue())));
                        obj6 = obj22;
                        list6 = list22;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$112;
                        i11 = i46;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set15;
                        i10 = i48;
                        i12 = i47;
                        i13 = i49;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 12:
                        int i337 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i338 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i339 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i340 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i341 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i50 = getActivitiesUseCase$buildEntries$1.I$0;
                        list23 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry21 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it91 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map30 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry114 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry115 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it92 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map31 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef34 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry116 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry117 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it93 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj109 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef35 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r111 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set117 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set16 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list104 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map30;
                        set4 = set117;
                        entry2 = entry115;
                        arrayList = r111;
                        map2 = map31;
                        it = it93;
                        i51 = i340;
                        i52 = i341;
                        i53 = i339;
                        obj = obj109;
                        entry3 = entry117;
                        list24 = list104;
                        getActivitiesUseCase$buildEntries$113 = getActivitiesUseCase$buildEntries$1;
                        obj24 = coroutine_suspended;
                        it2 = it92;
                        obj25 = obj86;
                        booleanRef = booleanRef35;
                        entry4 = entry116;
                        entry5 = entry114;
                        it3 = it91;
                        booleanRef2 = booleanRef34;
                        list23.add(new Entry.EntriesGroup.CustodyFee((CharSequence) obj25, getActivitiesUseCase.convert(entry21.getValue())));
                        obj6 = obj24;
                        list6 = list24;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$113;
                        i11 = i50;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set16;
                        i10 = i52;
                        i12 = i51;
                        i13 = i53;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 13:
                        int i342 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i343 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i344 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i345 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i346 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i54 = getActivitiesUseCase$buildEntries$1.I$0;
                        list25 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry22 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it94 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map32 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry118 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry119 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it95 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map33 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef36 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry120 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry121 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it96 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj110 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef37 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r112 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set118 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set17 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list105 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map32;
                        set4 = set118;
                        entry2 = entry119;
                        arrayList = r112;
                        map2 = map33;
                        it = it96;
                        i55 = i345;
                        i56 = i346;
                        i57 = i344;
                        obj = obj110;
                        entry3 = entry121;
                        list26 = list105;
                        getActivitiesUseCase$buildEntries$114 = getActivitiesUseCase$buildEntries$1;
                        obj26 = coroutine_suspended;
                        it2 = it95;
                        obj27 = obj86;
                        booleanRef = booleanRef37;
                        entry4 = entry120;
                        entry5 = entry118;
                        it3 = it94;
                        booleanRef2 = booleanRef36;
                        list25.add(new Entry.EntriesGroup.Deposit((CharSequence) obj27, getActivitiesUseCase.convert(entry22.getValue())));
                        obj6 = obj26;
                        list6 = list26;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$114;
                        i11 = i54;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set17;
                        i10 = i56;
                        i12 = i55;
                        i13 = i57;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 14:
                        int i347 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i348 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i349 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i350 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i351 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i58 = getActivitiesUseCase$buildEntries$1.I$0;
                        list27 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry23 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it97 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map34 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry122 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry123 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it98 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map35 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef38 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry124 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry125 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it99 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj111 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef39 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r113 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set119 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set18 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list106 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map34;
                        set4 = set119;
                        entry2 = entry123;
                        arrayList = r113;
                        map2 = map35;
                        it = it99;
                        i59 = i350;
                        i60 = i351;
                        i61 = i349;
                        obj = obj111;
                        entry3 = entry125;
                        list28 = list106;
                        getActivitiesUseCase$buildEntries$115 = getActivitiesUseCase$buildEntries$1;
                        obj28 = coroutine_suspended;
                        it2 = it98;
                        obj29 = obj86;
                        booleanRef = booleanRef39;
                        entry4 = entry124;
                        entry5 = entry122;
                        it3 = it97;
                        booleanRef2 = booleanRef38;
                        list27.add(new Entry.EntriesGroup.Disinvestment((CharSequence) obj29, getActivitiesUseCase.convert(entry23.getValue())));
                        obj6 = obj28;
                        list6 = list28;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$115;
                        i11 = i58;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set18;
                        i10 = i60;
                        i12 = i59;
                        i13 = i61;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 15:
                        int i352 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i353 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i354 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i355 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i356 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i62 = getActivitiesUseCase$buildEntries$1.I$0;
                        list29 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry24 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it100 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map36 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry126 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry127 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it101 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map37 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef40 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry128 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry129 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it102 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj112 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef41 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r114 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set120 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set19 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list107 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map36;
                        set4 = set120;
                        entry2 = entry127;
                        arrayList = r114;
                        map2 = map37;
                        it = it102;
                        i63 = i355;
                        i64 = i356;
                        i65 = i354;
                        obj = obj112;
                        entry3 = entry129;
                        list30 = list107;
                        getActivitiesUseCase$buildEntries$116 = getActivitiesUseCase$buildEntries$1;
                        obj30 = coroutine_suspended;
                        it2 = it101;
                        obj31 = obj86;
                        booleanRef = booleanRef41;
                        entry4 = entry128;
                        entry5 = entry126;
                        it3 = it100;
                        booleanRef2 = booleanRef40;
                        list29.add(new Entry.EntriesGroup.Dividend((CharSequence) obj31, getActivitiesUseCase.convert(entry24.getValue())));
                        obj6 = obj30;
                        list6 = list30;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$116;
                        i11 = i62;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set19;
                        i10 = i64;
                        i12 = i63;
                        i13 = i65;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 16:
                        int i357 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i358 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i359 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i360 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i361 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i66 = getActivitiesUseCase$buildEntries$1.I$0;
                        list31 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry25 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it103 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map38 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry130 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry131 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it104 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map39 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef42 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry132 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry133 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it105 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj113 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef43 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r115 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set121 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set20 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list108 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map38;
                        set4 = set121;
                        entry2 = entry131;
                        arrayList = r115;
                        map2 = map39;
                        it = it105;
                        i67 = i360;
                        i68 = i361;
                        i69 = i359;
                        obj = obj113;
                        entry3 = entry133;
                        list32 = list108;
                        getActivitiesUseCase$buildEntries$117 = getActivitiesUseCase$buildEntries$1;
                        obj32 = coroutine_suspended;
                        it2 = it104;
                        obj33 = obj86;
                        booleanRef = booleanRef43;
                        entry4 = entry132;
                        entry5 = entry130;
                        it3 = it103;
                        booleanRef2 = booleanRef42;
                        obj6 = obj32;
                        list31.add(new Entry.EntriesGroup.Tax.DividendTax((CharSequence) obj33, Category.DividendsTax, getActivitiesUseCase.convert(entry25.getValue())));
                        list6 = list32;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$117;
                        i11 = i66;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set20;
                        i10 = i68;
                        i12 = i67;
                        i13 = i69;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 17:
                        int i362 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i363 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i364 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i365 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i366 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i70 = getActivitiesUseCase$buildEntries$1.I$0;
                        list33 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry26 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it106 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map40 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry134 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry135 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it107 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map41 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef44 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry136 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry137 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it108 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj114 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef45 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r116 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set122 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set21 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list109 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map40;
                        set4 = set122;
                        entry2 = entry135;
                        arrayList = r116;
                        map2 = map41;
                        it = it108;
                        i71 = i365;
                        i72 = i366;
                        i73 = i364;
                        obj = obj114;
                        entry3 = entry137;
                        list34 = list109;
                        getActivitiesUseCase$buildEntries$118 = getActivitiesUseCase$buildEntries$1;
                        obj34 = coroutine_suspended;
                        it2 = it107;
                        obj35 = obj86;
                        booleanRef = booleanRef45;
                        entry4 = entry136;
                        entry5 = entry134;
                        it3 = it106;
                        booleanRef2 = booleanRef44;
                        obj6 = obj34;
                        list33.add(new Entry.EntriesGroup.Tax.DividendTax((CharSequence) obj35, Category.DividendsTaxRefund, getActivitiesUseCase.convert(entry26.getValue())));
                        list6 = list34;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$118;
                        i11 = i70;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set21;
                        i10 = i72;
                        i12 = i71;
                        i13 = i73;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 18:
                        int i367 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i368 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i369 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i370 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i371 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i74 = getActivitiesUseCase$buildEntries$1.I$0;
                        list35 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry27 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it109 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map42 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry138 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry139 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it110 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map43 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef46 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry140 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry141 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it111 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj115 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef47 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r117 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set123 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set22 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list110 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map42;
                        set4 = set123;
                        entry2 = entry139;
                        arrayList = r117;
                        map2 = map43;
                        it = it111;
                        i75 = i370;
                        i76 = i371;
                        i77 = i369;
                        obj = obj115;
                        entry3 = entry141;
                        list36 = list110;
                        getActivitiesUseCase$buildEntries$119 = getActivitiesUseCase$buildEntries$1;
                        obj36 = coroutine_suspended;
                        it2 = it110;
                        obj37 = obj86;
                        booleanRef = booleanRef47;
                        entry4 = entry140;
                        entry5 = entry138;
                        it3 = it109;
                        booleanRef2 = booleanRef46;
                        obj6 = obj36;
                        list35.add(new Entry.EntriesGroup.Fee((CharSequence) obj37, Category.Fee, getActivitiesUseCase.convert(entry27.getValue())));
                        booleanRef2.element = true;
                        list6 = list36;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$119;
                        i11 = i74;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set22;
                        i10 = i76;
                        i12 = i75;
                        i13 = i77;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 19:
                        int i372 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i373 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i374 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i375 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i376 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i78 = getActivitiesUseCase$buildEntries$1.I$0;
                        list37 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry28 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it112 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map44 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry142 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry143 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it113 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map45 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef48 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry144 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry145 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it114 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj116 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef49 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r118 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set124 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set23 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list111 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map44;
                        set4 = set124;
                        entry2 = entry143;
                        arrayList = r118;
                        map2 = map45;
                        it = it114;
                        i79 = i375;
                        i80 = i376;
                        i81 = i374;
                        obj = obj116;
                        entry3 = entry145;
                        list38 = list111;
                        getActivitiesUseCase$buildEntries$120 = getActivitiesUseCase$buildEntries$1;
                        obj38 = coroutine_suspended;
                        it2 = it113;
                        obj39 = obj86;
                        booleanRef = booleanRef49;
                        entry4 = entry144;
                        entry5 = entry142;
                        it3 = it112;
                        booleanRef2 = booleanRef48;
                        obj6 = obj38;
                        list37.add(new Entry.EntriesGroup.Fee((CharSequence) obj39, Category.FeeRefund, getActivitiesUseCase.convert(entry28.getValue())));
                        list6 = list38;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$120;
                        i11 = i78;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set23;
                        i10 = i80;
                        i12 = i79;
                        i13 = i81;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 20:
                        int i377 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i378 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i379 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i380 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i381 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i82 = getActivitiesUseCase$buildEntries$1.I$0;
                        list39 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry29 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it115 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map46 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry146 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry147 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it116 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map47 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef50 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry148 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry149 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it117 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj117 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef51 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r119 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set125 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set24 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list112 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map46;
                        set4 = set125;
                        entry2 = entry147;
                        arrayList = r119;
                        map2 = map47;
                        it = it117;
                        i83 = i380;
                        i84 = i381;
                        i85 = i379;
                        obj = obj117;
                        entry3 = entry149;
                        list40 = list112;
                        getActivitiesUseCase$buildEntries$121 = getActivitiesUseCase$buildEntries$1;
                        obj40 = coroutine_suspended;
                        it2 = it116;
                        obj41 = obj86;
                        booleanRef = booleanRef51;
                        entry4 = entry148;
                        entry5 = entry146;
                        it3 = it115;
                        booleanRef2 = booleanRef50;
                        obj6 = obj40;
                        list39.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj41, Category.ItFinancialTransactionTax, getActivitiesUseCase.convert(entry29.getValue())));
                        list6 = list40;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$121;
                        i11 = i82;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set24;
                        i10 = i84;
                        i12 = i83;
                        i13 = i85;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 21:
                        int i382 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i383 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i384 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i385 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i386 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i86 = getActivitiesUseCase$buildEntries$1.I$0;
                        list41 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry30 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it118 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map48 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry150 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry151 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it119 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map49 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef52 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry152 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry153 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it120 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj118 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef53 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r120 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set126 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set25 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list113 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map48;
                        set4 = set126;
                        entry2 = entry151;
                        arrayList = r120;
                        map2 = map49;
                        it = it120;
                        i87 = i385;
                        i88 = i386;
                        i89 = i384;
                        obj = obj118;
                        entry3 = entry153;
                        list42 = list113;
                        getActivitiesUseCase$buildEntries$122 = getActivitiesUseCase$buildEntries$1;
                        obj42 = coroutine_suspended;
                        it2 = it119;
                        obj43 = obj86;
                        booleanRef = booleanRef53;
                        entry4 = entry152;
                        entry5 = entry150;
                        it3 = it118;
                        booleanRef2 = booleanRef52;
                        obj6 = obj42;
                        list41.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj43, Category.EsFinancialTransactionTax, getActivitiesUseCase.convert(entry30.getValue())));
                        list6 = list42;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$122;
                        i11 = i86;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set25;
                        i10 = i88;
                        i12 = i87;
                        i13 = i89;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 22:
                        int i387 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i388 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i389 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i390 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i391 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i90 = getActivitiesUseCase$buildEntries$1.I$0;
                        list43 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry31 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it121 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map50 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry154 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry155 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it122 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map51 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef54 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry156 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry157 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it123 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj119 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef55 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r121 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set127 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set26 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list114 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map50;
                        set4 = set127;
                        entry2 = entry155;
                        arrayList = r121;
                        map2 = map51;
                        it = it123;
                        i91 = i390;
                        i92 = i391;
                        i93 = i389;
                        obj = obj119;
                        entry3 = entry157;
                        list44 = list114;
                        getActivitiesUseCase$buildEntries$123 = getActivitiesUseCase$buildEntries$1;
                        obj44 = coroutine_suspended;
                        it2 = it122;
                        obj45 = obj86;
                        booleanRef = booleanRef55;
                        entry4 = entry156;
                        entry5 = entry154;
                        it3 = it121;
                        booleanRef2 = booleanRef54;
                        obj6 = obj44;
                        list43.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj45, Category.FrFinancialTransactionTax, getActivitiesUseCase.convert(entry31.getValue())));
                        list6 = list44;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$123;
                        i11 = i90;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set26;
                        i10 = i92;
                        i12 = i91;
                        i13 = i93;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 23:
                        int i392 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i393 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i394 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i395 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i396 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i94 = getActivitiesUseCase$buildEntries$1.I$0;
                        list45 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry32 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it124 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map52 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry158 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry159 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it125 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map53 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef56 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry160 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry161 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it126 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj120 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef57 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r122 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set128 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set27 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list115 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map52;
                        set4 = set128;
                        entry2 = entry159;
                        arrayList = r122;
                        map2 = map53;
                        it = it126;
                        i95 = i395;
                        i96 = i396;
                        i97 = i394;
                        obj = obj120;
                        entry3 = entry161;
                        list46 = list115;
                        getActivitiesUseCase$buildEntries$124 = getActivitiesUseCase$buildEntries$1;
                        obj46 = coroutine_suspended;
                        it2 = it125;
                        obj47 = obj86;
                        booleanRef = booleanRef57;
                        entry4 = entry160;
                        entry5 = entry158;
                        it3 = it124;
                        booleanRef2 = booleanRef56;
                        list45.add(new Entry.EntriesGroup.Investment((CharSequence) obj47, getActivitiesUseCase.convert(entry32.getValue())));
                        obj6 = obj46;
                        list6 = list46;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$124;
                        i11 = i94;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set27;
                        i10 = i96;
                        i12 = i95;
                        i13 = i97;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 24:
                        int i397 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i398 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i399 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i400 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i401 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i98 = getActivitiesUseCase$buildEntries$1.I$0;
                        list47 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry33 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it127 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map54 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry162 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry163 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it128 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map55 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef58 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry164 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry165 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it129 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj121 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef59 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r123 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set129 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set28 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list116 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map54;
                        set4 = set129;
                        entry2 = entry163;
                        arrayList = r123;
                        map2 = map55;
                        it = it129;
                        i99 = i400;
                        i100 = i401;
                        i101 = i399;
                        obj = obj121;
                        entry3 = entry165;
                        list48 = list116;
                        getActivitiesUseCase$buildEntries$125 = getActivitiesUseCase$buildEntries$1;
                        obj48 = coroutine_suspended;
                        it2 = it128;
                        obj49 = obj86;
                        booleanRef = booleanRef59;
                        entry4 = entry164;
                        entry5 = entry162;
                        it3 = it127;
                        booleanRef2 = booleanRef58;
                        obj6 = obj48;
                        list47.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj49, Category.MyStampDuty, getActivitiesUseCase.convert(entry33.getValue())));
                        list6 = list48;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$125;
                        i11 = i98;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set28;
                        i10 = i100;
                        i12 = i99;
                        i13 = i101;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 25:
                        int i402 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i403 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i404 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i405 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i406 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i102 = getActivitiesUseCase$buildEntries$1.I$0;
                        list49 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry34 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it130 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map56 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry166 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry167 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it131 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map57 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef60 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry168 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry169 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it132 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj122 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef61 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r124 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set130 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set29 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list117 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map56;
                        set4 = set130;
                        entry2 = entry167;
                        arrayList = r124;
                        map2 = map57;
                        it = it132;
                        i103 = i405;
                        i104 = i406;
                        i105 = i404;
                        obj = obj122;
                        entry3 = entry169;
                        list50 = list117;
                        getActivitiesUseCase$buildEntries$126 = getActivitiesUseCase$buildEntries$1;
                        obj50 = coroutine_suspended;
                        it2 = it131;
                        obj51 = obj86;
                        booleanRef = booleanRef61;
                        entry4 = entry168;
                        entry5 = entry166;
                        it3 = it130;
                        booleanRef2 = booleanRef60;
                        obj6 = obj50;
                        list49.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj51, Category.IEStampDuty, getActivitiesUseCase.convert(entry34.getValue())));
                        list6 = list50;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$126;
                        i11 = i102;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set29;
                        i10 = i104;
                        i12 = i103;
                        i13 = i105;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 26:
                        int i407 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i408 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i409 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i410 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i411 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i106 = getActivitiesUseCase$buildEntries$1.I$0;
                        list51 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry35 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it133 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map58 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry170 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry171 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it134 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map59 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef62 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry172 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry173 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it135 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj123 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef63 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r125 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set131 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set30 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list118 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map58;
                        set4 = set131;
                        entry2 = entry171;
                        arrayList = r125;
                        map2 = map59;
                        it = it135;
                        i107 = i410;
                        i108 = i411;
                        i109 = i409;
                        obj = obj123;
                        entry3 = entry173;
                        list52 = list118;
                        getActivitiesUseCase$buildEntries$127 = getActivitiesUseCase$buildEntries$1;
                        obj52 = coroutine_suspended;
                        it2 = it134;
                        obj53 = obj86;
                        booleanRef = booleanRef63;
                        entry4 = entry172;
                        entry5 = entry170;
                        it3 = it133;
                        booleanRef2 = booleanRef62;
                        obj6 = obj52;
                        list51.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj53, Category.IEIrishPTML, getActivitiesUseCase.convert(entry35.getValue())));
                        list6 = list52;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$127;
                        i11 = i106;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set30;
                        i10 = i108;
                        i12 = i107;
                        i13 = i109;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 27:
                        int i412 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i413 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i414 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i415 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i416 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i110 = getActivitiesUseCase$buildEntries$1.I$0;
                        list53 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry36 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it136 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map60 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry174 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry175 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it137 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map61 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef64 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry176 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry177 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it138 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj124 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef65 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r126 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set132 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set31 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list119 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map60;
                        set4 = set132;
                        entry2 = entry175;
                        arrayList = r126;
                        map2 = map61;
                        it = it138;
                        i111 = i415;
                        i112 = i416;
                        i113 = i414;
                        obj = obj124;
                        entry3 = entry177;
                        list54 = list119;
                        getActivitiesUseCase$buildEntries$128 = getActivitiesUseCase$buildEntries$1;
                        obj54 = coroutine_suspended;
                        it2 = it137;
                        obj55 = obj86;
                        booleanRef = booleanRef65;
                        entry4 = entry176;
                        entry5 = entry174;
                        it3 = it136;
                        booleanRef2 = booleanRef64;
                        obj6 = obj54;
                        list53.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj55, Category.HKStampDuty, getActivitiesUseCase.convert(entry36.getValue())));
                        list6 = list54;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$128;
                        i11 = i110;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set31;
                        i10 = i112;
                        i12 = i111;
                        i13 = i113;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 28:
                        int i417 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i418 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i419 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i420 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i421 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i114 = getActivitiesUseCase$buildEntries$1.I$0;
                        list55 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry37 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it139 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map62 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry178 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry179 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it140 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map63 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef66 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry180 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry181 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it141 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj125 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef67 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r127 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set133 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set32 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list120 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map62;
                        set4 = set133;
                        entry2 = entry179;
                        arrayList = r127;
                        map2 = map63;
                        it = it141;
                        i115 = i420;
                        i116 = i421;
                        i117 = i419;
                        obj = obj125;
                        entry3 = entry181;
                        list56 = list120;
                        getActivitiesUseCase$buildEntries$129 = getActivitiesUseCase$buildEntries$1;
                        obj56 = coroutine_suspended;
                        it2 = it140;
                        obj57 = obj86;
                        booleanRef = booleanRef67;
                        entry4 = entry180;
                        entry5 = entry178;
                        it3 = it139;
                        booleanRef2 = booleanRef66;
                        obj6 = obj56;
                        list55.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj57, Category.GBStampDuty, getActivitiesUseCase.convert(entry37.getValue())));
                        list6 = list56;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$129;
                        i11 = i114;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set32;
                        i10 = i116;
                        i12 = i115;
                        i13 = i117;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 29:
                        int i422 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i423 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i424 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i425 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i426 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i118 = getActivitiesUseCase$buildEntries$1.I$0;
                        list57 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry38 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it142 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map64 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry182 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry183 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it143 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map65 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef68 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry184 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry185 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it144 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj126 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef69 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r128 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set134 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set33 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list121 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map64;
                        set4 = set134;
                        entry2 = entry183;
                        arrayList = r128;
                        map2 = map65;
                        it = it144;
                        i119 = i425;
                        i120 = i426;
                        i121 = i424;
                        obj = obj126;
                        entry3 = entry185;
                        list58 = list121;
                        getActivitiesUseCase$buildEntries$130 = getActivitiesUseCase$buildEntries$1;
                        obj58 = coroutine_suspended;
                        it2 = it143;
                        obj59 = obj86;
                        booleanRef = booleanRef69;
                        entry4 = entry184;
                        entry5 = entry182;
                        it3 = it142;
                        booleanRef2 = booleanRef68;
                        obj6 = obj58;
                        list57.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj59, Category.GBPTMLevy, getActivitiesUseCase.convert(entry38.getValue())));
                        list6 = list58;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$130;
                        i11 = i118;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set33;
                        i10 = i120;
                        i12 = i119;
                        i13 = i121;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 30:
                        int i427 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i428 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i429 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i430 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i431 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i122 = getActivitiesUseCase$buildEntries$1.I$0;
                        list59 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry39 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it145 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map66 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry186 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry187 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it146 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map67 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef70 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry188 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry189 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it147 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj127 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef71 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r129 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set135 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set34 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list122 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map66;
                        set4 = set135;
                        entry2 = entry187;
                        arrayList = r129;
                        map2 = map67;
                        it = it147;
                        i123 = i430;
                        i124 = i431;
                        i125 = i429;
                        obj = obj127;
                        entry3 = entry189;
                        list60 = list122;
                        getActivitiesUseCase$buildEntries$131 = getActivitiesUseCase$buildEntries$1;
                        obj60 = coroutine_suspended;
                        it2 = it146;
                        obj61 = obj86;
                        booleanRef = booleanRef71;
                        entry4 = entry188;
                        entry5 = entry186;
                        it3 = it145;
                        booleanRef2 = booleanRef70;
                        obj6 = obj60;
                        list59.add(new Entry.EntriesGroup.DefaultFee((CharSequence) obj61, Category.GlobalCustodyFee, getActivitiesUseCase.convert(entry39.getValue())));
                        list6 = list60;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$131;
                        i11 = i122;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set34;
                        i10 = i124;
                        i12 = i123;
                        i13 = i125;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 31:
                        int i432 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i433 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i434 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i435 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i436 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i126 = getActivitiesUseCase$buildEntries$1.I$0;
                        list61 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry40 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it148 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map68 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry190 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry191 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it149 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map69 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef72 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry192 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry193 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it150 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj128 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef73 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r130 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set136 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set35 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list123 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map68;
                        set4 = set136;
                        entry2 = entry191;
                        arrayList = r130;
                        map2 = map69;
                        it = it150;
                        i127 = i435;
                        i128 = i436;
                        i129 = i434;
                        obj = obj128;
                        entry3 = entry193;
                        list62 = list123;
                        getActivitiesUseCase$buildEntries$132 = getActivitiesUseCase$buildEntries$1;
                        obj62 = coroutine_suspended;
                        it2 = it149;
                        obj63 = obj86;
                        booleanRef = booleanRef73;
                        entry4 = entry192;
                        entry5 = entry190;
                        it3 = it148;
                        booleanRef2 = booleanRef72;
                        obj6 = obj62;
                        list61.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj63, Category.StampDutyTax, getActivitiesUseCase.convert(entry40.getValue())));
                        list6 = list62;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$132;
                        i11 = i126;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set35;
                        i10 = i128;
                        i12 = i127;
                        i13 = i129;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 32:
                        int i437 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i438 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i439 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i440 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i441 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i130 = getActivitiesUseCase$buildEntries$1.I$0;
                        list63 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry41 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it151 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map70 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry194 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry195 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it152 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map71 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef74 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry196 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry197 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it153 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj129 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef75 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r131 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set137 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set36 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list124 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map70;
                        set4 = set137;
                        entry2 = entry195;
                        arrayList = r131;
                        map2 = map71;
                        it = it153;
                        i131 = i440;
                        i132 = i441;
                        i133 = i439;
                        obj = obj129;
                        entry3 = entry197;
                        list64 = list124;
                        getActivitiesUseCase$buildEntries$133 = getActivitiesUseCase$buildEntries$1;
                        obj64 = coroutine_suspended;
                        it2 = it152;
                        obj65 = obj86;
                        booleanRef = booleanRef75;
                        entry4 = entry196;
                        entry5 = entry194;
                        it3 = it151;
                        booleanRef2 = booleanRef74;
                        obj6 = obj64;
                        list63.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj65, Category.StampDutyTaxRefund, getActivitiesUseCase.convert(entry41.getValue())));
                        list6 = list64;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$133;
                        i11 = i130;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set36;
                        i10 = i132;
                        i12 = i131;
                        i13 = i133;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 33:
                        int i442 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i443 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i444 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i445 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i446 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i134 = getActivitiesUseCase$buildEntries$1.I$0;
                        list65 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry42 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it154 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map72 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry198 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry199 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it155 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map73 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef76 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry200 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry201 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it156 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj130 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef77 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r132 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set138 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set37 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list125 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map72;
                        set4 = set138;
                        entry2 = entry199;
                        arrayList = r132;
                        map2 = map73;
                        it = it156;
                        i135 = i445;
                        i136 = i446;
                        i137 = i444;
                        obj = obj130;
                        entry3 = entry201;
                        list66 = list125;
                        getActivitiesUseCase$buildEntries$134 = getActivitiesUseCase$buildEntries$1;
                        obj66 = coroutine_suspended;
                        it2 = it155;
                        obj67 = obj86;
                        booleanRef = booleanRef77;
                        entry4 = entry200;
                        entry5 = entry198;
                        it3 = it154;
                        booleanRef2 = booleanRef76;
                        list65.add(new Entry.EntriesGroup.TradingFees((CharSequence) obj67, getActivitiesUseCase.convert(entry42.getValue())));
                        obj6 = obj66;
                        list6 = list66;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$134;
                        i11 = i134;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set37;
                        i10 = i136;
                        i12 = i135;
                        i13 = i137;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 34:
                        int i447 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i448 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i449 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i450 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i451 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i138 = getActivitiesUseCase$buildEntries$1.I$0;
                        list67 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry43 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it157 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map74 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry202 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry203 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it158 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map75 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef78 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry204 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry205 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it159 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj131 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef79 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r133 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set139 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set38 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list126 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map74;
                        set4 = set139;
                        entry2 = entry203;
                        arrayList = r133;
                        map2 = map75;
                        it = it159;
                        i139 = i450;
                        i10 = i451;
                        i140 = i449;
                        obj = obj131;
                        entry3 = entry205;
                        list68 = list126;
                        getActivitiesUseCase$buildEntries$135 = getActivitiesUseCase$buildEntries$1;
                        obj68 = coroutine_suspended;
                        it2 = it158;
                        obj69 = obj86;
                        booleanRef = booleanRef79;
                        entry4 = entry204;
                        entry5 = entry202;
                        it3 = it157;
                        booleanRef2 = booleanRef78;
                        obj6 = obj68;
                        list67.add(new Entry.EntriesGroup.Fee((CharSequence) obj69, Category.UpFrontFee, getActivitiesUseCase.convert(entry43.getValue())));
                        list6 = list68;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$135;
                        i11 = i138;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set38;
                        i12 = i139;
                        i13 = i140;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 35:
                        int i452 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i453 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i454 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i455 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i456 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i141 = getActivitiesUseCase$buildEntries$1.I$0;
                        list69 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry44 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it160 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map76 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry206 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry207 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it161 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map77 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef80 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry208 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry209 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it162 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj132 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef81 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r134 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set140 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set39 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list127 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map76;
                        set4 = set140;
                        entry2 = entry207;
                        arrayList = r134;
                        map2 = map77;
                        it = it162;
                        i142 = i455;
                        i143 = i456;
                        i144 = i454;
                        obj = obj132;
                        entry3 = entry209;
                        list70 = list127;
                        getActivitiesUseCase$buildEntries$136 = getActivitiesUseCase$buildEntries$1;
                        obj70 = coroutine_suspended;
                        it2 = it161;
                        obj71 = obj86;
                        booleanRef = booleanRef81;
                        entry4 = entry208;
                        entry5 = entry206;
                        it3 = it160;
                        booleanRef2 = booleanRef80;
                        obj6 = obj70;
                        list69.add(new Entry.EntriesGroup.DefaultFee((CharSequence) obj71, Category.WealthPlatformFee, getActivitiesUseCase.convert(entry44.getValue())));
                        list6 = list70;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$136;
                        i11 = i141;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set39;
                        i10 = i143;
                        i12 = i142;
                        i13 = i144;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 36:
                        int i457 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i458 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i459 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i460 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i461 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i145 = getActivitiesUseCase$buildEntries$1.I$0;
                        list71 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry45 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it163 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map78 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry210 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry211 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it164 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map79 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef82 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry212 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry213 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it165 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj133 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef83 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r135 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set141 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set40 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list128 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map78;
                        set4 = set141;
                        entry2 = entry211;
                        arrayList = r135;
                        map2 = map79;
                        it = it165;
                        i146 = i460;
                        i147 = i461;
                        i148 = i459;
                        obj = obj133;
                        entry3 = entry213;
                        list72 = list128;
                        getActivitiesUseCase$buildEntries$137 = getActivitiesUseCase$buildEntries$1;
                        obj72 = coroutine_suspended;
                        it2 = it164;
                        obj73 = obj86;
                        booleanRef = booleanRef83;
                        entry4 = entry212;
                        entry5 = entry210;
                        it3 = it163;
                        booleanRef2 = booleanRef82;
                        list71.add(new Entry.EntriesGroup.Withdrawal((CharSequence) obj73, getActivitiesUseCase.convert(entry45.getValue())));
                        obj6 = obj72;
                        list6 = list72;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$137;
                        i11 = i145;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set40;
                        i10 = i147;
                        i12 = i146;
                        i13 = i148;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 37:
                        int i462 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i463 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i464 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i465 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i466 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i149 = getActivitiesUseCase$buildEntries$1.I$0;
                        list73 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry46 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it166 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map80 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry214 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry215 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it167 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map81 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef84 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry216 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry217 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it168 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj134 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef85 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r136 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set142 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set41 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list129 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map80;
                        set4 = set142;
                        entry2 = entry215;
                        arrayList = r136;
                        map2 = map81;
                        it = it168;
                        i150 = i465;
                        i151 = i466;
                        i152 = i464;
                        obj = obj134;
                        entry3 = entry217;
                        list74 = list129;
                        getActivitiesUseCase$buildEntries$138 = getActivitiesUseCase$buildEntries$1;
                        obj74 = coroutine_suspended;
                        it2 = it167;
                        obj75 = obj86;
                        booleanRef = booleanRef85;
                        entry4 = entry216;
                        entry5 = entry214;
                        it3 = it166;
                        booleanRef2 = booleanRef84;
                        list73.add(new Entry.EntriesGroup.Tax.WithholdingAccruedInterestTax((CharSequence) obj75, getActivitiesUseCase.convert(entry46.getValue())));
                        obj6 = obj74;
                        list6 = list74;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$138;
                        i11 = i149;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set41;
                        i10 = i151;
                        i12 = i150;
                        i13 = i152;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 38:
                        int i467 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i468 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i469 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i470 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i471 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i153 = getActivitiesUseCase$buildEntries$1.I$0;
                        list75 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry47 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it169 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map82 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry218 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry219 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it170 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map83 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef86 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry220 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry221 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it171 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj135 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef87 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r137 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set143 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set42 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list130 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map82;
                        set4 = set143;
                        entry2 = entry219;
                        arrayList = r137;
                        map2 = map83;
                        it = it171;
                        i154 = i470;
                        i155 = i471;
                        i156 = i469;
                        obj = obj135;
                        entry3 = entry221;
                        list76 = list130;
                        getActivitiesUseCase$buildEntries$139 = getActivitiesUseCase$buildEntries$1;
                        obj76 = coroutine_suspended;
                        it2 = it170;
                        obj77 = obj86;
                        booleanRef = booleanRef87;
                        entry4 = entry220;
                        entry5 = entry218;
                        it3 = it169;
                        booleanRef2 = booleanRef86;
                        list75.add(new Entry.EntriesGroup.Tax.WithholdingCouponTax((CharSequence) obj77, getActivitiesUseCase.convert(entry47.getValue())));
                        obj6 = obj76;
                        list6 = list76;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$139;
                        i11 = i153;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set42;
                        i10 = i155;
                        i12 = i154;
                        i13 = i156;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 39:
                        int i472 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i473 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i474 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i475 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i476 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i157 = getActivitiesUseCase$buildEntries$1.I$0;
                        list77 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry48 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it172 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map84 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry222 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry223 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it173 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map85 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef88 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry224 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry225 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it174 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj136 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef89 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r138 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set144 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set43 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list131 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map84;
                        set4 = set144;
                        entry2 = entry223;
                        arrayList = r138;
                        map2 = map85;
                        it = it174;
                        i158 = i475;
                        i159 = i476;
                        i160 = i474;
                        obj = obj136;
                        entry3 = entry225;
                        list78 = list131;
                        getActivitiesUseCase$buildEntries$140 = getActivitiesUseCase$buildEntries$1;
                        obj78 = coroutine_suspended;
                        it2 = it173;
                        obj79 = obj86;
                        booleanRef = booleanRef89;
                        entry4 = entry224;
                        entry5 = entry222;
                        it3 = it172;
                        booleanRef2 = booleanRef88;
                        list77.add(new Entry.EntriesGroup.Tax.WithholdingIssueDiscountTax((CharSequence) obj79, getActivitiesUseCase.convert(entry48.getValue())));
                        obj6 = obj78;
                        list6 = list78;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$140;
                        i11 = i157;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set43;
                        i10 = i159;
                        i12 = i158;
                        i13 = i160;
                        it5 = it2;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 40:
                        int i477 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i478 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i479 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i480 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i481 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i161 = getActivitiesUseCase$buildEntries$1.I$0;
                        list79 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry49 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it175 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map86 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry226 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry227 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it176 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map87 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef90 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry228 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry229 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it177 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj137 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef91 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r139 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set145 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set44 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list132 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map86;
                        set4 = set145;
                        entry2 = entry227;
                        arrayList = r139;
                        map2 = map87;
                        it = it177;
                        i162 = i480;
                        i163 = i481;
                        i164 = i479;
                        obj = obj137;
                        entry3 = entry229;
                        list80 = list132;
                        getActivitiesUseCase$buildEntries$141 = getActivitiesUseCase$buildEntries$1;
                        obj80 = coroutine_suspended;
                        it2 = it176;
                        obj81 = obj86;
                        booleanRef = booleanRef91;
                        entry4 = entry228;
                        entry5 = entry226;
                        it3 = it175;
                        booleanRef2 = booleanRef90;
                        obj6 = obj80;
                        list79.add(new Entry.EntriesGroup.Tax.StampDutyTax((CharSequence) obj81, Category.ZASecurityTransferTax, getActivitiesUseCase.convert(entry49.getValue())));
                        list6 = list80;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$141;
                        i11 = i161;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set44;
                        i10 = i163;
                        i12 = i162;
                        i13 = i164;
                        it5 = it2;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 41:
                        int i482 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i483 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i484 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i485 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i486 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        i165 = getActivitiesUseCase$buildEntries$1.I$0;
                        list81 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        entry50 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it178 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map88 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry230 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry231 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it179 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map89 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef92 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry232 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry233 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it180 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj138 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef93 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r140 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set146 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set45 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list133 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        map = map88;
                        set4 = set146;
                        entry2 = entry231;
                        arrayList = r140;
                        map2 = map89;
                        it = it180;
                        i166 = i485;
                        i167 = i486;
                        i168 = i484;
                        obj = obj138;
                        entry3 = entry233;
                        list82 = list133;
                        getActivitiesUseCase$buildEntries$142 = getActivitiesUseCase$buildEntries$1;
                        obj82 = coroutine_suspended;
                        it2 = it179;
                        obj83 = obj86;
                        booleanRef = booleanRef93;
                        entry4 = entry232;
                        entry5 = entry230;
                        it3 = it178;
                        booleanRef2 = booleanRef92;
                        list81.add(new Entry.EntriesGroup.Default((CharSequence) obj83, getActivitiesUseCase.convert(entry50.getValue())));
                        obj6 = obj82;
                        list6 = list82;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$142;
                        i11 = i165;
                        booleanRef3 = booleanRef2;
                        it4 = it3;
                        set6 = set45;
                        i10 = i167;
                        i12 = i166;
                        i13 = i168;
                        it5 = it2;
                        Unit unit222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 42:
                        int i487 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i488 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i489 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i490 = getActivitiesUseCase$buildEntries$1.I$3;
                        int i491 = getActivitiesUseCase$buildEntries$1.I$2;
                        i = getActivitiesUseCase$buildEntries$1.I$1;
                        int i492 = getActivitiesUseCase$buildEntries$1.I$0;
                        List list134 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        Iterator it181 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map90 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        Map.Entry entry234 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        Map.Entry entry235 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        Iterator it182 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map91 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef94 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry236 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry237 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it183 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj139 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef95 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r141 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set147 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        Set<String> set148 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list135 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$1;
                        set4 = set147;
                        obj = obj139;
                        booleanRef = booleanRef95;
                        arrayList = r141;
                        entry4 = entry236;
                        entry3 = entry237;
                        it = it183;
                        list134.addAll((Collection) obj86);
                        i12 = i490;
                        i13 = i489;
                        i10 = i491;
                        set6 = set148;
                        booleanRef3 = booleanRef94;
                        map = map90;
                        entry5 = entry234;
                        entry2 = entry235;
                        map2 = map91;
                        obj6 = coroutine_suspended;
                        it4 = it181;
                        list6 = list135;
                        i11 = i492;
                        it5 = it182;
                        Unit unit2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    case 43:
                        int i493 = getActivitiesUseCase$buildEntries$1.I$6;
                        int i494 = getActivitiesUseCase$buildEntries$1.I$5;
                        int i495 = getActivitiesUseCase$buildEntries$1.I$4;
                        int i496 = getActivitiesUseCase$buildEntries$1.I$3;
                        i181 = getActivitiesUseCase$buildEntries$1.I$2;
                        int i497 = getActivitiesUseCase$buildEntries$1.I$1;
                        int i498 = getActivitiesUseCase$buildEntries$1.I$0;
                        ?? r1210 = (List) getActivitiesUseCase$buildEntries$1.L$19;
                        Map.Entry<String, ? extends List<Activities.Entry>> entry238 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$17;
                        Iterator it184 = (Iterator) getActivitiesUseCase$buildEntries$1.L$15;
                        Map map92 = (Map) getActivitiesUseCase$buildEntries$1.L$14;
                        entry54 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$13;
                        entry53 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$12;
                        it5 = (Iterator) getActivitiesUseCase$buildEntries$1.L$11;
                        Map map93 = (Map) getActivitiesUseCase$buildEntries$1.L$10;
                        Ref.BooleanRef booleanRef96 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$9;
                        Map.Entry entry239 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$8;
                        Map.Entry entry240 = (Map.Entry) getActivitiesUseCase$buildEntries$1.L$7;
                        Iterator it185 = (Iterator) getActivitiesUseCase$buildEntries$1.L$6;
                        Object obj140 = (Map) getActivitiesUseCase$buildEntries$1.L$5;
                        Ref.BooleanRef booleanRef97 = (Ref.BooleanRef) getActivitiesUseCase$buildEntries$1.L$4;
                        ?? r142 = (List) getActivitiesUseCase$buildEntries$1.L$3;
                        Set<? extends FilterCategory> set149 = (Set) getActivitiesUseCase$buildEntries$1.L$2;
                        set50 = (Set) getActivitiesUseCase$buildEntries$1.L$1;
                        List<Activities.Entry> list136 = (List) getActivitiesUseCase$buildEntries$1.L$0;
                        ResultKt.throwOnFailure(obj86);
                        entry3 = entry240;
                        obj = obj140;
                        i178 = i495;
                        i177 = i496;
                        i179 = i497;
                        booleanRef2 = booleanRef96;
                        list83 = list136;
                        getActivitiesUseCase$buildEntries$145 = getActivitiesUseCase$buildEntries$1;
                        obj85 = coroutine_suspended;
                        arrayList3 = r1210;
                        destinationName$default = obj86;
                        i180 = i498;
                        entry52 = entry238;
                        arrayList = r142;
                        set4 = set149;
                        map2 = map93;
                        map = map92;
                        it = it185;
                        it12 = it184;
                        booleanRef = booleanRef97;
                        entry4 = entry239;
                        obj6 = obj85;
                        arrayList3.add(new Entry.EntriesGroup.Default((CharSequence) destinationName$default, getActivitiesUseCase.convert(entry52.getValue())));
                        i10 = i181;
                        entry5 = entry54;
                        i11 = i180;
                        set6 = set50;
                        i = i179;
                        i12 = i177;
                        list6 = list83;
                        it4 = it12;
                        entry2 = entry53;
                        getActivitiesUseCase$buildEntries$14 = getActivitiesUseCase$buildEntries$145;
                        booleanRef3 = booleanRef2;
                        i13 = i178;
                        Unit unit22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = Unit.INSTANCE;
                        getActivitiesUseCase = this;
                        list20 = list6;
                        coroutine_suspended = obj6;
                        i169 = i10;
                        if (it4.hasNext()) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        getActivitiesUseCase$buildEntries$1 = new GetActivitiesUseCase$buildEntries$1(getActivitiesUseCase, continuation);
        Object obj862 = getActivitiesUseCase$buildEntries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (getActivitiesUseCase$buildEntries$1.label) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02fa, code lost:
    
        if (r7 != 2) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02fc, code lost:
    
        r7 = ((com.moneyfarm.data.publicApi.Activities.Entry) kotlin.collections.CollectionsKt.first((java.util.List) r2)).getPortfolioId();
        r4.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r25);
        r4.L$1 = r1;
        r4.L$2 = r12;
        r4.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15);
        r4.L$4 = r14;
        r4.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9);
        r4.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17);
        r4.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r22);
        r4.L$8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18);
        r4.L$9 = r13;
        r4.L$10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r19);
        r4.L$11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r20);
        r4.L$12 = r2;
        r4.L$13 = r12;
        r4.I$0 = r11;
        r4.I$1 = r10;
        r4.I$2 = r6;
        r4.I$3 = r5;
        r4.I$4 = 0;
        r23 = r9;
        r4.label = 3;
        r7 = destinationName(r7, false, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0356, code lost:
    
        if (r7 != r3) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x035a, code lost:
    
        r20 = r1;
        r1 = r7;
        r19 = r12;
        r7 = r14;
        r8 = r17;
        r14 = r13;
        r13 = r2;
        r2 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0389, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0239 -> B:13:0x023d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object entriesGroupedByReason(Map.Entry<String, ? extends List<Activities.Entry>> entry, Continuation<? super List<? extends Entry>> continuation) {
        GetActivitiesUseCase$entriesGroupedByReason$1 getActivitiesUseCase$entriesGroupedByReason$1;
        int i;
        List list;
        List list2;
        Iterator it;
        Map map;
        int i2;
        int i3;
        Map.Entry<String, ? extends List<Activities.Entry>> entry2;
        Map map2;
        List list3;
        int i4;
        int i5;
        Activities.Entry.Metadata.ReasonType reasonType;
        int i6;
        int i7;
        GetActivitiesUseCase$entriesGroupedByReason$1 getActivitiesUseCase$entriesGroupedByReason$12;
        Map.Entry<String, ? extends List<Activities.Entry>> entry3;
        Iterator it2;
        List list4;
        Map.Entry entry4;
        List<Activities.Entry> list5;
        int i8;
        Map.Entry<String, ? extends List<Activities.Entry>> entry5;
        Activities.Entry.Metadata.Side side;
        Map.Entry entry6;
        Map.Entry<String, ? extends List<Activities.Entry>> entry7;
        List list6;
        if (continuation instanceof GetActivitiesUseCase$entriesGroupedByReason$1) {
            getActivitiesUseCase$entriesGroupedByReason$1 = (GetActivitiesUseCase$entriesGroupedByReason$1) continuation;
            if ((getActivitiesUseCase$entriesGroupedByReason$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$entriesGroupedByReason$1.label -= Integer.MIN_VALUE;
                Object obj = getActivitiesUseCase$entriesGroupedByReason$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getActivitiesUseCase$entriesGroupedByReason$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List createListBuilder = CollectionsKt.createListBuilder();
                    List<Activities.Entry> value = entry.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : value) {
                        Activities.Entry.Metadata metadata = ((Activities.Entry) obj2).getMetadata();
                        Activities.Entry.Metadata.ReasonType reason = metadata != null ? metadata.getReason() : null;
                        Object obj3 = linkedHashMap.get(reason);
                        if (obj3 == null) {
                            obj3 = (List) new ArrayList();
                            linkedHashMap.put(reason, obj3);
                        }
                        ((List) obj3).add(obj2);
                    }
                    list = createListBuilder;
                    list2 = list;
                    it = linkedHashMap.entrySet().iterator();
                    map = linkedHashMap;
                    i2 = 0;
                    i3 = 0;
                    entry2 = entry;
                } else if (i == 1) {
                    int i9 = getActivitiesUseCase$entriesGroupedByReason$1.I$2;
                    int i10 = getActivitiesUseCase$entriesGroupedByReason$1.I$1;
                    int i11 = getActivitiesUseCase$entriesGroupedByReason$1.I$0;
                    List list7 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$8;
                    List<Activities.Entry> list8 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$7;
                    Iterator it3 = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$4;
                    Map map3 = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$3;
                    List list9 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$2;
                    List list10 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$1;
                    Map.Entry<String, ? extends List<Activities.Entry>> entry8 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i11;
                    map = map3;
                    i2 = i10;
                    list = list10;
                    Boxing.boxBoolean(list7.add(new Entry.EntriesGroup.Trade((CharSequence) obj, convert(list8))));
                    list2 = list9;
                    entry2 = entry8;
                    it = it3;
                } else if (i == 2) {
                    int i12 = getActivitiesUseCase$entriesGroupedByReason$1.I$4;
                    int i13 = getActivitiesUseCase$entriesGroupedByReason$1.I$3;
                    int i14 = getActivitiesUseCase$entriesGroupedByReason$1.I$2;
                    int i15 = getActivitiesUseCase$entriesGroupedByReason$1.I$1;
                    int i16 = getActivitiesUseCase$entriesGroupedByReason$1.I$0;
                    List list11 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$13;
                    List<Activities.Entry> list12 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$12;
                    Iterator it4 = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$9;
                    Map map4 = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$8;
                    List<Activities.Entry> list13 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$7;
                    Activities.Entry.Metadata.ReasonType reasonType2 = (Activities.Entry.Metadata.ReasonType) getActivitiesUseCase$entriesGroupedByReason$1.L$6;
                    Map.Entry entry9 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$5;
                    it = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$4;
                    map = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$3;
                    List list14 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$2;
                    List list15 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$1;
                    Map.Entry<String, ? extends List<Activities.Entry>> entry10 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list3 = list14;
                    i4 = i16;
                    it2 = it4;
                    i6 = i14;
                    getActivitiesUseCase$entriesGroupedByReason$12 = getActivitiesUseCase$entriesGroupedByReason$1;
                    entry3 = entry10;
                    map2 = map4;
                    i5 = i15;
                    i7 = i13;
                    Boxing.boxBoolean(list11.add(new Entry.EntriesGroup.AssetTransferIn((CharSequence) obj, convert(list12))));
                    reasonType = reasonType2;
                    list4 = list15;
                    list5 = list13;
                    entry4 = entry9;
                    while (it2.hasNext()) {
                    }
                    Map.Entry<String, ? extends List<Activities.Entry>> entry11 = entry3;
                    Unit unit = Unit.INSTANCE;
                    getActivitiesUseCase$entriesGroupedByReason$1 = getActivitiesUseCase$entriesGroupedByReason$12;
                    i2 = i5;
                    list2 = list3;
                    i3 = i4;
                    list = list4;
                    entry2 = entry11;
                } else if (i == 3) {
                    int i17 = getActivitiesUseCase$entriesGroupedByReason$1.I$4;
                    int i18 = getActivitiesUseCase$entriesGroupedByReason$1.I$3;
                    int i19 = getActivitiesUseCase$entriesGroupedByReason$1.I$2;
                    i5 = getActivitiesUseCase$entriesGroupedByReason$1.I$1;
                    i4 = getActivitiesUseCase$entriesGroupedByReason$1.I$0;
                    list3 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$13;
                    List<Activities.Entry> list16 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$12;
                    Iterator it5 = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$9;
                    Map map5 = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$8;
                    List<Activities.Entry> list17 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$7;
                    reasonType = (Activities.Entry.Metadata.ReasonType) getActivitiesUseCase$entriesGroupedByReason$1.L$6;
                    Map.Entry entry12 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$5;
                    Iterator it6 = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$4;
                    Map map6 = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$3;
                    List list18 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$2;
                    List list19 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$1;
                    Map.Entry<String, ? extends List<Activities.Entry>> entry13 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    List<Activities.Entry> list20 = list17;
                    Map.Entry entry14 = entry12;
                    i6 = i19;
                    i7 = i18;
                    getActivitiesUseCase$entriesGroupedByReason$12 = getActivitiesUseCase$entriesGroupedByReason$1;
                    entry3 = entry13;
                    Object obj4 = obj;
                    map2 = map5;
                    map = map6;
                    Boxing.boxBoolean(list3.add(new Entry.EntriesGroup.AssetTransferOut((CharSequence) obj4, convert(list16))));
                    it2 = it5;
                    list3 = list18;
                    list4 = list19;
                    entry4 = entry14;
                    it = it6;
                    list5 = list20;
                    while (it2.hasNext()) {
                        Map.Entry entry15 = (Map.Entry) it2.next();
                        Activities.Entry.Metadata.Side side2 = (Activities.Entry.Metadata.Side) entry15.getKey();
                        Map.Entry<String, ? extends List<Activities.Entry>> entry16 = entry3;
                        List<Activities.Entry> list21 = (List) entry15.getValue();
                        if (side2 == null) {
                            list20 = list5;
                            i8 = -1;
                        } else {
                            list20 = list5;
                            i8 = WhenMappings.$EnumSwitchMapping$2[side2.ordinal()];
                        }
                        Activities.Entry.Metadata.ReasonType reasonType3 = reasonType;
                        if (i8 != -1) {
                            if (i8 != 1) {
                                break;
                            }
                            Map.Entry entry17 = entry4;
                            String portfolioId = ((Activities.Entry) CollectionsKt.first((List) list21)).getPortfolioId();
                            getActivitiesUseCase$entriesGroupedByReason$12.L$0 = SpillingKt.nullOutSpilledVariable(entry16);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$1 = list4;
                            getActivitiesUseCase$entriesGroupedByReason$12.L$2 = list3;
                            getActivitiesUseCase$entriesGroupedByReason$12.L$3 = SpillingKt.nullOutSpilledVariable(map);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$4 = it;
                            getActivitiesUseCase$entriesGroupedByReason$12.L$5 = SpillingKt.nullOutSpilledVariable(entry17);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$6 = SpillingKt.nullOutSpilledVariable(reasonType3);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$7 = SpillingKt.nullOutSpilledVariable(list20);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$8 = SpillingKt.nullOutSpilledVariable(map2);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$9 = it2;
                            getActivitiesUseCase$entriesGroupedByReason$12.L$10 = SpillingKt.nullOutSpilledVariable(entry15);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$11 = SpillingKt.nullOutSpilledVariable(side2);
                            getActivitiesUseCase$entriesGroupedByReason$12.L$12 = list21;
                            getActivitiesUseCase$entriesGroupedByReason$12.L$13 = list3;
                            getActivitiesUseCase$entriesGroupedByReason$12.I$0 = i4;
                            getActivitiesUseCase$entriesGroupedByReason$12.I$1 = i5;
                            getActivitiesUseCase$entriesGroupedByReason$12.I$2 = i6;
                            getActivitiesUseCase$entriesGroupedByReason$12.I$3 = i7;
                            getActivitiesUseCase$entriesGroupedByReason$12.I$4 = 0;
                            getActivitiesUseCase$entriesGroupedByReason$12.label = 2;
                            Object destinationName = destinationName(portfolioId, false, getActivitiesUseCase$entriesGroupedByReason$12);
                            if (destinationName == coroutine_suspended) {
                                break;
                            }
                            List list22 = list4;
                            entry3 = entry16;
                            Boxing.boxBoolean(list3.add(new Entry.EntriesGroup.AssetTransferIn((CharSequence) destinationName, convert(list21))));
                            reasonType = reasonType3;
                            list4 = list22;
                            list5 = list20;
                            entry4 = entry17;
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                            entry3 = entry16;
                            reasonType = reasonType3;
                            list5 = list20;
                        }
                    }
                    Map.Entry<String, ? extends List<Activities.Entry>> entry112 = entry3;
                    Unit unit3 = Unit.INSTANCE;
                    getActivitiesUseCase$entriesGroupedByReason$1 = getActivitiesUseCase$entriesGroupedByReason$12;
                    i2 = i5;
                    list2 = list3;
                    i3 = i4;
                    list = list4;
                    entry2 = entry112;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i20 = getActivitiesUseCase$entriesGroupedByReason$1.I$2;
                    i2 = getActivitiesUseCase$entriesGroupedByReason$1.I$1;
                    i3 = getActivitiesUseCase$entriesGroupedByReason$1.I$0;
                    list2 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$8;
                    it = (Iterator) getActivitiesUseCase$entriesGroupedByReason$1.L$4;
                    map = (Map) getActivitiesUseCase$entriesGroupedByReason$1.L$3;
                    list6 = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$2;
                    list = (List) getActivitiesUseCase$entriesGroupedByReason$1.L$1;
                    entry7 = (Map.Entry) getActivitiesUseCase$entriesGroupedByReason$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    Boxing.boxBoolean(list2.addAll((Collection) obj));
                    entry2 = entry7;
                    list2 = list6;
                }
                while (it.hasNext()) {
                    Map.Entry entry18 = (Map.Entry) it.next();
                    Activities.Entry.Metadata.ReasonType reasonType4 = (Activities.Entry.Metadata.ReasonType) entry18.getKey();
                    list5 = (List) entry18.getValue();
                    int i21 = reasonType4 == null ? -1 : WhenMappings.$EnumSwitchMapping$3[reasonType4.ordinal()];
                    if (i21 == -1 || i21 == 1 || i21 == 2) {
                        Map.Entry<String, ? extends List<Activities.Entry>> entry19 = entry2;
                        String portfolioId2 = ((Activities.Entry) CollectionsKt.first((List) list5)).getPortfolioId();
                        getActivitiesUseCase$entriesGroupedByReason$1.L$0 = SpillingKt.nullOutSpilledVariable(entry19);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$1 = list;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$2 = list2;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$3 = SpillingKt.nullOutSpilledVariable(map);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$4 = it;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$5 = SpillingKt.nullOutSpilledVariable(entry18);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$6 = SpillingKt.nullOutSpilledVariable(reasonType4);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$7 = list5;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$8 = list2;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$9 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$10 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$11 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$12 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$13 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$0 = i3;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$1 = i2;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$2 = 0;
                        getActivitiesUseCase$entriesGroupedByReason$1.label = 1;
                        Object destinationName2 = destinationName(portfolioId2, false, getActivitiesUseCase$entriesGroupedByReason$1);
                        if (destinationName2 != coroutine_suspended) {
                            List list23 = list2;
                            Iterator it7 = it;
                            Boxing.boxBoolean(list2.add(new Entry.EntriesGroup.Trade((CharSequence) destinationName2, convert(list5))));
                            list2 = list23;
                            entry2 = entry19;
                            it = it7;
                        }
                    } else if (i21 == 3) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Object obj5 : list5) {
                            Activities.Entry.Metadata metadata2 = ((Activities.Entry) obj5).getMetadata();
                            if (metadata2 != null) {
                                entry5 = entry2;
                                side = metadata2.getSide();
                            } else {
                                entry5 = entry2;
                                side = null;
                            }
                            Object obj6 = linkedHashMap2.get(side);
                            if (obj6 == null) {
                                entry6 = entry18;
                                ArrayList arrayList = new ArrayList();
                                linkedHashMap2.put(side, arrayList);
                                obj6 = arrayList;
                            } else {
                                entry6 = entry18;
                            }
                            ((List) obj6).add(obj5);
                            entry2 = entry5;
                            entry18 = entry6;
                        }
                        Map.Entry<String, ? extends List<Activities.Entry>> entry20 = entry2;
                        Map.Entry entry21 = entry18;
                        List list24 = list2;
                        it2 = linkedHashMap2.entrySet().iterator();
                        list4 = list;
                        i4 = i3;
                        list3 = list24;
                        reasonType = reasonType4;
                        map2 = linkedHashMap2;
                        entry4 = entry21;
                        i7 = 0;
                        i6 = 0;
                        i5 = i2;
                        getActivitiesUseCase$entriesGroupedByReason$12 = getActivitiesUseCase$entriesGroupedByReason$1;
                        entry3 = entry20;
                        while (it2.hasNext()) {
                        }
                        Map.Entry<String, ? extends List<Activities.Entry>> entry1122 = entry3;
                        Unit unit32 = Unit.INSTANCE;
                        getActivitiesUseCase$entriesGroupedByReason$1 = getActivitiesUseCase$entriesGroupedByReason$12;
                        i2 = i5;
                        list2 = list3;
                        i3 = i4;
                        list = list4;
                        entry2 = entry1122;
                        while (it.hasNext()) {
                        }
                    } else {
                        if (i21 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        getActivitiesUseCase$entriesGroupedByReason$1.L$0 = SpillingKt.nullOutSpilledVariable(entry2);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$1 = list;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$2 = list2;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$3 = SpillingKt.nullOutSpilledVariable(map);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$4 = it;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$5 = SpillingKt.nullOutSpilledVariable(entry18);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$6 = SpillingKt.nullOutSpilledVariable(reasonType4);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$7 = SpillingKt.nullOutSpilledVariable(list5);
                        getActivitiesUseCase$entriesGroupedByReason$1.L$8 = list2;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$9 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$10 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$11 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$12 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.L$13 = null;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$0 = i3;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$1 = i2;
                        getActivitiesUseCase$entriesGroupedByReason$1.I$2 = 0;
                        getActivitiesUseCase$entriesGroupedByReason$1.label = 4;
                        Object buildCorporateActionsEntries = buildCorporateActionsEntries(list5, getActivitiesUseCase$entriesGroupedByReason$1);
                        if (buildCorporateActionsEntries != coroutine_suspended) {
                            entry7 = entry2;
                            obj = buildCorporateActionsEntries;
                            list6 = list2;
                            Boxing.boxBoolean(list2.addAll((Collection) obj));
                            entry2 = entry7;
                            list2 = list6;
                            while (it.hasNext()) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                return CollectionsKt.build(list);
            }
        }
        getActivitiesUseCase$entriesGroupedByReason$1 = new GetActivitiesUseCase$entriesGroupedByReason$1(this, continuation);
        Object obj7 = getActivitiesUseCase$entriesGroupedByReason$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getActivitiesUseCase$entriesGroupedByReason$1.label;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return CollectionsKt.build(list);
    }

    private final boolean isDestinationEnabled(Set<String> destinationFilters, String destinationId, boolean revertToAvailableCash) {
        if (destinationFilters.isEmpty()) {
            return true;
        }
        Set<String> set = destinationFilters;
        if (destinationId == null) {
            destinationId = revertToAvailableCash ? AVAILABLE_CASH : null;
        }
        return CollectionsKt.contains(set, destinationId);
    }

    static /* synthetic */ boolean isDestinationEnabled$default(GetActivitiesUseCase getActivitiesUseCase, Set set, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return getActivitiesUseCase.isDestinationEnabled(set, str, z);
    }

    private final boolean isCategoryEnabled(Set<? extends FilterCategory> categoryFilters, FilterCategory category) {
        return categoryFilters.isEmpty() || categoryFilters.contains(category);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object destinationName(String str, boolean z, Continuation<? super String> continuation) {
        GetActivitiesUseCase$destinationName$1 getActivitiesUseCase$destinationName$1;
        int i;
        if (continuation instanceof GetActivitiesUseCase$destinationName$1) {
            getActivitiesUseCase$destinationName$1 = (GetActivitiesUseCase$destinationName$1) continuation;
            if ((getActivitiesUseCase$destinationName$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$destinationName$1.label -= Integer.MIN_VALUE;
                Object obj = getActivitiesUseCase$destinationName$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getActivitiesUseCase$destinationName$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (str == null) {
                        if (z) {
                            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12903getActivityDestinationCashJxLJQgU(), new MfSParam[0]);
                        }
                        return null;
                    }
                    getActivitiesUseCase$destinationName$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    getActivitiesUseCase$destinationName$1.Z$0 = z;
                    getActivitiesUseCase$destinationName$1.label = 1;
                    obj = portfolioName(str, getActivitiesUseCase$destinationName$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = getActivitiesUseCase$destinationName$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                String str2 = (String) obj;
                return str2 != null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12904getActivityDestinationUnknownPortfolioJxLJQgU(), new MfSParam[0]) : str2;
            }
        }
        getActivitiesUseCase$destinationName$1 = new GetActivitiesUseCase$destinationName$1(this, continuation);
        Object obj2 = getActivitiesUseCase$destinationName$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getActivitiesUseCase$destinationName$1.label;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        if (str22 != null) {
        }
    }

    static /* synthetic */ Object destinationName$default(GetActivitiesUseCase getActivitiesUseCase, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return getActivitiesUseCase.destinationName(str, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object portfolioName(String str, Continuation<? super String> continuation) {
        GetActivitiesUseCase$portfolioName$1 getActivitiesUseCase$portfolioName$1;
        int i;
        List list;
        Object obj;
        if (continuation instanceof GetActivitiesUseCase$portfolioName$1) {
            getActivitiesUseCase$portfolioName$1 = (GetActivitiesUseCase$portfolioName$1) continuation;
            if ((getActivitiesUseCase$portfolioName$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$portfolioName$1.label -= Integer.MIN_VALUE;
                Object obj2 = getActivitiesUseCase$portfolioName$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getActivitiesUseCase$portfolioName$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    UserDataSource userDataSource = this.userDataSource;
                    getActivitiesUseCase$portfolioName$1.L$0 = str;
                    getActivitiesUseCase$portfolioName$1.label = 1;
                    obj2 = userDataSource.getAccounts(getActivitiesUseCase$portfolioName$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) getActivitiesUseCase$portfolioName$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                list = (List) ((Either) obj2).getOrNull();
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((AccountEntity) it.next()).getPortfolioPreviews());
                    }
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (Intrinsics.areEqual(((AccountEntity.PortfolioPreview) obj).getId(), str)) {
                            break;
                        }
                    }
                    AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) obj;
                    if (portfolioPreview != null) {
                        return portfolioPreview.getName();
                    }
                }
                return null;
            }
        }
        getActivitiesUseCase$portfolioName$1 = new GetActivitiesUseCase$portfolioName$1(this, continuation);
        Object obj22 = getActivitiesUseCase$portfolioName$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getActivitiesUseCase$portfolioName$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj22).getOrNull();
        if (list != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ActivityData convert(Activities.Entry entry) {
        BigDecimal valueOf;
        ActivityData.PriceUnit priceUnit;
        Activities.Entry.Metadata.SubReasonType subReason;
        Activities.Entry.Metadata.ReasonType reason;
        Activities.Entry.Metadata.Side side;
        Activities.Entry.Metadata metadata = entry.getMetadata();
        if (metadata == null || (valueOf = metadata.getAmount()) == null) {
            valueOf = BigDecimal.valueOf(0.0d);
        }
        BigDecimal bigDecimal = valueOf;
        Intrinsics.checkNotNull(bigDecimal);
        Activities.Entry.Metadata metadata2 = entry.getMetadata();
        ActivityData.Side convert = (metadata2 == null || (side = metadata2.getSide()) == null) ? null : convert(side);
        Activities.Entry.Metadata metadata3 = entry.getMetadata();
        String instrumentName = metadata3 != null ? metadata3.getInstrumentName() : null;
        Activities.Entry.Metadata metadata4 = entry.getMetadata();
        String instrumentId = metadata4 != null ? metadata4.getInstrumentId() : null;
        Activities.Entry.Metadata metadata5 = entry.getMetadata();
        String isin = metadata5 != null ? metadata5.getIsin() : null;
        Activities.Entry.Metadata metadata6 = entry.getMetadata();
        BigDecimal price = metadata6 != null ? metadata6.getPrice() : null;
        Activities.Entry.Metadata metadata7 = entry.getMetadata();
        BigDecimal quantity = metadata7 != null ? metadata7.getQuantity() : null;
        String date = entry.getDate();
        String portfolioId = entry.getPortfolioId();
        Activities.Entry.Metadata metadata8 = entry.getMetadata();
        Activities.Entry.Metadata.PriceUnit priceUnit2 = metadata8 != null ? metadata8.getPriceUnit() : null;
        int i = priceUnit2 == null ? -1 : WhenMappings.$EnumSwitchMapping$4[priceUnit2.ordinal()];
        if (i != -1) {
            if (i == 1) {
                priceUnit = ActivityData.PriceUnit.Percentage;
                ActivityData.PriceUnit priceUnit3 = priceUnit;
                Activities.Entry.Metadata metadata9 = entry.getMetadata();
                ActivityData.Reason convert2 = (metadata9 != null || (reason = metadata9.getReason()) == null) ? null : convert(reason);
                Activities.Entry.Metadata metadata10 = entry.getMetadata();
                ActivityData.SubReason convert3 = (metadata10 != null || (subReason = metadata10.getSubReason()) == null) ? null : convert(subReason);
                Activities.Entry.Metadata metadata11 = entry.getMetadata();
                String currency = metadata11 == null ? metadata11.getCurrency() : null;
                Activities.Entry.Metadata metadata12 = entry.getMetadata();
                return new ActivityData(bigDecimal, convert, instrumentName, instrumentId, isin, currency, metadata12 != null ? metadata12.getFxRate() : null, price, priceUnit3, quantity, date, portfolioId, convert2, convert3);
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        priceUnit = ActivityData.PriceUnit.Amount;
        ActivityData.PriceUnit priceUnit32 = priceUnit;
        Activities.Entry.Metadata metadata92 = entry.getMetadata();
        if (metadata92 != null) {
        }
        Activities.Entry.Metadata metadata102 = entry.getMetadata();
        if (metadata102 != null) {
        }
        Activities.Entry.Metadata metadata112 = entry.getMetadata();
        if (metadata112 == null) {
        }
        Activities.Entry.Metadata metadata122 = entry.getMetadata();
        return new ActivityData(bigDecimal, convert, instrumentName, instrumentId, isin, currency, metadata122 != null ? metadata122.getFxRate() : null, price, priceUnit32, quantity, date, portfolioId, convert2, convert3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0112. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.moneyfarm.core.interactors.activities.GetActivitiesUseCase] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0149 -> B:19:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01fa -> B:20:0x01fe). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildCorporateActionsEntries(List<Activities.Entry> list, Continuation<? super List<? extends Entry>> continuation) {
        GetActivitiesUseCase$buildCorporateActionsEntries$1 getActivitiesUseCase$buildCorporateActionsEntries$1;
        int i;
        ArrayList arrayList;
        Iterable iterable;
        int i2;
        Iterator it;
        ArrayList arrayList2;
        List<Activities.Entry> list2;
        List list3;
        List list4;
        boolean z;
        List list5;
        Activities.Entry entry;
        int i3;
        ArrayList arrayList3;
        List<Activities.Entry> list6;
        List list7;
        if (continuation instanceof GetActivitiesUseCase$buildCorporateActionsEntries$1) {
            getActivitiesUseCase$buildCorporateActionsEntries$1 = (GetActivitiesUseCase$buildCorporateActionsEntries$1) continuation;
            if ((getActivitiesUseCase$buildCorporateActionsEntries$1.label & Integer.MIN_VALUE) != 0) {
                getActivitiesUseCase$buildCorporateActionsEntries$1.label -= Integer.MIN_VALUE;
                Object obj = getActivitiesUseCase$buildCorporateActionsEntries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getActivitiesUseCase$buildCorporateActionsEntries$1.label;
                int i4 = 3;
                boolean z2 = true;
                int i5 = 0;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList = new ArrayList();
                    List<Activities.Entry> list8 = list;
                    Iterator it2 = list8.iterator();
                    iterable = list8;
                    i2 = 0;
                    it = it2;
                    arrayList2 = arrayList4;
                    list2 = list;
                    if (!it.hasNext()) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int i6 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$1;
                    int i7 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$0;
                    List list9 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$7;
                    Activities.Entry entry2 = (Activities.Entry) getActivitiesUseCase$buildCorporateActionsEntries$1.L$6;
                    Object obj2 = getActivitiesUseCase$buildCorporateActionsEntries$1.L$5;
                    Iterator it3 = (Iterator) getActivitiesUseCase$buildCorporateActionsEntries$1.L$4;
                    Iterable iterable2 = (Iterable) getActivitiesUseCase$buildCorporateActionsEntries$1.L$3;
                    List list10 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$2;
                    ?? r14 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$1;
                    List<Activities.Entry> list11 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    z = true;
                    iterable = iterable2;
                    it = it3;
                    list9.add(new Entry.EntriesGroup.FinalMaturity((CharSequence) obj, convert(entry2)));
                    i2 = i7;
                    arrayList = list10;
                    arrayList2 = r14;
                    list2 = list11;
                } else if (i == 2) {
                    int i8 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$1;
                    int i9 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$0;
                    List list12 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$7;
                    Activities.Entry entry3 = (Activities.Entry) getActivitiesUseCase$buildCorporateActionsEntries$1.L$6;
                    Object obj3 = getActivitiesUseCase$buildCorporateActionsEntries$1.L$5;
                    Iterator it4 = (Iterator) getActivitiesUseCase$buildCorporateActionsEntries$1.L$4;
                    Iterable iterable3 = (Iterable) getActivitiesUseCase$buildCorporateActionsEntries$1.L$3;
                    List list13 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$2;
                    ?? r142 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$1;
                    List<Activities.Entry> list14 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list12.add(new Entry.EntriesGroup.PartialMaturity((CharSequence) obj, convert(entry3)));
                    i2 = i9;
                    arrayList = list13;
                    arrayList2 = r142;
                    list2 = list14;
                    iterable = iterable3;
                    it = it4;
                    z = true;
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i5 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$0;
                        list3 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$3;
                        arrayList = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$2;
                        list4 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$1;
                        ResultKt.throwOnFailure(obj);
                        list3.add(i5, new Entry.EntriesGroup.CorporateActionTrade((CharSequence) obj, convert(list4)));
                        return arrayList;
                    }
                    int i10 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$1;
                    i3 = getActivitiesUseCase$buildCorporateActionsEntries$1.I$0;
                    list7 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$7;
                    entry = (Activities.Entry) getActivitiesUseCase$buildCorporateActionsEntries$1.L$6;
                    Object obj4 = getActivitiesUseCase$buildCorporateActionsEntries$1.L$5;
                    it = (Iterator) getActivitiesUseCase$buildCorporateActionsEntries$1.L$4;
                    iterable = (Iterable) getActivitiesUseCase$buildCorporateActionsEntries$1.L$3;
                    list5 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$2;
                    ?? r15 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$1;
                    list6 = (List) getActivitiesUseCase$buildCorporateActionsEntries$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList3 = r15;
                    list7.add(new Entry.EntriesGroup.EarlyMaturity((CharSequence) obj, convert(entry)));
                    list2 = list6;
                    arrayList2 = arrayList3;
                    z = true;
                    i2 = i3;
                    arrayList = list5;
                }
                z2 = z;
                i4 = 3;
                if (!it.hasNext()) {
                    Object next = it.next();
                    Activities.Entry entry4 = (Activities.Entry) next;
                    Activities.Entry.Metadata metadata = entry4.getMetadata();
                    Activities.Entry.Metadata.SubReasonType subReason = metadata != null ? metadata.getSubReason() : null;
                    switch (subReason == null ? -1 : WhenMappings.$EnumSwitchMapping$5[subReason.ordinal()]) {
                        case -1:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                            z = z2;
                            arrayList2.add(entry4);
                            z2 = z;
                            i4 = 3;
                            if (!it.hasNext()) {
                                if (!arrayList2.isEmpty()) {
                                    String portfolioId = ((Activities.Entry) CollectionsKt.first((List) arrayList2)).getPortfolioId();
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$1 = arrayList2;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$2 = arrayList;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$3 = arrayList;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$4 = null;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$5 = null;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$6 = null;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.L$7 = null;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.I$0 = 0;
                                    getActivitiesUseCase$buildCorporateActionsEntries$1.label = 4;
                                    obj = destinationName(portfolioId, false, getActivitiesUseCase$buildCorporateActionsEntries$1);
                                    if (obj != coroutine_suspended) {
                                        list3 = arrayList;
                                        list4 = arrayList2;
                                        list3.add(i5, new Entry.EntriesGroup.CorporateActionTrade((CharSequence) obj, convert(list4)));
                                    }
                                }
                                return arrayList;
                            }
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            String portfolioId2 = entry4.getPortfolioId();
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$1 = arrayList2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$2 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$4 = it;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$5 = SpillingKt.nullOutSpilledVariable(next);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$6 = entry4;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$7 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$0 = i2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$1 = 0;
                            z = true;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.label = 1;
                            Object destinationName = destinationName(portfolioId2, false, getActivitiesUseCase$buildCorporateActionsEntries$1);
                            if (destinationName != coroutine_suspended) {
                                ArrayList arrayList5 = arrayList2;
                                List<Activities.Entry> list15 = list2;
                                List list16 = arrayList;
                                int i11 = i2;
                                list16.add(new Entry.EntriesGroup.FinalMaturity((CharSequence) destinationName, convert(entry4)));
                                i2 = i11;
                                arrayList = list16;
                                arrayList2 = arrayList5;
                                list2 = list15;
                                z2 = z;
                                i4 = 3;
                                if (!it.hasNext()) {
                                }
                            }
                            break;
                        case 2:
                            String portfolioId3 = entry4.getPortfolioId();
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$1 = arrayList2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$2 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$4 = it;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$5 = SpillingKt.nullOutSpilledVariable(next);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$6 = entry4;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$7 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$0 = i2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$1 = 0;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.label = 2;
                            Object destinationName2 = destinationName(portfolioId3, false, getActivitiesUseCase$buildCorporateActionsEntries$1);
                            if (destinationName2 != coroutine_suspended) {
                                ArrayList arrayList6 = arrayList2;
                                Iterator it5 = it;
                                Iterable iterable4 = iterable;
                                List<Activities.Entry> list17 = list2;
                                List list18 = arrayList;
                                int i12 = i2;
                                list18.add(new Entry.EntriesGroup.PartialMaturity((CharSequence) destinationName2, convert(entry4)));
                                i2 = i12;
                                arrayList = list18;
                                arrayList2 = arrayList6;
                                list2 = list17;
                                iterable = iterable4;
                                it = it5;
                                z = true;
                                z2 = z;
                                i4 = 3;
                                if (!it.hasNext()) {
                                }
                            }
                            break;
                        case 3:
                            String portfolioId4 = entry4.getPortfolioId();
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$1 = arrayList2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$2 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$4 = it;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$5 = SpillingKt.nullOutSpilledVariable(next);
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$6 = entry4;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.L$7 = arrayList;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$0 = i2;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.I$1 = 0;
                            getActivitiesUseCase$buildCorporateActionsEntries$1.label = i4;
                            Object destinationName3 = destinationName(portfolioId4, false, getActivitiesUseCase$buildCorporateActionsEntries$1);
                            if (destinationName3 != coroutine_suspended) {
                                list5 = arrayList;
                                entry = entry4;
                                i3 = i2;
                                arrayList3 = arrayList2;
                                list6 = list2;
                                list7 = list5;
                                obj = destinationName3;
                                list7.add(new Entry.EntriesGroup.EarlyMaturity((CharSequence) obj, convert(entry)));
                                list2 = list6;
                                arrayList2 = arrayList3;
                                z = true;
                                i2 = i3;
                                arrayList = list5;
                                z2 = z;
                                i4 = 3;
                                if (!it.hasNext()) {
                                }
                            }
                            break;
                    }
                }
                return coroutine_suspended;
            }
        }
        getActivitiesUseCase$buildCorporateActionsEntries$1 = new GetActivitiesUseCase$buildCorporateActionsEntries$1(this, continuation);
        Object obj5 = getActivitiesUseCase$buildCorporateActionsEntries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getActivitiesUseCase$buildCorporateActionsEntries$1.label;
        int i42 = 3;
        boolean z22 = true;
        int i52 = 0;
        if (i != 0) {
        }
    }

    private final List<ActivityData> convert(List<Activities.Entry> list) {
        List<Activities.Entry> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(convert((Activities.Entry) it.next()));
        }
        return arrayList;
    }

    private final ActivityData.Side convert(Activities.Entry.Metadata.Side side) {
        int i = side == null ? -1 : WhenMappings.$EnumSwitchMapping$2[side.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return ActivityData.Side.Buy;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return ActivityData.Side.Sell;
    }

    private final ActivityData.Reason convert(Activities.Entry.Metadata.ReasonType reasonType) {
        int i = WhenMappings.$EnumSwitchMapping$3[reasonType.ordinal()];
        if (i == 1) {
            return ActivityData.Reason.MarketOrder;
        }
        if (i == 2) {
            return ActivityData.Reason.Other;
        }
        if (i == 3) {
            return ActivityData.Reason.AssetTransfer;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return ActivityData.Reason.CorporateAction;
    }

    private final ActivityData.SubReason convert(Activities.Entry.Metadata.SubReasonType subReasonType) {
        switch (WhenMappings.$EnumSwitchMapping$5[subReasonType.ordinal()]) {
            case 1:
                return ActivityData.SubReason.Maturity;
            case 2:
                return ActivityData.SubReason.PartialMaturity;
            case 3:
                return ActivityData.SubReason.EarlyMaturity;
            case 4:
                return ActivityData.SubReason.StockSplit;
            case 5:
                return ActivityData.SubReason.ReverseStockSplit;
            case 6:
                return ActivityData.SubReason.Merger;
            case 7:
                return ActivityData.SubReason.CapitalIncrease;
            case 8:
                return ActivityData.SubReason.Delisting;
            case 9:
                return ActivityData.SubReason.RepurchaseOffer;
            case 10:
                return ActivityData.SubReason.TenderOffer;
            case 11:
                return ActivityData.SubReason.BonusIssue;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
