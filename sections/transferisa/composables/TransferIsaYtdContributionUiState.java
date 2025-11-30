package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaYtdContribution.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003Jo\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0013\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaYtdContributionUiState;", "", "headingTitle", "", "headingMarkdown", "title", "subtitle", "error", "alertMessage", "contributionsValue", "Ljava/math/BigDecimal;", "hasError", "", "ctaLabel", "ctaEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ZLjava/lang/String;Z)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingMarkdown", "getTitle", "getSubtitle", "getError", "getAlertMessage", "getContributionsValue", "()Ljava/math/BigDecimal;", "getHasError", "()Z", "getCtaLabel", "getCtaEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaYtdContributionUiState {
    public static final int $stable = 8;
    private final String alertMessage;
    private final BigDecimal contributionsValue;
    private final boolean ctaEnabled;
    private final String ctaLabel;
    private final String error;
    private final boolean hasError;
    private final String headingMarkdown;
    private final String headingTitle;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ TransferIsaYtdContributionUiState copy$default(TransferIsaYtdContributionUiState transferIsaYtdContributionUiState, String str, String str2, String str3, String str4, String str5, String str6, BigDecimal bigDecimal, boolean z, String str7, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaYtdContributionUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaYtdContributionUiState.headingMarkdown;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaYtdContributionUiState.title;
        }
        if ((i & 8) != 0) {
            str4 = transferIsaYtdContributionUiState.subtitle;
        }
        if ((i & 16) != 0) {
            str5 = transferIsaYtdContributionUiState.error;
        }
        if ((i & 32) != 0) {
            str6 = transferIsaYtdContributionUiState.alertMessage;
        }
        if ((i & 64) != 0) {
            bigDecimal = transferIsaYtdContributionUiState.contributionsValue;
        }
        if ((i & 128) != 0) {
            z = transferIsaYtdContributionUiState.hasError;
        }
        if ((i & 256) != 0) {
            str7 = transferIsaYtdContributionUiState.ctaLabel;
        }
        if ((i & 512) != 0) {
            z2 = transferIsaYtdContributionUiState.ctaEnabled;
        }
        String str8 = str7;
        boolean z3 = z2;
        BigDecimal bigDecimal2 = bigDecimal;
        boolean z4 = z;
        String str9 = str5;
        String str10 = str6;
        return transferIsaYtdContributionUiState.copy(str, str2, str3, str4, str9, str10, bigDecimal2, z4, str8, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    /* renamed from: component7, reason: from getter */
    public final BigDecimal getContributionsValue() {
        return this.contributionsValue;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final TransferIsaYtdContributionUiState copy(String headingTitle, String headingMarkdown, String title, String subtitle, String error, String alertMessage, BigDecimal contributionsValue, boolean hasError, String ctaLabel, boolean ctaEnabled) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(contributionsValue, "contributionsValue");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaYtdContributionUiState(headingTitle, headingMarkdown, title, subtitle, error, alertMessage, contributionsValue, hasError, ctaLabel, ctaEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaYtdContributionUiState)) {
            return false;
        }
        TransferIsaYtdContributionUiState transferIsaYtdContributionUiState = (TransferIsaYtdContributionUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaYtdContributionUiState.headingTitle) && Intrinsics.areEqual(this.headingMarkdown, transferIsaYtdContributionUiState.headingMarkdown) && Intrinsics.areEqual(this.title, transferIsaYtdContributionUiState.title) && Intrinsics.areEqual(this.subtitle, transferIsaYtdContributionUiState.subtitle) && Intrinsics.areEqual(this.error, transferIsaYtdContributionUiState.error) && Intrinsics.areEqual(this.alertMessage, transferIsaYtdContributionUiState.alertMessage) && Intrinsics.areEqual(this.contributionsValue, transferIsaYtdContributionUiState.contributionsValue) && this.hasError == transferIsaYtdContributionUiState.hasError && Intrinsics.areEqual(this.ctaLabel, transferIsaYtdContributionUiState.ctaLabel) && this.ctaEnabled == transferIsaYtdContributionUiState.ctaEnabled;
    }

    public int hashCode() {
        int hashCode = ((((((((this.headingTitle.hashCode() * 31) + this.headingMarkdown.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.error.hashCode()) * 31;
        String str = this.alertMessage;
        return ((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.contributionsValue.hashCode()) * 31) + Boolean.hashCode(this.hasError)) * 31) + this.ctaLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled);
    }

    public String toString() {
        return "TransferIsaYtdContributionUiState(headingTitle=" + this.headingTitle + ", headingMarkdown=" + this.headingMarkdown + ", title=" + this.title + ", subtitle=" + this.subtitle + ", error=" + this.error + ", alertMessage=" + this.alertMessage + ", contributionsValue=" + this.contributionsValue + ", hasError=" + this.hasError + ", ctaLabel=" + this.ctaLabel + ", ctaEnabled=" + this.ctaEnabled + ")";
    }

    public TransferIsaYtdContributionUiState(String headingTitle, String headingMarkdown, String title, String subtitle, String error, String str, BigDecimal contributionsValue, boolean z, String ctaLabel, boolean z2) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(contributionsValue, "contributionsValue");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.headingMarkdown = headingMarkdown;
        this.title = title;
        this.subtitle = subtitle;
        this.error = error;
        this.alertMessage = str;
        this.contributionsValue = contributionsValue;
        this.hasError = z;
        this.ctaLabel = ctaLabel;
        this.ctaEnabled = z2;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getError() {
        return this.error;
    }

    public final String getAlertMessage() {
        return this.alertMessage;
    }

    public final BigDecimal getContributionsValue() {
        return this.contributionsValue;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }
}
