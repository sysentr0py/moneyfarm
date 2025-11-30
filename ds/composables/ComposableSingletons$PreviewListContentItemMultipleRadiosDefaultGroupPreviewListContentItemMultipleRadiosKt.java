package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt {
    public static final ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt INSTANCE = new ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt();
    private static Function2<Composer, Integer, Unit> lambda$900718820 = ComposableLambdaKt.composableLambdaInstance(900718820, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_900718820$lambda$0;
            lambda_900718820$lambda$0 = ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt.lambda_900718820$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_900718820$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$900718820$designSystem_playStoreRelease() {
        return lambda$900718820;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_900718820$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@736L38:PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900718820, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadiosKt.lambda$900718820.<anonymous> (PreviewListContentItemMultipleRadiosDefaultGroupPreviewListContentItemMultipleRadios.kt:14)");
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
