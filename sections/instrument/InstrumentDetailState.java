package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "", "InstrumentContentState", "Loading", "Error", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState$Error;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState$InstrumentContentState;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface InstrumentDetailState {

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailState$InstrumentContentState;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "isin", "", "items", "", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "isRefreshing", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getIsin", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InstrumentContentState implements InstrumentDetailState {
        public static final int $stable = 8;
        private final boolean isRefreshing;
        private final String isin;
        private final List<SectionInstrumentDetail> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InstrumentContentState copy$default(InstrumentContentState instrumentContentState, String str, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrumentContentState.isin;
            }
            if ((i & 2) != 0) {
                list = instrumentContentState.items;
            }
            if ((i & 4) != 0) {
                z = instrumentContentState.isRefreshing;
            }
            return instrumentContentState.copy(str, list, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        public final List<SectionInstrumentDetail> component2() {
            return this.items;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsRefreshing() {
            return this.isRefreshing;
        }

        public final InstrumentContentState copy(String isin, List<? extends SectionInstrumentDetail> items, boolean isRefreshing) {
            Intrinsics.checkNotNullParameter(isin, "isin");
            Intrinsics.checkNotNullParameter(items, "items");
            return new InstrumentContentState(isin, items, isRefreshing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentContentState)) {
                return false;
            }
            InstrumentContentState instrumentContentState = (InstrumentContentState) other;
            return Intrinsics.areEqual(this.isin, instrumentContentState.isin) && Intrinsics.areEqual(this.items, instrumentContentState.items) && this.isRefreshing == instrumentContentState.isRefreshing;
        }

        public int hashCode() {
            return (((this.isin.hashCode() * 31) + this.items.hashCode()) * 31) + Boolean.hashCode(this.isRefreshing);
        }

        public String toString() {
            return "InstrumentContentState(isin=" + this.isin + ", items=" + this.items + ", isRefreshing=" + this.isRefreshing + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InstrumentContentState(String isin, List<? extends SectionInstrumentDetail> items, boolean z) {
            Intrinsics.checkNotNullParameter(isin, "isin");
            Intrinsics.checkNotNullParameter(items, "items");
            this.isin = isin;
            this.items = items;
            this.isRefreshing = z;
        }

        public /* synthetic */ InstrumentContentState(String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? false : z);
        }

        public final String getIsin() {
            return this.isin;
        }

        public final List<SectionInstrumentDetail> getItems() {
            return this.items;
        }

        public final boolean isRefreshing() {
            return this.isRefreshing;
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailState$Loading;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements InstrumentDetailState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 145112699;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }
    }

    /* compiled from: InstrumentDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailState$Error;", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements InstrumentDetailState {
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
            return 842953479;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
        }
    }
}
