package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt {
    public static final ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt INSTANCE = new ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$25818984 = ComposableLambdaKt.composableLambdaInstance(25818984, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_25818984$lambda$0;
            lambda_25818984$lambda$0 = ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt.lambda_25818984$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_25818984$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$25818984$designSystem_playStoreRelease() {
        return lambda$25818984;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_25818984$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@658L26:AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(25818984, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1Kt.lambda$25818984.<anonymous> (AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview1.kt:14)");
            }
            AvatarKt.AvatarPlaceholderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
