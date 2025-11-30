package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.SelectableComponentState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListContentItem.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ab\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012¨\u0006\u0016"}, d2 = {"ListContentItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "isTop", "", "isBottom", "multiSelect", "isSelected", "text", "", "onChanged", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isChecked", "(Landroidx/compose/ui/Modifier;ZZZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewListContentItemSingleCheckbox", "(Landroidx/compose/runtime/Composer;I)V", "PreviewListContentItemSingleRadio", "PreviewListContentItemMultipleCheckboxes", "PreviewListContentItemMultipleRadios", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ListContentItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContentItem$lambda$5(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4, String str, Function1 function1, int i, int i2, Composer composer, int i3) {
        ListContentItem(modifier, z, z2, z3, z4, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListContentItemMultipleCheckboxes$lambda$8(int i, Composer composer, int i2) {
        PreviewListContentItemMultipleCheckboxes(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListContentItemMultipleRadios$lambda$9(int i, Composer composer, int i2) {
        PreviewListContentItemMultipleRadios(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListContentItemSingleCheckbox$lambda$6(int i, Composer composer, int i2) {
        PreviewListContentItemSingleCheckbox(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListContentItemSingleRadio$lambda$7(int i, Composer composer, int i2) {
        PreviewListContentItemSingleRadio(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ListContentItem(Modifier modifier, final boolean z, final boolean z2, final boolean z3, final boolean z4, final String text, final Function1<? super Boolean, Unit> onChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z5;
        final Modifier modifier3;
        Object obj;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        Composer startRestartGroup = composer.startRestartGroup(-732314251);
        ComposerKt.sourceInformation(startRestartGroup, "C(ListContentItem)N(modifier,isTop,isBottom,multiSelect,isSelected,text,onChanged)22@994L6,23@1074L6,19@876L221,18@840L1478:ListContentItem.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            z5 = z;
            i3 |= startRestartGroup.changed(z5) ? 32 : 16;
        } else {
            z5 = z;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(z4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(text) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onChanged) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-732314251, i3, -1, "com.moneyfarm.ds.composables.ListContentItem (ListContentItem.kt:17)");
            }
            int i5 = i3;
            Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(modifier4, z5, z2, 0.0f, 0L, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium(), startRestartGroup, i3 & 1022, 12);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m12157sliceBackground83Szm6w);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -311658870, "C26@1134L513,44@1730L101,49@1888L196,42@1657L427:ListContentItem.kt#o4hur0");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1098325100, "CC(remember):ListContentItem.kt#9igjgp");
            int i6 = 57344 & i5;
            boolean z6 = (i6 == 16384) | ((i5 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z6 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                if (z3) {
                    if (z4) {
                        obj = SelectableComponentState.Checkbox.Filled;
                    } else {
                        obj = SelectableComponentState.Checkbox.Empty;
                    }
                } else if (z4) {
                    obj = SelectableComponentState.RadioButton.Filled;
                } else {
                    obj = SelectableComponentState.RadioButton.Empty;
                }
                rememberedValue = obj;
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SelectableComponentState selectableComponentState = (SelectableComponentState) rememberedValue;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1098343760, "CC(remember):ListContentItem.kt#9igjgp");
            boolean z7 = (i6 == 16384) | ((3670016 & i5) == 1048576);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z7 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ListContentItem$lambda$4$lambda$2$lambda$1;
                        ListContentItem$lambda$4$lambda$2$lambda$1 = ListContentItemKt.ListContentItem$lambda$4$lambda$2$lambda$1(z4, onChanged);
                        return ListContentItem$lambda$4$lambda$2$lambda$1;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SelectableCardKt.SelectableCard(selectableComponentState, (Function0) rememberedValue2, null, ActionCardStyle.ListItem.INSTANCE, ComposableLambdaKt.rememberComposableLambda(538839682, true, new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit ListContentItem$lambda$4$lambda$3;
                    ListContentItem$lambda$4$lambda$3 = ListContentItemKt.ListContentItem$lambda$4$lambda$3(text, (Composer) obj2, ((Integer) obj3).intValue());
                    return ListContentItem$lambda$4$lambda$3;
                }
            }, startRestartGroup, 54), startRestartGroup, 27648, 4);
            startRestartGroup = startRestartGroup;
            if (!z2) {
                startRestartGroup.startReplaceGroup(-310703637);
                ComposerKt.sourceInformation(startRestartGroup, "55@2256L6,53@2122L180");
                DividersKt.m12016HorizontalDivider9IZ8Weo(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), startRestartGroup, 6, 2);
            } else {
                startRestartGroup.startReplaceGroup(-312802089);
            }
            startRestartGroup.endReplaceGroup();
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
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit ListContentItem$lambda$5;
                    ListContentItem$lambda$5 = ListContentItemKt.ListContentItem$lambda$5(Modifier.this, z, z2, z3, z4, text, onChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    return ListContentItem$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContentItem$lambda$4$lambda$2$lambda$1(boolean z, Function1 function1) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContentItem$lambda$4$lambda$3(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@2003L10,50@2044L6,50@1902L172:ListContentItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538839682, i, -1, "com.moneyfarm.ds.composables.ListContentItem.<anonymous>.<anonymous> (ListContentItem.kt:50)");
            }
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PreviewListContentItemSingleCheckbox(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(545114755);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItemSingleCheckbox)65@2498L420:ListContentItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(545114755, i, -1, "com.moneyfarm.ds.composables.PreviewListContentItemSingleCheckbox (ListContentItem.kt:64)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ListContentItemKt.INSTANCE.m11613getLambda$733505145$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemSingleCheckbox$lambda$6;
                    PreviewListContentItemSingleCheckbox$lambda$6 = ListContentItemKt.PreviewListContentItemSingleCheckbox$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemSingleCheckbox$lambda$6;
                }
            });
        }
    }

    public static final void PreviewListContentItemSingleRadio(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(779039171);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItemSingleRadio)85@3095L424:ListContentItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(779039171, i, -1, "com.moneyfarm.ds.composables.PreviewListContentItemSingleRadio (ListContentItem.kt:84)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ListContentItemKt.INSTANCE.getLambda$1555783999$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemSingleRadio$lambda$7;
                    PreviewListContentItemSingleRadio$lambda$7 = ListContentItemKt.PreviewListContentItemSingleRadio$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemSingleRadio$lambda$7;
                }
            });
        }
    }

    public static final void PreviewListContentItemMultipleCheckboxes(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1133060109);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItemMultipleCheckboxes)105@3703L1308:ListContentItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1133060109, i, -1, "com.moneyfarm.ds.composables.PreviewListContentItemMultipleCheckboxes (ListContentItem.kt:104)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ListContentItemKt.INSTANCE.getLambda$1342950673$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemMultipleCheckboxes$lambda$8;
                    PreviewListContentItemMultipleCheckboxes$lambda$8 = ListContentItemKt.PreviewListContentItemMultipleCheckboxes$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemMultipleCheckboxes$lambda$8;
                }
            });
        }
    }

    public static final void PreviewListContentItemMultipleRadios(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1807846662);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItemMultipleRadios)149@5191L977:ListContentItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1807846662, i, -1, "com.moneyfarm.ds.composables.PreviewListContentItemMultipleRadios (ListContentItem.kt:148)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ListContentItemKt.INSTANCE.getLambda$529226762$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListContentItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemMultipleRadios$lambda$9;
                    PreviewListContentItemMultipleRadios$lambda$9 = ListContentItemKt.PreviewListContentItemMultipleRadios$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemMultipleRadios$lambda$9;
                }
            });
        }
    }
}
