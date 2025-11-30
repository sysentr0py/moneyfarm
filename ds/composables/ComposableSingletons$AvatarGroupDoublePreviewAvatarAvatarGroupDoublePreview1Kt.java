package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt {
    public static final ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt INSTANCE = new ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt();

    /* renamed from: lambda$-1829412108, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f133lambda$1829412108 = ComposableLambdaKt.composableLambdaInstance(-1829412108, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1829412108$lambda$0;
            lambda__1829412108$lambda$0 = ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt.lambda__1829412108$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1829412108$lambda$0;
        }
    });

    /* renamed from: getLambda$-1829412108$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11476getLambda$1829412108$designSystem_playStoreRelease() {
        return f133lambda$1829412108;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1829412108$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@658L26:AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1829412108, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1Kt.lambda$-1829412108.<anonymous> (AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview1.kt:14)");
            }
            AvatarKt.AvatarGroupDoublePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
