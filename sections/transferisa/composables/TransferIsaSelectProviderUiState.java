package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSelectProvider.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectProviderUiState;", "", "headingTitle", "", "pickerLabel", "skipLabel", "ctaLabel", "ctaEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getHeadingTitle", "()Ljava/lang/String;", "getPickerLabel", "getSkipLabel", "getCtaLabel", "getCtaEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaSelectProviderUiState {
    public static final int $stable = 0;
    private final boolean ctaEnabled;
    private final String ctaLabel;
    private final String headingTitle;
    private final String pickerLabel;
    private final String skipLabel;

    public static /* synthetic */ TransferIsaSelectProviderUiState copy$default(TransferIsaSelectProviderUiState transferIsaSelectProviderUiState, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaSelectProviderUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaSelectProviderUiState.pickerLabel;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaSelectProviderUiState.skipLabel;
        }
        if ((i & 8) != 0) {
            str4 = transferIsaSelectProviderUiState.ctaLabel;
        }
        if ((i & 16) != 0) {
            z = transferIsaSelectProviderUiState.ctaEnabled;
        }
        boolean z2 = z;
        String str5 = str3;
        return transferIsaSelectProviderUiState.copy(str, str2, str5, str4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPickerLabel() {
        return this.pickerLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSkipLabel() {
        return this.skipLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final TransferIsaSelectProviderUiState copy(String headingTitle, String pickerLabel, String skipLabel, String ctaLabel, boolean ctaEnabled) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(pickerLabel, "pickerLabel");
        Intrinsics.checkNotNullParameter(skipLabel, "skipLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaSelectProviderUiState(headingTitle, pickerLabel, skipLabel, ctaLabel, ctaEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaSelectProviderUiState)) {
            return false;
        }
        TransferIsaSelectProviderUiState transferIsaSelectProviderUiState = (TransferIsaSelectProviderUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaSelectProviderUiState.headingTitle) && Intrinsics.areEqual(this.pickerLabel, transferIsaSelectProviderUiState.pickerLabel) && Intrinsics.areEqual(this.skipLabel, transferIsaSelectProviderUiState.skipLabel) && Intrinsics.areEqual(this.ctaLabel, transferIsaSelectProviderUiState.ctaLabel) && this.ctaEnabled == transferIsaSelectProviderUiState.ctaEnabled;
    }

    public int hashCode() {
        return (((((((this.headingTitle.hashCode() * 31) + this.pickerLabel.hashCode()) * 31) + this.skipLabel.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled);
    }

    public String toString() {
        return "TransferIsaSelectProviderUiState(headingTitle=" + this.headingTitle + ", pickerLabel=" + this.pickerLabel + ", skipLabel=" + this.skipLabel + ", ctaLabel=" + this.ctaLabel + ", ctaEnabled=" + this.ctaEnabled + ")";
    }

    public TransferIsaSelectProviderUiState(String headingTitle, String pickerLabel, String skipLabel, String ctaLabel, boolean z) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(pickerLabel, "pickerLabel");
        Intrinsics.checkNotNullParameter(skipLabel, "skipLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.pickerLabel = pickerLabel;
        this.skipLabel = skipLabel;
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

    public final String getPickerLabel() {
        return this.pickerLabel;
    }

    public final String getSkipLabel() {
        return this.skipLabel;
    }
}
