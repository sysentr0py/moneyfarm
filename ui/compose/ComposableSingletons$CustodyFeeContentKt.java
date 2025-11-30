package com.moneyfarm.ui.compose;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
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
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustodyFeeContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$CustodyFeeContentKt {
    public static final ComposableSingletons$CustodyFeeContentKt INSTANCE = new ComposableSingletons$CustodyFeeContentKt();

    /* renamed from: lambda$-1477168437, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f865lambda$1477168437 = ComposableLambdaKt.composableLambdaInstance(-1477168437, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1477168437$lambda$1;
            lambda__1477168437$lambda$1 = ComposableSingletons$CustodyFeeContentKt.lambda__1477168437$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1477168437$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1373883023 = ComposableLambdaKt.composableLambdaInstance(1373883023, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1373883023$lambda$2;
            lambda_1373883023$lambda$2 = ComposableSingletons$CustodyFeeContentKt.lambda_1373883023$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1373883023$lambda$2;
        }
    });

    /* renamed from: getLambda$-1477168437$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21309getLambda$1477168437$app_playStoreRelease() {
        return f865lambda$1477168437;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1373883023$app_playStoreRelease() {
        return lambda$1373883023;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1373883023$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@2958L539:CustodyFeeContent.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1373883023, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentKt.lambda$1373883023.<anonymous> (CustodyFeeContent.kt:85)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f865lambda$1477168437, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1477168437$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@2980L507:CustodyFeeContent.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1477168437, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentKt.lambda$-1477168437.<anonymous> (CustodyFeeContent.kt:86)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -768575882, "C87@3049L424:CustodyFeeContent.kt#b118cj");
            CustodyFeeContentKt.CustodyFeeContent(new FeesTableBottomSheet.CustomContent.CustodyFeeData("Custody fee", "All managed portfolios", "(Min £1.25/month)", "0.25%", "No VAT is included in the Custody fees."), null, composer, 0, 2);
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
}
