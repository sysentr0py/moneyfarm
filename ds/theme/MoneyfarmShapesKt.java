package com.moneyfarm.ds.theme;

import androidx.compose.material.Shapes;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmShapes.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toMaterialShapes", "Landroidx/compose/material/Shapes;", "Lcom/moneyfarm/ds/theme/MoneyfarmShapes;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MoneyfarmShapesKt {
    public static final Shapes toMaterialShapes(MoneyfarmShapes moneyfarmShapes) {
        Intrinsics.checkNotNullParameter(moneyfarmShapes, "<this>");
        return new Shapes(moneyfarmShapes.getSmall(), moneyfarmShapes.getMedium(), moneyfarmShapes.getLarge());
    }
}
