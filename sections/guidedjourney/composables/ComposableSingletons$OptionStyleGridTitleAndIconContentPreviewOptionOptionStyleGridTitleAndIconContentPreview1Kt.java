package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt();

    /* renamed from: lambda$-1271836835, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f542lambda$1271836835 = ComposableLambdaKt.composableLambdaInstance(-1271836835, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1271836835$lambda$0;
            lambda__1271836835$lambda$0 = ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt.lambda__1271836835$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1271836835$lambda$0;
        }
    });

    /* renamed from: getLambda$-1271836835$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18803getLambda$1271836835$app_playStoreRelease() {
        return f542lambda$1271836835;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1271836835$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@787L43:OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271836835, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1Kt.lambda$-1271836835.<anonymous> (OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview1.kt:15)");
            }
            OptionKt.OptionStyleGridTitleAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
