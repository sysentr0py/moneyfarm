package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt {
    public static final ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt INSTANCE = new ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$958796236 = ComposableLambdaKt.composableLambdaInstance(958796236, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_958796236$lambda$0;
            lambda_958796236$lambda$0 = ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt.lambda_958796236$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_958796236$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$958796236$designSystem_playStoreRelease() {
        return lambda$958796236;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_958796236$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@713L37:AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(958796236, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1Kt.lambda$958796236.<anonymous> (AvatarGroupTriplePlaceholderPreviewAvatarAvatarGroupTriplePlaceholderPreview1.kt:14)");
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
