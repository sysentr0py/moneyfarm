package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOPageCommonUI.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XOPageCommonUIKt {
    public static final ComposableSingletons$XOPageCommonUIKt INSTANCE = new ComposableSingletons$XOPageCommonUIKt();
    private static Function2<Composer, Integer, Unit> lambda$1075110137 = ComposableLambdaKt.composableLambdaInstance(1075110137, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1075110137$lambda$0;
            lambda_1075110137$lambda$0 = ComposableSingletons$XOPageCommonUIKt.lambda_1075110137$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1075110137$lambda$0;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$941491705 = ComposableLambdaKt.composableLambdaInstance(941491705, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_941491705$lambda$2;
            lambda_941491705$lambda$2 = ComposableSingletons$XOPageCommonUIKt.lambda_941491705$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_941491705$lambda$2;
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$1722548064 = ComposableLambdaKt.composableLambdaInstance(1722548064, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1722548064$lambda$3;
            lambda_1722548064$lambda$3 = ComposableSingletons$XOPageCommonUIKt.lambda_1722548064$lambda$3((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1722548064$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$967897226 = ComposableLambdaKt.composableLambdaInstance(967897226, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_967897226$lambda$4;
            lambda_967897226$lambda$4 = ComposableSingletons$XOPageCommonUIKt.lambda_967897226$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_967897226$lambda$4;
        }
    });

    /* renamed from: lambda$-178513587, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f624lambda$178513587 = ComposableLambdaKt.composableLambdaInstance(-178513587, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__178513587$lambda$5;
            lambda__178513587$lambda$5 = ComposableSingletons$XOPageCommonUIKt.lambda__178513587$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__178513587$lambda$5;
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$590118919 = ComposableLambdaKt.composableLambdaInstance(590118919, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_590118919$lambda$6;
            lambda_590118919$lambda$6 = ComposableSingletons$XOPageCommonUIKt.lambda_590118919$lambda$6((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_590118919$lambda$6;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1569153486 = ComposableLambdaKt.composableLambdaInstance(1569153486, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1569153486$lambda$8;
            lambda_1569153486$lambda$8 = ComposableSingletons$XOPageCommonUIKt.lambda_1569153486$lambda$8((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1569153486$lambda$8;
        }
    });

    /* renamed from: lambda$-491975570, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f625lambda$491975570 = ComposableLambdaKt.composableLambdaInstance(-491975570, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__491975570$lambda$9;
            lambda__491975570$lambda$9 = ComposableSingletons$XOPageCommonUIKt.lambda__491975570$lambda$9((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__491975570$lambda$9;
        }
    });

    /* renamed from: getLambda$-178513587$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19181getLambda$178513587$app_playStoreRelease() {
        return f624lambda$178513587;
    }

    /* renamed from: getLambda$-491975570$app_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m19182getLambda$491975570$app_playStoreRelease() {
        return f625lambda$491975570;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1075110137$app_playStoreRelease() {
        return lambda$1075110137;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1569153486$app_playStoreRelease() {
        return lambda$1569153486;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$1722548064$app_playStoreRelease() {
        return lambda$1722548064;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$590118919$app_playStoreRelease() {
        return lambda$590118919;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$941491705$app_playStoreRelease() {
        return lambda$941491705;
    }

    public final Function2<Composer, Integer, Unit> getLambda$967897226$app_playStoreRelease() {
        return lambda$967897226;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1075110137$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@5331L7,126@5237L217:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1075110137, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$1075110137.<anonymous> (XOPageCommonUI.kt:126)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("search-01");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            UniconKt.m12227UniconfWhpE4E(icon, ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13923getGenericSearchJxLJQgU(), new MfSParam[0]), SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), 0L, false, 0, composer, HugeIcons.$stable, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_941491705$lambda$2(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C174@7489L341:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(941491705, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$941491705.<anonymous> (XOPageCommonUI.kt:174)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1019538391, "C180@7777L27:XOPageCommonUI.kt#6i9sck");
            ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1722548064$lambda$3(BoxScope MiniCardPreview, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MiniCardPreview, "$this$MiniCardPreview");
        ComposerKt.sourceInformation(composer, "C249@9947L11,245@9811L161:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1722548064, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$1722548064.<anonymous> (XOPageCommonUI.kt:245)");
            }
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxSize$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), 0.0f, 1, null), false, 0L, null, 0L, null, null, composer, 0, 63), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_967897226$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C253@10053L11,253@10014L65:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(967897226, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$967897226.<anonymous> (XOPageCommonUI.kt:253)");
            }
            TextKt.m2626Text4IGK_g("Collection", MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, false, 0L, null, 0L, null, null, composer, 6, 63), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 3072, 122876);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__178513587$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C257@10191L11,257@10149L68:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-178513587, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$-178513587.<anonymous> (XOPageCommonUI.kt:257)");
            }
            TextKt.m2626Text4IGK_g("Loading items", MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, false, 0L, null, 0L, null, null, composer, 6, 63), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 3072, 122876);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1569153486$lambda$8(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C424@17258L7,428@17406L119,425@17288L255:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1569153486, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$1569153486.<anonymous> (XOPageCommonUI.kt:424)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            MfTag.INSTANCE.WithText(MfTag.Style.Tip, null, lambda$590118919, ComposableLambdaKt.rememberComposableLambda(305396017, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1569153486$lambda$8$lambda$7;
                    lambda_1569153486$lambda$8$lambda$7 = ComposableSingletons$XOPageCommonUIKt.lambda_1569153486$lambda$8$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1569153486$lambda$8$lambda$7;
                }
            }, composer, 54), composer, (MfTag.$stable << 12) | 3462, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_590118919$lambda$6(BoxScope WithText, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(WithText, "$this$WithText");
        ComposerKt.sourceInformation(composer, "C427@17364L11:XOPageCommonUI.kt#6i9sck");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(590118919, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$590118919.<anonymous> (XOPageCommonUI.kt:427)");
            }
            XOPageCommonUI.INSTANCE.PromoIcon(composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1569153486$lambda$8$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C429@17432L71:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305396017, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$1569153486.<anonymous>.<anonymous> (XOPageCommonUI.kt:429)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13614getDiscoverExecutionOnlyTableBadgesPromoJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__491975570$lambda$9(BoxScope IconOnly, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(IconOnly, "$this$IconOnly");
        ComposerKt.sourceInformation(composer, "C442@17892L11:XOPageCommonUI.kt#6i9sck");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491975570, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOPageCommonUIKt.lambda$-491975570.<anonymous> (XOPageCommonUI.kt:442)");
            }
            XOPageCommonUI.INSTANCE.PromoIcon(composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
