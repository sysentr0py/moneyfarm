package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt {
    public static final ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt INSTANCE = new ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt();

    /* renamed from: lambda$-1070613454, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f279lambda$1070613454 = ComposableLambdaKt.composableLambdaInstance(-1070613454, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1070613454$lambda$0;
            lambda__1070613454$lambda$0 = ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt.lambda__1070613454$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1070613454$lambda$0;
        }
    });

    /* renamed from: getLambda$-1070613454$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11737getLambda$1070613454$designSystem_playStoreRelease() {
        return f279lambda$1070613454;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1070613454$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@737L38:PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1070613454, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1Kt.lambda$-1070613454.<anonymous> (PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios1.kt:14)");
            }
            ListContentItemKt.PreviewListContentItemMultipleRadios(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
