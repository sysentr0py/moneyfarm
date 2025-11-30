package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSignedDocument.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignedDocumentUiState;", "", "headingTitle", "", "headingSubtitle", "pdfPreviewFile", "Ljava/io/File;", "ctaDownloadLabel", "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingSubtitle", "getPdfPreviewFile", "()Ljava/io/File;", "getCtaDownloadLabel", "getCtaLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaSignedDocumentUiState {
    public static final int $stable = 8;
    private final String ctaDownloadLabel;
    private final String ctaLabel;
    private final String headingSubtitle;
    private final String headingTitle;
    private final File pdfPreviewFile;

    public static /* synthetic */ TransferIsaSignedDocumentUiState copy$default(TransferIsaSignedDocumentUiState transferIsaSignedDocumentUiState, String str, String str2, File file, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaSignedDocumentUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaSignedDocumentUiState.headingSubtitle;
        }
        if ((i & 4) != 0) {
            file = transferIsaSignedDocumentUiState.pdfPreviewFile;
        }
        if ((i & 8) != 0) {
            str3 = transferIsaSignedDocumentUiState.ctaDownloadLabel;
        }
        if ((i & 16) != 0) {
            str4 = transferIsaSignedDocumentUiState.ctaLabel;
        }
        String str5 = str4;
        File file2 = file;
        return transferIsaSignedDocumentUiState.copy(str, str2, file2, str3, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingSubtitle() {
        return this.headingSubtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final File getPdfPreviewFile() {
        return this.pdfPreviewFile;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCtaDownloadLabel() {
        return this.ctaDownloadLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final TransferIsaSignedDocumentUiState copy(String headingTitle, String headingSubtitle, File pdfPreviewFile, String ctaDownloadLabel, String ctaLabel) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(ctaDownloadLabel, "ctaDownloadLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaSignedDocumentUiState(headingTitle, headingSubtitle, pdfPreviewFile, ctaDownloadLabel, ctaLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSignedDocumentUiState)) {
            return false;
        }
        TransferIsaSignedDocumentUiState transferIsaSignedDocumentUiState = (TransferIsaSignedDocumentUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaSignedDocumentUiState.headingTitle) && Intrinsics.areEqual(this.headingSubtitle, transferIsaSignedDocumentUiState.headingSubtitle) && Intrinsics.areEqual(this.pdfPreviewFile, transferIsaSignedDocumentUiState.pdfPreviewFile) && Intrinsics.areEqual(this.ctaDownloadLabel, transferIsaSignedDocumentUiState.ctaDownloadLabel) && Intrinsics.areEqual(this.ctaLabel, transferIsaSignedDocumentUiState.ctaLabel);
    }

    public int hashCode() {
        int hashCode = ((this.headingTitle.hashCode() * 31) + this.headingSubtitle.hashCode()) * 31;
        File file = this.pdfPreviewFile;
        return ((((hashCode + (file == null ? 0 : file.hashCode())) * 31) + this.ctaDownloadLabel.hashCode()) * 31) + this.ctaLabel.hashCode();
    }

    public String toString() {
        return "TransferIsaSignedDocumentUiState(headingTitle=" + this.headingTitle + ", headingSubtitle=" + this.headingSubtitle + ", pdfPreviewFile=" + this.pdfPreviewFile + ", ctaDownloadLabel=" + this.ctaDownloadLabel + ", ctaLabel=" + this.ctaLabel + ")";
    }

    public TransferIsaSignedDocumentUiState(String headingTitle, String headingSubtitle, File file, String ctaDownloadLabel, String ctaLabel) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(ctaDownloadLabel, "ctaDownloadLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.headingSubtitle = headingSubtitle;
        this.pdfPreviewFile = file;
        this.ctaDownloadLabel = ctaDownloadLabel;
        this.ctaLabel = ctaLabel;
    }

    public final String getCtaDownloadLabel() {
        return this.ctaDownloadLabel;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getHeadingSubtitle() {
        return this.headingSubtitle;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final File getPdfPreviewFile() {
        return this.pdfPreviewFile;
    }
}
