package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt {
    public static final ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt INSTANCE = new ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$543289420 = ComposableLambdaKt.composableLambdaInstance(543289420, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_543289420$lambda$0;
            lambda_543289420$lambda$0 = ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt.lambda_543289420$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_543289420$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$543289420$designSystem_playStoreRelease() {
        return lambda$543289420;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_543289420$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@713L37:AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(543289420, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1Kt.lambda$543289420.<anonymous> (AvatarGroupSinglePlaceholderPreviewAvatarAvatarGroupSinglePlaceholderPreview1.kt:14)");
            }
            AvatarKt.AvatarGroupSinglePlaceholderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
