package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfTag.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfTagKt {
    public static final ComposableSingletons$MfTagKt INSTANCE = new ComposableSingletons$MfTagKt();

    /* renamed from: lambda$-1946672250, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f254lambda$1946672250 = ComposableLambdaKt.composableLambdaInstance(-1946672250, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfTagKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1946672250$lambda$0;
            lambda__1946672250$lambda$0 = ComposableSingletons$MfTagKt.lambda__1946672250$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1946672250$lambda$0;
        }
    });

    /* renamed from: lambda$-269093676, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f255lambda$269093676 = ComposableLambdaKt.composableLambdaInstance(-269093676, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfTagKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__269093676$lambda$1;
            lambda__269093676$lambda$1 = ComposableSingletons$MfTagKt.lambda__269093676$lambda$1((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__269093676$lambda$1;
        }
    });

    /* renamed from: getLambda$-1946672250$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11698getLambda$1946672250$designSystem_playStoreRelease() {
        return f254lambda$1946672250;
    }

    /* renamed from: getLambda$-269093676$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11699getLambda$269093676$designSystem_playStoreRelease() {
        return f255lambda$269093676;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1946672250$lambda$0(BoxScope IconOnly, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(IconOnly, "$this$IconOnly");
        ComposerKt.sourceInformation(composer, "C176@6718L133:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946672250, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfTagKt.lambda$-1946672250.<anonymous> (MfTag.kt:176)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("paint-bucket"), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__269093676$lambda$1(BoxScope WithText, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(WithText, "$this$WithText");
        ComposerKt.sourceInformation(composer, "C186@6981L139:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-269093676, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfTagKt.lambda$-269093676.<anonymous> (MfTag.kt:186)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
