package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt {
    public static final ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt INSTANCE = new ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt();

    /* renamed from: lambda$-134299452, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f134lambda$134299452 = ComposableLambdaKt.composableLambdaInstance(-134299452, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__134299452$lambda$0;
            lambda__134299452$lambda$0 = ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt.lambda__134299452$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__134299452$lambda$0;
        }
    });

    /* renamed from: getLambda$-134299452$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11478getLambda$134299452$designSystem_playStoreRelease() {
        return f134lambda$134299452;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__134299452$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@657L26:AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-134299452, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreviewKt.lambda$-134299452.<anonymous> (AvatarGroupDoublePreviewAvatarAvatarGroupDoublePreview.kt:14)");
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
