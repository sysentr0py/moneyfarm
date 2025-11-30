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

/* compiled from: CuratedCollectionsCarousel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"CuratedCollectionsPagerShimmerPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "CuratedCollectionsPagerPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CuratedCollectionsCarouselKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CuratedCollectionsPagerPreview$lambda$1(int i, Composer composer, int i2) {
        CuratedCollectionsPagerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CuratedCollectionsPagerShimmerPreview$lambda$0(int i, Composer composer, int i2) {
        CuratedCollectionsPagerShimmerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CuratedCollectionsPagerShimmerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1558557344);
        ComposerKt.sourceInformation(startRestartGroup, "C(CuratedCollectionsPagerShimmerPreview)153@5798L238:CuratedCollectionsCarousel.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1558557344, i, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsPagerShimmerPreview (CuratedCollectionsCarousel.kt:153)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CuratedCollectionsCarouselKt.INSTANCE.m19156getLambda$1578419236$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarouselKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CuratedCollectionsPagerShimmerPreview$lambda$0;
                    CuratedCollectionsPagerShimmerPreview$lambda$0 = CuratedCollectionsCarouselKt.CuratedCollectionsPagerShimmerPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CuratedCollectionsPagerShimmerPreview$lambda$0;
                }
            });
        }
    }

    private static final void CuratedCollectionsPagerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1038071587);
        ComposerKt.sourceInformation(startRestartGroup, "C(CuratedCollectionsPagerPreview)167@6106L206:CuratedCollectionsCarousel.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1038071587, i, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsPagerPreview (CuratedCollectionsCarousel.kt:167)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CuratedCollectionsCarouselKt.INSTANCE.getLambda$336583719$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarouselKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CuratedCollectionsPagerPreview$lambda$1;
                    CuratedCollectionsPagerPreview$lambda$1 = CuratedCollectionsCarouselKt.CuratedCollectionsPagerPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CuratedCollectionsPagerPreview$lambda$1;
                }
            });
        }
    }
}
