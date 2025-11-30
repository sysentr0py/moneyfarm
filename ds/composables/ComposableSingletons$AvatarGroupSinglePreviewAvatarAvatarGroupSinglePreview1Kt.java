package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt {
    public static final ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt INSTANCE = new ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt();

    /* renamed from: lambda$-1941370728, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f135lambda$1941370728 = ComposableLambdaKt.composableLambdaInstance(-1941370728, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1941370728$lambda$0;
            lambda__1941370728$lambda$0 = ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt.lambda__1941370728$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1941370728$lambda$0;
        }
    });

    /* renamed from: getLambda$-1941370728$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11480getLambda$1941370728$designSystem_playStoreRelease() {
        return f135lambda$1941370728;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1941370728$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@658L26:AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1941370728, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1Kt.lambda$-1941370728.<anonymous> (AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview1.kt:14)");
            }
            AvatarKt.AvatarGroupSinglePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
