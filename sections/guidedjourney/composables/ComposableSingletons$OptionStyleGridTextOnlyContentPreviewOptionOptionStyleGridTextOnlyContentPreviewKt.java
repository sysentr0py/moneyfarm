package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt();

    /* renamed from: lambda$-699051365, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f541lambda$699051365 = ComposableLambdaKt.composableLambdaInstance(-699051365, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__699051365$lambda$0;
            lambda__699051365$lambda$0 = ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt.lambda__699051365$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__699051365$lambda$0;
        }
    });

    /* renamed from: getLambda$-699051365$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18802getLambda$699051365$app_playStoreRelease() {
        return f541lambda$699051365;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__699051365$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@762L39:OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699051365, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreviewKt.lambda$-699051365.<anonymous> (OptionStyleGridTextOnlyContentPreviewOptionOptionStyleGridTextOnlyContentPreview.kt:14)");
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
