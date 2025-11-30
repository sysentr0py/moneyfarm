package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvancedFiltersViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "", "Loading", "Error", "FiltersReady", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$Error;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$FiltersReady;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$Loading;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface AdvancedFilterViewState {

    /* compiled from: AdvancedFiltersViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$Loading;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading implements AdvancedFilterViewState {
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
            return 343984705;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
        }
    }

    /* compiled from: AdvancedFiltersViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$Error;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements AdvancedFilterViewState {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.message + ")";
        }

        public Error(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: AdvancedFiltersViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState$FiltersReady;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "filterState", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersState;", "requestedCta", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "<init>", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersState;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;)V", "getFilterState", "()Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersState;", "getRequestedCta", "()Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FiltersReady implements AdvancedFilterViewState {
        public static final int $stable = 0;
        private final AdvancedFiltersState filterState;
        private final AdvancedFilterGroup requestedCta;

        public static /* synthetic */ FiltersReady copy$default(FiltersReady filtersReady, AdvancedFiltersState advancedFiltersState, AdvancedFilterGroup advancedFilterGroup, int i, Object obj) {
            if ((i & 1) != 0) {
                advancedFiltersState = filtersReady.filterState;
            }
            if ((i & 2) != 0) {
                advancedFilterGroup = filtersReady.requestedCta;
            }
            return filtersReady.copy(advancedFiltersState, advancedFilterGroup);
        }

        /* renamed from: component1, reason: from getter */
        public final AdvancedFiltersState getFilterState() {
            return this.filterState;
        }

        /* renamed from: component2, reason: from getter */
        public final AdvancedFilterGroup getRequestedCta() {
            return this.requestedCta;
        }

        public final FiltersReady copy(AdvancedFiltersState filterState, AdvancedFilterGroup requestedCta) {
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            return new FiltersReady(filterState, requestedCta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FiltersReady)) {
                return false;
            }
            FiltersReady filtersReady = (FiltersReady) other;
            return Intrinsics.areEqual(this.filterState, filtersReady.filterState) && Intrinsics.areEqual(this.requestedCta, filtersReady.requestedCta);
        }

        public int hashCode() {
            int hashCode = this.filterState.hashCode() * 31;
            AdvancedFilterGroup advancedFilterGroup = this.requestedCta;
            return hashCode + (advancedFilterGroup == null ? 0 : advancedFilterGroup.hashCode());
        }

        public String toString() {
            return "FiltersReady(filterState=" + this.filterState + ", requestedCta=" + this.requestedCta + ")";
        }

        public FiltersReady(AdvancedFiltersState filterState, AdvancedFilterGroup advancedFilterGroup) {
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            this.filterState = filterState;
            this.requestedCta = advancedFilterGroup;
        }

        public /* synthetic */ FiltersReady(AdvancedFiltersState advancedFiltersState, AdvancedFilterGroup advancedFilterGroup, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(advancedFiltersState, (i & 2) != 0 ? null : advancedFilterGroup);
        }

        public final AdvancedFiltersState getFilterState() {
            return this.filterState;
        }

        public final AdvancedFilterGroup getRequestedCta() {
            return this.requestedCta;
        }
    }
}
