package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FaqCardPreviewDefaultGroupFaqCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt {
    public static final ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt INSTANCE = new ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2017102384 = ComposableLambdaKt.composableLambdaInstance(2017102384, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2017102384$lambda$0;
            lambda_2017102384$lambda$0 = ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt.lambda_2017102384$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2017102384$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2017102384$app_playStoreRelease() {
        return lambda$2017102384;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2017102384$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@656L16:FaqCardPreviewDefaultGroupFaqCardPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2017102384, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$FaqCardPreviewDefaultGroupFaqCardPreviewKt.lambda$2017102384.<anonymous> (FaqCardPreviewDefaultGroupFaqCardPreview.kt:14)");
            }
            FaqCardKt.FaqCardPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
