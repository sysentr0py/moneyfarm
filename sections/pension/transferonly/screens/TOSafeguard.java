package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOSafeguardViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSafeguard {
    public static final int $stable = 0;
    public static final TOSafeguard INSTANCE = new TOSafeguard();

    /* compiled from: TOSafeguardViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003JD\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$State;", "", "hasBenefitsCheck", "", "iAmBankrupt", "isContinueButtonEnabled", "working", "to2FCTransfer", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;)V", "getHasBenefitsCheck", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIAmBankrupt", "()Z", "getWorking", "getTo2FCTransfer", "()Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;)Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$State;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final Boolean hasBenefitsCheck;
        private final Boolean iAmBankrupt;
        private final boolean isContinueButtonEnabled;
        private final TransferOnlyRoute.TO2FCTransfer to2FCTransfer;
        private final boolean working;

        public static /* synthetic */ State copy$default(State state, Boolean bool, Boolean bool2, boolean z, boolean z2, TransferOnlyRoute.TO2FCTransfer tO2FCTransfer, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = state.hasBenefitsCheck;
            }
            if ((i & 2) != 0) {
                bool2 = state.iAmBankrupt;
            }
            if ((i & 4) != 0) {
                z = state.isContinueButtonEnabled;
            }
            if ((i & 8) != 0) {
                z2 = state.working;
            }
            if ((i & 16) != 0) {
                tO2FCTransfer = state.to2FCTransfer;
            }
            TransferOnlyRoute.TO2FCTransfer tO2FCTransfer2 = tO2FCTransfer;
            boolean z3 = z;
            return state.copy(bool, bool2, z3, z2, tO2FCTransfer2);
        }

        /* renamed from: component1, reason: from getter */
        public final Boolean getHasBenefitsCheck() {
            return this.hasBenefitsCheck;
        }

        /* renamed from: component2, reason: from getter */
        public final Boolean getIAmBankrupt() {
            return this.iAmBankrupt;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getWorking() {
            return this.working;
        }

        /* renamed from: component5, reason: from getter */
        public final TransferOnlyRoute.TO2FCTransfer getTo2FCTransfer() {
            return this.to2FCTransfer;
        }

        public final State copy(Boolean hasBenefitsCheck, Boolean iAmBankrupt, boolean isContinueButtonEnabled, boolean working, TransferOnlyRoute.TO2FCTransfer to2FCTransfer) {
            Intrinsics.checkNotNullParameter(to2FCTransfer, "to2FCTransfer");
            return new State(hasBenefitsCheck, iAmBankrupt, isContinueButtonEnabled, working, to2FCTransfer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.hasBenefitsCheck, state.hasBenefitsCheck) && Intrinsics.areEqual(this.iAmBankrupt, state.iAmBankrupt) && this.isContinueButtonEnabled == state.isContinueButtonEnabled && this.working == state.working && Intrinsics.areEqual(this.to2FCTransfer, state.to2FCTransfer);
        }

        public int hashCode() {
            Boolean bool = this.hasBenefitsCheck;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.iAmBankrupt;
            return ((((((hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isContinueButtonEnabled)) * 31) + Boolean.hashCode(this.working)) * 31) + this.to2FCTransfer.hashCode();
        }

        public String toString() {
            return "State(hasBenefitsCheck=" + this.hasBenefitsCheck + ", iAmBankrupt=" + this.iAmBankrupt + ", isContinueButtonEnabled=" + this.isContinueButtonEnabled + ", working=" + this.working + ", to2FCTransfer=" + this.to2FCTransfer + ")";
        }

        public State(Boolean bool, Boolean bool2, boolean z, boolean z2, TransferOnlyRoute.TO2FCTransfer to2FCTransfer) {
            Intrinsics.checkNotNullParameter(to2FCTransfer, "to2FCTransfer");
            this.hasBenefitsCheck = bool;
            this.iAmBankrupt = bool2;
            this.isContinueButtonEnabled = z;
            this.working = z2;
            this.to2FCTransfer = to2FCTransfer;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ State(Boolean bool, Boolean bool2, boolean z, boolean z2, TransferOnlyRoute.TO2FCTransfer tO2FCTransfer, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, bool2, z, r6, r7);
            TransferOnlyRoute.TO2FCTransfer tO2FCTransfer2;
            boolean z3;
            bool = (i & 1) != 0 ? null : bool;
            bool2 = (i & 2) != 0 ? null : bool2;
            z = (i & 4) != 0 ? false : z;
            if ((i & 8) != 0) {
                tO2FCTransfer2 = tO2FCTransfer;
                z3 = false;
            } else {
                tO2FCTransfer2 = tO2FCTransfer;
                z3 = z2;
            }
        }

        public final Boolean getHasBenefitsCheck() {
            return this.hasBenefitsCheck;
        }

        public final Boolean getIAmBankrupt() {
            return this.iAmBankrupt;
        }

        public final boolean isContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        public final boolean getWorking() {
            return this.working;
        }

        public final TransferOnlyRoute.TO2FCTransfer getTo2FCTransfer() {
            return this.to2FCTransfer;
        }
    }

    private TOSafeguard() {
    }

    /* compiled from: TOSafeguardViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "", "SetBenefitsCheck", "SetBankruptcy", "Submit", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$SetBankruptcy;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$SetBenefitsCheck;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$Submit;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: TOSafeguardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$SetBenefitsCheck;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "hasChecked", "", "<init>", "(Z)V", "getHasChecked", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SetBenefitsCheck implements UserIntent {
            public static final int $stable = 0;
            private final boolean hasChecked;

            public static /* synthetic */ SetBenefitsCheck copy$default(SetBenefitsCheck setBenefitsCheck, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = setBenefitsCheck.hasChecked;
                }
                return setBenefitsCheck.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getHasChecked() {
                return this.hasChecked;
            }

            public final SetBenefitsCheck copy(boolean hasChecked) {
                return new SetBenefitsCheck(hasChecked);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetBenefitsCheck) && this.hasChecked == ((SetBenefitsCheck) other).hasChecked;
            }

            public int hashCode() {
                return Boolean.hashCode(this.hasChecked);
            }

            public String toString() {
                return "SetBenefitsCheck(hasChecked=" + this.hasChecked + ")";
            }

            public SetBenefitsCheck(boolean z) {
                this.hasChecked = z;
            }

            public final boolean getHasChecked() {
                return this.hasChecked;
            }
        }

        /* compiled from: TOSafeguardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$SetBankruptcy;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "isBankrupt", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SetBankruptcy implements UserIntent {
            public static final int $stable = 0;
            private final boolean isBankrupt;

            public static /* synthetic */ SetBankruptcy copy$default(SetBankruptcy setBankruptcy, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = setBankruptcy.isBankrupt;
                }
                return setBankruptcy.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getIsBankrupt() {
                return this.isBankrupt;
            }

            public final SetBankruptcy copy(boolean isBankrupt) {
                return new SetBankruptcy(isBankrupt);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetBankruptcy) && this.isBankrupt == ((SetBankruptcy) other).isBankrupt;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isBankrupt);
            }

            public String toString() {
                return "SetBankruptcy(isBankrupt=" + this.isBankrupt + ")";
            }

            public SetBankruptcy(boolean z) {
                this.isBankrupt = z;
            }

            public final boolean isBankrupt() {
                return this.isBankrupt;
            }
        }

        /* compiled from: TOSafeguardViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent$Submit;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Submit implements UserIntent {
            public static final int $stable = 0;
            public static final Submit INSTANCE = new Submit();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Submit)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -188458005;
            }

            public String toString() {
                return "Submit";
            }

            private Submit() {
            }
        }
    }
}
