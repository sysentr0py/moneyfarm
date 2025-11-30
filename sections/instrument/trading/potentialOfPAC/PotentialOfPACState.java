package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.models.PotentialOfPACSection;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PotentialOfPACState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "", "Error", "Idle", "Data", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Data;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Error;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Idle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface PotentialOfPACState {

    /* compiled from: PotentialOfPACState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Error;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements PotentialOfPACState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1349505750;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
        }
    }

    /* compiled from: PotentialOfPACState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Idle;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Idle implements PotentialOfPACState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 182185286;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
        }
    }

    /* compiled from: PotentialOfPACState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState$Data;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "sections", "", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection;", "sliderData", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PacSliderData;", "loading", "", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PacSliderData;Z)V", "getSections", "()Ljava/util/List;", "getSliderData", "()Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PacSliderData;", "getLoading", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Data implements PotentialOfPACState {
        public static final int $stable = 8;
        private final boolean loading;
        private final List<PotentialOfPACSection> sections;
        private final PacSliderData sliderData;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, List list, PacSliderData pacSliderData, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = data.sections;
            }
            if ((i & 2) != 0) {
                pacSliderData = data.sliderData;
            }
            if ((i & 4) != 0) {
                z = data.loading;
            }
            return data.copy(list, pacSliderData, z);
        }

        public final List<PotentialOfPACSection> component1() {
            return this.sections;
        }

        /* renamed from: component2, reason: from getter */
        public final PacSliderData getSliderData() {
            return this.sliderData;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final Data copy(List<? extends PotentialOfPACSection> sections, PacSliderData sliderData, boolean loading) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(sliderData, "sliderData");
            return new Data(sections, sliderData, loading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.sections, data.sections) && Intrinsics.areEqual(this.sliderData, data.sliderData) && this.loading == data.loading;
        }

        public int hashCode() {
            return (((this.sections.hashCode() * 31) + this.sliderData.hashCode()) * 31) + Boolean.hashCode(this.loading);
        }

        public String toString() {
            return "Data(sections=" + this.sections + ", sliderData=" + this.sliderData + ", loading=" + this.loading + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Data(List<? extends PotentialOfPACSection> sections, PacSliderData sliderData, boolean z) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(sliderData, "sliderData");
            this.sections = sections;
            this.sliderData = sliderData;
            this.loading = z;
        }

        public /* synthetic */ Data(List list, PacSliderData pacSliderData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, pacSliderData, (i & 4) != 0 ? false : z);
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<PotentialOfPACSection> getSections() {
            return this.sections;
        }

        public final PacSliderData getSliderData() {
            return this.sliderData;
        }
    }
}
