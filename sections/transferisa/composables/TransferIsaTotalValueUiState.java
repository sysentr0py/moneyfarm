package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaTotalValue.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTotalValueUiState;", "", "headingTitle", "", TransferOnlyRoute.ARG_TOTAL_VALUE, "Ljava/math/BigDecimal;", "transferFullLabel", "transferFull", "", "ctaLabel", "ctaEnabled", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;ZLjava/lang/String;Z)V", "getHeadingTitle", "()Ljava/lang/String;", "getTotalValue", "()Ljava/math/BigDecimal;", "getTransferFullLabel", "getTransferFull", "()Z", "getCtaLabel", "getCtaEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaTotalValueUiState {
    public static final int $stable = 8;
    private final boolean ctaEnabled;
    private final String ctaLabel;
    private final String headingTitle;
    private final BigDecimal totalValue;
    private final boolean transferFull;
    private final String transferFullLabel;

    public static /* synthetic */ TransferIsaTotalValueUiState copy$default(TransferIsaTotalValueUiState transferIsaTotalValueUiState, String str, BigDecimal bigDecimal, String str2, boolean z, String str3, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaTotalValueUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            bigDecimal = transferIsaTotalValueUiState.totalValue;
        }
        if ((i & 4) != 0) {
            str2 = transferIsaTotalValueUiState.transferFullLabel;
        }
        if ((i & 8) != 0) {
            z = transferIsaTotalValueUiState.transferFull;
        }
        if ((i & 16) != 0) {
            str3 = transferIsaTotalValueUiState.ctaLabel;
        }
        if ((i & 32) != 0) {
            z2 = transferIsaTotalValueUiState.ctaEnabled;
        }
        String str4 = str3;
        boolean z3 = z2;
        return transferIsaTotalValueUiState.copy(str, bigDecimal, str2, z, str4, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getTotalValue() {
        return this.totalValue;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTransferFullLabel() {
        return this.transferFullLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getTransferFull() {
        return this.transferFull;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final TransferIsaTotalValueUiState copy(String headingTitle, BigDecimal totalValue, String transferFullLabel, boolean transferFull, String ctaLabel, boolean ctaEnabled) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        Intrinsics.checkNotNullParameter(transferFullLabel, "transferFullLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new TransferIsaTotalValueUiState(headingTitle, totalValue, transferFullLabel, transferFull, ctaLabel, ctaEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaTotalValueUiState)) {
            return false;
        }
        TransferIsaTotalValueUiState transferIsaTotalValueUiState = (TransferIsaTotalValueUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaTotalValueUiState.headingTitle) && Intrinsics.areEqual(this.totalValue, transferIsaTotalValueUiState.totalValue) && Intrinsics.areEqual(this.transferFullLabel, transferIsaTotalValueUiState.transferFullLabel) && this.transferFull == transferIsaTotalValueUiState.transferFull && Intrinsics.areEqual(this.ctaLabel, transferIsaTotalValueUiState.ctaLabel) && this.ctaEnabled == transferIsaTotalValueUiState.ctaEnabled;
    }

    public int hashCode() {
        return (((((((((this.headingTitle.hashCode() * 31) + this.totalValue.hashCode()) * 31) + this.transferFullLabel.hashCode()) * 31) + Boolean.hashCode(this.transferFull)) * 31) + this.ctaLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled);
    }

    public String toString() {
        return "TransferIsaTotalValueUiState(headingTitle=" + this.headingTitle + ", totalValue=" + this.totalValue + ", transferFullLabel=" + this.transferFullLabel + ", transferFull=" + this.transferFull + ", ctaLabel=" + this.ctaLabel + ", ctaEnabled=" + this.ctaEnabled + ")";
    }

    public TransferIsaTotalValueUiState(String headingTitle, BigDecimal totalValue, String transferFullLabel, boolean z, String ctaLabel, boolean z2) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        Intrinsics.checkNotNullParameter(transferFullLabel, "transferFullLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.headingTitle = headingTitle;
        this.totalValue = totalValue;
        this.transferFullLabel = transferFullLabel;
        this.transferFull = z;
        this.ctaLabel = ctaLabel;
        this.ctaEnabled = z2;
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

    public final BigDecimal getTotalValue() {
        return this.totalValue;
    }

    public final boolean getTransferFull() {
        return this.transferFull;
    }

    public final String getTransferFullLabel() {
        return this.transferFullLabel;
    }
}
