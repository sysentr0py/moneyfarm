package com.moneyfarm.ds.composables;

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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextField.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TextFieldKt {
    public static final ComposableSingletons$TextFieldKt INSTANCE = new ComposableSingletons$TextFieldKt();
    private static Function2<Composer, Integer, Unit> lambda$1006010894 = ComposableLambdaKt.composableLambdaInstance(1006010894, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1006010894$lambda$0;
            lambda_1006010894$lambda$0 = ComposableSingletons$TextFieldKt.lambda_1006010894$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1006010894$lambda$0;
        }
    });

    /* renamed from: lambda$-1507446723, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f366lambda$1507446723 = ComposableLambdaKt.composableLambdaInstance(-1507446723, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1507446723$lambda$1;
            lambda__1507446723$lambda$1 = ComposableSingletons$TextFieldKt.lambda__1507446723$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1507446723$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1223140822 = ComposableLambdaKt.composableLambdaInstance(1223140822, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1223140822$lambda$8;
            lambda_1223140822$lambda$8 = ComposableSingletons$TextFieldKt.lambda_1223140822$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1223140822$lambda$8;
        }
    });

    /* renamed from: lambda$-1464269081, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f365lambda$1464269081 = ComposableLambdaKt.composableLambdaInstance(-1464269081, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1464269081$lambda$9;
            lambda__1464269081$lambda$9 = ComposableSingletons$TextFieldKt.lambda__1464269081$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1464269081$lambda$9;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$822630139 = ComposableLambdaKt.composableLambdaInstance(822630139, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_822630139$lambda$10;
            lambda_822630139$lambda$10 = ComposableSingletons$TextFieldKt.lambda_822630139$lambda$10((Composer) obj, ((Integer) obj2).intValue());
            return lambda_822630139$lambda$10;
        }
    });

    /* renamed from: lambda$-1088675835, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f364lambda$1088675835 = ComposableLambdaKt.composableLambdaInstance(-1088675835, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1088675835$lambda$18;
            lambda__1088675835$lambda$18 = ComposableSingletons$TextFieldKt.lambda__1088675835$lambda$18((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1088675835$lambda$18;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$199214508 = ComposableLambdaKt.composableLambdaInstance(199214508, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_199214508$lambda$26;
            lambda_199214508$lambda$26 = ComposableSingletons$TextFieldKt.lambda_199214508$lambda$26((Composer) obj, ((Integer) obj2).intValue());
            return lambda_199214508$lambda$26;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$586564767 = ComposableLambdaKt.composableLambdaInstance(586564767, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_586564767$lambda$27;
            lambda_586564767$lambda$27 = ComposableSingletons$TextFieldKt.lambda_586564767$lambda$27((Composer) obj, ((Integer) obj2).intValue());
            return lambda_586564767$lambda$27;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1288749360 = ComposableLambdaKt.composableLambdaInstance(1288749360, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1288749360$lambda$35;
            lambda_1288749360$lambda$35 = ComposableSingletons$TextFieldKt.lambda_1288749360$lambda$35((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1288749360$lambda$35;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2126109015 = ComposableLambdaKt.composableLambdaInstance(2126109015, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2126109015$lambda$43;
            lambda_2126109015$lambda$43 = ComposableSingletons$TextFieldKt.lambda_2126109015$lambda$43((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2126109015$lambda$43;
        }
    });

    /* renamed from: getLambda$-1088675835$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11898getLambda$1088675835$designSystem_playStoreRelease() {
        return f364lambda$1088675835;
    }

    /* renamed from: getLambda$-1464269081$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11899getLambda$1464269081$designSystem_playStoreRelease() {
        return f365lambda$1464269081;
    }

    /* renamed from: getLambda$-1507446723$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11900getLambda$1507446723$designSystem_playStoreRelease() {
        return f366lambda$1507446723;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1006010894$designSystem_playStoreRelease() {
        return lambda$1006010894;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1223140822$designSystem_playStoreRelease() {
        return lambda$1223140822;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1288749360$designSystem_playStoreRelease() {
        return lambda$1288749360;
    }

    public final Function2<Composer, Integer, Unit> getLambda$199214508$designSystem_playStoreRelease() {
        return lambda$199214508;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2126109015$designSystem_playStoreRelease() {
        return lambda$2126109015;
    }

    public final Function2<Composer, Integer, Unit> getLambda$586564767$designSystem_playStoreRelease() {
        return lambda$586564767;
    }

    public final Function2<Composer, Integer, Unit> getLambda$822630139$designSystem_playStoreRelease() {
        return lambda$822630139;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1006010894$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@6013L6,133@5744L332:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1006010894, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$1006010894.<anonymous> (TextField.kt:133)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, 432, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1223140822$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C152@6378L31,155@6487L6,156@6524L225,153@6414L335:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1223140822, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$1223140822.<anonymous> (TextField.kt:152)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1382708555, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-326505710, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1223140822$lambda$8$lambda$7;
                    lambda_1223140822$lambda$8$lambda$7 = ComposableSingletons$TextFieldKt.lambda_1223140822$lambda$8$lambda$7(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1223140822$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 1572870, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String lambda_1223140822$lambda$8$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1223140822$lambda$8$lambda$7(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C159@6605L13,157@6534L209:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-326505710, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$1223140822.<anonymous>.<anonymous> (TextField.kt:157)");
            }
            String lambda_1223140822$lambda$8$lambda$3 = lambda_1223140822$lambda$8$lambda$3(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -239372097, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1223140822$lambda$8$lambda$7$lambda$6$lambda$5;
                        lambda_1223140822$lambda$8$lambda$7$lambda$6$lambda$5 = ComposableSingletons$TextFieldKt.lambda_1223140822$lambda$8$lambda$7$lambda$6$lambda$5(MutableState.this, (String) obj);
                        return lambda_1223140822$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.SearchTextField(lambda_1223140822$lambda$8$lambda$3, (Function1) rememberedValue, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), false, null, f366lambda$1507446723, composer, 197040, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1223140822$lambda$8$lambda$7$lambda$6$lambda$5(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1507446723$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@6711L20:TextField.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1507446723, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$-1507446723.<anonymous> (TextField.kt:161)");
            }
            TextKt.m2626Text4IGK_g("Search field", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1464269081$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@10606L6,244@10321L352:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1464269081, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$-1464269081.<anonymous> (TextField.kt:244)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, 432, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_822630139$lambda$10(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C360@15400L6,356@15115L352:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(822630139, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$822630139.<anonymous> (TextField.kt:356)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, 432, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1088675835$lambda$18(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C387@16336L40,389@16421L6,390@16458L264,388@16381L341:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088675835, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$-1088675835.<anonymous> (TextField.kt:387)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1754543405, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Some text", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-162897087, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda__1088675835$lambda$18$lambda$17;
                    lambda__1088675835$lambda$18$lambda$17 = ComposableSingletons$TextFieldKt.lambda__1088675835$lambda$18$lambda$17(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda__1088675835$lambda$18$lambda$17;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String lambda__1088675835$lambda$18$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1088675835$lambda$18$lambda$17(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C391@16468L248:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162897087, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$-1088675835.<anonymous>.<anonymous> (TextField.kt:391)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -944970942, "C398@16679L13,396@16604L102:TextField.kt#o4hur0");
            String lambda__1088675835$lambda$18$lambda$12 = lambda__1088675835$lambda$18$lambda$12(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1415953944, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1088675835$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                        lambda__1088675835$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 = ComposableSingletons$TextFieldKt.lambda__1088675835$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(MutableState.this, (String) obj);
                        return lambda__1088675835$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(lambda__1088675835$lambda$18$lambda$12, (Function1) rememberedValue, null, 0, 0, 0, null, null, false, null, null, null, null, null, composer, 48, 0, 16380);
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
    public static final Unit lambda__1088675835$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_199214508$lambda$26(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C408@16901L31,410@16977L6,411@17014L322,409@16937L399:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(199214508, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$199214508.<anonymous> (TextField.kt:408)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1828385525, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1350432024, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_199214508$lambda$26$lambda$25;
                    lambda_199214508$lambda$26$lambda$25 = ComposableSingletons$TextFieldKt.lambda_199214508$lambda$26$lambda$25(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_199214508$lambda$26$lambda$25;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String lambda_199214508$lambda$26$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_199214508$lambda$26$lambda$25(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C412@17024L306:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1350432024, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$199214508.<anonymous>.<anonymous> (TextField.kt:412)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1084791361, "C419@17235L13,417@17160L160:TextField.kt#o4hur0");
            String lambda_199214508$lambda$26$lambda$20 = lambda_199214508$lambda$26$lambda$20(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 450637519, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_199214508$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                        lambda_199214508$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 = ComposableSingletons$TextFieldKt.lambda_199214508$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(MutableState.this, (String) obj);
                        return lambda_199214508$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12200MfTextFieldWwzLCwM(lambda_199214508$lambda$26$lambda$20, (Function1) rememberedValue, null, 0, 0, 0, null, "This hint is tricking your mind", false, null, null, null, null, null, composer, 12582960, 0, 16252);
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
    public static final Unit lambda_199214508$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_586564767$lambda$27(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C429@17537L39:TextField.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(586564767, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$586564767.<anonymous> (TextField.kt:429)");
            }
            TextKt.m2626Text4IGK_g("There is an issue with the view", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1288749360$lambda$35(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C531@21322L47,533@21414L6,534@21451L327,532@21374L404:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1288749360, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$1288749360.<anonymous> (TextField.kt:531)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1537554335, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Some random text", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(494347124, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1288749360$lambda$35$lambda$34;
                    lambda_1288749360$lambda$35$lambda$34 = ComposableSingletons$TextFieldKt.lambda_1288749360$lambda$35$lambda$34(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1288749360$lambda$35$lambda$34;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String lambda_1288749360$lambda$35$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1288749360$lambda$35$lambda$34(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C535@21461L311:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(494347124, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$1288749360.<anonymous>.<anonymous> (TextField.kt:535)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 125202052, "C542@21677L13,540@21597L165:TextField.kt#o4hur0");
            String lambda_1288749360$lambda$35$lambda$29 = lambda_1288749360$lambda$35$lambda$29(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -827242809, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1288749360$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                        lambda_1288749360$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31 = ComposableSingletons$TextFieldKt.lambda_1288749360$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(MutableState.this, (String) obj);
                        return lambda_1288749360$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12199MfLargeTextFieldDp13Hfc(lambda_1288749360$lambda$35$lambda$29, (Function1) rememberedValue, null, 0, 0, "This hint is tricking your mind", false, null, composer, 196656, 220);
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
    public static final Unit lambda_1288749360$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2126109015$lambda$43(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C553@21962L31,555@22038L6,556@22075L327,554@21998L404:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2126109015, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$2126109015.<anonymous> (TextField.kt:553)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1213668874, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-182617701, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_2126109015$lambda$43$lambda$42;
                    lambda_2126109015$lambda$43$lambda$42 = ComposableSingletons$TextFieldKt.lambda_2126109015$lambda$43$lambda$42(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_2126109015$lambda$43$lambda$42;
                }
            }, composer, 54), composer, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String lambda_2126109015$lambda$43$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2126109015$lambda$43$lambda$42(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C557@22085L311:TextField.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-182617701, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt.lambda$2126109015.<anonymous>.<anonymous> (TextField.kt:557)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1294637571, "C564@22301L13,562@22221L165:TextField.kt#o4hur0");
            String lambda_2126109015$lambda$43$lambda$37 = lambda_2126109015$lambda$43$lambda$37(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 373881902, "CC(remember):TextField.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TextFieldKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_2126109015$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                        lambda_2126109015$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 = ComposableSingletons$TextFieldKt.lambda_2126109015$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(MutableState.this, (String) obj);
                        return lambda_2126109015$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12199MfLargeTextFieldDp13Hfc(lambda_2126109015$lambda$43$lambda$37, (Function1) rememberedValue, null, 0, 0, "This hint is tricking your mind", false, null, composer, 196656, 220);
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
    public static final Unit lambda_2126109015$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }
}
