package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOProviderViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider;", "", "<init>", "()V", "State", "UserIntent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOProvider {
    public static final int $stable = 0;
    public static final TOProvider INSTANCE = new TOProvider();

    /* compiled from: TOProviderViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$State;", "", "selectedProviderId", "", "selectedProviderName", "isContinueButtonEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getSelectedProviderId", "()Ljava/lang/String;", "getSelectedProviderName", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final boolean isContinueButtonEnabled;
        private final String selectedProviderId;
        private final String selectedProviderName;

        public State() {
            this(null, null, false, 7, null);
        }

        public static /* synthetic */ State copy$default(State state, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = state.selectedProviderId;
            }
            if ((i & 2) != 0) {
                str2 = state.selectedProviderName;
            }
            if ((i & 4) != 0) {
                z = state.isContinueButtonEnabled;
            }
            return state.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSelectedProviderId() {
            return this.selectedProviderId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSelectedProviderName() {
            return this.selectedProviderName;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }

        public final State copy(String selectedProviderId, String selectedProviderName, boolean isContinueButtonEnabled) {
            Intrinsics.checkNotNullParameter(selectedProviderId, "selectedProviderId");
            Intrinsics.checkNotNullParameter(selectedProviderName, "selectedProviderName");
            return new State(selectedProviderId, selectedProviderName, isContinueButtonEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.selectedProviderId, state.selectedProviderId) && Intrinsics.areEqual(this.selectedProviderName, state.selectedProviderName) && this.isContinueButtonEnabled == state.isContinueButtonEnabled;
        }

        public int hashCode() {
            return (((this.selectedProviderId.hashCode() * 31) + this.selectedProviderName.hashCode()) * 31) + Boolean.hashCode(this.isContinueButtonEnabled);
        }

        public String toString() {
            return "State(selectedProviderId=" + this.selectedProviderId + ", selectedProviderName=" + this.selectedProviderName + ", isContinueButtonEnabled=" + this.isContinueButtonEnabled + ")";
        }

        public State(String selectedProviderId, String selectedProviderName, boolean z) {
            Intrinsics.checkNotNullParameter(selectedProviderId, "selectedProviderId");
            Intrinsics.checkNotNullParameter(selectedProviderName, "selectedProviderName");
            this.selectedProviderId = selectedProviderId;
            this.selectedProviderName = selectedProviderName;
            this.isContinueButtonEnabled = z;
        }

        public /* synthetic */ State(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z);
        }

        public final String getSelectedProviderId() {
            return this.selectedProviderId;
        }

        public final String getSelectedProviderName() {
            return this.selectedProviderName;
        }

        public final boolean isContinueButtonEnabled() {
            return this.isContinueButtonEnabled;
        }
    }

    private TOProvider() {
    }

    /* compiled from: TOProviderViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent;", "", "OpenProviderSearch", "Submit", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent$OpenProviderSearch;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent$Submit;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: TOProviderViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent$OpenProviderSearch;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class OpenProviderSearch implements UserIntent {
            public static final int $stable = 0;
            public static final OpenProviderSearch INSTANCE = new OpenProviderSearch();

            private OpenProviderSearch() {
            }
        }

        /* compiled from: TOProviderViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent$Submit;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOProvider$UserIntent;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Submit implements UserIntent {
            public static final int $stable = 0;
            public static final Submit INSTANCE = new Submit();

            private Submit() {
            }
        }
    }
}
