package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$425327515 = ComposableLambdaKt.composableLambdaInstance(425327515, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_425327515$lambda$0;
            lambda_425327515$lambda$0 = ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt.lambda_425327515$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_425327515$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$425327515$app_playStoreRelease() {
        return lambda$425327515;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_425327515$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@752L37:OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(425327515, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreviewKt.lambda$425327515.<anonymous> (OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview.kt:14)");
            }
            OptionKt.OptionStyleListNoTagsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
