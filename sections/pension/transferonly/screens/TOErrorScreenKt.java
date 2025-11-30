package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: TOErrorScreen.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"TOErrorScreen", "", "retryWhat", "", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TOErrorScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOErrorScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOErrorScreen$lambda$3(String str, TransferOnlyStateHolder transferOnlyStateHolder, Function0 function0, int i, int i2, Composer composer, int i3) {
        TOErrorScreen(str, transferOnlyStateHolder, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOErrorScreen_Preview$lambda$4(int i, Composer composer, int i2) {
        TOErrorScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if ((r31 & 2) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00b4, code lost:
    
        if (r7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TOErrorScreen(final String retryWhat, TransferOnlyStateHolder transferOnlyStateHolder, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        int i3;
        TransferOnlyStateHolder transferOnlyStateHolder2;
        final TransferOnlyStateHolder transferOnlyStateHolder3;
        Object obj;
        int i4;
        Intrinsics.checkNotNullParameter(retryWhat, "retryWhat");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-809925548);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOErrorScreen)N(retryWhat,transferOnlyStateHolder,onDismiss)22@1034L7,24@1047L1133:TOErrorScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(retryWhat) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                transferOnlyStateHolder2 = transferOnlyStateHolder;
                if (startRestartGroup.changedInstance(transferOnlyStateHolder2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                transferOnlyStateHolder2 = transferOnlyStateHolder;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            transferOnlyStateHolder2 = transferOnlyStateHolder;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "21@968L12");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    startRestartGroup.startReplaceableGroup(-1168520582);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(855682618);
                    boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                        obj = rememberedValue;
                    }
                    Object obj2 = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(obj2);
                    obj = obj2;
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    transferOnlyStateHolder2 = (TransferOnlyStateHolder) obj;
                    i3 &= -113;
                }
                TransferOnlyStateHolder transferOnlyStateHolder4 = transferOnlyStateHolder2;
                int i5 = i3;
                transferOnlyStateHolder3 = transferOnlyStateHolder4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-809925548, i5, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreen (TOErrorScreen.kt:21)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 258843022, "C35@1561L603,28@1155L1019:TOErrorScreen.kt#mooe5n");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1931300299, "CC(remember):TOErrorScreen.kt#9igjgp");
                boolean changedInstance = ((i5 & 14) == 4) | startRestartGroup.changedInstance(transferOnlyStateHolder3) | ((i5 & 896) == 256);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TOErrorScreen$lambda$2$lambda$1$lambda$0;
                            TOErrorScreen$lambda$2$lambda$1$lambda$0 = TOErrorScreenKt.TOErrorScreen$lambda$2$lambda$1$lambda$0(retryWhat, transferOnlyStateHolder3, onDismiss);
                            return TOErrorScreen$lambda$2$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs, 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            transferOnlyStateHolder3 = transferOnlyStateHolder2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit TOErrorScreen$lambda$3;
                    TOErrorScreen$lambda$3 = TOErrorScreenKt.TOErrorScreen$lambda$3(retryWhat, transferOnlyStateHolder3, onDismiss, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return TOErrorScreen$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        r2.retryConfirmTransfers(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r1.equals(com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.RETRY_CONFIRM_SEND) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r1.equals(com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.RETRY_DELETE_REFRESH) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r1.equals(com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.RETRY_VALUE_SEND) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        r2.retryPostTransfer(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r1.equals(com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.RETRY_VALUE_LIST) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r1.equals(com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.RETRY_DELETE_CONFIRM) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit TOErrorScreen$lambda$2$lambda$1$lambda$0(String str, TransferOnlyStateHolder transferOnlyStateHolder, Function0 function0) {
        switch (str.hashCode()) {
            case -1631618524:
                break;
            case -1631414002:
                break;
            case -555285071:
                break;
            case 398336145:
                break;
            case 398540667:
                break;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TOErrorScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(621862580);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOErrorScreen_Preview)57@2289L151:TOErrorScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621862580, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreen_Preview (TOErrorScreen.kt:56)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOErrorScreenKt.INSTANCE.getLambda$910813655$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOErrorScreen_Preview$lambda$4;
                    TOErrorScreen_Preview$lambda$4 = TOErrorScreenKt.TOErrorScreen_Preview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOErrorScreen_Preview$lambda$4;
                }
            });
        }
    }
}
