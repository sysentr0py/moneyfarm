package com.moneyfarm.sections.account.fundingdetails.actions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsState.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "", "<init>", "()V", "FundingDetailsList", "PensionTransfers", "RecurringContributions", "BankAccounts", "Withdrawals", "Error", "Empty", "RequestedIsaTransfers", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$BankAccounts;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Empty;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Error;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$FundingDetailsList;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$PensionTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RecurringContributions;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RequestedIsaTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Withdrawals;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class FundingDetailsState {
    public static final int $stable = 0;

    public /* synthetic */ FundingDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FundingDetailsState() {
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$FundingDetailsList;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FundingDetailsList extends FundingDetailsState {
        public static final int $stable = 0;
        public static final FundingDetailsList INSTANCE = new FundingDetailsList();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FundingDetailsList)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 693529507;
        }

        public String toString() {
            return "FundingDetailsList";
        }

        private FundingDetailsList() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$PensionTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "fctTransfers", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "sippTransfers", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "sippApplicationId", "", "loading", "", "ctaClick", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLcom/moneyfarm/router/AppRoute;)V", "getFctTransfers", "()Ljava/util/List;", "getSippTransfers", "getSippApplicationId", "()Ljava/lang/String;", "getLoading", "()Z", "getCtaClick", "()Lcom/moneyfarm/router/AppRoute;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PensionTransfers extends FundingDetailsState {
        public static final int $stable = 8;
        private final AppRoute ctaClick;
        private final List<FindCheckTransferEntity> fctTransfers;
        private final boolean loading;
        private final String sippApplicationId;
        private final List<TransferEntity> sippTransfers;

        public static /* synthetic */ PensionTransfers copy$default(PensionTransfers pensionTransfers, List list, List list2, String str, boolean z, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pensionTransfers.fctTransfers;
            }
            if ((i & 2) != 0) {
                list2 = pensionTransfers.sippTransfers;
            }
            if ((i & 4) != 0) {
                str = pensionTransfers.sippApplicationId;
            }
            if ((i & 8) != 0) {
                z = pensionTransfers.loading;
            }
            if ((i & 16) != 0) {
                appRoute = pensionTransfers.ctaClick;
            }
            AppRoute appRoute2 = appRoute;
            String str2 = str;
            return pensionTransfers.copy(list, list2, str2, z, appRoute2);
        }

        public final List<FindCheckTransferEntity> component1() {
            return this.fctTransfers;
        }

        public final List<TransferEntity> component2() {
            return this.sippTransfers;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSippApplicationId() {
            return this.sippApplicationId;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component5, reason: from getter */
        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final PensionTransfers copy(List<FindCheckTransferEntity> fctTransfers, List<TransferEntity> sippTransfers, String sippApplicationId, boolean loading, AppRoute ctaClick) {
            Intrinsics.checkNotNullParameter(fctTransfers, "fctTransfers");
            Intrinsics.checkNotNullParameter(sippTransfers, "sippTransfers");
            return new PensionTransfers(fctTransfers, sippTransfers, sippApplicationId, loading, ctaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionTransfers)) {
                return false;
            }
            PensionTransfers pensionTransfers = (PensionTransfers) other;
            return Intrinsics.areEqual(this.fctTransfers, pensionTransfers.fctTransfers) && Intrinsics.areEqual(this.sippTransfers, pensionTransfers.sippTransfers) && Intrinsics.areEqual(this.sippApplicationId, pensionTransfers.sippApplicationId) && this.loading == pensionTransfers.loading && Intrinsics.areEqual(this.ctaClick, pensionTransfers.ctaClick);
        }

        public int hashCode() {
            int hashCode = ((this.fctTransfers.hashCode() * 31) + this.sippTransfers.hashCode()) * 31;
            String str = this.sippApplicationId;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.loading)) * 31;
            AppRoute appRoute = this.ctaClick;
            return hashCode2 + (appRoute != null ? appRoute.hashCode() : 0);
        }

        public String toString() {
            return "PensionTransfers(fctTransfers=" + this.fctTransfers + ", sippTransfers=" + this.sippTransfers + ", sippApplicationId=" + this.sippApplicationId + ", loading=" + this.loading + ", ctaClick=" + this.ctaClick + ")";
        }

        public final List<FindCheckTransferEntity> getFctTransfers() {
            return this.fctTransfers;
        }

        public final List<TransferEntity> getSippTransfers() {
            return this.sippTransfers;
        }

        public final String getSippApplicationId() {
            return this.sippApplicationId;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PensionTransfers(List<FindCheckTransferEntity> fctTransfers, List<TransferEntity> sippTransfers, String str, boolean z, AppRoute appRoute) {
            super(null);
            Intrinsics.checkNotNullParameter(fctTransfers, "fctTransfers");
            Intrinsics.checkNotNullParameter(sippTransfers, "sippTransfers");
            this.fctTransfers = fctTransfers;
            this.sippTransfers = sippTransfers;
            this.sippApplicationId = str;
            this.loading = z;
            this.ctaClick = appRoute;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RecurringContributions;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "recurringContributions", "", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "loading", "", "ctaClick", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Ljava/util/List;ZLcom/moneyfarm/router/AppRoute;)V", "getRecurringContributions", "()Ljava/util/List;", "getLoading", "()Z", "getCtaClick", "()Lcom/moneyfarm/router/AppRoute;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RecurringContributions extends FundingDetailsState {
        public static final int $stable = 8;
        private final AppRoute ctaClick;
        private final boolean loading;
        private final List<RecurringPaymentEntity> recurringContributions;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecurringContributions copy$default(RecurringContributions recurringContributions, List list, boolean z, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                list = recurringContributions.recurringContributions;
            }
            if ((i & 2) != 0) {
                z = recurringContributions.loading;
            }
            if ((i & 4) != 0) {
                appRoute = recurringContributions.ctaClick;
            }
            return recurringContributions.copy(list, z, appRoute);
        }

        public final List<RecurringPaymentEntity> component1() {
            return this.recurringContributions;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component3, reason: from getter */
        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final RecurringContributions copy(List<RecurringPaymentEntity> recurringContributions, boolean loading, AppRoute ctaClick) {
            Intrinsics.checkNotNullParameter(recurringContributions, "recurringContributions");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            return new RecurringContributions(recurringContributions, loading, ctaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecurringContributions)) {
                return false;
            }
            RecurringContributions recurringContributions = (RecurringContributions) other;
            return Intrinsics.areEqual(this.recurringContributions, recurringContributions.recurringContributions) && this.loading == recurringContributions.loading && Intrinsics.areEqual(this.ctaClick, recurringContributions.ctaClick);
        }

        public int hashCode() {
            return (((this.recurringContributions.hashCode() * 31) + Boolean.hashCode(this.loading)) * 31) + this.ctaClick.hashCode();
        }

        public String toString() {
            return "RecurringContributions(recurringContributions=" + this.recurringContributions + ", loading=" + this.loading + ", ctaClick=" + this.ctaClick + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecurringContributions(List<RecurringPaymentEntity> recurringContributions, boolean z, AppRoute ctaClick) {
            super(null);
            Intrinsics.checkNotNullParameter(recurringContributions, "recurringContributions");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            this.recurringContributions = recurringContributions;
            this.loading = z;
            this.ctaClick = ctaClick;
        }

        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<RecurringPaymentEntity> getRecurringContributions() {
            return this.recurringContributions;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$BankAccounts;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "bankAccounts", "", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", FirebaseAnalytics.Param.DESTINATION, "", "loading", "", "ctaClick", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Ljava/util/List;Ljava/lang/String;ZLcom/moneyfarm/router/AppRoute;)V", "getBankAccounts", "()Ljava/util/List;", "getDestination", "()Ljava/lang/String;", "getLoading", "()Z", "getCtaClick", "()Lcom/moneyfarm/router/AppRoute;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BankAccounts extends FundingDetailsState {
        public static final int $stable = 8;
        private final List<BankAccountEntity> bankAccounts;
        private final AppRoute ctaClick;
        private final String destination;
        private final boolean loading;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BankAccounts copy$default(BankAccounts bankAccounts, List list, String str, boolean z, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bankAccounts.bankAccounts;
            }
            if ((i & 2) != 0) {
                str = bankAccounts.destination;
            }
            if ((i & 4) != 0) {
                z = bankAccounts.loading;
            }
            if ((i & 8) != 0) {
                appRoute = bankAccounts.ctaClick;
            }
            return bankAccounts.copy(list, str, z, appRoute);
        }

        public final List<BankAccountEntity> component1() {
            return this.bankAccounts;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component4, reason: from getter */
        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final BankAccounts copy(List<? extends BankAccountEntity> bankAccounts, String destination, boolean loading, AppRoute ctaClick) {
            Intrinsics.checkNotNullParameter(bankAccounts, "bankAccounts");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            return new BankAccounts(bankAccounts, destination, loading, ctaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BankAccounts)) {
                return false;
            }
            BankAccounts bankAccounts = (BankAccounts) other;
            return Intrinsics.areEqual(this.bankAccounts, bankAccounts.bankAccounts) && Intrinsics.areEqual(this.destination, bankAccounts.destination) && this.loading == bankAccounts.loading && Intrinsics.areEqual(this.ctaClick, bankAccounts.ctaClick);
        }

        public int hashCode() {
            int hashCode = this.bankAccounts.hashCode() * 31;
            String str = this.destination;
            return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.loading)) * 31) + this.ctaClick.hashCode();
        }

        public String toString() {
            return "BankAccounts(bankAccounts=" + this.bankAccounts + ", destination=" + this.destination + ", loading=" + this.loading + ", ctaClick=" + this.ctaClick + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BankAccounts(List<? extends BankAccountEntity> bankAccounts, String str, boolean z, AppRoute ctaClick) {
            super(null);
            Intrinsics.checkNotNullParameter(bankAccounts, "bankAccounts");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            this.bankAccounts = bankAccounts;
            this.destination = str;
            this.loading = z;
            this.ctaClick = ctaClick;
        }

        public final List<BankAccountEntity> getBankAccounts() {
            return this.bankAccounts;
        }

        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final String getDestination() {
            return this.destination;
        }

        public final boolean getLoading() {
            return this.loading;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Withdrawals;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "withdrawals", "", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "loading", "", "ctaClick", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Ljava/util/List;ZLcom/moneyfarm/router/AppRoute;)V", "getWithdrawals", "()Ljava/util/List;", "getLoading", "()Z", "getCtaClick", "()Lcom/moneyfarm/router/AppRoute;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Withdrawals extends FundingDetailsState {
        public static final int $stable = 8;
        private final AppRoute ctaClick;
        private final boolean loading;
        private final List<WithdrawalEntity> withdrawals;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Withdrawals copy$default(Withdrawals withdrawals, List list, boolean z, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                list = withdrawals.withdrawals;
            }
            if ((i & 2) != 0) {
                z = withdrawals.loading;
            }
            if ((i & 4) != 0) {
                appRoute = withdrawals.ctaClick;
            }
            return withdrawals.copy(list, z, appRoute);
        }

        public final List<WithdrawalEntity> component1() {
            return this.withdrawals;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component3, reason: from getter */
        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final Withdrawals copy(List<WithdrawalEntity> withdrawals, boolean loading, AppRoute ctaClick) {
            Intrinsics.checkNotNullParameter(withdrawals, "withdrawals");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            return new Withdrawals(withdrawals, loading, ctaClick);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Withdrawals)) {
                return false;
            }
            Withdrawals withdrawals = (Withdrawals) other;
            return Intrinsics.areEqual(this.withdrawals, withdrawals.withdrawals) && this.loading == withdrawals.loading && Intrinsics.areEqual(this.ctaClick, withdrawals.ctaClick);
        }

        public int hashCode() {
            return (((this.withdrawals.hashCode() * 31) + Boolean.hashCode(this.loading)) * 31) + this.ctaClick.hashCode();
        }

        public String toString() {
            return "Withdrawals(withdrawals=" + this.withdrawals + ", loading=" + this.loading + ", ctaClick=" + this.ctaClick + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Withdrawals(List<WithdrawalEntity> withdrawals, boolean z, AppRoute ctaClick) {
            super(null);
            Intrinsics.checkNotNullParameter(withdrawals, "withdrawals");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            this.withdrawals = withdrawals;
            this.loading = z;
            this.ctaClick = ctaClick;
        }

        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<WithdrawalEntity> getWithdrawals() {
            return this.withdrawals;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Error;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "userIntent", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "(Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;)V", "getUserIntent", "()Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends FundingDetailsState {
        public static final int $stable = 0;
        private final FundingDetailsIntent userIntent;

        public static /* synthetic */ Error copy$default(Error error, FundingDetailsIntent fundingDetailsIntent, int i, Object obj) {
            if ((i & 1) != 0) {
                fundingDetailsIntent = error.userIntent;
            }
            return error.copy(fundingDetailsIntent);
        }

        /* renamed from: component1, reason: from getter */
        public final FundingDetailsIntent getUserIntent() {
            return this.userIntent;
        }

        public final Error copy(FundingDetailsIntent userIntent) {
            Intrinsics.checkNotNullParameter(userIntent, "userIntent");
            return new Error(userIntent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.userIntent, ((Error) other).userIntent);
        }

        public int hashCode() {
            return this.userIntent.hashCode();
        }

        public String toString() {
            return "Error(userIntent=" + this.userIntent + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(FundingDetailsIntent userIntent) {
            super(null);
            Intrinsics.checkNotNullParameter(userIntent, "userIntent");
            this.userIntent = userIntent;
        }

        public final FundingDetailsIntent getUserIntent() {
            return this.userIntent;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003JD\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Empty;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "text", "cta", "ctaClick", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/router/AppRoute;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getText-JxLJQgU", "getCta-JxLJQgU", "getCtaClick", "()Lcom/moneyfarm/router/AppRoute;", "component1", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "component4", "component4-JxLJQgU", "component5", "copy", "copy-VK4eJtA", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/router/AppRoute;)Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$Empty;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Empty extends FundingDetailsState {
        public static final int $stable = 8;
        private final String cta;
        private final AppRoute ctaClick;
        private final IconInterface icon;
        private final String text;
        private final String title;

        public /* synthetic */ Empty(IconInterface iconInterface, String str, String str2, String str3, AppRoute appRoute, DefaultConstructorMarker defaultConstructorMarker) {
            this(iconInterface, str, str2, str3, appRoute);
        }

        /* renamed from: copy-VK4eJtA$default, reason: not valid java name */
        public static /* synthetic */ Empty m18020copyVK4eJtA$default(Empty empty, IconInterface iconInterface, String str, String str2, String str3, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                iconInterface = empty.icon;
            }
            if ((i & 2) != 0) {
                str = empty.title;
            }
            if ((i & 4) != 0) {
                str2 = empty.text;
            }
            if ((i & 8) != 0) {
                str3 = empty.cta;
            }
            if ((i & 16) != 0) {
                appRoute = empty.ctaClick;
            }
            AppRoute appRoute2 = appRoute;
            String str4 = str2;
            return empty.m18024copyVK4eJtA(iconInterface, str, str4, str3, appRoute2);
        }

        /* renamed from: component1, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
        public final String getCta() {
            return this.cta;
        }

        /* renamed from: component5, reason: from getter */
        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        /* renamed from: copy-VK4eJtA, reason: not valid java name */
        public final Empty m18024copyVK4eJtA(IconInterface icon, String title, String text, String cta, AppRoute ctaClick) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new Empty(icon, title, text, cta, ctaClick, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Empty)) {
                return false;
            }
            Empty empty = (Empty) other;
            return Intrinsics.areEqual(this.icon, empty.icon) && MfSSmithersKey.m12706equalsimpl0(this.title, empty.title) && MfSSmithersKey.m12706equalsimpl0(this.text, empty.text) && MfSSmithersKey.m12706equalsimpl0(this.cta, empty.cta) && Intrinsics.areEqual(this.ctaClick, empty.ctaClick);
        }

        public int hashCode() {
            int hashCode = ((((((this.icon.hashCode() * 31) + MfSSmithersKey.m12707hashCodeimpl(this.title)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.text)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.cta)) * 31;
            AppRoute appRoute = this.ctaClick;
            return hashCode + (appRoute == null ? 0 : appRoute.hashCode());
        }

        public String toString() {
            return "Empty(icon=" + this.icon + ", title=" + MfSSmithersKey.m12708toStringimpl(this.title) + ", text=" + MfSSmithersKey.m12708toStringimpl(this.text) + ", cta=" + MfSSmithersKey.m12708toStringimpl(this.cta) + ", ctaClick=" + this.ctaClick + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Empty(IconInterface icon, String title, String text, String cta, AppRoute appRoute) {
            super(null);
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.icon = icon;
            this.title = title;
            this.text = text;
            this.cta = cta;
            this.ctaClick = appRoute;
        }

        /* renamed from: getCta-JxLJQgU, reason: not valid java name */
        public final String m18025getCtaJxLJQgU() {
            return this.cta;
        }

        public final AppRoute getCtaClick() {
            return this.ctaClick;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: getText-JxLJQgU, reason: not valid java name */
        public final String m18026getTextJxLJQgU() {
            return this.text;
        }

        /* renamed from: getTitle-JxLJQgU, reason: not valid java name */
        public final String m18027getTitleJxLJQgU() {
            return this.title;
        }
    }

    /* compiled from: FundingDetailsState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState$RequestedIsaTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "loading", "", "transfers", "", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", "<init>", "(ZLjava/util/List;)V", "getLoading", "()Z", "getTransfers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RequestedIsaTransfers extends FundingDetailsState {
        public static final int $stable = 8;
        private final boolean loading;
        private final List<TransferIsaResponseEntity> transfers;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestedIsaTransfers copy$default(RequestedIsaTransfers requestedIsaTransfers, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = requestedIsaTransfers.loading;
            }
            if ((i & 2) != 0) {
                list = requestedIsaTransfers.transfers;
            }
            return requestedIsaTransfers.copy(z, list);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final List<TransferIsaResponseEntity> component2() {
            return this.transfers;
        }

        public final RequestedIsaTransfers copy(boolean loading, List<TransferIsaResponseEntity> transfers) {
            Intrinsics.checkNotNullParameter(transfers, "transfers");
            return new RequestedIsaTransfers(loading, transfers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestedIsaTransfers)) {
                return false;
            }
            RequestedIsaTransfers requestedIsaTransfers = (RequestedIsaTransfers) other;
            return this.loading == requestedIsaTransfers.loading && Intrinsics.areEqual(this.transfers, requestedIsaTransfers.transfers);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.loading) * 31) + this.transfers.hashCode();
        }

        public String toString() {
            return "RequestedIsaTransfers(loading=" + this.loading + ", transfers=" + this.transfers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestedIsaTransfers(boolean z, List<TransferIsaResponseEntity> transfers) {
            super(null);
            Intrinsics.checkNotNullParameter(transfers, "transfers");
            this.loading = z;
            this.transfers = transfers;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<TransferIsaResponseEntity> getTransfers() {
            return this.transfers;
        }
    }
}
