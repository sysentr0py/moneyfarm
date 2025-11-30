package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarPreviewAvatarAvatarPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt {
    public static final ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt INSTANCE = new ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt();

    /* renamed from: lambda$-1562116532, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f141lambda$1562116532 = ComposableLambdaKt.composableLambdaInstance(-1562116532, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1562116532$lambda$0;
            lambda__1562116532$lambda$0 = ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt.lambda__1562116532$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1562116532$lambda$0;
        }
    });

    /* renamed from: getLambda$-1562116532$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11489getLambda$1562116532$designSystem_playStoreRelease() {
        return f141lambda$1562116532;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1562116532$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C13@599L15:AvatarPreviewAvatarAvatarPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1562116532, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarPreviewAvatarAvatarPreview1Kt.lambda$-1562116532.<anonymous> (AvatarPreviewAvatarAvatarPreview1.kt:13)");
            }
            AvatarKt.AvatarPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
