package com.moneyfarm.sections.stories;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesBottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$StoriesBottomSheetContentKt {
    public static final ComposableSingletons$StoriesBottomSheetContentKt INSTANCE = new ComposableSingletons$StoriesBottomSheetContentKt();

    /* renamed from: lambda$-1398870471, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f813lambda$1398870471 = ComposableLambdaKt.composableLambdaInstance(-1398870471, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1398870471$lambda$0;
            lambda__1398870471$lambda$0 = ComposableSingletons$StoriesBottomSheetContentKt.lambda__1398870471$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1398870471$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$998625249 = ComposableLambdaKt.composableLambdaInstance(998625249, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_998625249$lambda$2;
            lambda_998625249$lambda$2 = ComposableSingletons$StoriesBottomSheetContentKt.lambda_998625249$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_998625249$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$853597549 = ComposableLambdaKt.composableLambdaInstance(853597549, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_853597549$lambda$3;
            lambda_853597549$lambda$3 = ComposableSingletons$StoriesBottomSheetContentKt.lambda_853597549$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_853597549$lambda$3;
        }
    });

    /* renamed from: getLambda$-1398870471$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20876getLambda$1398870471$app_playStoreRelease() {
        return f813lambda$1398870471;
    }

    public final Function2<Composer, Integer, Unit> getLambda$853597549$app_playStoreRelease() {
        return lambda$853597549;
    }

    public final Function2<Composer, Integer, Unit> getLambda$998625249$app_playStoreRelease() {
        return lambda$998625249;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1398870471$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C238@8668L6,234@8463L254:StoriesBottomSheetContent.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1398870471, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt.lambda$-1398870471.<anonymous> (StoriesBottomSheetContent.kt:234)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getSecondary().m12368getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_998625249$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C368@12718L6,366@12638L377:StoriesBottomSheetContent.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(998625249, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt.lambda$998625249.<anonymous> (StoriesBottomSheetContent.kt:366)");
            }
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(BackgroundKt.m646backgroundbw27NRU$default(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1240135869, "C374@12916L89:StoriesBottomSheetContent.kt#xgrwfc");
            StoriesBottomSheetContentKt.Indicator(3, 2, null, composer, 54, 4);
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
    public static final Unit lambda_853597549$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C424@14050L78:StoriesBottomSheetContent.kt#xgrwfc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(853597549, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesBottomSheetContentKt.lambda$853597549.<anonymous> (StoriesBottomSheetContent.kt:424)");
            }
            StoriesBottomSheetContentKt.m20888Hintww6aTOc("Prev", "Next", null, 0L, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
