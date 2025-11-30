package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaRecap.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState;", "", "headingTitle", "", "ctaEditLabel", "ctaLabel", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState$Entry;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getHeadingTitle", "()Ljava/lang/String;", "getCtaEditLabel", "getCtaLabel", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaRecapUiState {
    public static final int $stable = 8;
    private final String ctaEditLabel;
    private final String ctaLabel;
    private final List<Entry> entries;
    private final String headingTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransferIsaRecapUiState copy$default(TransferIsaRecapUiState transferIsaRecapUiState, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaRecapUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaRecapUiState.ctaEditLabel;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaRecapUiState.ctaLabel;
        }
        if ((i & 8) != 0) {
            list = transferIsaRecapUiState.entries;
        }
        return transferIsaRecapUiState.copy(str, str2, str3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCtaEditLabel() {
        return this.ctaEditLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final List<Entry> component4() {
        return this.entries;
    }

    public final TransferIsaRecapUiState copy(String headingTitle, String ctaEditLabel, String ctaLabel, List<Entry> entries) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(ctaEditLabel, "ctaEditLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new TransferIsaRecapUiState(headingTitle, ctaEditLabel, ctaLabel, entries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaRecapUiState)) {
            return false;
        }
        TransferIsaRecapUiState transferIsaRecapUiState = (TransferIsaRecapUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaRecapUiState.headingTitle) && Intrinsics.areEqual(this.ctaEditLabel, transferIsaRecapUiState.ctaEditLabel) && Intrinsics.areEqual(this.ctaLabel, transferIsaRecapUiState.ctaLabel) && Intrinsics.areEqual(this.entries, transferIsaRecapUiState.entries);
    }

    public int hashCode() {
        return (((((this.headingTitle.hashCode() * 31) + this.ctaEditLabel.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + this.entries.hashCode();
    }

    public String toString() {
        return "TransferIsaRecapUiState(headingTitle=" + this.headingTitle + ", ctaEditLabel=" + this.ctaEditLabel + ", ctaLabel=" + this.ctaLabel + ", entries=" + this.entries + ")";
    }

    /* compiled from: TransferIsaRecap.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState$Entry;", "", "label", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final String label;
        private final String value;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.label;
            }
            if ((i & 2) != 0) {
                str2 = entry.value;
            }
            return entry.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Entry copy(String label, String value) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Entry(label, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.label, entry.label) && Intrinsics.areEqual(this.value, entry.value);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.value.hashCode();
        }

        public String toString() {
            return "Entry(label=" + this.label + ", value=" + this.value + ")";
        }

        public Entry(String label, String value) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            this.label = label;
            this.value = value;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public TransferIsaRecapUiState(String headingTitle, String ctaEditLabel, String ctaLabel, List<Entry> entries) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(ctaEditLabel, "ctaEditLabel");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.headingTitle = headingTitle;
        this.ctaEditLabel = ctaEditLabel;
        this.ctaLabel = ctaLabel;
        this.entries = entries;
    }

    public final String getCtaEditLabel() {
        return this.ctaEditLabel;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }
}
