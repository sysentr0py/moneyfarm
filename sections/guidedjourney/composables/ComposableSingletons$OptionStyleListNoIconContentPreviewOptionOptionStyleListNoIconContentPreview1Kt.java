package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt();

    /* renamed from: lambda$-698028195, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f545lambda$698028195 = ComposableLambdaKt.composableLambdaInstance(-698028195, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__698028195$lambda$0;
            lambda__698028195$lambda$0 = ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt.lambda__698028195$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__698028195$lambda$0;
        }
    });

    /* renamed from: getLambda$-698028195$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18807getLambda$698028195$app_playStoreRelease() {
        return f545lambda$698028195;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__698028195$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@753L37:OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-698028195, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1Kt.lambda$-698028195.<anonymous> (OptionStyleListNoIconContentPreviewOptionOptionStyleListNoIconContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleListNoIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
