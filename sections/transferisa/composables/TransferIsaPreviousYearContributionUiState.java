package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaPreviousYearContribution.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState;", "", "headingTitle", "", "amountTitle", "ctaLabel", "ctaEnabled", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState$Entry;", "contributionsValue", "Ljava/math/BigDecimal;", "contributionsValueLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/math/BigDecimal;Ljava/lang/String;)V", "getHeadingTitle", "()Ljava/lang/String;", "getAmountTitle", "getCtaLabel", "getCtaEnabled", "()Z", "getEntries", "()Ljava/util/List;", "getContributionsValue", "()Ljava/math/BigDecimal;", "getContributionsValueLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaPreviousYearContributionUiState {
    public static final int $stable = 8;
    private final String amountTitle;
    private final BigDecimal contributionsValue;
    private final String contributionsValueLabel;
    private final boolean ctaEnabled;
    private final String ctaLabel;
    private final List<Entry> entries;
    private final String headingTitle;

    public static /* synthetic */ TransferIsaPreviousYearContributionUiState copy$default(TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionUiState, String str, String str2, String str3, boolean z, List list, BigDecimal bigDecimal, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaPreviousYearContributionUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaPreviousYearContributionUiState.amountTitle;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaPreviousYearContributionUiState.ctaLabel;
        }
        if ((i & 8) != 0) {
            z = transferIsaPreviousYearContributionUiState.ctaEnabled;
        }
        if ((i & 16) != 0) {
            list = transferIsaPreviousYearContributionUiState.entries;
        }
        if ((i & 32) != 0) {
            bigDecimal = transferIsaPreviousYearContributionUiState.contributionsValue;
        }
        if ((i & 64) != 0) {
            str4 = transferIsaPreviousYearContributionUiState.contributionsValueLabel;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        return transferIsaPreviousYearContributionUiState.copy(str, str2, str6, z, list2, bigDecimal2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAmountTitle() {
        return this.amountTitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final List<Entry> component5() {
        return this.entries;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getContributionsValue() {
        return this.contributionsValue;
    }

    /* renamed from: component7, reason: from getter */
    public final String getContributionsValueLabel() {
        return this.contributionsValueLabel;
    }

    public final TransferIsaPreviousYearContributionUiState copy(String headingTitle, String amountTitle, String ctaLabel, boolean ctaEnabled, List<Entry> entries, BigDecimal contributionsValue, String contributionsValueLabel) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(amountTitle, "amountTitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(contributionsValue, "contributionsValue");
        return new TransferIsaPreviousYearContributionUiState(headingTitle, amountTitle, ctaLabel, ctaEnabled, entries, contributionsValue, contributionsValueLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaPreviousYearContributionUiState)) {
            return false;
        }
        TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionUiState = (TransferIsaPreviousYearContributionUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaPreviousYearContributionUiState.headingTitle) && Intrinsics.areEqual(this.amountTitle, transferIsaPreviousYearContributionUiState.amountTitle) && Intrinsics.areEqual(this.ctaLabel, transferIsaPreviousYearContributionUiState.ctaLabel) && this.ctaEnabled == transferIsaPreviousYearContributionUiState.ctaEnabled && Intrinsics.areEqual(this.entries, transferIsaPreviousYearContributionUiState.entries) && Intrinsics.areEqual(this.contributionsValue, transferIsaPreviousYearContributionUiState.contributionsValue) && Intrinsics.areEqual(this.contributionsValueLabel, transferIsaPreviousYearContributionUiState.contributionsValueLabel);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.headingTitle.hashCode() * 31) + this.amountTitle.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled)) * 31) + this.entries.hashCode()) * 31) + this.contributionsValue.hashCode()) * 31;
        String str = this.contributionsValueLabel;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TransferIsaPreviousYearContributionUiState(headingTitle=" + this.headingTitle + ", amountTitle=" + this.amountTitle + ", ctaLabel=" + this.ctaLabel + ", ctaEnabled=" + this.ctaEnabled + ", entries=" + this.entries + ", contributionsValue=" + this.contributionsValue + ", contributionsValueLabel=" + this.contributionsValueLabel + ")";
    }

    public TransferIsaPreviousYearContributionUiState(String headingTitle, String amountTitle, String ctaLabel, boolean z, List<Entry> entries, BigDecimal contributionsValue, String str) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(amountTitle, "amountTitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(contributionsValue, "contributionsValue");
        this.headingTitle = headingTitle;
        this.amountTitle = amountTitle;
        this.ctaLabel = ctaLabel;
        this.ctaEnabled = z;
        this.entries = entries;
        this.contributionsValue = contributionsValue;
        this.contributionsValueLabel = str;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final String getAmountTitle() {
        return this.amountTitle;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public final BigDecimal getContributionsValue() {
        return this.contributionsValue;
    }

    public final String getContributionsValueLabel() {
        return this.contributionsValueLabel;
    }

    /* compiled from: TransferIsaPreviousYearContribution.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState$Entry;", "", "transferType", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "label", "", "selected", "", "hasAmountInput", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;Ljava/lang/String;ZZ)V", "getTransferType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "getLabel", "()Ljava/lang/String;", "getSelected", "()Z", "getHasAmountInput", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final boolean hasAmountInput;
        private final String label;
        private final boolean selected;
        private final TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type transferType;

        public static /* synthetic */ Entry copy$default(Entry entry, TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type type, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                type = entry.transferType;
            }
            if ((i & 2) != 0) {
                str = entry.label;
            }
            if ((i & 4) != 0) {
                z = entry.selected;
            }
            if ((i & 8) != 0) {
                z2 = entry.hasAmountInput;
            }
            return entry.copy(type, str, z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type getTransferType() {
            return this.transferType;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getHasAmountInput() {
            return this.hasAmountInput;
        }

        public final Entry copy(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type transferType, String label, boolean selected, boolean hasAmountInput) {
            Intrinsics.checkNotNullParameter(transferType, "transferType");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Entry(transferType, label, selected, hasAmountInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.transferType == entry.transferType && Intrinsics.areEqual(this.label, entry.label) && this.selected == entry.selected && this.hasAmountInput == entry.hasAmountInput;
        }

        public int hashCode() {
            return (((((this.transferType.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.hasAmountInput);
        }

        public String toString() {
            return "Entry(transferType=" + this.transferType + ", label=" + this.label + ", selected=" + this.selected + ", hasAmountInput=" + this.hasAmountInput + ")";
        }

        public Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type transferType, String label, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(transferType, "transferType");
            Intrinsics.checkNotNullParameter(label, "label");
            this.transferType = transferType;
            this.label = label;
            this.selected = z;
            this.hasAmountInput = z2;
        }

        public final boolean getHasAmountInput() {
            return this.hasAmountInput;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type getTransferType() {
            return this.transferType;
        }
    }
}
