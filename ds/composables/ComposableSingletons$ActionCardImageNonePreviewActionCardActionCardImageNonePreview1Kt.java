package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardImageNonePreviewActionCardActionCardImageNonePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt {
    public static final ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt INSTANCE = new ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt();

    /* renamed from: lambda$-417103754, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f111lambda$417103754 = ComposableLambdaKt.composableLambdaInstance(-417103754, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__417103754$lambda$0;
            lambda__417103754$lambda$0 = ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt.lambda__417103754$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__417103754$lambda$0;
        }
    });

    /* renamed from: getLambda$-417103754$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11432getLambda$417103754$designSystem_playStoreRelease() {
        return f111lambda$417103754;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__417103754$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@680L28:ActionCardImageNonePreviewActionCardActionCardImageNonePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417103754, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreview1Kt.lambda$-417103754.<anonymous> (ActionCardImageNonePreviewActionCardActionCardImageNonePreview1.kt:14)");
            }
            ActionCardKt.ActionCardImageNonePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
