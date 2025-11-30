package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt {
    public static final ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt INSTANCE = new ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt();

    /* renamed from: lambda$-1014641020, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f140lambda$1014641020 = ComposableLambdaKt.composableLambdaInstance(-1014641020, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1014641020$lambda$0;
            lambda__1014641020$lambda$0 = ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt.lambda__1014641020$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1014641020$lambda$0;
        }
    });

    /* renamed from: getLambda$-1014641020$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11488getLambda$1014641020$designSystem_playStoreRelease() {
        return f140lambda$1014641020;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1014641020$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@657L26:AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1014641020, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreviewKt.lambda$-1014641020.<anonymous> (AvatarPlaceholderPreviewAvatarAvatarPlaceholderPreview.kt:14)");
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
