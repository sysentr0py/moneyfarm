package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt();

    /* renamed from: lambda$-778234019, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f547lambda$778234019 = ComposableLambdaKt.composableLambdaInstance(-778234019, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__778234019$lambda$0;
            lambda__778234019$lambda$0 = ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt.lambda__778234019$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__778234019$lambda$0;
        }
    });

    /* renamed from: getLambda$-778234019$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18810getLambda$778234019$app_playStoreRelease() {
        return f547lambda$778234019;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__778234019$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@753L37:OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-778234019, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1Kt.lambda$-778234019.<anonymous> (OptionStyleListNoTagsContentPreviewOptionOptionStyleListNoTagsContentPreview1.kt:14)");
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
