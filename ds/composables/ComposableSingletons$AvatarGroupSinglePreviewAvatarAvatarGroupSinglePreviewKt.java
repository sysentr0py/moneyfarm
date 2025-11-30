package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt {
    public static final ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt INSTANCE = new ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt();

    /* renamed from: lambda$-186767484, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f136lambda$186767484 = ComposableLambdaKt.composableLambdaInstance(-186767484, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__186767484$lambda$0;
            lambda__186767484$lambda$0 = ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt.lambda__186767484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__186767484$lambda$0;
        }
    });

    /* renamed from: getLambda$-186767484$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11481getLambda$186767484$designSystem_playStoreRelease() {
        return f136lambda$186767484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__186767484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@657L26:AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-186767484, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreviewKt.lambda$-186767484.<anonymous> (AvatarGroupSinglePreviewAvatarAvatarGroupSinglePreview.kt:14)");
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
