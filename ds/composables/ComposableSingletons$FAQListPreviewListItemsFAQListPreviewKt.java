package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FAQListPreviewListItemsFAQListPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt {
    public static final ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt INSTANCE = new ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$695028892 = ComposableLambdaKt.composableLambdaInstance(695028892, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_695028892$lambda$0;
            lambda_695028892$lambda$0 = ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt.lambda_695028892$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_695028892$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$695028892$designSystem_playStoreRelease() {
        return lambda$695028892;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_695028892$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@616L16:FAQListPreviewListItemsFAQListPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(695028892, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FAQListPreviewListItemsFAQListPreviewKt.lambda$695028892.<anonymous> (FAQListPreviewListItemsFAQListPreview.kt:14)");
            }
            FAQListKt.FAQListPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
