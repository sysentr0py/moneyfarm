package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterValue;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvancedFiltersViewModel.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u0002\u001a0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u0002\u001aB\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0006*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e\u001aB\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0006*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n*\"\u0010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0012"}, d2 = {"FilterValues", "", "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/FilterValue;", "getSelection", "", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/FilterValues;", "groupId", "getRange", "Lkotlin/Pair;", "", "withSelection", "filterId", "isSelected", "", "withRange", "min", "max", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdvancedFiltersViewModelKt {
    public static final Set<String> getSelection(Map<String, ? extends FilterValue> map, String groupId) {
        Set<String> ids;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        FilterValue filterValue = map.get(groupId);
        FilterValue.Selection selection = filterValue instanceof FilterValue.Selection ? (FilterValue.Selection) filterValue : null;
        return (selection == null || (ids = selection.getIds()) == null) ? SetsKt.emptySet() : ids;
    }

    public static final Pair<Float, Float> getRange(Map<String, ? extends FilterValue> map, String groupId) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        FilterValue filterValue = map.get(groupId);
        FilterValue.Range range = filterValue instanceof FilterValue.Range ? (FilterValue.Range) filterValue : null;
        if (range != null) {
            return TuplesKt.to(Float.valueOf(range.getMin()), Float.valueOf(range.getMax()));
        }
        return null;
    }

    public static final Map<String, FilterValue> withSelection(Map<String, ? extends FilterValue> map, String groupId, String filterId, boolean z) {
        Set minus;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Set<String> selection = getSelection(map, groupId);
        if (z) {
            minus = SetsKt.plus(selection, filterId);
        } else {
            minus = SetsKt.minus(selection, filterId);
        }
        if (minus.isEmpty()) {
            return MapsKt.minus(map, groupId);
        }
        return MapsKt.plus(map, TuplesKt.to(groupId, new FilterValue.Selection(minus)));
    }

    public static final Map<String, FilterValue> withRange(Map<String, ? extends FilterValue> map, String groupId, float f, float f2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return MapsKt.plus(map, TuplesKt.to(groupId, new FilterValue.Range(f, f2)));
    }
}
