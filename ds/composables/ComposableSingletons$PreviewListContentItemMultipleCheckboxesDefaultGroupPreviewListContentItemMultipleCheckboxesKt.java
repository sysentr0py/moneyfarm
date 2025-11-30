package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxes.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt {
    public static final ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt INSTANCE = new ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt();

    /* renamed from: lambda$-1601479644, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f278lambda$1601479644 = ComposableLambdaKt.composableLambdaInstance(-1601479644, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1601479644$lambda$0;
            lambda__1601479644$lambda$0 = ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt.lambda__1601479644$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1601479644$lambda$0;
        }
    });

    /* renamed from: getLambda$-1601479644$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11735getLambda$1601479644$designSystem_playStoreRelease() {
        return f278lambda$1601479644;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1601479644$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@760L42:PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxes.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1601479644, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxesKt.lambda$-1601479644.<anonymous> (PreviewListContentItemMultipleCheckboxesDefaultGroupPreviewListContentItemMultipleCheckboxes.kt:15)");
            }
            ListContentItemKt.PreviewListContentItemMultipleCheckboxes(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
