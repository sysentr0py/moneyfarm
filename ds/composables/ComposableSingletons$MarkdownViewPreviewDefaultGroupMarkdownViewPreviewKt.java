package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MarkdownViewPreviewDefaultGroupMarkdownViewPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt {
    public static final ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt INSTANCE = new ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$507299940 = ComposableLambdaKt.composableLambdaInstance(507299940, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_507299940$lambda$0;
            lambda_507299940$lambda$0 = ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt.lambda_507299940$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_507299940$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$507299940$designSystem_playStoreRelease() {
        return lambda$507299940;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_507299940$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@651L21:MarkdownViewPreviewDefaultGroupMarkdownViewPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(507299940, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MarkdownViewPreviewDefaultGroupMarkdownViewPreviewKt.lambda$507299940.<anonymous> (MarkdownViewPreviewDefaultGroupMarkdownViewPreview.kt:14)");
            }
            MarkdownViewKt.MarkdownViewPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
