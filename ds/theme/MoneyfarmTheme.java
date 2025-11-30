package com.moneyfarm.ds.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: MoneyfarmTheme.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmTheme;", "", "<init>", "()V", "typography", "Lcom/moneyfarm/ds/theme/MoneyfarmTypography;", "getTypography", "(Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/theme/MoneyfarmTypography;", "colors", "Lcom/moneyfarm/ds/theme/MoneyfarmColors;", "getColors", "(Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/theme/MoneyfarmColors;", "shapes", "Lcom/moneyfarm/ds/theme/MoneyfarmShapes;", "getShapes", "(Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/theme/MoneyfarmShapes;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MoneyfarmTheme {
    public static final int $stable = 0;
    public static final MoneyfarmTheme INSTANCE = new MoneyfarmTheme();

    private MoneyfarmTheme() {
    }

    public final MoneyfarmTypography getTypography(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -25431149, "C(<get-typography>)74@3414L7:MoneyfarmTheme.kt#vuipf3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-25431149, i, -1, "com.moneyfarm.ds.theme.MoneyfarmTheme.<get-typography> (MoneyfarmTheme.kt:74)");
        }
        ProvidableCompositionLocal<MoneyfarmTypography> localMoneyfarmTypography = MoneyfarmThemeKt.getLocalMoneyfarmTypography();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localMoneyfarmTypography);
        ComposerKt.sourceInformationMarkerEnd(composer);
        MoneyfarmTypography moneyfarmTypography = (MoneyfarmTypography) consume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return moneyfarmTypography;
    }

    public final MoneyfarmColors getColors(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1355325964, "C(<get-colors>)78@3512L7:MoneyfarmTheme.kt#vuipf3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1355325964, i, -1, "com.moneyfarm.ds.theme.MoneyfarmTheme.<get-colors> (MoneyfarmTheme.kt:78)");
        }
        ProvidableCompositionLocal<MoneyfarmColors> localMoneyfarmColors = MoneyfarmThemeKt.getLocalMoneyfarmColors();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localMoneyfarmColors);
        ComposerKt.sourceInformationMarkerEnd(composer);
        MoneyfarmColors moneyfarmColors = (MoneyfarmColors) consume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return moneyfarmColors;
    }

    public final MoneyfarmShapes getShapes(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -687831114, "C(<get-shapes>)82@3610L7:MoneyfarmTheme.kt#vuipf3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-687831114, i, -1, "com.moneyfarm.ds.theme.MoneyfarmTheme.<get-shapes> (MoneyfarmTheme.kt:82)");
        }
        ProvidableCompositionLocal<MoneyfarmShapes> localMoneyfarmShapes = MoneyfarmThemeKt.getLocalMoneyfarmShapes();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localMoneyfarmShapes);
        ComposerKt.sourceInformationMarkerEnd(composer);
        MoneyfarmShapes moneyfarmShapes = (MoneyfarmShapes) consume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return moneyfarmShapes;
    }
}
