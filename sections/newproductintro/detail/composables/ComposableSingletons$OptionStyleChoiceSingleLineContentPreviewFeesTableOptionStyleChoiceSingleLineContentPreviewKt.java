package com.moneyfarm.sections.newproductintro.detail.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt();

    /* renamed from: lambda$-879904045, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f692lambda$879904045 = ComposableLambdaKt.composableLambdaInstance(-879904045, false, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__879904045$lambda$0;
            lambda__879904045$lambda$0 = ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt.lambda__879904045$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__879904045$lambda$0;
        }
    });

    /* renamed from: getLambda$-879904045$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19940getLambda$879904045$app_playStoreRelease() {
        return f692lambda$879904045;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__879904045$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@813L43:OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview.kt#19nk0l");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-879904045, i, -1, "com.moneyfarm.sections.newproductintro.detail.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreviewKt.lambda$-879904045.<anonymous> (OptionStyleChoiceSingleLineContentPreviewFeesTableOptionStyleChoiceSingleLineContentPreview.kt:15)");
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
