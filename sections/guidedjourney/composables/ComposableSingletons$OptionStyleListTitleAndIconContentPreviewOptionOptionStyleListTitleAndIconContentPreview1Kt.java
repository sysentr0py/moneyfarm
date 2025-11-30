package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt();

    /* renamed from: lambda$-637970083, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f550lambda$637970083 = ComposableLambdaKt.composableLambdaInstance(-637970083, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__637970083$lambda$0;
            lambda__637970083$lambda$0 = ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt.lambda__637970083$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__637970083$lambda$0;
        }
    });

    /* renamed from: getLambda$-637970083$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18818getLambda$637970083$app_playStoreRelease() {
        return f550lambda$637970083;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__637970083$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@787L43:OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-637970083, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1Kt.lambda$-637970083.<anonymous> (OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview1.kt:15)");
            }
            OptionKt.OptionStyleListTitleAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
