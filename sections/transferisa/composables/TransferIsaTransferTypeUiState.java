package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaTransferType.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState;", "", "headingTitle", "", "ctaLabel", "types", "", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getHeadingTitle", "()Ljava/lang/String;", "getCtaLabel", "getTypes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaTransferTypeUiState {
    public static final int $stable = 8;
    private final String ctaLabel;
    private final String headingTitle;
    private final List<Type> types;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransferIsaTransferTypeUiState copy$default(TransferIsaTransferTypeUiState transferIsaTransferTypeUiState, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaTransferTypeUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaTransferTypeUiState.ctaLabel;
        }
        if ((i & 4) != 0) {
            list = transferIsaTransferTypeUiState.types;
        }
        return transferIsaTransferTypeUiState.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final List<Type> component3() {
        return this.types;
    }

    public final TransferIsaTransferTypeUiState copy(String headingTitle, String ctaLabel, List<Type> types) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(types, "types");
        return new TransferIsaTransferTypeUiState(headingTitle, ctaLabel, types);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaTransferTypeUiState)) {
            return false;
        }
        TransferIsaTransferTypeUiState transferIsaTransferTypeUiState = (TransferIsaTransferTypeUiState) other;
        return Intrinsics.areEqual(this.headingTitle, transferIsaTransferTypeUiState.headingTitle) && Intrinsics.areEqual(this.ctaLabel, transferIsaTransferTypeUiState.ctaLabel) && Intrinsics.areEqual(this.types, transferIsaTransferTypeUiState.types);
    }

    public int hashCode() {
        return (((this.headingTitle.hashCode() * 31) + this.ctaLabel.hashCode()) * 31) + this.types.hashCode();
    }

    public String toString() {
        return "TransferIsaTransferTypeUiState(headingTitle=" + this.headingTitle + ", ctaLabel=" + this.ctaLabel + ", types=" + this.types + ")";
    }

    /* compiled from: TransferIsaTransferType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState$Type;", "", "transferType", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "label", "", "selected", "", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;Ljava/lang/String;Z)V", "getTransferType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "getLabel", "()Ljava/lang/String;", "getSelected", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Type {
        public static final int $stable = 0;
        private final String label;
        private final boolean selected;
        private final TransferIsaSourceEntity.AccountDetails.Type transferType;

        public static /* synthetic */ Type copy$default(Type type, TransferIsaSourceEntity.AccountDetails.Type type2, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                type2 = type.transferType;
            }
            if ((i & 2) != 0) {
                str = type.label;
            }
            if ((i & 4) != 0) {
                z = type.selected;
            }
            return type.copy(type2, str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final TransferIsaSourceEntity.AccountDetails.Type getTransferType() {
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

        public final Type copy(TransferIsaSourceEntity.AccountDetails.Type transferType, String label, boolean selected) {
            Intrinsics.checkNotNullParameter(transferType, "transferType");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Type(transferType, label, selected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Type)) {
                return false;
            }
            Type type = (Type) other;
            return this.transferType == type.transferType && Intrinsics.areEqual(this.label, type.label) && this.selected == type.selected;
        }

        public int hashCode() {
            return (((this.transferType.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "Type(transferType=" + this.transferType + ", label=" + this.label + ", selected=" + this.selected + ")";
        }

        public Type(TransferIsaSourceEntity.AccountDetails.Type transferType, String label, boolean z) {
            Intrinsics.checkNotNullParameter(transferType, "transferType");
            Intrinsics.checkNotNullParameter(label, "label");
            this.transferType = transferType;
            this.label = label;
            this.selected = z;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final TransferIsaSourceEntity.AccountDetails.Type getTransferType() {
            return this.transferType;
        }
    }

    public TransferIsaTransferTypeUiState(String headingTitle, String ctaLabel, List<Type> types) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        Intrinsics.checkNotNullParameter(types, "types");
        this.headingTitle = headingTitle;
        this.ctaLabel = ctaLabel;
        this.types = types;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final List<Type> getTypes() {
        return this.types;
    }
}
