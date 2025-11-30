package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt {
    public static final ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt INSTANCE = new ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1584113668 = ComposableLambdaKt.composableLambdaInstance(1584113668, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1584113668$lambda$0;
            lambda_1584113668$lambda$0 = ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt.lambda_1584113668$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1584113668$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1584113668$designSystem_playStoreRelease() {
        return lambda$1584113668;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1584113668$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@712L37:AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1584113668, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreviewKt.lambda$1584113668.<anonymous> (AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview.kt:14)");
            }
            AvatarKt.AvatarGroupTriplePlaceholderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
