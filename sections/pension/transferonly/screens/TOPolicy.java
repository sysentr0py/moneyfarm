package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOPolicyViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOPolicy {
    public static final int $stable = 0;
    public static final TOPolicy INSTANCE = new TOPolicy();

    /* compiled from: TOPolicyViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$State;", "", TransferOnlyRoute.ARG_POLICY_NUMBER, "", "isContinueButtonEnabled", "", "<init>", "(Ljava/lang/String;Z)V", "getPolicyNumber", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final boolean isContinueButtonEnabled;
        private final String policyNumber;

        /* JADX WARN: Multi-variable type inference failed */
        public State() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ State copy$default(State state, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = state.policyNumber;
            }
            if ((i & 2) != 0) {
                z = state.isContinueButtonEnabled;
            }
            return state.copy(str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        public final State copy(String policyNumber, boolean isContinueButtonEnabled) {
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            return new State(policyNumber, isContinueButtonEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.policyNumber, state.policyNumber) && this.isContinueButtonEnabled == state.isContinueButtonEnabled;
        }

        public int hashCode() {
            return (this.policyNumber.hashCode() * 31) + Boolean.hashCode(this.isContinueButtonEnabled);
        }

        public String toString() {
            return "State(policyNumber=" + this.policyNumber + ", isContinueButtonEnabled=" + this.isContinueButtonEnabled + ")";
        }

        public State(String policyNumber, boolean z) {
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            this.policyNumber = policyNumber;
            this.isContinueButtonEnabled = z;
        }

        public /* synthetic */ State(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z);
        }

        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final boolean isContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }
    }

    private TOPolicy() {
    }

    /* compiled from: TOPolicyViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent;", "", "PolicyUpdated", "Submit", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent$PolicyUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent$Submit;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: TOPolicyViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent$PolicyUpdated;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent;", TransferOnlyRoute.ARG_POLICY_NUMBER, "", "<init>", "(Ljava/lang/String;)V", "getPolicyNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PolicyUpdated implements UserIntent {
            public static final int $stable = 0;
            private final String policyNumber;

            public static /* synthetic */ PolicyUpdated copy$default(PolicyUpdated policyUpdated, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = policyUpdated.policyNumber;
                }
                return policyUpdated.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPolicyNumber() {
                return this.policyNumber;
            }

            public final PolicyUpdated copy(String policyNumber) {
                Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
                return new PolicyUpdated(policyNumber);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PolicyUpdated) && Intrinsics.areEqual(this.policyNumber, ((PolicyUpdated) other).policyNumber);
            }

            public int hashCode() {
                return this.policyNumber.hashCode();
            }

            public String toString() {
                return "PolicyUpdated(policyNumber=" + this.policyNumber + ")";
            }

            public PolicyUpdated(String policyNumber) {
                Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
                this.policyNumber = policyNumber;
            }

            public final String getPolicyNumber() {
                return this.policyNumber;
            }
        }

        /* compiled from: TOPolicyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent$Submit;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Submit implements UserIntent {
            public static final int $stable = 0;
            public static final Submit INSTANCE = new Submit();

            private Submit() {
            }
        }
    }
}
