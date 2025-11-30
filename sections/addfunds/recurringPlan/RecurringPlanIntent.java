package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.ActiveRecurringPayment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanIntent.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0082\u0001\u000e\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "", "OpenRecurringOrderPage", "AddInvestment", "SetPayment", "GenericAddFunds", "ManageRecurringPayment", "BannerUpdate", "DismissBottomSheet", "SelectPaymentBottomSheet", "ShowCancelBottomSheet", "CancelPayment", "AdjustPaymentAmount", "EditPlanPeriod", "CreatePortfolio", "NavigateToSeeMore", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$AddInvestment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$AdjustPaymentAmount;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$BannerUpdate;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$CancelPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$CreatePortfolio;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$DismissBottomSheet;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$EditPlanPeriod;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$GenericAddFunds;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$ManageRecurringPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$NavigateToSeeMore;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$OpenRecurringOrderPage;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$SelectPaymentBottomSheet;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$SetPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$ShowCancelBottomSheet;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface RecurringPlanIntent {

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$OpenRecurringOrderPage;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "instrumentId", "", "portfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInstrumentId", "()Ljava/lang/String;", "getPortfolioId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenRecurringOrderPage implements RecurringPlanIntent {
        public static final int $stable = 0;
        private final String instrumentId;
        private final String portfolioId;

        public static /* synthetic */ OpenRecurringOrderPage copy$default(OpenRecurringOrderPage openRecurringOrderPage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openRecurringOrderPage.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = openRecurringOrderPage.portfolioId;
            }
            return openRecurringOrderPage.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final OpenRecurringOrderPage copy(String instrumentId, String portfolioId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new OpenRecurringOrderPage(instrumentId, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenRecurringOrderPage)) {
                return false;
            }
            OpenRecurringOrderPage openRecurringOrderPage = (OpenRecurringOrderPage) other;
            return Intrinsics.areEqual(this.instrumentId, openRecurringOrderPage.instrumentId) && Intrinsics.areEqual(this.portfolioId, openRecurringOrderPage.portfolioId);
        }

        public int hashCode() {
            return (this.instrumentId.hashCode() * 31) + this.portfolioId.hashCode();
        }

        public String toString() {
            return "OpenRecurringOrderPage(instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ")";
        }

        public OpenRecurringOrderPage(String instrumentId, String portfolioId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.instrumentId = instrumentId;
            this.portfolioId = portfolioId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$AddInvestment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AddInvestment implements RecurringPlanIntent {
        public static final int $stable = 0;
        private final String portfolioId;

        public static /* synthetic */ AddInvestment copy$default(AddInvestment addInvestment, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = addInvestment.portfolioId;
            }
            return addInvestment.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final AddInvestment copy(String portfolioId) {
            return new AddInvestment(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddInvestment) && Intrinsics.areEqual(this.portfolioId, ((AddInvestment) other).portfolioId);
        }

        public int hashCode() {
            String str = this.portfolioId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "AddInvestment(portfolioId=" + this.portfolioId + ")";
        }

        public AddInvestment(String str) {
            this.portfolioId = str;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$SetPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "portfolioId", "", "recurringPlanDay", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;ILjava/math/BigDecimal;)V", "getPortfolioId", "()Ljava/lang/String;", "getRecurringPlanDay", "()I", "getAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SetPayment implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final BigDecimal amount;
        private final String portfolioId;
        private final int recurringPlanDay;

        public static /* synthetic */ SetPayment copy$default(SetPayment setPayment, String str, int i, BigDecimal bigDecimal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setPayment.portfolioId;
            }
            if ((i2 & 2) != 0) {
                i = setPayment.recurringPlanDay;
            }
            if ((i2 & 4) != 0) {
                bigDecimal = setPayment.amount;
            }
            return setPayment.copy(str, i, bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getRecurringPlanDay() {
            return this.recurringPlanDay;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final SetPayment copy(String portfolioId, int recurringPlanDay, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new SetPayment(portfolioId, recurringPlanDay, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetPayment)) {
                return false;
            }
            SetPayment setPayment = (SetPayment) other;
            return Intrinsics.areEqual(this.portfolioId, setPayment.portfolioId) && this.recurringPlanDay == setPayment.recurringPlanDay && Intrinsics.areEqual(this.amount, setPayment.amount);
        }

        public int hashCode() {
            return (((this.portfolioId.hashCode() * 31) + Integer.hashCode(this.recurringPlanDay)) * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "SetPayment(portfolioId=" + this.portfolioId + ", recurringPlanDay=" + this.recurringPlanDay + ", amount=" + this.amount + ")";
        }

        public SetPayment(String portfolioId, int i, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.portfolioId = portfolioId;
            this.recurringPlanDay = i;
            this.amount = amount;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final int getRecurringPlanDay() {
            return this.recurringPlanDay;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$GenericAddFunds;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GenericAddFunds implements RecurringPlanIntent {
        public static final int $stable = 0;
        private final String portfolioId;

        public static /* synthetic */ GenericAddFunds copy$default(GenericAddFunds genericAddFunds, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = genericAddFunds.portfolioId;
            }
            return genericAddFunds.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final GenericAddFunds copy(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new GenericAddFunds(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenericAddFunds) && Intrinsics.areEqual(this.portfolioId, ((GenericAddFunds) other).portfolioId);
        }

        public int hashCode() {
            return this.portfolioId.hashCode();
        }

        public String toString() {
            return "GenericAddFunds(portfolioId=" + this.portfolioId + ")";
        }

        public GenericAddFunds(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$ManageRecurringPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "activeRecurringPayment", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "payments", "", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;Ljava/util/List;)V", "getActiveRecurringPayment", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getPayments", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ManageRecurringPayment implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final ActiveRecurringPayment activeRecurringPayment;
        private final List<ActiveRecurringPayment> payments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ManageRecurringPayment copy$default(ManageRecurringPayment manageRecurringPayment, ActiveRecurringPayment activeRecurringPayment, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                activeRecurringPayment = manageRecurringPayment.activeRecurringPayment;
            }
            if ((i & 2) != 0) {
                list = manageRecurringPayment.payments;
            }
            return manageRecurringPayment.copy(activeRecurringPayment, list);
        }

        /* renamed from: component1, reason: from getter */
        public final ActiveRecurringPayment getActiveRecurringPayment() {
            return this.activeRecurringPayment;
        }

        public final List<ActiveRecurringPayment> component2() {
            return this.payments;
        }

        public final ManageRecurringPayment copy(ActiveRecurringPayment activeRecurringPayment, List<? extends ActiveRecurringPayment> payments) {
            Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
            Intrinsics.checkNotNullParameter(payments, "payments");
            return new ManageRecurringPayment(activeRecurringPayment, payments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageRecurringPayment)) {
                return false;
            }
            ManageRecurringPayment manageRecurringPayment = (ManageRecurringPayment) other;
            return Intrinsics.areEqual(this.activeRecurringPayment, manageRecurringPayment.activeRecurringPayment) && Intrinsics.areEqual(this.payments, manageRecurringPayment.payments);
        }

        public int hashCode() {
            return (this.activeRecurringPayment.hashCode() * 31) + this.payments.hashCode();
        }

        public String toString() {
            return "ManageRecurringPayment(activeRecurringPayment=" + this.activeRecurringPayment + ", payments=" + this.payments + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ManageRecurringPayment(ActiveRecurringPayment activeRecurringPayment, List<? extends ActiveRecurringPayment> payments) {
            Intrinsics.checkNotNullParameter(activeRecurringPayment, "activeRecurringPayment");
            Intrinsics.checkNotNullParameter(payments, "payments");
            this.activeRecurringPayment = activeRecurringPayment;
            this.payments = payments;
        }

        public final ActiveRecurringPayment getActiveRecurringPayment() {
            return this.activeRecurringPayment;
        }

        public final List<ActiveRecurringPayment> getPayments() {
            return this.payments;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$BannerUpdate;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "payments", "", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "<init>", "(Ljava/util/List;)V", "getPayments", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BannerUpdate implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final List<ActiveRecurringPayment> payments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerUpdate copy$default(BannerUpdate bannerUpdate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bannerUpdate.payments;
            }
            return bannerUpdate.copy(list);
        }

        public final List<ActiveRecurringPayment> component1() {
            return this.payments;
        }

        public final BannerUpdate copy(List<? extends ActiveRecurringPayment> payments) {
            Intrinsics.checkNotNullParameter(payments, "payments");
            return new BannerUpdate(payments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BannerUpdate) && Intrinsics.areEqual(this.payments, ((BannerUpdate) other).payments);
        }

        public int hashCode() {
            return this.payments.hashCode();
        }

        public String toString() {
            return "BannerUpdate(payments=" + this.payments + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BannerUpdate(List<? extends ActiveRecurringPayment> payments) {
            Intrinsics.checkNotNullParameter(payments, "payments");
            this.payments = payments;
        }

        public final List<ActiveRecurringPayment> getPayments() {
            return this.payments;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$DismissBottomSheet;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DismissBottomSheet implements RecurringPlanIntent {
        public static final int $stable = 0;
        public static final DismissBottomSheet INSTANCE = new DismissBottomSheet();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DismissBottomSheet)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1123412444;
        }

        public String toString() {
            return "DismissBottomSheet";
        }

        private DismissBottomSheet() {
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$SelectPaymentBottomSheet;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "item", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)V", "getItem", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SelectPaymentBottomSheet implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final ActiveRecurringPayment item;

        public static /* synthetic */ SelectPaymentBottomSheet copy$default(SelectPaymentBottomSheet selectPaymentBottomSheet, ActiveRecurringPayment activeRecurringPayment, int i, Object obj) {
            if ((i & 1) != 0) {
                activeRecurringPayment = selectPaymentBottomSheet.item;
            }
            return selectPaymentBottomSheet.copy(activeRecurringPayment);
        }

        /* renamed from: component1, reason: from getter */
        public final ActiveRecurringPayment getItem() {
            return this.item;
        }

        public final SelectPaymentBottomSheet copy(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new SelectPaymentBottomSheet(item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectPaymentBottomSheet) && Intrinsics.areEqual(this.item, ((SelectPaymentBottomSheet) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "SelectPaymentBottomSheet(item=" + this.item + ")";
        }

        public SelectPaymentBottomSheet(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public final ActiveRecurringPayment getItem() {
            return this.item;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$ShowCancelBottomSheet;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "item", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)V", "getItem", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ShowCancelBottomSheet implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final ActiveRecurringPayment item;

        public static /* synthetic */ ShowCancelBottomSheet copy$default(ShowCancelBottomSheet showCancelBottomSheet, ActiveRecurringPayment activeRecurringPayment, int i, Object obj) {
            if ((i & 1) != 0) {
                activeRecurringPayment = showCancelBottomSheet.item;
            }
            return showCancelBottomSheet.copy(activeRecurringPayment);
        }

        /* renamed from: component1, reason: from getter */
        public final ActiveRecurringPayment getItem() {
            return this.item;
        }

        public final ShowCancelBottomSheet copy(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new ShowCancelBottomSheet(item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowCancelBottomSheet) && Intrinsics.areEqual(this.item, ((ShowCancelBottomSheet) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "ShowCancelBottomSheet(item=" + this.item + ")";
        }

        public ShowCancelBottomSheet(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public final ActiveRecurringPayment getItem() {
            return this.item;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$CancelPayment;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "item", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)V", "getItem", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelPayment implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final ActiveRecurringPayment item;

        public static /* synthetic */ CancelPayment copy$default(CancelPayment cancelPayment, ActiveRecurringPayment activeRecurringPayment, int i, Object obj) {
            if ((i & 1) != 0) {
                activeRecurringPayment = cancelPayment.item;
            }
            return cancelPayment.copy(activeRecurringPayment);
        }

        /* renamed from: component1, reason: from getter */
        public final ActiveRecurringPayment getItem() {
            return this.item;
        }

        public final CancelPayment copy(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new CancelPayment(item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelPayment) && Intrinsics.areEqual(this.item, ((CancelPayment) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "CancelPayment(item=" + this.item + ")";
        }

        public CancelPayment(ActiveRecurringPayment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public final ActiveRecurringPayment getItem() {
            return this.item;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$AdjustPaymentAmount;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "item", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "portfolioId", "", "portfolioName", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "recurringAmount", "paymentTotalAmount", "<init>", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getItem", "()Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getAmount", "()Ljava/math/BigDecimal;", "getRecurringAmount", "getPaymentTotalAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AdjustPaymentAmount implements RecurringPlanIntent {
        public static final int $stable = 8;
        private final BigDecimal amount;
        private final ActiveRecurringPayment item;
        private final BigDecimal paymentTotalAmount;
        private final String portfolioId;
        private final String portfolioName;
        private final BigDecimal recurringAmount;

        public static /* synthetic */ AdjustPaymentAmount copy$default(AdjustPaymentAmount adjustPaymentAmount, ActiveRecurringPayment activeRecurringPayment, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
            if ((i & 1) != 0) {
                activeRecurringPayment = adjustPaymentAmount.item;
            }
            if ((i & 2) != 0) {
                str = adjustPaymentAmount.portfolioId;
            }
            if ((i & 4) != 0) {
                str2 = adjustPaymentAmount.portfolioName;
            }
            if ((i & 8) != 0) {
                bigDecimal = adjustPaymentAmount.amount;
            }
            if ((i & 16) != 0) {
                bigDecimal2 = adjustPaymentAmount.recurringAmount;
            }
            if ((i & 32) != 0) {
                bigDecimal3 = adjustPaymentAmount.paymentTotalAmount;
            }
            BigDecimal bigDecimal4 = bigDecimal2;
            BigDecimal bigDecimal5 = bigDecimal3;
            return adjustPaymentAmount.copy(activeRecurringPayment, str, str2, bigDecimal, bigDecimal4, bigDecimal5);
        }

        /* renamed from: component1, reason: from getter */
        public final ActiveRecurringPayment getItem() {
            return this.item;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component4, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component5, reason: from getter */
        public final BigDecimal getRecurringAmount() {
            return this.recurringAmount;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getPaymentTotalAmount() {
            return this.paymentTotalAmount;
        }

        public final AdjustPaymentAmount copy(ActiveRecurringPayment item, String portfolioId, String portfolioName, BigDecimal amount, BigDecimal recurringAmount, BigDecimal paymentTotalAmount) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(recurringAmount, "recurringAmount");
            Intrinsics.checkNotNullParameter(paymentTotalAmount, "paymentTotalAmount");
            return new AdjustPaymentAmount(item, portfolioId, portfolioName, amount, recurringAmount, paymentTotalAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdjustPaymentAmount)) {
                return false;
            }
            AdjustPaymentAmount adjustPaymentAmount = (AdjustPaymentAmount) other;
            return Intrinsics.areEqual(this.item, adjustPaymentAmount.item) && Intrinsics.areEqual(this.portfolioId, adjustPaymentAmount.portfolioId) && Intrinsics.areEqual(this.portfolioName, adjustPaymentAmount.portfolioName) && Intrinsics.areEqual(this.amount, adjustPaymentAmount.amount) && Intrinsics.areEqual(this.recurringAmount, adjustPaymentAmount.recurringAmount) && Intrinsics.areEqual(this.paymentTotalAmount, adjustPaymentAmount.paymentTotalAmount);
        }

        public int hashCode() {
            return (((((((((this.item.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.recurringAmount.hashCode()) * 31) + this.paymentTotalAmount.hashCode();
        }

        public String toString() {
            return "AdjustPaymentAmount(item=" + this.item + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", amount=" + this.amount + ", recurringAmount=" + this.recurringAmount + ", paymentTotalAmount=" + this.paymentTotalAmount + ")";
        }

        public AdjustPaymentAmount(ActiveRecurringPayment item, String portfolioId, String portfolioName, BigDecimal amount, BigDecimal recurringAmount, BigDecimal paymentTotalAmount) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(recurringAmount, "recurringAmount");
            Intrinsics.checkNotNullParameter(paymentTotalAmount, "paymentTotalAmount");
            this.item = item;
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.amount = amount;
            this.recurringAmount = recurringAmount;
            this.paymentTotalAmount = paymentTotalAmount;
        }

        public final ActiveRecurringPayment getItem() {
            return this.item;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final BigDecimal getRecurringAmount() {
            return this.recurringAmount;
        }

        public final BigDecimal getPaymentTotalAmount() {
            return this.paymentTotalAmount;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$EditPlanPeriod;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "portfolioId", "", "dayOfMonth", "", "<init>", "(Ljava/lang/String;I)V", "getPortfolioId", "()Ljava/lang/String;", "getDayOfMonth", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EditPlanPeriod implements RecurringPlanIntent {
        public static final int $stable = 0;
        private final int dayOfMonth;
        private final String portfolioId;

        public static /* synthetic */ EditPlanPeriod copy$default(EditPlanPeriod editPlanPeriod, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = editPlanPeriod.portfolioId;
            }
            if ((i2 & 2) != 0) {
                i = editPlanPeriod.dayOfMonth;
            }
            return editPlanPeriod.copy(str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        public final EditPlanPeriod copy(String portfolioId, int dayOfMonth) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new EditPlanPeriod(portfolioId, dayOfMonth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditPlanPeriod)) {
                return false;
            }
            EditPlanPeriod editPlanPeriod = (EditPlanPeriod) other;
            return Intrinsics.areEqual(this.portfolioId, editPlanPeriod.portfolioId) && this.dayOfMonth == editPlanPeriod.dayOfMonth;
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + Integer.hashCode(this.dayOfMonth);
        }

        public String toString() {
            return "EditPlanPeriod(portfolioId=" + this.portfolioId + ", dayOfMonth=" + this.dayOfMonth + ")";
        }

        public EditPlanPeriod(String portfolioId, int i) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
            this.dayOfMonth = i;
        }

        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$CreatePortfolio;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CreatePortfolio implements RecurringPlanIntent {
        public static final int $stable = 0;
        public static final CreatePortfolio INSTANCE = new CreatePortfolio();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreatePortfolio)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 339984594;
        }

        public String toString() {
            return "CreatePortfolio";
        }

        private CreatePortfolio() {
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent$NavigateToSeeMore;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateToSeeMore implements RecurringPlanIntent {
        public static final int $stable = 0;
        public static final NavigateToSeeMore INSTANCE = new NavigateToSeeMore();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToSeeMore)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1498397826;
        }

        public String toString() {
            return "NavigateToSeeMore";
        }

        private NavigateToSeeMore() {
        }
    }
}
