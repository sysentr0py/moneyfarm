package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt();

    /* renamed from: lambda$-385996003, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f540lambda$385996003 = ComposableLambdaKt.composableLambdaInstance(-385996003, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__385996003$lambda$0;
            lambda__385996003$lambda$0 = ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt.lambda__385996003$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__385996003$lambda$0;
        }
    });

    /* renamed from: getLambda$-385996003$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18800getLambda$385996003$app_playStoreRelease() {
        return f540lambda$385996003;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__385996003$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@763L39:OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-385996003, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1Kt.lambda$-385996003.<anonymous> (OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleGridTextOnlyContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
