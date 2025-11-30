package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaReference.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaReferenceUiState;", "", "headingTitle", "", "referenceValue", "ctaLabel", "ctaEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getHeadingTitle", "()Ljava/lang/String;", "getReferenceValue", "getCtaLabel", "getCtaEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaReferenceUiState {
    public static final int $stable = 0;
    private final boolean ctaEnabled;
    private final String ctaLabel;
    private final String headingTitle;
    private final String referenceValue;

    public static /* synthetic */ TransferIsaReferenceUiState copy$default(TransferIsaReferenceUiState transferIsaReferenceUiState, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaReferenceUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaReferenceUiState.referenceValue;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaReferenceUiState.ctaLabel;
        }
        if ((i & 8) != 0) {
            z = transferIsaReferenceUiState.ctaEnabled;
        }
        return transferIsaReferenceUiState.copy(str, str2, str3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReferenceValue() {
        return this.referenceValue;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final TransferIsaReferenceUiState copy(String headingTitle, String referenceValue, String ctaLabel, boolean ctaEnabled) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaReferenceUiState(headingTitle, referenceValue, ctaLabel, ctaEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaReferenceUiState)) {
            return false;
        }
        TransferIsaReferenceUiState transferIsaReferenceUiState = (TransferIsaReferenceUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaReferenceUiState.headingTitle) && Intrinsics.areEqual(this.referenceValue, transferIsaReferenceUiState.referenceValue) && Intrinsics.areEqual(this.ctaLabel, transferIsaReferenceUiState.ctaLabel) && this.ctaEnabled == transferIsaReferenceUiState.ctaEnabled;
    }

    public int hashCode() {
        return (((((this.headingTitle.hashCode() * 31) + this.referenceValue.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled);
    }

    public String toString() {
        return "TransferIsaReferenceUiState(headingTitle=" + this.headingTitle + ", referenceValue=" + this.referenceValue + ", ctaLabel=" + this.ctaLabel + ", ctaEnabled=" + this.ctaEnabled + ")";
    }

    public TransferIsaReferenceUiState(String headingTitle, String referenceValue, String ctaLabel, boolean z) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.referenceValue = referenceValue;
        this.ctaLabel = ctaLabel;
        this.ctaEnabled = z;
    }

    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final String getReferenceValue() {
        return this.referenceValue;
    }
}
