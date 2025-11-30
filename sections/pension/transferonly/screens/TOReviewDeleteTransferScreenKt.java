package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: TOReviewDeleteTransferScreen.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"TransferOnlyReviewDeleteTransferScreen", "", "transferId", "", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TransferOnlyReviewDeleteTransferScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOReviewDeleteTransferScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReviewDeleteTransferScreen$lambda$5(String str, TransferOnlyStateHolder transferOnlyStateHolder, Function0 function0, int i, int i2, Composer composer, int i3) {
        TransferOnlyReviewDeleteTransferScreen(str, transferOnlyStateHolder, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReviewDeleteTransferScreen_Preview$lambda$6(int i, Composer composer, int i2) {
        TransferOnlyReviewDeleteTransferScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if ((r45 & 2) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00b3, code lost:
    
        if (r9 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferOnlyReviewDeleteTransferScreen(final String transferId, TransferOnlyStateHolder transferOnlyStateHolder, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        TransferOnlyStateHolder transferOnlyStateHolder2;
        final TransferOnlyStateHolder transferOnlyStateHolder3;
        Composer composer2;
        Object obj;
        int i4;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-581195016);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyReviewDeleteTransferScreen)N(transferId,transferOnlyStateHolder,onDismiss)24@1136L7,26@1149L1361:TOReviewDeleteTransferScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(transferId) ? 4 : 2) | i;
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
            ComposerKt.sourceInformation(startRestartGroup, "23@1070L12");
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
                    ComposerKt.traceEventStart(-581195016, i5, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReviewDeleteTransferScreen (TOReviewDeleteTransferScreen.kt:23)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1581707248, "C31@1413L10,32@1463L6,27@1187L311,36@1648L10,37@1701L6,34@1507L314,41@1830L10,47@2087L108,42@1849L346,51@2204L10,57@2462L42,52@2223L281:TOReviewDeleteTransferScreen.kt#mooe5n");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14815getPensionTransferTransferOnlyPageReviewDeleteTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14814getPensionTransferTransferOnlyPageReviewDeleteMarkdownJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
                Composer composer3 = startRestartGroup;
                SpacersKt.Spacer24(composer3, 0);
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14813getPensionTransferTransferOnlyPageReviewDeleteCtaConfirmJxLJQgU(), new MfSParam[0]);
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1611572762, "CC(remember):TOReviewDeleteTransferScreen.kt#9igjgp");
                int i6 = i5 & 896;
                boolean changedInstance = composer3.changedInstance(transferOnlyStateHolder3) | ((i5 & 14) == 4) | (i6 == 256);
                Object rememberedValue2 = composer3.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$1$lambda$0;
                            TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$1$lambda$0 = TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$1$lambda$0(TransferOnlyStateHolder.this, transferId, function0);
                            return TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$1$lambda$0;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue2, composer3, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
                SpacersKt.Spacer16(composer3, 0);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14812getPensionTransferTransferOnlyPageReviewDeleteCtaCancelJxLJQgU(), new MfSParam[0]);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1611584696, "CC(remember):TOReviewDeleteTransferScreen.kt#9igjgp");
                boolean z = i6 == 256;
                Object rememberedValue3 = composer3.rememberedValue();
                if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    onDismiss = function0;
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$3$lambda$2;
                            TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$3$lambda$2 = TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$3$lambda$2(Function0.this);
                            return TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$3$lambda$2;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                } else {
                    onDismiss = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue3, composer3, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer2 = composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    composer2 = composer3;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            transferOnlyStateHolder3 = transferOnlyStateHolder2;
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit TransferOnlyReviewDeleteTransferScreen$lambda$5;
                    TransferOnlyReviewDeleteTransferScreen$lambda$5 = TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen$lambda$5(transferId, transferOnlyStateHolder3, onDismiss, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return TransferOnlyReviewDeleteTransferScreen$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$1$lambda$0(TransferOnlyStateHolder transferOnlyStateHolder, String str, Function0 function0) {
        transferOnlyStateHolder.setTransferDelete(str);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReviewDeleteTransferScreen$lambda$4$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TransferOnlyReviewDeleteTransferScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-610372456);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyReviewDeleteTransferScreen_Preview)67@2644L201:TOReviewDeleteTransferScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-610372456, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReviewDeleteTransferScreen_Preview (TOReviewDeleteTransferScreen.kt:66)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOReviewDeleteTransferScreenKt.INSTANCE.m20156getLambda$1684643653$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyReviewDeleteTransferScreen_Preview$lambda$6;
                    TransferOnlyReviewDeleteTransferScreen_Preview$lambda$6 = TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen_Preview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyReviewDeleteTransferScreen_Preview$lambda$6;
                }
            });
        }
    }
}
