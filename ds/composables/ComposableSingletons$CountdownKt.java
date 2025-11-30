package com.moneyfarm.ds.composables;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Countdown.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CountdownKt {
    public static final ComposableSingletons$CountdownKt INSTANCE = new ComposableSingletons$CountdownKt();
    private static Function4<AnimatedContentScope, Integer, Composer, Integer, Unit> lambda$22993229 = ComposableLambdaKt.composableLambdaInstance(22993229, false, new Function4() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda_22993229$lambda$1;
            lambda_22993229$lambda$1 = ComposableSingletons$CountdownKt.lambda_22993229$lambda$1((AnimatedContentScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            return lambda_22993229$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1577559059 = ComposableLambdaKt.composableLambdaInstance(1577559059, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1577559059$lambda$2;
            lambda_1577559059$lambda$2 = ComposableSingletons$CountdownKt.lambda_1577559059$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1577559059$lambda$2;
        }
    });

    /* renamed from: lambda$-312114993, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f170lambda$312114993 = ComposableLambdaKt.composableLambdaInstance(-312114993, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__312114993$lambda$3;
            lambda__312114993$lambda$3 = ComposableSingletons$CountdownKt.lambda__312114993$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__312114993$lambda$3;
        }
    });

    /* renamed from: lambda$-888682257, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f172lambda$888682257 = ComposableLambdaKt.composableLambdaInstance(-888682257, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__888682257$lambda$5;
            lambda__888682257$lambda$5 = ComposableSingletons$CountdownKt.lambda__888682257$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__888682257$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1594567083 = ComposableLambdaKt.composableLambdaInstance(1594567083, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1594567083$lambda$6;
            lambda_1594567083$lambda$6 = ComposableSingletons$CountdownKt.lambda_1594567083$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1594567083$lambda$6;
        }
    });

    /* renamed from: lambda$-1594876458, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f169lambda$1594876458 = ComposableLambdaKt.composableLambdaInstance(-1594876458, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1594876458$lambda$20;
            lambda__1594876458$lambda$20 = ComposableSingletons$CountdownKt.lambda__1594876458$lambda$20((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1594876458$lambda$20;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$888372882 = ComposableLambdaKt.composableLambdaInstance(888372882, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_888372882$lambda$21;
            lambda_888372882$lambda$21 = ComposableSingletons$CountdownKt.lambda_888372882$lambda$21((Composer) obj, ((Integer) obj2).intValue());
            return lambda_888372882$lambda$21;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1127364115 = ComposableLambdaKt.composableLambdaInstance(1127364115, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1127364115$lambda$26;
            lambda_1127364115$lambda$26 = ComposableSingletons$CountdownKt.lambda_1127364115$lambda$26((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1127364115$lambda$26;
        }
    });

    /* renamed from: lambda$-471836721, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f171lambda$471836721 = ComposableLambdaKt.composableLambdaInstance(-471836721, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__471836721$lambda$27;
            lambda__471836721$lambda$27 = ComposableSingletons$CountdownKt.lambda__471836721$lambda$27((Composer) obj, ((Integer) obj2).intValue());
            return lambda__471836721$lambda$27;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2020624720 = ComposableLambdaKt.composableLambdaInstance(2020624720, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2020624720$lambda$28;
            lambda_2020624720$lambda$28 = ComposableSingletons$CountdownKt.lambda_2020624720$lambda$28((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2020624720$lambda$28;
        }
    });

    /* renamed from: lambda$-1479940340, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f168lambda$1479940340 = ComposableLambdaKt.composableLambdaInstance(-1479940340, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1479940340$lambda$29;
            lambda__1479940340$lambda$29 = ComposableSingletons$CountdownKt.lambda__1479940340$lambda$29((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1479940340$lambda$29;
        }
    });

    /* renamed from: getLambda$-1479940340$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11540getLambda$1479940340$designSystem_playStoreRelease() {
        return f168lambda$1479940340;
    }

    /* renamed from: getLambda$-1594876458$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11541getLambda$1594876458$designSystem_playStoreRelease() {
        return f169lambda$1594876458;
    }

    /* renamed from: getLambda$-312114993$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11542getLambda$312114993$designSystem_playStoreRelease() {
        return f170lambda$312114993;
    }

    /* renamed from: getLambda$-471836721$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11543getLambda$471836721$designSystem_playStoreRelease() {
        return f171lambda$471836721;
    }

    /* renamed from: getLambda$-888682257$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11544getLambda$888682257$designSystem_playStoreRelease() {
        return f172lambda$888682257;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1127364115$designSystem_playStoreRelease() {
        return lambda$1127364115;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1577559059$designSystem_playStoreRelease() {
        return lambda$1577559059;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1594567083$designSystem_playStoreRelease() {
        return lambda$1594567083;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2020624720$designSystem_playStoreRelease() {
        return lambda$2020624720;
    }

    public final Function4<AnimatedContentScope, Integer, Composer, Integer, Unit> getLambda$22993229$designSystem_playStoreRelease() {
        return lambda$22993229;
    }

    public final Function2<Composer, Integer, Unit> getLambda$888372882$designSystem_playStoreRelease() {
        return lambda$888372882;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_22993229$lambda$1(AnimatedContentScope AnimatedContent, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        ComposerKt.sourceInformation(composer, "CN(it)185@7032L321:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(22993229, i2, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$22993229.<anonymous> (Countdown.kt:185)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1523518491, "C188@7160L16,189@7228L16,186@7058L277:Countdown.kt#o4hur0");
        String valueOf = String.valueOf(i);
        TextStyle contentTextStyle = CountdownDefaults.INSTANCE.getContentTextStyle(composer, 6);
        TextKt.m2626Text4IGK_g(valueOf, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), CountdownDefaults.INSTANCE.getContentTextColor(composer, 6), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, contentTextStyle, composer, 0, 0, 65528);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__312114993$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C246@9733L325:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-312114993, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$-312114993.<anonymous> (Countdown.kt:246)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1577559059, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1577559059$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C249@9942L106:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1577559059, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$1577559059.<anonymous> (Countdown.kt:247)");
            }
            CountdownKt.CountdownGroup(CollectionsKt.listOf((Object[]) new CountdownElementData[]{new CountdownElementData("Days", 10, null, 4, null), new CountdownElementData("Hours", 23, null, 4, null), new CountdownElementData("Mins", 59, null, 4, null), new CountdownElementData("Secs", 59, null, 4, null)}), null, 2, null, null, null, composer, 384, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1594567083$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C261@10165L482:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1594567083, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$1594567083.<anonymous> (Countdown.kt:261)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f172lambda$888682257, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__888682257$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C262@10187L450:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-888682257, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$-888682257.<anonymous> (Countdown.kt:262)");
            }
            Modifier m1278width3ABfNKs = SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(200));
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1278width3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -116905709, "C265@10439L184:Countdown.kt#o4hur0");
            CountdownKt.CountdownGroup(CollectionsKt.listOf((Object[]) new CountdownElementData[]{new CountdownElementData("Days", 10, null, 4, null), new CountdownElementData("Hours", 23, null, 4, null), new CountdownElementData("Mins", 59, null, 4, null), new CountdownElementData("Secs", 59, null, 4, null)}), boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 2, null, null, null, composer, 384, 56);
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
    public static final Unit lambda_888372882$lambda$21(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C280@10745L1194:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(888372882, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$888372882.<anonymous> (Countdown.kt:280)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f169lambda$1594876458, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1594876458$lambda$20(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C281@10779L34,282@10839L34,283@10901L34,284@10963L34,286@11032L513,286@11011L534,311@11823L106:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1594876458, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$-1594876458.<anonymous> (Countdown.kt:281)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 627049400, "CC(remember):Countdown.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(10);
                composer.updateRememberedValue(rememberedValue);
            }
            MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 627051320, "CC(remember):Countdown.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(23);
                composer.updateRememberedValue(rememberedValue2);
            }
            MutableIntState mutableIntState2 = (MutableIntState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 627053304, "CC(remember):Countdown.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(59);
                composer.updateRememberedValue(rememberedValue3);
            }
            MutableIntState mutableIntState3 = (MutableIntState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 627055288, "CC(remember):Countdown.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(10);
                composer.updateRememberedValue(rememberedValue4);
            }
            MutableIntState mutableIntState4 = (MutableIntState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 627057975, "CC(remember):Countdown.kt#9igjgp");
            ComposableSingletons$CountdownKt$lambda$1594876458$1$1$1 rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new ComposableSingletons$CountdownKt$lambda$1594876458$1$1$1(mutableIntState4, mutableIntState3, mutableIntState2, mutableIntState, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 6);
            CountdownKt.CountdownGroup(CollectionsKt.listOf((Object[]) new CountdownElementData[]{new CountdownElementData("Days", lambda__1594876458$lambda$20$lambda$8(mutableIntState), null, 4, null), new CountdownElementData("Hours", lambda__1594876458$lambda$20$lambda$11(mutableIntState2), null, 4, null), new CountdownElementData("Mins", lambda__1594876458$lambda$20$lambda$14(mutableIntState3), null, 4, null), new CountdownElementData("Secs", lambda__1594876458$lambda$20$lambda$17(mutableIntState4), null, 4, null)}), null, 2, null, null, null, composer, 384, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda__1594876458$lambda$20$lambda$8(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda__1594876458$lambda$20$lambda$11(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda__1594876458$lambda$20$lambda$14(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda__1594876458$lambda$20$lambda$17(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__471836721$lambda$27(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C323@12048L503:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-471836721, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$-471836721.<anonymous> (Countdown.kt:323)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1127364115, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1127364115$lambda$26(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C324@12083L34,326@12152L218,326@12131L239,336@12384L157:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1127364115, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$1127364115.<anonymous> (Countdown.kt:324)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1065156821, "CC(remember):Countdown.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(59);
                composer.updateRememberedValue(rememberedValue);
            }
            MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1065159213, "CC(remember):Countdown.kt#9igjgp");
            ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1 rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1(mutableIntState, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 6);
            CountdownKt.CountdownElement("Secs", lambda_1127364115$lambda$26$lambda$23(mutableIntState), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, composer, 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda_1127364115$lambda$26$lambda$23(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1479940340$lambda$29(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C349@12652L186:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1479940340, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$-1479940340.<anonymous> (Countdown.kt:349)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$2020624720, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2020624720$lambda$28(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C350@12674L154:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020624720, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.lambda$2020624720.<anonymous> (Countdown.kt:350)");
            }
            CountdownKt.CountdownElement("Days", 49, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, composer, 438, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
