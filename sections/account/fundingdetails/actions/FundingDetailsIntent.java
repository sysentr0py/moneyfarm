package com.moneyfarm.sections.account.fundingdetails.actions;

import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.domain.entities.payment.TransferInType;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsIntent.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "", "<init>", "()V", "GetRecurringContributions", "GetBankAccounts", "GetPensionTransfers", "GetRequestedISATransfers", "GetWithdrawals", "GoToSippOnboarding", "GoToFindCheckTransfer", "DownloadPDF", "DownloadISADocument", "CancelRecurringContribution", "CancelWithdrawal", "ReadWritePermissionGranted", "ReadWritePermissionDenied", HttpHeaders.REFRESH, "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$CancelRecurringContribution;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$CancelWithdrawal;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$DownloadISADocument;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$DownloadPDF;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetBankAccounts;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetPensionTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetRecurringContributions;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetRequestedISATransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetWithdrawals;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GoToFindCheckTransfer;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GoToSippOnboarding;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$ReadWritePermissionDenied;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$ReadWritePermissionGranted;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$Refresh;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class FundingDetailsIntent {
    public static final int $stable = 0;

    public /* synthetic */ FundingDetailsIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetRecurringContributions;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GetRecurringContributions extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GetRecurringContributions INSTANCE = new GetRecurringContributions();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetRecurringContributions)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -309499443;
        }

        public String toString() {
            return "GetRecurringContributions";
        }

        private GetRecurringContributions() {
            super(null);
        }
    }

    private FundingDetailsIntent() {
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetBankAccounts;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GetBankAccounts extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GetBankAccounts INSTANCE = new GetBankAccounts();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetBankAccounts)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1424571831;
        }

        public String toString() {
            return "GetBankAccounts";
        }

        private GetBankAccounts() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetPensionTransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GetPensionTransfers extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GetPensionTransfers INSTANCE = new GetPensionTransfers();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetPensionTransfers)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 745742017;
        }

        public String toString() {
            return "GetPensionTransfers";
        }

        private GetPensionTransfers() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetRequestedISATransfers;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GetRequestedISATransfers extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GetRequestedISATransfers INSTANCE = new GetRequestedISATransfers();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetRequestedISATransfers)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1375494760;
        }

        public String toString() {
            return "GetRequestedISATransfers";
        }

        private GetRequestedISATransfers() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GetWithdrawals;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GetWithdrawals extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GetWithdrawals INSTANCE = new GetWithdrawals();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetWithdrawals)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1555948919;
        }

        public String toString() {
            return "GetWithdrawals";
        }

        private GetWithdrawals() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GoToSippOnboarding;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToSippOnboarding extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GoToSippOnboarding INSTANCE = new GoToSippOnboarding();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToSippOnboarding)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1236825405;
        }

        public String toString() {
            return "GoToSippOnboarding";
        }

        private GoToSippOnboarding() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$GoToFindCheckTransfer;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class GoToFindCheckTransfer extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final GoToFindCheckTransfer INSTANCE = new GoToFindCheckTransfer();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToFindCheckTransfer)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 283080040;
        }

        public String toString() {
            return "GoToFindCheckTransfer";
        }

        private GoToFindCheckTransfer() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$DownloadPDF;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "id", "", "pdfUrl", "transferInType", "Lcom/moneyfarm/domain/entities/payment/TransferInType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/TransferInType;)V", "getId", "()Ljava/lang/String;", "getPdfUrl", "getTransferInType", "()Lcom/moneyfarm/domain/entities/payment/TransferInType;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DownloadPDF extends FundingDetailsIntent {
        public static final int $stable = 0;
        private final String id;
        private final String pdfUrl;
        private final TransferInType transferInType;

        public static /* synthetic */ DownloadPDF copy$default(DownloadPDF downloadPDF, String str, String str2, TransferInType transferInType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = downloadPDF.id;
            }
            if ((i & 2) != 0) {
                str2 = downloadPDF.pdfUrl;
            }
            if ((i & 4) != 0) {
                transferInType = downloadPDF.transferInType;
            }
            return downloadPDF.copy(str, str2, transferInType);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPdfUrl() {
            return this.pdfUrl;
        }

        /* renamed from: component3, reason: from getter */
        public final TransferInType getTransferInType() {
            return this.transferInType;
        }

        public final DownloadPDF copy(String id, String pdfUrl, TransferInType transferInType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(pdfUrl, "pdfUrl");
            Intrinsics.checkNotNullParameter(transferInType, "transferInType");
            return new DownloadPDF(id, pdfUrl, transferInType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadPDF)) {
                return false;
            }
            DownloadPDF downloadPDF = (DownloadPDF) other;
            return Intrinsics.areEqual(this.id, downloadPDF.id) && Intrinsics.areEqual(this.pdfUrl, downloadPDF.pdfUrl) && this.transferInType == downloadPDF.transferInType;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.pdfUrl.hashCode()) * 31) + this.transferInType.hashCode();
        }

        public String toString() {
            return "DownloadPDF(id=" + this.id + ", pdfUrl=" + this.pdfUrl + ", transferInType=" + this.transferInType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadPDF(String id, String pdfUrl, TransferInType transferInType) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(pdfUrl, "pdfUrl");
            Intrinsics.checkNotNullParameter(transferInType, "transferInType");
            this.id = id;
            this.pdfUrl = pdfUrl;
            this.transferInType = transferInType;
        }

        public final String getId() {
            return this.id;
        }

        public final String getPdfUrl() {
            return this.pdfUrl;
        }

        public final TransferInType getTransferInType() {
            return this.transferInType;
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$DownloadISADocument;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "id", "", "documentKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDocumentKey", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DownloadISADocument extends FundingDetailsIntent {
        public static final int $stable = 0;
        private final String documentKey;
        private final String id;

        public static /* synthetic */ DownloadISADocument copy$default(DownloadISADocument downloadISADocument, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = downloadISADocument.id;
            }
            if ((i & 2) != 0) {
                str2 = downloadISADocument.documentKey;
            }
            return downloadISADocument.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDocumentKey() {
            return this.documentKey;
        }

        public final DownloadISADocument copy(String id, String documentKey) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(documentKey, "documentKey");
            return new DownloadISADocument(id, documentKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadISADocument)) {
                return false;
            }
            DownloadISADocument downloadISADocument = (DownloadISADocument) other;
            return Intrinsics.areEqual(this.id, downloadISADocument.id) && Intrinsics.areEqual(this.documentKey, downloadISADocument.documentKey);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.documentKey.hashCode();
        }

        public String toString() {
            return "DownloadISADocument(id=" + this.id + ", documentKey=" + this.documentKey + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadISADocument(String id, String documentKey) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(documentKey, "documentKey");
            this.id = id;
            this.documentKey = documentKey;
        }

        public final String getDocumentKey() {
            return this.documentKey;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$CancelRecurringContribution;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelRecurringContribution extends FundingDetailsIntent {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ CancelRecurringContribution copy$default(CancelRecurringContribution cancelRecurringContribution, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelRecurringContribution.id;
            }
            return cancelRecurringContribution.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final CancelRecurringContribution copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new CancelRecurringContribution(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelRecurringContribution) && Intrinsics.areEqual(this.id, ((CancelRecurringContribution) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "CancelRecurringContribution(id=" + this.id + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelRecurringContribution(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$CancelWithdrawal;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CancelWithdrawal extends FundingDetailsIntent {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ CancelWithdrawal copy$default(CancelWithdrawal cancelWithdrawal, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelWithdrawal.id;
            }
            return cancelWithdrawal.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final CancelWithdrawal copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new CancelWithdrawal(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelWithdrawal) && Intrinsics.areEqual(this.id, ((CancelWithdrawal) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "CancelWithdrawal(id=" + this.id + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelWithdrawal(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$ReadWritePermissionGranted;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ReadWritePermissionGranted extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final ReadWritePermissionGranted INSTANCE = new ReadWritePermissionGranted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadWritePermissionGranted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -725169454;
        }

        public String toString() {
            return "ReadWritePermissionGranted";
        }

        private ReadWritePermissionGranted() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$ReadWritePermissionDenied;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ReadWritePermissionDenied extends FundingDetailsIntent {
        public static final int $stable = 0;
        public static final ReadWritePermissionDenied INSTANCE = new ReadWritePermissionDenied();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadWritePermissionDenied)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 156190884;
        }

        public String toString() {
            return "ReadWritePermissionDenied";
        }

        private ReadWritePermissionDenied() {
            super(null);
        }
    }

    /* compiled from: FundingDetailsIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent$Refresh;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "intent", "Landroid/content/Intent;", "<init>", "(Landroid/content/Intent;)V", "getIntent", "()Landroid/content/Intent;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Refresh extends FundingDetailsIntent {
        public static final int $stable = 8;
        private final Intent intent;

        public static /* synthetic */ Refresh copy$default(Refresh refresh, Intent intent, int i, Object obj) {
            if ((i & 1) != 0) {
                intent = refresh.intent;
            }
            return refresh.copy(intent);
        }

        /* renamed from: component1, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public final Refresh copy(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return new Refresh(intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Refresh) && Intrinsics.areEqual(this.intent, ((Refresh) other).intent);
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "Refresh(intent=" + this.intent + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Refresh(Intent intent) {
            super(null);
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.intent = intent;
        }

        public final Intent getIntent() {
            return this.intent;
        }
    }
}
