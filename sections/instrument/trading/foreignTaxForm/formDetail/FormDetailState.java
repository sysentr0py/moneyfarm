package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;", "", "FormState", "Error", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState$Error;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState$FormState;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface FormDetailState {

    /* compiled from: FormDetailViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState$FormState;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;", "isAccepted", "", "documentIsRequest", "downloadPdf", "Ljava/io/File;", "<init>", "(ZZLjava/io/File;)V", "()Z", "getDocumentIsRequest", "getDownloadPdf", "()Ljava/io/File;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FormState implements FormDetailState {
        public static final int $stable = 8;
        private final boolean documentIsRequest;
        private final File downloadPdf;
        private final boolean isAccepted;

        public static /* synthetic */ FormState copy$default(FormState formState, boolean z, boolean z2, File file, int i, Object obj) {
            if ((i & 1) != 0) {
                z = formState.isAccepted;
            }
            if ((i & 2) != 0) {
                z2 = formState.documentIsRequest;
            }
            if ((i & 4) != 0) {
                file = formState.downloadPdf;
            }
            return formState.copy(z, z2, file);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsAccepted() {
            return this.isAccepted;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getDocumentIsRequest() {
            return this.documentIsRequest;
        }

        /* renamed from: component3, reason: from getter */
        public final File getDownloadPdf() {
            return this.downloadPdf;
        }

        public final FormState copy(boolean isAccepted, boolean documentIsRequest, File downloadPdf) {
            return new FormState(isAccepted, documentIsRequest, downloadPdf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FormState)) {
                return false;
            }
            FormState formState = (FormState) other;
            return this.isAccepted == formState.isAccepted && this.documentIsRequest == formState.documentIsRequest && Intrinsics.areEqual(this.downloadPdf, formState.downloadPdf);
        }

        public int hashCode() {
            int hashCode = ((Boolean.hashCode(this.isAccepted) * 31) + Boolean.hashCode(this.documentIsRequest)) * 31;
            File file = this.downloadPdf;
            return hashCode + (file == null ? 0 : file.hashCode());
        }

        public String toString() {
            return "FormState(isAccepted=" + this.isAccepted + ", documentIsRequest=" + this.documentIsRequest + ", downloadPdf=" + this.downloadPdf + ")";
        }

        public FormState(boolean z, boolean z2, File file) {
            this.isAccepted = z;
            this.documentIsRequest = z2;
            this.downloadPdf = file;
        }

        public /* synthetic */ FormState(boolean z, boolean z2, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : file);
        }

        public final boolean getDocumentIsRequest() {
            return this.documentIsRequest;
        }

        public final File getDownloadPdf() {
            return this.downloadPdf;
        }

        public final boolean isAccepted() {
            return this.isAccepted;
        }
    }

    /* compiled from: FormDetailViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState$Error;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements FormDetailState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2079433737;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
        }
    }
}
