package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityRow.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ActivityRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "entry", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "firstSlice", "", "lastSlice", "<init>", "(Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;ZZ)V", "getEntry", "()Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "getFirstSlice", "()Z", "getLastSlice", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ActivityRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final Entry.EntriesGroup entry;
    private final boolean firstSlice;
    private final boolean lastSlice;

    public static /* synthetic */ ActivityRow copy$default(ActivityRow activityRow, Entry.EntriesGroup entriesGroup, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            entriesGroup = activityRow.entry;
        }
        if ((i & 2) != 0) {
            z = activityRow.firstSlice;
        }
        if ((i & 4) != 0) {
            z2 = activityRow.lastSlice;
        }
        return activityRow.copy(entriesGroup, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final Entry.EntriesGroup getEntry() {
        return this.entry;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFirstSlice() {
        return this.firstSlice;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getLastSlice() {
        return this.lastSlice;
    }

    public final ActivityRow copy(Entry.EntriesGroup entry, boolean firstSlice, boolean lastSlice) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new ActivityRow(entry, firstSlice, lastSlice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityRow)) {
            return false;
        }
        ActivityRow activityRow = (ActivityRow) other;
        return Intrinsics.areEqual(this.entry, activityRow.entry) && this.firstSlice == activityRow.firstSlice && this.lastSlice == activityRow.lastSlice;
    }

    public int hashCode() {
        return (((this.entry.hashCode() * 31) + Boolean.hashCode(this.firstSlice)) * 31) + Boolean.hashCode(this.lastSlice);
    }

    public String toString() {
        return "ActivityRow(entry=" + this.entry + ", firstSlice=" + this.firstSlice + ", lastSlice=" + this.lastSlice + ")";
    }

    public final Entry.EntriesGroup getEntry() {
        return this.entry;
    }

    public final boolean getFirstSlice() {
        return this.firstSlice;
    }

    public final boolean getLastSlice() {
        return this.lastSlice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityRow(Entry.EntriesGroup entry, boolean z, boolean z2) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.entry = entry;
        this.firstSlice = z;
        this.lastSlice = z2;
    }
}
