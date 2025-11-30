package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdgeToEdgeInsets.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ds/composables/EdgeToEdgeInsets;", "", "<init>", "()V", "topBarInsetsPadding", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "topBarInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EdgeToEdgeInsets {
    public static final int $stable = 0;
    public static final EdgeToEdgeInsets INSTANCE = new EdgeToEdgeInsets();

    private EdgeToEdgeInsets() {
    }

    public final Modifier topBarInsetsPadding(Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, 2109513617, "C(topBarInsetsPadding)13@500L14:EdgeToEdgeInsets.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2109513617, i, -1, "com.moneyfarm.ds.composables.EdgeToEdgeInsets.topBarInsetsPadding (EdgeToEdgeInsets.kt:13)");
        }
        Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(modifier, topBarInsets(composer, (i >> 3) & 14));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return windowInsetsPadding;
    }

    public final WindowInsets topBarInsets(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1200036308, "C(topBarInsets)16@571L11:EdgeToEdgeInsets.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1200036308, i, -1, "com.moneyfarm.ds.composables.EdgeToEdgeInsets.topBarInsets (EdgeToEdgeInsets.kt:16)");
        }
        WindowInsets m1301onlybOOhFvg = WindowInsetsKt.m1301onlybOOhFvg(WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6), WindowInsetsSides.m1315plusgK_yJZ4(WindowInsetsSides.INSTANCE.m1329getTopJoeWqyM(), WindowInsetsSides.INSTANCE.m1325getHorizontalJoeWqyM()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m1301onlybOOhFvg;
    }
}
