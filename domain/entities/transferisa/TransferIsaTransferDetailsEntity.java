package com.moneyfarm.domain.entities.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaTransferDetailsEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "", "type", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$Type;", "partialTransferDetails", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails;", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$Type;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails;)V", "getType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$Type;", "getPartialTransferDetails", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Type", "PartialTransferDetails", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaTransferDetailsEntity {
    private final PartialTransferDetails partialTransferDetails;
    private final Type type;

    public static /* synthetic */ TransferIsaTransferDetailsEntity copy$default(TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity, Type type, PartialTransferDetails partialTransferDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            type = transferIsaTransferDetailsEntity.type;
        }
        if ((i & 2) != 0) {
            partialTransferDetails = transferIsaTransferDetailsEntity.partialTransferDetails;
        }
        return transferIsaTransferDetailsEntity.copy(type, partialTransferDetails);
    }

    /* renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final PartialTransferDetails getPartialTransferDetails() {
        return this.partialTransferDetails;
    }

    public final TransferIsaTransferDetailsEntity copy(Type type, PartialTransferDetails partialTransferDetails) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TransferIsaTransferDetailsEntity(type, partialTransferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaTransferDetailsEntity)) {
            return false;
        }
        TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity = (TransferIsaTransferDetailsEntity) other;
        return this.type == transferIsaTransferDetailsEntity.type && Intrinsics.areEqual(this.partialTransferDetails, transferIsaTransferDetailsEntity.partialTransferDetails);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        PartialTransferDetails partialTransferDetails = this.partialTransferDetails;
        return hashCode + (partialTransferDetails == null ? 0 : partialTransferDetails.hashCode());
    }

    public String toString() {
        return "TransferIsaTransferDetailsEntity(type=" + this.type + ", partialTransferDetails=" + this.partialTransferDetails + ")";
    }

    public TransferIsaTransferDetailsEntity(Type type, PartialTransferDetails partialTransferDetails) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.partialTransferDetails = partialTransferDetails;
    }

    public final PartialTransferDetails getPartialTransferDetails() {
        return this.partialTransferDetails;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferIsaTransferDetailsEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Full", "Partial", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Full = new Type("Full", 0);
        public static final Type Partial = new Type("Partial", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Full, Partial};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Type(String str, int i) {
        }
    }

    /* compiled from: TransferIsaTransferDetailsEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails;", "", "currentYearContributionToTransfer", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$CurrentYearContributionToTransfer;", "previousYearContributionToTransfer", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer;", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$CurrentYearContributionToTransfer;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer;)V", "getCurrentYearContributionToTransfer", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$CurrentYearContributionToTransfer;", "getPreviousYearContributionToTransfer", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "CurrentYearContributionToTransfer", "PreviousYearContributionToTransfer", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PartialTransferDetails {
        private final CurrentYearContributionToTransfer currentYearContributionToTransfer;
        private final PreviousYearContributionToTransfer previousYearContributionToTransfer;

        public static /* synthetic */ PartialTransferDetails copy$default(PartialTransferDetails partialTransferDetails, CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer, int i, Object obj) {
            if ((i & 1) != 0) {
                currentYearContributionToTransfer = partialTransferDetails.currentYearContributionToTransfer;
            }
            if ((i & 2) != 0) {
                previousYearContributionToTransfer = partialTransferDetails.previousYearContributionToTransfer;
            }
            return partialTransferDetails.copy(currentYearContributionToTransfer, previousYearContributionToTransfer);
        }

        /* renamed from: component1, reason: from getter */
        public final CurrentYearContributionToTransfer getCurrentYearContributionToTransfer() {
            return this.currentYearContributionToTransfer;
        }

        /* renamed from: component2, reason: from getter */
        public final PreviousYearContributionToTransfer getPreviousYearContributionToTransfer() {
            return this.previousYearContributionToTransfer;
        }

        public final PartialTransferDetails copy(CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer) {
            Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "currentYearContributionToTransfer");
            Intrinsics.checkNotNullParameter(previousYearContributionToTransfer, "previousYearContributionToTransfer");
            return new PartialTransferDetails(currentYearContributionToTransfer, previousYearContributionToTransfer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartialTransferDetails)) {
                return false;
            }
            PartialTransferDetails partialTransferDetails = (PartialTransferDetails) other;
            return this.currentYearContributionToTransfer == partialTransferDetails.currentYearContributionToTransfer && Intrinsics.areEqual(this.previousYearContributionToTransfer, partialTransferDetails.previousYearContributionToTransfer);
        }

        public int hashCode() {
            return (this.currentYearContributionToTransfer.hashCode() * 31) + this.previousYearContributionToTransfer.hashCode();
        }

        public String toString() {
            return "PartialTransferDetails(currentYearContributionToTransfer=" + this.currentYearContributionToTransfer + ", previousYearContributionToTransfer=" + this.previousYearContributionToTransfer + ")";
        }

        public PartialTransferDetails(CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer) {
            Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "currentYearContributionToTransfer");
            Intrinsics.checkNotNullParameter(previousYearContributionToTransfer, "previousYearContributionToTransfer");
            this.currentYearContributionToTransfer = currentYearContributionToTransfer;
            this.previousYearContributionToTransfer = previousYearContributionToTransfer;
        }

        public final CurrentYearContributionToTransfer getCurrentYearContributionToTransfer() {
            return this.currentYearContributionToTransfer;
        }

        public final PreviousYearContributionToTransfer getPreviousYearContributionToTransfer() {
            return this.previousYearContributionToTransfer;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TransferIsaTransferDetailsEntity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$CurrentYearContributionToTransfer;", "", "<init>", "(Ljava/lang/String;I)V", "Total", "None", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class CurrentYearContributionToTransfer {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ CurrentYearContributionToTransfer[] $VALUES;
            public static final CurrentYearContributionToTransfer Total = new CurrentYearContributionToTransfer("Total", 0);
            public static final CurrentYearContributionToTransfer None = new CurrentYearContributionToTransfer("None", 1);

            private static final /* synthetic */ CurrentYearContributionToTransfer[] $values() {
                return new CurrentYearContributionToTransfer[]{Total, None};
            }

            public static EnumEntries<CurrentYearContributionToTransfer> getEntries() {
                return $ENTRIES;
            }

            public static CurrentYearContributionToTransfer valueOf(String str) {
                return (CurrentYearContributionToTransfer) Enum.valueOf(CurrentYearContributionToTransfer.class, str);
            }

            public static CurrentYearContributionToTransfer[] values() {
                return (CurrentYearContributionToTransfer[]) $VALUES.clone();
            }

            static {
                CurrentYearContributionToTransfer[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private CurrentYearContributionToTransfer(String str, int i) {
            }
        }

        /* compiled from: TransferIsaTransferDetailsEntity.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer;", "", "type", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;Ljava/lang/Number;)V", "getType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "getAmount", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Type", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class PreviousYearContributionToTransfer {
            private final Number amount;
            private final Type type;

            public static /* synthetic */ PreviousYearContributionToTransfer copy$default(PreviousYearContributionToTransfer previousYearContributionToTransfer, Type type, Number number, int i, Object obj) {
                if ((i & 1) != 0) {
                    type = previousYearContributionToTransfer.type;
                }
                if ((i & 2) != 0) {
                    number = previousYearContributionToTransfer.amount;
                }
                return previousYearContributionToTransfer.copy(type, number);
            }

            /* renamed from: component1, reason: from getter */
            public final Type getType() {
                return this.type;
            }

            /* renamed from: component2, reason: from getter */
            public final Number getAmount() {
                return this.amount;
            }

            public final PreviousYearContributionToTransfer copy(Type type, Number amount) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new PreviousYearContributionToTransfer(type, amount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreviousYearContributionToTransfer)) {
                    return false;
                }
                PreviousYearContributionToTransfer previousYearContributionToTransfer = (PreviousYearContributionToTransfer) other;
                return this.type == previousYearContributionToTransfer.type && Intrinsics.areEqual(this.amount, previousYearContributionToTransfer.amount);
            }

            public int hashCode() {
                int hashCode = this.type.hashCode() * 31;
                Number number = this.amount;
                return hashCode + (number == null ? 0 : number.hashCode());
            }

            public String toString() {
                return "PreviousYearContributionToTransfer(type=" + this.type + ", amount=" + this.amount + ")";
            }

            public PreviousYearContributionToTransfer(Type type, Number number) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.type = type;
                this.amount = number;
            }

            public final Number getAmount() {
                return this.amount;
            }

            public final Type getType() {
                return this.type;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: TransferIsaTransferDetailsEntity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Total", "Partial", "None", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Type {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;
                public static final Type Total = new Type("Total", 0);
                public static final Type Partial = new Type("Partial", 1);
                public static final Type None = new Type("None", 2);

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{Total, Partial, None};
                }

                public static EnumEntries<Type> getEntries() {
                    return $ENTRIES;
                }

                public static Type valueOf(String str) {
                    return (Type) Enum.valueOf(Type.class, str);
                }

                public static Type[] values() {
                    return (Type[]) $VALUES.clone();
                }

                static {
                    Type[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private Type(String str, int i) {
                }
            }
        }
    }
}
