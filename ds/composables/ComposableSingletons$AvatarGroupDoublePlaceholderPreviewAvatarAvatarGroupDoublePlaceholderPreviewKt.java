package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt {
    public static final ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt INSTANCE = new ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$438330372 = ComposableLambdaKt.composableLambdaInstance(438330372, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_438330372$lambda$0;
            lambda_438330372$lambda$0 = ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt.lambda_438330372$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_438330372$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$438330372$designSystem_playStoreRelease() {
        return lambda$438330372;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_438330372$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@712L37:AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(438330372, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreviewKt.lambda$438330372.<anonymous> (AvatarGroupDoublePlaceholderPreviewAvatarAvatarGroupDoublePlaceholderPreview.kt:14)");
            }
            AvatarKt.AvatarGroupDoublePlaceholderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
