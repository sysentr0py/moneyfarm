package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaConfirmation.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaConfirmationUiState;", "", "headingTitle", "", "headingSubtitle", "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingSubtitle", "getCtaLabel", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaConfirmationUiState {
    public static final int $stable = 0;
    private final String ctaLabel;
    private final String headingSubtitle;
    private final String headingTitle;

    public static /* synthetic */ TransferIsaConfirmationUiState copy$default(TransferIsaConfirmationUiState transferIsaConfirmationUiState, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaConfirmationUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaConfirmationUiState.headingSubtitle;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaConfirmationUiState.ctaLabel;
        }
        return transferIsaConfirmationUiState.copy(str, str2, str3);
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
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final TransferIsaConfirmationUiState copy(String headingTitle, String headingSubtitle, String ctaLabel) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaConfirmationUiState(headingTitle, headingSubtitle, ctaLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaConfirmationUiState)) {
            return false;
        }
        TransferIsaConfirmationUiState transferIsaConfirmationUiState = (TransferIsaConfirmationUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaConfirmationUiState.headingTitle) && Intrinsics.areEqual(this.headingSubtitle, transferIsaConfirmationUiState.headingSubtitle) && Intrinsics.areEqual(this.ctaLabel, transferIsaConfirmationUiState.ctaLabel);
    }

    public int hashCode() {
        return (((this.headingTitle.hashCode() * 31) + this.headingSubtitle.hashCode()) * 31) + this.ctaLabel.hashCode();
    }

    public String toString() {
        return "TransferIsaConfirmationUiState(headingTitle=" + this.headingTitle + ", headingSubtitle=" + this.headingSubtitle + ", ctaLabel=" + this.ctaLabel + ")";
    }

    public TransferIsaConfirmationUiState(String headingTitle, String headingSubtitle, String ctaLabel) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingSubtitle, "headingSubtitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.headingSubtitle = headingSubtitle;
        this.ctaLabel = ctaLabel;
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
}
