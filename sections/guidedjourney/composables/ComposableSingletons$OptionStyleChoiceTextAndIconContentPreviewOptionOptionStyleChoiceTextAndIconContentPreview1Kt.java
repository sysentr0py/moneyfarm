package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt();

    /* renamed from: lambda$-337902139, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f533lambda$337902139 = ComposableLambdaKt.composableLambdaInstance(-337902139, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__337902139$lambda$0;
            lambda__337902139$lambda$0 = ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt.lambda__337902139$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__337902139$lambda$0;
        }
    });

    /* renamed from: getLambda$-337902139$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18789getLambda$337902139$app_playStoreRelease() {
        return f533lambda$337902139;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__337902139$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@792L44:OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-337902139, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1Kt.lambda$-337902139.<anonymous> (OptionStyleChoiceTextAndIconContentPreviewOptionOptionStyleChoiceTextAndIconContentPreview1.kt:15)");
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
