package com.moneyfarm.sections.newproductintro.detail.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt();

    /* renamed from: lambda$-1656312703, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f691lambda$1656312703 = ComposableLambdaKt.composableLambdaInstance(-1656312703, false, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1656312703$lambda$0;
            lambda__1656312703$lambda$0 = ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt.lambda__1656312703$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1656312703$lambda$0;
        }
    });

    /* renamed from: getLambda$-1656312703$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19939getLambda$1656312703$app_playStoreRelease() {
        return f691lambda$1656312703;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1656312703$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@814L43:OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1.kt#19nk0l");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1656312703, i, -1, "com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1Kt.lambda$-1656312703.<anonymous> (OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview1.kt:15)");
            }
            FeesTableKt.OptionStyleChoiceSingleLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
