package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiniCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MiniCardPreviewKt {
    public static final ComposableSingletons$MiniCardPreviewKt INSTANCE = new ComposableSingletons$MiniCardPreviewKt();

    /* renamed from: lambda$-2058099621, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f276lambda$2058099621 = ComposableLambdaKt.composableLambdaInstance(-2058099621, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__2058099621$lambda$0;
            lambda__2058099621$lambda$0 = ComposableSingletons$MiniCardPreviewKt.lambda__2058099621$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__2058099621$lambda$0;
        }
    });

    /* renamed from: lambda$-1990737659, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f275lambda$1990737659 = ComposableLambdaKt.composableLambdaInstance(-1990737659, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1990737659$lambda$1;
            lambda__1990737659$lambda$1 = ComposableSingletons$MiniCardPreviewKt.lambda__1990737659$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1990737659$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1500005896 = ComposableLambdaKt.composableLambdaInstance(1500005896, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1500005896$lambda$2;
            lambda_1500005896$lambda$2 = ComposableSingletons$MiniCardPreviewKt.lambda_1500005896$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1500005896$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$876262490 = ComposableLambdaKt.composableLambdaInstance(876262490, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_876262490$lambda$5;
            lambda_876262490$lambda$5 = ComposableSingletons$MiniCardPreviewKt.lambda_876262490$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_876262490$lambda$5;
        }
    });

    /* renamed from: lambda$-567653346, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f277lambda$567653346 = ComposableLambdaKt.composableLambdaInstance(-567653346, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__567653346$lambda$6;
            lambda__567653346$lambda$6 = ComposableSingletons$MiniCardPreviewKt.lambda__567653346$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__567653346$lambda$6;
        }
    });

    /* renamed from: getLambda$-1990737659$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11731getLambda$1990737659$designSystem_playStoreRelease() {
        return f275lambda$1990737659;
    }

    /* renamed from: getLambda$-2058099621$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11732getLambda$2058099621$designSystem_playStoreRelease() {
        return f276lambda$2058099621;
    }

    /* renamed from: getLambda$-567653346$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11733getLambda$567653346$designSystem_playStoreRelease() {
        return f277lambda$567653346;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1500005896$designSystem_playStoreRelease() {
        return lambda$1500005896;
    }

    public final Function2<Composer, Integer, Unit> getLambda$876262490$designSystem_playStoreRelease() {
        return lambda$876262490;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__567653346$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@2810L407:MiniCardPreview.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-567653346, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt.lambda$-567653346.<anonymous> (MiniCardPreview.kt:70)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$876262490, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2058099621$lambda$0(BoxScope MiniCardPreview, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MiniCardPreview, "$this$MiniCardPreview");
        ComposerKt.sourceInformation(composer, "C73@2882L134:MiniCardPreview.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2058099621, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt.lambda$-2058099621.<anonymous> (MiniCardPreview.kt:73)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, 0.0f, 0L, false, 0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1990737659$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3054L18:MiniCardPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1990737659, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt.lambda$-1990737659.<anonymous> (MiniCardPreview.kt:78)");
            }
            TextKt.m2626Text4IGK_g("Card title", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_876262490$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3098L2,71@2828L383:MiniCardPreview.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876262490, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt.lambda$876262490.<anonymous> (MiniCardPreview.kt:71)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Function3<BoxScope, Composer, Integer, Unit> function3 = f276lambda$2058099621;
            Function2<Composer, Integer, Unit> function2 = f275lambda$1990737659;
            ComposerKt.sourceInformationMarkerStart(composer, 274671836, "CC(remember):MiniCardPreview.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MiniCardPreviewKt.MiniCardPreview(function3, function2, m1221padding3ABfNKs, (Function0) rememberedValue, lambda$1500005896, composer, 28086, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1500005896$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3182L17:MiniCardPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1500005896, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardPreviewKt.lambda$1500005896.<anonymous> (MiniCardPreview.kt:81)");
            }
            TextKt.m2626Text4IGK_g("Card info", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
