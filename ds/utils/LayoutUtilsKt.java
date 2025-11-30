package com.moneyfarm.ds.utils;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: LayoutUtils.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0003\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"maxWidth", "Landroidx/compose/ui/Modifier;", "fraction", "", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LayoutUtilsKt {
    public static final Modifier maxWidth(Modifier modifier, final float f) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return LayoutModifierKt.layout(modifier, new Function3() { // from class: com.moneyfarm.ds.utils.LayoutUtilsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                MeasureResult maxWidth$lambda$1;
                maxWidth$lambda$1 = LayoutUtilsKt.maxWidth$lambda$1(f, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                return maxWidth$lambda$1;
            }
        });
    }

    public static /* synthetic */ Modifier maxWidth$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return maxWidth(modifier, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult maxWidth$lambda$1(float f, MeasureScope layout, Measurable measurable, Constraints constraints) {
        long value;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (Constraints.m8797getHasBoundedWidthimpl(constraints.getValue())) {
            value = Constraints.m8791copyZbe2FdA$default(constraints.getValue(), 0, MathKt.roundToInt(Constraints.m8801getMaxWidthimpl(constraints.getValue()) * f), 0, 0, 13, null);
        } else {
            value = constraints.getValue();
        }
        final Placeable mo7522measureBRTryo0 = measurable.mo7522measureBRTryo0(value);
        return MeasureScope.layout$default(layout, mo7522measureBRTryo0.getWidth(), mo7522measureBRTryo0.getHeight(), null, new Function1() { // from class: com.moneyfarm.ds.utils.LayoutUtilsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit maxWidth$lambda$1$lambda$0;
                maxWidth$lambda$1$lambda$0 = LayoutUtilsKt.maxWidth$lambda$1$lambda$0(Placeable.this, (Placeable.PlacementScope) obj);
                return maxWidth$lambda$1$lambda$0;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maxWidth$lambda$1$lambda$0(Placeable placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
