package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaTransferType.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\b\u0010\f\u001a\u00020\u0003H\u0007\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"TransferIsaTransferType", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState;", "onTypeSelected", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "onContinue", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "transferIsaTransferTypeContent", "TransferIsaTransferTypePreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaTransferTypeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTransferType$lambda$6(TransferIsaTransferTypeUiState transferIsaTransferTypeUiState, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaTransferType(transferIsaTransferTypeUiState, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTransferTypePreview$lambda$7(int i, Composer composer, int i2) {
        TransferIsaTransferTypePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaTransferType(final TransferIsaTransferTypeUiState state, final Function1<? super TransferIsaSourceEntity.AccountDetails.Type, Unit> onTypeSelected, final Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onTypeSelected, "onTypeSelected");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(1374523181);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaTransferType)N(state,onTypeSelected,onContinue,modifier)28@1393L1302:TransferIsaTransferType.kt#m1fsll");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onTypeSelected) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1374523181, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTransferType (TransferIsaTransferType.kt:27)");
                }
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 268753942, "C37@1731L6,38@1793L10,29@1431L385,57@2329L38,59@2393L296,59@2377L312:TransferIsaTransferType.kt#m1fsll");
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(state.getHeadingTitle(), PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65528);
                startRestartGroup = startRestartGroup;
                startRestartGroup.startReplaceGroup(-961147705);
                ComposerKt.sourceInformation(startRestartGroup, "*53@2258L37,47@2013L296");
                int i5 = 0;
                for (Object obj : state.getTypes()) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final TransferIsaTransferTypeUiState.Type type = (TransferIsaTransferTypeUiState.Type) obj;
                    if (i5 > 0) {
                        startRestartGroup.startReplaceGroup(-986152135);
                        ComposerKt.sourceInformation(startRestartGroup, "44@1976L9");
                        SpacersKt.Spacer8(startRestartGroup, 0);
                    } else {
                        startRestartGroup.startReplaceGroup(-988096734);
                    }
                    startRestartGroup.endReplaceGroup();
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    String label = type.getLabel();
                    boolean selected = type.getSelected();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 245292901, "CC(remember):TransferIsaTransferType.kt#9igjgp");
                    boolean changed = ((i3 & b.p) == 32) | startRestartGroup.changed(type);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit TransferIsaTransferType$lambda$5$lambda$2$lambda$1$lambda$0;
                                TransferIsaTransferType$lambda$5$lambda$2$lambda$1$lambda$0 = TransferIsaTransferTypeKt.TransferIsaTransferType$lambda$5$lambda$2$lambda$1$lambda$0(Function1.this, type);
                                return TransferIsaTransferType$lambda$5$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Composer composer2 = startRestartGroup;
                    TickersKt.Radiobox(label, (Function0) rememberedValue, m1223paddingVpY3zN4$default, null, selected, composer2, 0, 8);
                    startRestartGroup = composer2;
                    i5 = i6;
                }
                startRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-1407942875, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaTransferType$lambda$5$lambda$4;
                        TransferIsaTransferType$lambda$5$lambda$4 = TransferIsaTransferTypeKt.TransferIsaTransferType$lambda$5$lambda$4(TransferIsaTransferTypeUiState.this, onContinue, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaTransferType$lambda$5$lambda$4;
                    }
                }, startRestartGroup, 54), startRestartGroup, 384, 3);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit TransferIsaTransferType$lambda$6;
                        TransferIsaTransferType$lambda$6 = TransferIsaTransferTypeKt.TransferIsaTransferType$lambda$6(TransferIsaTransferTypeUiState.this, onTypeSelected, onContinue, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return TransferIsaTransferType$lambda$6;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTransferType$lambda$5$lambda$2$lambda$1$lambda$0(Function1 function1, TransferIsaTransferTypeUiState.Type type) {
        function1.invoke(type.getTransferType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaTransferType$lambda$5$lambda$4(TransferIsaTransferTypeUiState transferIsaTransferTypeUiState, Function0 function0, Composer composer, int i) {
        boolean z;
        ComposerKt.sourceInformation(composer, "C60@2407L272:TransferIsaTransferType.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1407942875, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTransferType.<anonymous>.<anonymous> (TransferIsaTransferType.kt:60)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            String ctaLabel = transferIsaTransferTypeUiState.getCtaLabel();
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            List<TransferIsaTransferTypeUiState.Type> types = transferIsaTransferTypeUiState.getTypes();
            if (!(types instanceof Collection) || !types.isEmpty()) {
                Iterator<T> it = types.iterator();
                while (it.hasNext()) {
                    if (((TransferIsaTransferTypeUiState.Type) it.next()).getSelected()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaLabel, fillMaxWidth$default, primary, null, null, null, z, false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaTransferTypeUiState transferIsaTransferTypeContent() {
        return new TransferIsaTransferTypeUiState("What kind of ISA would you like to transfer?", "Continue", CollectionsKt.listOf((Object[]) new TransferIsaTransferTypeUiState.Type[]{new TransferIsaTransferTypeUiState.Type(TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares, "Stocks & Shares", true), new TransferIsaTransferTypeUiState.Type(TransferIsaSourceEntity.AccountDetails.Type.Cash, "Cash", false)}));
    }

    public static final void TransferIsaTransferTypePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1261931063);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaTransferTypePreview)93@3413L228:TransferIsaTransferType.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1261931063, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypePreview (TransferIsaTransferType.kt:92)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaTransferTypeKt.INSTANCE.getLambda$560443195$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaTransferTypePreview$lambda$7;
                    TransferIsaTransferTypePreview$lambda$7 = TransferIsaTransferTypeKt.TransferIsaTransferTypePreview$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaTransferTypePreview$lambda$7;
                }
            });
        }
    }
}
