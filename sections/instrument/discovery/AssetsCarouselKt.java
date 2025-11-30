package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AssetsCarousel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"AssetsCarouselLargePreview", "", "(Landroidx/compose/runtime/Composer;I)V", "AssetsCarouselSmallPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AssetsCarouselKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetsCarouselLargePreview$lambda$0(int i, Composer composer, int i2) {
        AssetsCarouselLargePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetsCarouselSmallPreview$lambda$1(int i, Composer composer, int i2) {
        AssetsCarouselSmallPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void AssetsCarouselLargePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1620634715);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetsCarouselLargePreview)128@5089L230:AssetsCarousel.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1620634715, i, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarouselLargePreview (AssetsCarousel.kt:128)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AssetsCarouselKt.INSTANCE.getLambda$1830525279$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarouselKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetsCarouselLargePreview$lambda$0;
                    AssetsCarouselLargePreview$lambda$0 = AssetsCarouselKt.AssetsCarouselLargePreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetsCarouselLargePreview$lambda$0;
                }
            });
        }
    }

    private static final void AssetsCarouselSmallPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1756989479);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetsCarouselSmallPreview)139@5385L230:AssetsCarousel.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1756989479, i, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarouselSmallPreview (AssetsCarousel.kt:139)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AssetsCarouselKt.INSTANCE.getLambda$1966880043$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarouselKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetsCarouselSmallPreview$lambda$1;
                    AssetsCarouselSmallPreview$lambda$1 = AssetsCarouselKt.AssetsCarouselSmallPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetsCarouselSmallPreview$lambda$1;
                }
            });
        }
    }
}
