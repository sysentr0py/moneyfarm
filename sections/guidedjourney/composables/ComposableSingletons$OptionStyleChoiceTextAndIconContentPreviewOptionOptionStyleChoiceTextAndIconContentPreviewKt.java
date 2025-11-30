package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt();

    /* renamed from: lambda$-1761099365, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f534lambda$1761099365 = ComposableLambdaKt.composableLambdaInstance(-1761099365, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1761099365$lambda$0;
            lambda__1761099365$lambda$0 = ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt.lambda__1761099365$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1761099365$lambda$0;
        }
    });

    /* renamed from: getLambda$-1761099365$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18790getLambda$1761099365$app_playStoreRelease() {
        return f534lambda$1761099365;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1761099365$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@791L44:OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1761099365, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreviewKt.lambda$-1761099365.<anonymous> (OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview.kt:15)");
            }
            OptionKt.OptionStyleChoiceTextAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
