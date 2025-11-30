package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt();

    /* renamed from: lambda$-476097123, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f537lambda$476097123 = ComposableLambdaKt.composableLambdaInstance(-476097123, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__476097123$lambda$0;
            lambda__476097123$lambda$0 = ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt.lambda__476097123$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__476097123$lambda$0;
        }
    });

    /* renamed from: getLambda$-476097123$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18793getLambda$476097123$app_playStoreRelease() {
        return f537lambda$476097123;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__476097123$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@797L45:OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-476097123, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1Kt.lambda$-476097123.<anonymous> (OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview1.kt:15)");
            }
            OptionKt.OptionStyleChoiceTitleAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
