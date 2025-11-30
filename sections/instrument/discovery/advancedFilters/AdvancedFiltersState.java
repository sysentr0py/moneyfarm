package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvancedFiltersViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tHÆ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tHÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t2\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersState;", "", "groups", "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "workingValues", "", "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/FilterValue;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/FilterValues;", "appliedValues", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getGroups", "()Ljava/util/List;", "getWorkingValues", "()Ljava/util/Map;", "getAppliedValues", "hasUnappliedChanges", "", "getHasUnappliedChanges", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AdvancedFiltersState {
    public static final int $stable = 8;
    private final Map<String, FilterValue> appliedValues;
    private final List<AdvancedFilterGroup> groups;
    private final Map<String, FilterValue> workingValues;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvancedFiltersState copy$default(AdvancedFiltersState advancedFiltersState, List list, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = advancedFiltersState.groups;
        }
        if ((i & 2) != 0) {
            map = advancedFiltersState.workingValues;
        }
        if ((i & 4) != 0) {
            map2 = advancedFiltersState.appliedValues;
        }
        return advancedFiltersState.copy(list, map, map2);
    }

    public final List<AdvancedFilterGroup> component1() {
        return this.groups;
    }

    public final Map<String, FilterValue> component2() {
        return this.workingValues;
    }

    public final Map<String, FilterValue> component3() {
        return this.appliedValues;
    }

    public final AdvancedFiltersState copy(List<? extends AdvancedFilterGroup> groups, Map<String, ? extends FilterValue> workingValues, Map<String, ? extends FilterValue> appliedValues) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(workingValues, "workingValues");
        Intrinsics.checkNotNullParameter(appliedValues, "appliedValues");
        return new AdvancedFiltersState(groups, workingValues, appliedValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedFiltersState)) {
            return false;
        }
        AdvancedFiltersState advancedFiltersState = (AdvancedFiltersState) other;
        return Intrinsics.areEqual(this.groups, advancedFiltersState.groups) && Intrinsics.areEqual(this.workingValues, advancedFiltersState.workingValues) && Intrinsics.areEqual(this.appliedValues, advancedFiltersState.appliedValues);
    }

    public int hashCode() {
        return (((this.groups.hashCode() * 31) + this.workingValues.hashCode()) * 31) + this.appliedValues.hashCode();
    }

    public String toString() {
        return "AdvancedFiltersState(groups=" + this.groups + ", workingValues=" + this.workingValues + ", appliedValues=" + this.appliedValues + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdvancedFiltersState(List<? extends AdvancedFilterGroup> groups, Map<String, ? extends FilterValue> workingValues, Map<String, ? extends FilterValue> appliedValues) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(workingValues, "workingValues");
        Intrinsics.checkNotNullParameter(appliedValues, "appliedValues");
        this.groups = groups;
        this.workingValues = workingValues;
        this.appliedValues = appliedValues;
    }

    public /* synthetic */ AdvancedFiltersState(List list, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final Map<String, FilterValue> getAppliedValues() {
        return this.appliedValues;
    }

    public final List<AdvancedFilterGroup> getGroups() {
        return this.groups;
    }

    public final Map<String, FilterValue> getWorkingValues() {
        return this.workingValues;
    }

    public final boolean getHasUnappliedChanges() {
        return !Intrinsics.areEqual(this.workingValues, this.appliedValues);
    }
}
