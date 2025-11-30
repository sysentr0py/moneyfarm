package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt();

    /* renamed from: lambda$-1857020389, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f529lambda$1857020389 = ComposableLambdaKt.composableLambdaInstance(-1857020389, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1857020389$lambda$0;
            lambda__1857020389$lambda$0 = ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt.lambda__1857020389$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1857020389$lambda$0;
        }
    });

    /* renamed from: getLambda$-1857020389$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18783getLambda$1857020389$app_playStoreRelease() {
        return f529lambda$1857020389;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1857020389$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@777L42:OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1857020389, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreviewKt.lambda$-1857020389.<anonymous> (OptionStyleChoiceMultiLineContentPreviewOptionOptionStyleChoiceMultiLineContentPreview.kt:14)");
            }
            OptionKt.OptionStyleChoiceMultiLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
