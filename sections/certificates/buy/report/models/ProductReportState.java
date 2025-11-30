package com.moneyfarm.sections.certificates.buy.report.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import io.sentry.protocol.Request;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductReportState.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState;", "", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "orderId", "", "pdfState", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "file", "Ljava/io/File;", "reportId", "isChecked", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;Ljava/io/File;Ljava/lang/String;Z)V", "getInstrumentDetail", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getOrderId", "()Ljava/lang/String;", "getPdfState", "()Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "getFile", "()Ljava/io/File;", "getReportId", "()Z", "productName", "getProductName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "PdfState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductReportState {
    public static final int $stable = 8;
    private final File file;
    private final DetailedInstrumentEntity instrumentDetail;
    private final boolean isChecked;
    private final String orderId;
    private final PdfState pdfState;
    private final String reportId;

    public static /* synthetic */ ProductReportState copy$default(ProductReportState productReportState, DetailedInstrumentEntity detailedInstrumentEntity, String str, PdfState pdfState, File file, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            detailedInstrumentEntity = productReportState.instrumentDetail;
        }
        if ((i & 2) != 0) {
            str = productReportState.orderId;
        }
        if ((i & 4) != 0) {
            pdfState = productReportState.pdfState;
        }
        if ((i & 8) != 0) {
            file = productReportState.file;
        }
        if ((i & 16) != 0) {
            str2 = productReportState.reportId;
        }
        if ((i & 32) != 0) {
            z = productReportState.isChecked;
        }
        String str3 = str2;
        boolean z2 = z;
        return productReportState.copy(detailedInstrumentEntity, str, pdfState, file, str3, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final DetailedInstrumentEntity getInstrumentDetail() {
        return this.instrumentDetail;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component3, reason: from getter */
    public final PdfState getPdfState() {
        return this.pdfState;
    }

    /* renamed from: component4, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReportId() {
        return this.reportId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final ProductReportState copy(DetailedInstrumentEntity instrumentDetail, String orderId, PdfState pdfState, File file, String reportId, boolean isChecked) {
        Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(pdfState, "pdfState");
        return new ProductReportState(instrumentDetail, orderId, pdfState, file, reportId, isChecked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductReportState)) {
            return false;
        }
        ProductReportState productReportState = (ProductReportState) other;
        return Intrinsics.areEqual(this.instrumentDetail, productReportState.instrumentDetail) && Intrinsics.areEqual(this.orderId, productReportState.orderId) && Intrinsics.areEqual(this.pdfState, productReportState.pdfState) && Intrinsics.areEqual(this.file, productReportState.file) && Intrinsics.areEqual(this.reportId, productReportState.reportId) && this.isChecked == productReportState.isChecked;
    }

    public int hashCode() {
        int hashCode = ((((this.instrumentDetail.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.pdfState.hashCode()) * 31;
        File file = this.file;
        int hashCode2 = (hashCode + (file == null ? 0 : file.hashCode())) * 31;
        String str = this.reportId;
        return ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isChecked);
    }

    public String toString() {
        return "ProductReportState(instrumentDetail=" + this.instrumentDetail + ", orderId=" + this.orderId + ", pdfState=" + this.pdfState + ", file=" + this.file + ", reportId=" + this.reportId + ", isChecked=" + this.isChecked + ")";
    }

    public ProductReportState(DetailedInstrumentEntity instrumentDetail, String orderId, PdfState pdfState, File file, String str, boolean z) {
        Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(pdfState, "pdfState");
        this.instrumentDetail = instrumentDetail;
        this.orderId = orderId;
        this.pdfState = pdfState;
        this.file = file;
        this.reportId = str;
        this.isChecked = z;
    }

    public final DetailedInstrumentEntity getInstrumentDetail() {
        return this.instrumentDetail;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public /* synthetic */ ProductReportState(DetailedInstrumentEntity detailedInstrumentEntity, String str, PdfState.None none, File file, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(detailedInstrumentEntity, str, (i & 4) != 0 ? PdfState.None.INSTANCE : none, (i & 8) != 0 ? null : file, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z);
    }

    public final PdfState getPdfState() {
        return this.pdfState;
    }

    public final File getFile() {
        return this.file;
    }

    public final String getReportId() {
        return this.reportId;
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final String getProductName() {
        return this.instrumentDetail.getName();
    }

    /* compiled from: ProductReportState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "", "None", "Loading", "Failed", "Ready", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Failed;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Loading;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$None;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Ready;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface PdfState {

        /* compiled from: ProductReportState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$None;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class None implements PdfState {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1229482096;
            }

            public String toString() {
                return "None";
            }

            private None() {
            }
        }

        /* compiled from: ProductReportState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Loading;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Loading implements PdfState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1766916860;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: ProductReportState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Failed;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "retryCallback", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getRetryCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Failed implements PdfState {
            public static final int $stable = 0;
            private final Function0<Unit> retryCallback;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Failed copy$default(Failed failed, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = failed.retryCallback;
                }
                return failed.copy(function0);
            }

            public final Function0<Unit> component1() {
                return this.retryCallback;
            }

            public final Failed copy(Function0<Unit> retryCallback) {
                Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
                return new Failed(retryCallback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.retryCallback, ((Failed) other).retryCallback);
            }

            public int hashCode() {
                return this.retryCallback.hashCode();
            }

            public String toString() {
                return "Failed(retryCallback=" + this.retryCallback + ")";
            }

            public Failed(Function0<Unit> retryCallback) {
                Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
                this.retryCallback = retryCallback;
            }

            public final Function0<Unit> getRetryCallback() {
                return this.retryCallback;
            }
        }

        /* compiled from: ProductReportState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState$Ready;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState$PdfState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Ready implements PdfState {
            public static final int $stable = 0;
            public static final Ready INSTANCE = new Ready();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ready)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -537376917;
            }

            public String toString() {
                return "Ready";
            }

            private Ready() {
            }
        }
    }
}
