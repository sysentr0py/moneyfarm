package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ListItemPreviewListItemsListItemPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt {
    public static final ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt INSTANCE = new ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$855617480 = ComposableLambdaKt.composableLambdaInstance(855617480, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_855617480$lambda$0;
            lambda_855617480$lambda$0 = ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt.lambda_855617480$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_855617480$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$855617480$designSystem_playStoreRelease() {
        return lambda$855617480;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_855617480$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@621L17:ListItemPreviewListItemsListItemPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(855617480, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemPreviewListItemsListItemPreviewKt.lambda$855617480.<anonymous> (ListItemPreviewListItemsListItemPreview.kt:14)");
            }
            ListItemKt.ListItemPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
