package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt();

    /* renamed from: lambda$-1718810213, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f536lambda$1718810213 = ComposableLambdaKt.composableLambdaInstance(-1718810213, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1718810213$lambda$0;
            lambda__1718810213$lambda$0 = ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt.lambda__1718810213$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1718810213$lambda$0;
        }
    });

    /* renamed from: getLambda$-1718810213$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18792getLambda$1718810213$app_playStoreRelease() {
        return f536lambda$1718810213;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1718810213$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@772L41:OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1718810213, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreviewKt.lambda$-1718810213.<anonymous> (OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview.kt:14)");
            }
            OptionKt.OptionStyleChoiceTextOnlyContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
