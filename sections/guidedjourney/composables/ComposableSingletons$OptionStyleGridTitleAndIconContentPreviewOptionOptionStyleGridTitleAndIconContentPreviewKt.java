package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt();

    /* renamed from: lambda$-1596588901, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f543lambda$1596588901 = ComposableLambdaKt.composableLambdaInstance(-1596588901, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1596588901$lambda$0;
            lambda__1596588901$lambda$0 = ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt.lambda__1596588901$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1596588901$lambda$0;
        }
    });

    /* renamed from: getLambda$-1596588901$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18805getLambda$1596588901$app_playStoreRelease() {
        return f543lambda$1596588901;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1596588901$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@782L43:OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1596588901, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreviewKt.lambda$-1596588901.<anonymous> (OptionStyleGridTitleAndIconContentPreviewOptionOptionStyleGridTitleAndIconContentPreview.kt:14)");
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
