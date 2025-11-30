package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1401479835 = ComposableLambdaKt.composableLambdaInstance(1401479835, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1401479835$lambda$0;
            lambda_1401479835$lambda$0 = ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt.lambda_1401479835$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1401479835$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1401479835$app_playStoreRelease() {
        return lambda$1401479835;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1401479835$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@762L39:OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1401479835, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreviewKt.lambda$1401479835.<anonymous> (OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview.kt:14)");
            }
            OptionKt.OptionStyleChoiceNoIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
