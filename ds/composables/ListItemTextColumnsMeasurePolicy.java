package com.moneyfarm.ds.composables;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: ListItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\u00020\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/composables/ListItemTextColumnsMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "<init>", "()V", "safeMinIntrinsicWidth", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "safeMinIntrinsicWidth-0kLqBqw", "(Landroidx/compose/ui/layout/Measurable;J)I", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ListItemTextColumnsMeasurePolicy implements MeasurePolicy {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    /* renamed from: safeMinIntrinsicWidth-0kLqBqw, reason: not valid java name */
    private final int m12076safeMinIntrinsicWidth0kLqBqw(Measurable measurable, long j) {
        return RangesKt.coerceAtMost(measurable.minIntrinsicWidth(Constraints.m8800getMaxHeightimpl(j)), Constraints.m8801getMaxWidthimpl(j));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo427measure3p2s80s(MeasureScope measure, List<? extends Measurable> measurables, final long j) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        Measurable measurable = measurables.get(0);
        int m12076safeMinIntrinsicWidth0kLqBqw = m12076safeMinIntrinsicWidth0kLqBqw(measurable, j);
        Measurable measurable2 = (Measurable) CollectionsKt.getOrNull(measurables, 1);
        if (measurable2 == null) {
            final Placeable mo7522measureBRTryo0 = measurable.mo7522measureBRTryo0(Constraints.m8791copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
            return MeasureScope.layout$default(measure, Constraints.m8801getMaxWidthimpl(j), mo7522measureBRTryo0.getHeight(), null, new Function1() { // from class: com.moneyfarm.ds.composables.ListItemTextColumnsMeasurePolicy$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit measure_3p2s80s$lambda$0;
                    measure_3p2s80s$lambda$0 = ListItemTextColumnsMeasurePolicy.measure_3p2s80s$lambda$0(Placeable.this, (Placeable.PlacementScope) obj);
                    return measure_3p2s80s$lambda$0;
                }
            }, 4, null);
        }
        int m12076safeMinIntrinsicWidth0kLqBqw2 = m12076safeMinIntrinsicWidth0kLqBqw(measurable2, j);
        int m8801getMaxWidthimpl = Constraints.m8801getMaxWidthimpl(j) - m12076safeMinIntrinsicWidth0kLqBqw;
        if (m8801getMaxWidthimpl < m12076safeMinIntrinsicWidth0kLqBqw2) {
            m8801getMaxWidthimpl = MathKt.roundToInt(Constraints.m8801getMaxWidthimpl(j) / 2.0f);
        }
        final Placeable mo7522measureBRTryo02 = measurable2.mo7522measureBRTryo0(Constraints.m8791copyZbe2FdA$default(j, 0, m8801getMaxWidthimpl, 0, 0, 12, null));
        final Placeable mo7522measureBRTryo03 = measurable.mo7522measureBRTryo0(Constraints.m8791copyZbe2FdA$default(j, 0, Constraints.m8801getMaxWidthimpl(j) - mo7522measureBRTryo02.getWidth(), 0, 0, 12, null));
        final int max = Math.max(mo7522measureBRTryo03.getHeight(), mo7522measureBRTryo02.getHeight());
        return MeasureScope.layout$default(measure, Constraints.m8801getMaxWidthimpl(j), max, null, new Function1() { // from class: com.moneyfarm.ds.composables.ListItemTextColumnsMeasurePolicy$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit measure_3p2s80s$lambda$1;
                measure_3p2s80s$lambda$1 = ListItemTextColumnsMeasurePolicy.measure_3p2s80s$lambda$1(Placeable.this, max, mo7522measureBRTryo02, j, (Placeable.PlacementScope) obj);
                return measure_3p2s80s$lambda$1;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$0(Placeable placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$1(Placeable placeable, int i, Placeable placeable2, long j, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, MathKt.roundToInt((i - placeable.getHeight()) / 2.0f), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(layout, placeable2, Constraints.m8801getMaxWidthimpl(j) - placeable2.getWidth(), MathKt.roundToInt((i - placeable2.getHeight()) / 2.0f), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
