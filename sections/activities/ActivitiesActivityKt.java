package com.moneyfarm.sections.activities;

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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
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
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.DividersKt;
import com.moneyfarm.ds.composables.SelectableCardKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.SelectableComponentState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivitiesActivity.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00012\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001ab\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00052!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"FilterItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "isTop", "", "isBottom", "multiSelect", "isSelected", "onChanged", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PreviewListContentItem", "config", "Lcom/moneyfarm/sections/activities/ListContentItemPreviewConfig;", "(Lcom/moneyfarm/sections/activities/ListContentItemPreviewConfig;Landroidx/compose/runtime/Composer;I)V", "PreviewListContentItemAllStates", "provider", "ListContentItem", "text", "Lkotlin/ParameterName;", "name", "isChecked", "(Landroidx/compose/ui/Modifier;ZZZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "internalState", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ActivitiesActivityKt {
    public static final Unit FilterItem$lambda$2(Modifier modifier, String str, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, int i, Composer composer, int i2) {
        FilterItem(modifier, str, z, z2, z3, z4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ListContentItem$lambda$19(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4, String str, Function1 function1, int i, int i2, Composer composer, int i3) {
        ListContentItem(modifier, z, z2, z3, z4, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit PreviewListContentItem$lambda$6(ListContentItemPreviewConfig listContentItemPreviewConfig, int i, Composer composer, int i2) {
        PreviewListContentItem(listContentItemPreviewConfig, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit PreviewListContentItemAllStates$lambda$11(ListContentItemPreviewConfig listContentItemPreviewConfig, int i, Composer composer, int i2) {
        PreviewListContentItemAllStates(listContentItemPreviewConfig, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$FilterItem(Modifier modifier, String str, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, Composer composer, int i) {
        FilterItem(modifier, str, z, z2, z3, z4, function1, composer, i);
    }

    public static final void FilterItem(final Modifier modifier, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(205615240);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterItem)N(modifier,title,isTop,isBottom,multiSelect,isSelected,onChanged)630@30369L56,623@30161L264:ActivitiesActivity.kt#lnq2o8");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(z4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(205615240, i2, -1, "com.moneyfarm.sections.activities.FilterItem (ActivitiesActivity.kt:622)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 27762624, "CC(remember):ActivitiesActivity.kt#9igjgp");
            boolean z5 = (3670016 & i2) == 1048576;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z5 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit FilterItem$lambda$1$lambda$0;
                        FilterItem$lambda$1$lambda$0 = ActivitiesActivityKt.FilterItem$lambda$1$lambda$0(Function1.this, ((Boolean) obj).booleanValue());
                        return FilterItem$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            ListContentItem(fillMaxWidth$default, z, z2, z3, z4, str, (Function1) rememberedValue, composer2, ((i2 >> 3) & 65520) | ((i2 << 12) & 458752), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FilterItem$lambda$2;
                    FilterItem$lambda$2 = ActivitiesActivityKt.FilterItem$lambda$2(Modifier.this, str, z, z2, z3, z4, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FilterItem$lambda$2;
                }
            });
        }
    }

    public static final Unit FilterItem$lambda$1$lambda$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    private static final void PreviewListContentItem(@PreviewParameter(provider = ListContentItemPreviewProvider.class) final ListContentItemPreviewConfig listContentItemPreviewConfig, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1697199876);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItem)N(config)663@32863L265,663@32848L280:ActivitiesActivity.kt#lnq2o8");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(listContentItemPreviewConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1697199876, i2, -1, "com.moneyfarm.sections.activities.PreviewListContentItem (ActivitiesActivity.kt:663)");
            }
            ComposePreviewKt.ComposePreview(ComposableLambdaKt.rememberComposableLambda(941988903, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItem$lambda$5;
                    PreviewListContentItem$lambda$5 = ActivitiesActivityKt.PreviewListContentItem$lambda$5(ListContentItemPreviewConfig.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItem$lambda$5;
                }
            }, startRestartGroup, 54), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItem$lambda$6;
                    PreviewListContentItem$lambda$6 = ActivitiesActivityKt.PreviewListContentItem$lambda$6(ListContentItemPreviewConfig.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItem$lambda$6;
                }
            });
        }
    }

    public static final Unit PreviewListContentItem$lambda$5(ListContentItemPreviewConfig listContentItemPreviewConfig, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C671@33123L3,664@32869L257:ActivitiesActivity.kt#lnq2o8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(941988903, i, -1, "com.moneyfarm.sections.activities.PreviewListContentItem.<anonymous> (ActivitiesActivity.kt:664)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            boolean isTop = listContentItemPreviewConfig.isTop();
            boolean isBottom = listContentItemPreviewConfig.isBottom();
            boolean multiSelect = listContentItemPreviewConfig.getMultiSelect();
            boolean isSelected = listContentItemPreviewConfig.isSelected();
            String label = listContentItemPreviewConfig.getLabel();
            ComposerKt.sourceInformationMarkerStart(composer, -986755350, "CC(remember):ActivitiesActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewListContentItem$lambda$5$lambda$4$lambda$3;
                        PreviewListContentItem$lambda$5$lambda$4$lambda$3 = ActivitiesActivityKt.PreviewListContentItem$lambda$5$lambda$4$lambda$3(((Boolean) obj).booleanValue());
                        return PreviewListContentItem$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListContentItem(m1221padding3ABfNKs, isTop, isBottom, multiSelect, isSelected, label, (Function1) rememberedValue, composer, 1572864, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit PreviewListContentItem$lambda$5$lambda$4$lambda$3(boolean z) {
        return Unit.INSTANCE;
    }

    private static final void PreviewListContentItemAllStates(@PreviewParameter(provider = ListContentItemPreviewProvider.class) final ListContentItemPreviewConfig listContentItemPreviewConfig, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(344498601);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewListContentItemAllStates)N(provider)677@33473L398,677@33458L413:ActivitiesActivity.kt#lnq2o8");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(listContentItemPreviewConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(344498601, i2, -1, "com.moneyfarm.sections.activities.PreviewListContentItemAllStates (ActivitiesActivity.kt:677)");
            }
            ComposePreviewKt.ComposePreview(ComposableLambdaKt.rememberComposableLambda(1018713062, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemAllStates$lambda$10;
                    PreviewListContentItemAllStates$lambda$10 = ActivitiesActivityKt.PreviewListContentItemAllStates$lambda$10(ListContentItemPreviewConfig.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemAllStates$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewListContentItemAllStates$lambda$11;
                    PreviewListContentItemAllStates$lambda$11 = ActivitiesActivityKt.PreviewListContentItemAllStates$lambda$11(ListContentItemPreviewConfig.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewListContentItemAllStates$lambda$11;
                }
            });
        }
    }

    public static final Unit PreviewListContentItemAllStates$lambda$10(ListContentItemPreviewConfig listContentItemPreviewConfig, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C678@33479L390:ActivitiesActivity.kt#lnq2o8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1018713062, i, -1, "com.moneyfarm.sections.activities.PreviewListContentItemAllStates.<anonymous> (ActivitiesActivity.kt:678)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2103501017, "C688@33860L3,682@33627L236:ActivitiesActivity.kt#lnq2o8");
            boolean isTop = listContentItemPreviewConfig.isTop();
            boolean isBottom = listContentItemPreviewConfig.isBottom();
            boolean multiSelect = listContentItemPreviewConfig.getMultiSelect();
            boolean isSelected = listContentItemPreviewConfig.isSelected();
            String label = listContentItemPreviewConfig.getLabel();
            ComposerKt.sourceInformationMarkerStart(composer, -483489645, "CC(remember):ActivitiesActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewListContentItemAllStates$lambda$10$lambda$9$lambda$8$lambda$7;
                        PreviewListContentItemAllStates$lambda$10$lambda$9$lambda$8$lambda$7 = ActivitiesActivityKt.PreviewListContentItemAllStates$lambda$10$lambda$9$lambda$8$lambda$7(((Boolean) obj).booleanValue());
                        return PreviewListContentItemAllStates$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListContentItem(null, isTop, isBottom, multiSelect, isSelected, label, (Function1) rememberedValue, composer, 1572864, 1);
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

    public static final Unit PreviewListContentItemAllStates$lambda$10$lambda$9$lambda$8$lambda$7(boolean z) {
        return Unit.INSTANCE;
    }

    public static final void ListContentItem(Modifier modifier, final boolean z, final boolean z2, final boolean z3, final boolean z4, String str, final Function1<? super Boolean, Unit> onChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z5;
        final Modifier modifier3;
        final String text = str;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        Composer startRestartGroup = composer.startRestartGroup(1484209935);
        ComposerKt.sourceInformation(startRestartGroup, "C(ListContentItem)N(modifier,isTop,isBottom,multiSelect,isSelected,text,onChanged)699@34257L6,700@34337L6,696@34139L225,695@34103L1578:ActivitiesActivity.kt#lnq2o8");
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
                ComposerKt.traceEventStart(1484209935, i3, -1, "com.moneyfarm.sections.activities.ListContentItem (ActivitiesActivity.kt:694)");
            }
            int i5 = i3;
            Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(modifier4, z5, z2, 0.0f, 0L, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getExtraLarge(), startRestartGroup, i3 & 1022, 12);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1804238928, "C703@34402L608,723@35093L101,728@35251L196,721@35020L427:ActivitiesActivity.kt#lnq2o8");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -634535419, "CC(remember):ActivitiesActivity.kt#9igjgp");
            int i6 = 57344 & i5;
            boolean z6 = (i6 == 16384) | ((i5 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z6 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object ListContentItem$lambda$18$lambda$13$lambda$12;
                        ListContentItem$lambda$18$lambda$13$lambda$12 = ActivitiesActivityKt.ListContentItem$lambda$18$lambda$13$lambda$12(z3, z4);
                        return ListContentItem$lambda$18$lambda$13$lambda$12;
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SelectableComponentState selectableComponentState = (SelectableComponentState) ((State) rememberedValue).getValue();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -634513814, "CC(remember):ActivitiesActivity.kt#9igjgp");
            boolean z7 = (i6 == 16384) | ((3670016 & i5) == 1048576);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z7 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ListContentItem$lambda$18$lambda$16$lambda$15;
                        ListContentItem$lambda$18$lambda$16$lambda$15 = ActivitiesActivityKt.ListContentItem$lambda$18$lambda$16$lambda$15(z4, onChanged);
                        return ListContentItem$lambda$18$lambda$16$lambda$15;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            text = str;
            SelectableCardKt.SelectableCard(selectableComponentState, (Function0) rememberedValue2, null, ActionCardStyle.ListItem.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-1717557476, true, new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ListContentItem$lambda$18$lambda$17;
                    ListContentItem$lambda$18$lambda$17 = ActivitiesActivityKt.ListContentItem$lambda$18$lambda$17(text, (Composer) obj, ((Integer) obj2).intValue());
                    return ListContentItem$lambda$18$lambda$17;
                }
            }, startRestartGroup, 54), startRestartGroup, 27648, 4);
            startRestartGroup = startRestartGroup;
            if (!z2) {
                startRestartGroup.startReplaceGroup(1805286417);
                ComposerKt.sourceInformation(startRestartGroup, "734@35619L6,732@35485L180");
                DividersKt.m12016HorizontalDivider9IZ8Weo(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), startRestartGroup, 0, 2);
            } else {
                startRestartGroup.startReplaceGroup(1770091869);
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
            final String str2 = text;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.ActivitiesActivityKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ListContentItem$lambda$19;
                    ListContentItem$lambda$19 = ActivitiesActivityKt.ListContentItem$lambda$19(Modifier.this, z, z2, z3, z4, str2, onChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ListContentItem$lambda$19;
                }
            });
        }
    }

    public static final Object ListContentItem$lambda$18$lambda$13$lambda$12(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return SelectableComponentState.Checkbox.Filled;
            }
            return SelectableComponentState.Checkbox.Empty;
        }
        if (z2) {
            return SelectableComponentState.RadioButton.Filled;
        }
        return SelectableComponentState.RadioButton.Empty;
    }

    public static final Unit ListContentItem$lambda$18$lambda$16$lambda$15(boolean z, Function1 function1) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    public static final Unit ListContentItem$lambda$18$lambda$17(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C729@35366L10,729@35407L6,729@35265L172:ActivitiesActivity.kt#lnq2o8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1717557476, i, -1, "com.moneyfarm.sections.activities.ListContentItem.<anonymous>.<anonymous> (ActivitiesActivity.kt:729)");
            }
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
