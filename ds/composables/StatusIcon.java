package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.CheckboxState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StepChoice.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/StatusIcon;", "", "Checkbox", "Chevron", "Radio", "Lcom/moneyfarm/ds/composables/StatusIcon$Checkbox;", "Lcom/moneyfarm/ds/composables/StatusIcon$Chevron;", "Lcom/moneyfarm/ds/composables/StatusIcon$Radio;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface StatusIcon {

    /* compiled from: StepChoice.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/composables/StatusIcon$Checkbox;", "Lcom/moneyfarm/ds/composables/StatusIcon;", "state", "Lcom/moneyfarm/ds/composables/models/CheckboxState;", "<init>", "(Lcom/moneyfarm/ds/composables/models/CheckboxState;)V", "getState", "()Lcom/moneyfarm/ds/composables/models/CheckboxState;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Checkbox implements StatusIcon {
        public static final int $stable = 0;
        private final CheckboxState state;

        public static /* synthetic */ Checkbox copy$default(Checkbox checkbox, CheckboxState checkboxState, int i, Object obj) {
            if ((i & 1) != 0) {
                checkboxState = checkbox.state;
            }
            return checkbox.copy(checkboxState);
        }

        /* renamed from: component1, reason: from getter */
        public final CheckboxState getState() {
            return this.state;
        }

        public final Checkbox copy(CheckboxState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Checkbox(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Checkbox) && this.state == ((Checkbox) other).state;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "Checkbox(state=" + this.state + ")";
        }

        public Checkbox(CheckboxState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
        }

        public final CheckboxState getState() {
            return this.state;
        }
    }

    /* compiled from: StepChoice.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/StatusIcon$Chevron;", "Lcom/moneyfarm/ds/composables/StatusIcon;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Chevron implements StatusIcon {
        public static final int $stable = 0;
        public static final Chevron INSTANCE = new Chevron();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chevron)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1060791834;
        }

        public String toString() {
            return "Chevron";
        }

        private Chevron() {
        }
    }

    /* compiled from: StepChoice.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/StatusIcon$Radio;", "Lcom/moneyfarm/ds/composables/StatusIcon;", "checked", "", "<init>", "(Z)V", "getChecked", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Radio implements StatusIcon {
        public static final int $stable = 0;
        private final boolean checked;

        public static /* synthetic */ Radio copy$default(Radio radio, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = radio.checked;
            }
            return radio.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        public final Radio copy(boolean checked) {
            return new Radio(checked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Radio) && this.checked == ((Radio) other).checked;
        }

        public int hashCode() {
            return Boolean.hashCode(this.checked);
        }

        public String toString() {
            return "Radio(checked=" + this.checked + ")";
        }

        public Radio(boolean z) {
            this.checked = z;
        }

        public final boolean getChecked() {
            return this.checked;
        }
    }
}
