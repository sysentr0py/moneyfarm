package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOReview {
    public static final int $stable = 0;
    public static final TOReview INSTANCE = new TOReview();

    /* compiled from: TOReviewViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$State;", "", "transfers", "", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "working", "", "tNcAccepted", "isConfirmAndContinueButtonEnabled", "<init>", "(Ljava/util/List;ZZZ)V", "getTransfers", "()Ljava/util/List;", "getWorking", "()Z", "getTNcAccepted", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 8;
        private final boolean isConfirmAndContinueButtonEnabled;
        private final boolean tNcAccepted;
        private final List<TransferEntity> transfers;
        private final boolean working;

        public State() {
            this(null, false, false, false, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, List list, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = state.transfers;
            }
            if ((i & 2) != 0) {
                z = state.working;
            }
            if ((i & 4) != 0) {
                z2 = state.tNcAccepted;
            }
            if ((i & 8) != 0) {
                z3 = state.isConfirmAndContinueButtonEnabled;
            }
            return state.copy(list, z, z2, z3);
        }

        public final List<TransferEntity> component1() {
            return this.transfers;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getWorking() {
            return this.working;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getTNcAccepted() {
            return this.tNcAccepted;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsConfirmAndContinueButtonEnabled() {
            return this.isConfirmAndContinueButtonEnabled;
        }

        public final State copy(List<TransferEntity> transfers, boolean working, boolean tNcAccepted, boolean isConfirmAndContinueButtonEnabled) {
            Intrinsics.checkNotNullParameter(transfers, "transfers");
            return new State(transfers, working, tNcAccepted, isConfirmAndContinueButtonEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.transfers, state.transfers) && this.working == state.working && this.tNcAccepted == state.tNcAccepted && this.isConfirmAndContinueButtonEnabled == state.isConfirmAndContinueButtonEnabled;
        }

        public int hashCode() {
            return (((((this.transfers.hashCode() * 31) + Boolean.hashCode(this.working)) * 31) + Boolean.hashCode(this.tNcAccepted)) * 31) + Boolean.hashCode(this.isConfirmAndContinueButtonEnabled);
        }

        public String toString() {
            return "State(transfers=" + this.transfers + ", working=" + this.working + ", tNcAccepted=" + this.tNcAccepted + ", isConfirmAndContinueButtonEnabled=" + this.isConfirmAndContinueButtonEnabled + ")";
        }

        public State(List<TransferEntity> transfers, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(transfers, "transfers");
            this.transfers = transfers;
            this.working = z;
            this.tNcAccepted = z2;
            this.isConfirmAndContinueButtonEnabled = z3;
        }

        public /* synthetic */ State(List list, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
        }

        public final boolean getTNcAccepted() {
            return this.tNcAccepted;
        }

        public final List<TransferEntity> getTransfers() {
            return this.transfers;
        }

        public final boolean getWorking() {
            return this.working;
        }

        public final boolean isConfirmAndContinueButtonEnabled() {
            return this.isConfirmAndContinueButtonEnabled;
        }
    }

    private TOReview() {
    }

    /* compiled from: TOReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "", "AddNewTransfer", "DeleteTransfer", "ClickedTermsAndConditions", "ConfirmAndContinue", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$AddNewTransfer;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$ClickedTermsAndConditions;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$ConfirmAndContinue;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$DeleteTransfer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: TOReviewViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$AddNewTransfer;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AddNewTransfer implements UserIntent {
            public static final int $stable = 0;
            public static final AddNewTransfer INSTANCE = new AddNewTransfer();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddNewTransfer)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1676202873;
            }

            public String toString() {
                return "AddNewTransfer";
            }

            private AddNewTransfer() {
            }
        }

        /* compiled from: TOReviewViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$DeleteTransfer;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "transfer", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/TransferEntity;)V", "getTransfer", "()Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class DeleteTransfer implements UserIntent {
            public static final int $stable = 8;
            private final TransferEntity transfer;

            public static /* synthetic */ DeleteTransfer copy$default(DeleteTransfer deleteTransfer, TransferEntity transferEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    transferEntity = deleteTransfer.transfer;
                }
                return deleteTransfer.copy(transferEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final TransferEntity getTransfer() {
                return this.transfer;
            }

            public final DeleteTransfer copy(TransferEntity transfer) {
                Intrinsics.checkNotNullParameter(transfer, "transfer");
                return new DeleteTransfer(transfer);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeleteTransfer) && Intrinsics.areEqual(this.transfer, ((DeleteTransfer) other).transfer);
            }

            public int hashCode() {
                return this.transfer.hashCode();
            }

            public String toString() {
                return "DeleteTransfer(transfer=" + this.transfer + ")";
            }

            public DeleteTransfer(TransferEntity transfer) {
                Intrinsics.checkNotNullParameter(transfer, "transfer");
                this.transfer = transfer;
            }

            public final TransferEntity getTransfer() {
                return this.transfer;
            }
        }

        /* compiled from: TOReviewViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$ClickedTermsAndConditions;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "accepted", "", "<init>", "(Z)V", "getAccepted", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ClickedTermsAndConditions implements UserIntent {
            public static final int $stable = 0;
            private final boolean accepted;

            public static /* synthetic */ ClickedTermsAndConditions copy$default(ClickedTermsAndConditions clickedTermsAndConditions, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = clickedTermsAndConditions.accepted;
                }
                return clickedTermsAndConditions.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getAccepted() {
                return this.accepted;
            }

            public final ClickedTermsAndConditions copy(boolean accepted) {
                return new ClickedTermsAndConditions(accepted);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ClickedTermsAndConditions) && this.accepted == ((ClickedTermsAndConditions) other).accepted;
            }

            public int hashCode() {
                return Boolean.hashCode(this.accepted);
            }

            public String toString() {
                return "ClickedTermsAndConditions(accepted=" + this.accepted + ")";
            }

            public ClickedTermsAndConditions(boolean z) {
                this.accepted = z;
            }

            public final boolean getAccepted() {
                return this.accepted;
            }
        }

        /* compiled from: TOReviewViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent$ConfirmAndContinue;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ConfirmAndContinue implements UserIntent {
            public static final int $stable = 0;
            public static final ConfirmAndContinue INSTANCE = new ConfirmAndContinue();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConfirmAndContinue)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1052220013;
            }

            public String toString() {
                return "ConfirmAndContinue";
            }

            private ConfirmAndContinue() {
            }
        }
    }
}
