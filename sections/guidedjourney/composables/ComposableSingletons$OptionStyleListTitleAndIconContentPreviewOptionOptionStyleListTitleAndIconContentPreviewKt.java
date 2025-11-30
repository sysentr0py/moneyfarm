package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2080513179 = ComposableLambdaKt.composableLambdaInstance(2080513179, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2080513179$lambda$0;
            lambda_2080513179$lambda$0 = ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt.lambda_2080513179$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2080513179$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2080513179$app_playStoreRelease() {
        return lambda$2080513179;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2080513179$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@782L43:OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2080513179, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreviewKt.lambda$2080513179.<anonymous> (OptionStyleListTitleAndIconContentPreviewOptionOptionStyleListTitleAndIconContentPreview.kt:14)");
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
