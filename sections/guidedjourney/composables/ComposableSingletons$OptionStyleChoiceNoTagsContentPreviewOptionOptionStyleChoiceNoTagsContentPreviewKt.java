package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt();

    /* renamed from: lambda$-1642175845, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f530lambda$1642175845 = ComposableLambdaKt.composableLambdaInstance(-1642175845, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1642175845$lambda$0;
            lambda__1642175845$lambda$0 = ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt.lambda__1642175845$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1642175845$lambda$0;
        }
    });

    /* renamed from: getLambda$-1642175845$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18785getLambda$1642175845$app_playStoreRelease() {
        return f530lambda$1642175845;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1642175845$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@762L39:OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1642175845, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreviewKt.lambda$-1642175845.<anonymous> (OptionStyleChoiceNoTagsContentPreviewOptionOptionStyleChoiceNoTagsContentPreview.kt:14)");
            }
            OptionKt.OptionStyleChoiceNoTagsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
