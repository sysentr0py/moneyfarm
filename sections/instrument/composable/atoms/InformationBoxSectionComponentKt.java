package com.moneyfarm.sections.instrument.composable.atoms;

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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.composable.atoms.SectionModel;
import com.moneyfarm.ui.InfoBoxKt;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InformationBoxSectionComponent.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u000f\u001a%\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002"}, d2 = {"InformationSection", "", "sectionModel", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InformationBoxSectionText", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Text;", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Text;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InformationBoxSectionGrid", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Grid;", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Grid;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InformationBoxSectionSegmented", "Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Segmented;", "(Lcom/moneyfarm/sections/instrument/composable/atoms/SectionModel$Segmented;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InformationBoxList", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PreviewInformationText", "(Landroidx/compose/runtime/Composer;I)V", "PreviewInformationSegmented", "PreviewInformationGrid", "app_playStoreRelease", "expanded", "", "isTextTruncated", "selectedSegment", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InformationBoxSectionComponentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxList$lambda$35(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InformationBoxList(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionGrid$lambda$17(SectionModel.Grid grid, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InformationBoxSectionGrid(grid, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionSegmented$lambda$27(SectionModel.Segmented segmented, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InformationBoxSectionSegmented(segmented, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionText$lambda$14(SectionModel.Text text, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InformationBoxSectionText(text, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationSection$lambda$0(SectionModel sectionModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InformationSection(sectionModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInformationGrid$lambda$38(int i, Composer composer, int i2) {
        PreviewInformationGrid(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInformationSegmented$lambda$37(int i, Composer composer, int i2) {
        PreviewInformationSegmented(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInformationText$lambda$36(int i, Composer composer, int i2) {
        PreviewInformationText(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InformationSection(final SectionModel sectionModel, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(sectionModel, "sectionModel");
        Composer startRestartGroup = composer.startRestartGroup(400572848);
        ComposerKt.sourceInformation(startRestartGroup, "C(InformationSection)N(sectionModel,modifier):InformationBoxSectionComponent.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(sectionModel) : startRestartGroup.changedInstance(sectionModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(400572848, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationSection (InformationBoxSectionComponent.kt:59)");
            }
            if (sectionModel instanceof SectionModel.Grid) {
                startRestartGroup.startReplaceGroup(2046723745);
                ComposerKt.sourceInformation(startRestartGroup, "62@2657L121");
                InformationBoxSectionGrid((SectionModel.Grid) sectionModel, modifier, startRestartGroup, i3 & b.p, 0);
                startRestartGroup.endReplaceGroup();
            } else if (sectionModel instanceof SectionModel.Segmented) {
                startRestartGroup.startReplaceGroup(2046906428);
                ComposerKt.sourceInformation(startRestartGroup, "69@2841L126");
                InformationBoxSectionSegmented((SectionModel.Segmented) sectionModel, modifier, startRestartGroup, i3 & b.p, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(sectionModel instanceof SectionModel.Text)) {
                    startRestartGroup.startReplaceGroup(-1596545939);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(2047088801);
                ComposerKt.sourceInformation(startRestartGroup, "76@3025L121");
                InformationBoxSectionText((SectionModel.Text) sectionModel, modifier, startRestartGroup, i3 & b.p, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InformationSection$lambda$0;
                    InformationSection$lambda$0 = InformationBoxSectionComponentKt.InformationSection$lambda$0(SectionModel.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InformationSection$lambda$0;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void InformationBoxSectionText(final SectionModel.Text text, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-737612325);
        ComposerKt.sourceInformation(startRestartGroup, "C(InformationBoxSectionText)N(sectionModel,modifier)86@3319L25,86@3302L42,87@3372L34,91@3559L7,92@3713L24,99@3897L721,95@3749L869:InformationBoxSectionComponent.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-737612325, i4, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionText (InformationBoxSectionComponent.kt:85)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -175835564, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState InformationBoxSectionText$lambda$2$lambda$1;
                            InformationBoxSectionText$lambda$2$lambda$1 = InformationBoxSectionComponentKt.InformationBoxSectionText$lambda$2$lambda$1();
                            return InformationBoxSectionText$lambda$2$lambda$1;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -175833859, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final int maxLines = InformationBoxSectionText$lambda$3(mutableState) ? Integer.MAX_VALUE : text.getMaxLines();
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(InformationBoxSectionText$lambda$3(mutableState) ? MfSSmithersKey.INSTANCE.m15252getPortfolioAssetsInstrumentReadLessJxLJQgU() : MfSSmithersKey.INSTANCE.m15253getPortfolioAssetsInstrumentReadMoreJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -175822957, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InformationBoxSectionText$lambda$9$lambda$8;
                            InformationBoxSectionText$lambda$9$lambda$8 = InformationBoxSectionComponentKt.InformationBoxSectionText$lambda$9$lambda$8(MutableState.this);
                            return InformationBoxSectionText$lambda$9$lambda$8;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final LinkSimpleModel linkSimpleModel = new LinkSimpleModel(mo10998smithersCeaDx_A, false, false, null, null, (Function0) rememberedValue3, 30, null);
                Modifier modifier4 = modifier3;
                SimpleCardWithHeaderKt.SimpleCardSectionWithLink(modifier4, text.getTitleBox(), null, text.getTitleCta(), ComposableLambdaKt.rememberComposableLambda(-161379225, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionText$lambda$13;
                        InformationBoxSectionText$lambda$13 = InformationBoxSectionComponentKt.InformationBoxSectionText$lambda$13(SectionModel.Text.this, maxLines, linkSimpleModel, mutableState2, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionText$lambda$13;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i4 >> 3) & 14) | 24576, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionText$lambda$14;
                        InformationBoxSectionText$lambda$14 = InformationBoxSectionComponentKt.InformationBoxSectionText$lambda$14(SectionModel.Text.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionText$lambda$14;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState InformationBoxSectionText$lambda$2$lambda$1() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean InformationBoxSectionText$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void InformationBoxSectionText$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean InformationBoxSectionText$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void InformationBoxSectionText$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionText$lambda$9$lambda$8(MutableState mutableState) {
        InformationBoxSectionText$lambda$4(mutableState, !InformationBoxSectionText$lambda$3(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionText$lambda$13(SectionModel.Text text, int i, LinkSimpleModel linkSimpleModel, final MutableState mutableState, MutableState mutableState2, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C100@3907L705:InformationBoxSectionComponent.kt#4ltmz1");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-161379225, i2, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionText.<anonymous> (InformationBoxSectionComponent.kt:100)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, start, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1268914873, "C108@4257L6,109@4327L10,110@4376L112,105@4123L379:InformationBoxSectionComponent.kt#4ltmz1");
            String text2 = text.getText();
            long m12679getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU();
            TextStyle body1 = MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1();
            ComposerKt.sourceInformationMarkerStart(composer, 2037284973, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InformationBoxSectionText$lambda$13$lambda$12$lambda$11$lambda$10;
                        InformationBoxSectionText$lambda$13$lambda$12$lambda$11$lambda$10 = InformationBoxSectionComponentKt.InformationBoxSectionText$lambda$13$lambda$12$lambda$11$lambda$10(MutableState.this, (TextLayoutResult) obj);
                        return InformationBoxSectionText$lambda$13$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(text2, (Modifier) null, m12679getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, i, 0, (Function1<? super TextLayoutResult, Unit>) rememberedValue, body1, composer, 0, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24570);
            if (InformationBoxSectionText$lambda$6(mutableState) || InformationBoxSectionText$lambda$3(mutableState2)) {
                composer.startReplaceGroup(-1268505488);
                ComposerKt.sourceInformation(composer, "116@4567L21");
                LinkSimpleKt.m12066LinkSimpleD30ufTU(linkSimpleModel, null, 0, null, null, composer, 0, 30);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1273020731);
                composer.endReplaceGroup();
            }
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
    public static final Unit InformationBoxSectionText$lambda$13$lambda$12$lambda$11$lambda$10(MutableState mutableState, TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        InformationBoxSectionText$lambda$7(mutableState, textLayoutResult.getDidOverflowHeight());
        return Unit.INSTANCE;
    }

    private static final void InformationBoxSectionGrid(final SectionModel.Grid grid, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1218176379);
        ComposerKt.sourceInformation(startRestartGroup, "C(InformationBoxSectionGrid)N(sectionModel,modifier):InformationBoxSectionComponent.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(grid) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1218176379, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionGrid (InformationBoxSectionComponent.kt:123)");
            }
            if (grid.getExpandable()) {
                startRestartGroup.startReplaceGroup(-1780989409);
                ComposerKt.sourceInformation(startRestartGroup, "128@4899L98,125@4781L216");
                composer2 = startRestartGroup;
                SimpleCardWithHeaderKt.SimpleCardSectionWithLink(modifier2, grid.getTitleBox(), null, null, ComposableLambdaKt.rememberComposableLambda(-451890932, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionGrid$lambda$15;
                        InformationBoxSectionGrid$lambda$15 = InformationBoxSectionComponentKt.InformationBoxSectionGrid$lambda$15(SectionModel.Grid.this, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionGrid$lambda$15;
                    }
                }, startRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 24576, 12);
                composer2.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1780753561);
                ComposerKt.sourceInformation(startRestartGroup, "137@5129L98,134@5019L208");
                SimpleCardWithHeaderKt.SimpleCardSection(modifier2, grid.getTitleBox(), ComposableLambdaKt.rememberComposableLambda(-1451103647, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionGrid$lambda$16;
                        InformationBoxSectionGrid$lambda$16 = InformationBoxSectionComponentKt.InformationBoxSectionGrid$lambda$16(SectionModel.Grid.this, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionGrid$lambda$16;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                composer2 = startRestartGroup;
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InformationBoxSectionGrid$lambda$17;
                    InformationBoxSectionGrid$lambda$17 = InformationBoxSectionComponentKt.InformationBoxSectionGrid$lambda$17(SectionModel.Grid.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InformationBoxSectionGrid$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionGrid$lambda$15(SectionModel.Grid grid, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@4913L74:InformationBoxSectionComponent.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-451890932, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionGrid.<anonymous> (InformationBoxSectionComponent.kt:129)");
            }
            InformationBoxList(grid.getGrid(), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionGrid$lambda$16(SectionModel.Grid grid, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C138@5143L74:InformationBoxSectionComponent.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1451103647, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionGrid.<anonymous> (InformationBoxSectionComponent.kt:138)");
            }
            InformationBoxList(grid.getGrid(), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void InformationBoxSectionSegmented(final SectionModel.Segmented segmented, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-694088241);
        ComposerKt.sourceInformation(startRestartGroup, "C(InformationBoxSectionSegmented)N(sectionModel,modifier)147@5407L24,147@5390L41,154@5675L24,156@5763L262,149@5437L594:InformationBoxSectionComponent.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(segmented) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-694088241, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionSegmented (InformationBoxSectionComponent.kt:146)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1298863257, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableIntState InformationBoxSectionSegmented$lambda$19$lambda$18;
                            InformationBoxSectionSegmented$lambda$19$lambda$18 = InformationBoxSectionComponentKt.InformationBoxSectionSegmented$lambda$19$lambda$18();
                            return InformationBoxSectionSegmented$lambda$19$lambda$18;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
                int i5 = i3;
                modifier3 = companion;
                String titleBox = segmented.getTitleBox();
                List<SegmentedInformationModel> segments = segmented.getSegments();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(segments, 10));
                Iterator<T> it = segments.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SegmentedInformationModel) it.next()).getSegmentName());
                }
                ArrayList arrayList2 = arrayList;
                int InformationBoxSectionSegmented$lambda$20 = InformationBoxSectionSegmented$lambda$20(mutableIntState);
                Variant.Secondary secondary = Variant.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1298854681, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableIntState);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit InformationBoxSectionSegmented$lambda$24$lambda$23;
                            InformationBoxSectionSegmented$lambda$24$lambda$23 = InformationBoxSectionComponentKt.InformationBoxSectionSegmented$lambda$24$lambda$23(MutableIntState.this, ((Integer) obj).intValue());
                            return InformationBoxSectionSegmented$lambda$24$lambda$23;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SimpleCardWithHeaderKt.m21343SimpleSectionCardSegmentedV95POc(modifier3, titleBox, secondary, arrayList2, InformationBoxSectionSegmented$lambda$20, null, 0.0f, (Function1) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(903475691, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionSegmented$lambda$26;
                        InformationBoxSectionSegmented$lambda$26 = InformationBoxSectionComponentKt.InformationBoxSectionSegmented$lambda$26(SectionModel.Segmented.this, mutableIntState, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionSegmented$lambda$26;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i5 >> 3) & 14) | 100663296 | (Variant.Secondary.$stable << 6), 96);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxSectionSegmented$lambda$27;
                        InformationBoxSectionSegmented$lambda$27 = InformationBoxSectionComponentKt.InformationBoxSectionSegmented$lambda$27(SectionModel.Segmented.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxSectionSegmented$lambda$27;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState InformationBoxSectionSegmented$lambda$19$lambda$18() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    private static final int InformationBoxSectionSegmented$lambda$20(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionSegmented$lambda$24$lambda$23(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxSectionSegmented$lambda$26(SectionModel.Segmented segmented, MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InformationBoxSectionComponent.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(903475691, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionSegmented.<anonymous> (InformationBoxSectionComponent.kt:157)");
            }
            int i2 = 0;
            for (Object obj : segmented.getSegments()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SegmentedInformationModel segmentedInformationModel = (SegmentedInformationModel) obj;
                if (i2 != InformationBoxSectionSegmented$lambda$20(mutableIntState)) {
                    composer.startReplaceGroup(1704203695);
                } else {
                    composer.startReplaceGroup(1710038515);
                    ComposerKt.sourceInformation(composer, "159@5899L84");
                    InformationBoxList(segmentedInformationModel.getValues(), null, composer, 0, 2);
                }
                composer.endReplaceGroup();
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InformationBoxList(final List<InfoBoxItemModel> list, Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Color m6094boximpl;
        long m6114unboximpl;
        Color m6094boximpl2;
        long m6114unboximpl2;
        Intrinsics.checkNotNullParameter(list, "list");
        Composer startRestartGroup = composer.startRestartGroup(-1463920794);
        ComposerKt.sourceInformation(startRestartGroup, "C(InformationBoxList)N(list,modifier)170@6137L659:InformationBoxSectionComponent.kt#4ltmz1");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            int i5 = 0;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1463920794, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InformationBoxList (InformationBoxSectionComponent.kt:169)");
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1359557646, "C:InformationBoxSectionComponent.kt#4ltmz1");
                startRestartGroup.startReplaceGroup(-1203069136);
                ComposerKt.sourceInformation(startRestartGroup, "*175@6320L460");
                for (InfoBoxItemModel infoBoxItemModel : list) {
                    Modifier modifier3 = companion;
                    String title = infoBoxItemModel.getTitle();
                    String value = infoBoxItemModel.getValue();
                    boolean valueSensitive = infoBoxItemModel.getValueSensitive();
                    Integer labelColorRes = infoBoxItemModel.getLabelColorRes();
                    Function0 function0 = null;
                    if (labelColorRes == null) {
                        startRestartGroup.startReplaceGroup(597042740);
                        startRestartGroup.endReplaceGroup();
                        m6094boximpl = null;
                    } else {
                        startRestartGroup.startReplaceGroup(597042741);
                        ComposerKt.sourceInformation(startRestartGroup, "*179@6507L17");
                        long colorResource = ColorResources_androidKt.colorResource(labelColorRes.intValue(), startRestartGroup, i5);
                        startRestartGroup.endReplaceGroup();
                        m6094boximpl = Color.m6094boximpl(colorResource);
                    }
                    if (m6094boximpl == null) {
                        startRestartGroup.startReplaceGroup(1958924059);
                        ComposerKt.sourceInformation(startRestartGroup, "179@6545L6");
                        m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU();
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(1958921517);
                        startRestartGroup.endReplaceGroup();
                        m6114unboximpl = m6094boximpl.m6114unboximpl();
                    }
                    Integer valueColorRes = infoBoxItemModel.getValueColorRes();
                    if (valueColorRes == null) {
                        startRestartGroup.startReplaceGroup(597161780);
                        startRestartGroup.endReplaceGroup();
                        m6094boximpl2 = null;
                    } else {
                        startRestartGroup.startReplaceGroup(597161781);
                        ComposerKt.sourceInformation(startRestartGroup, "*180@6627L17");
                        long colorResource2 = ColorResources_androidKt.colorResource(valueColorRes.intValue(), startRestartGroup, i5);
                        startRestartGroup.endReplaceGroup();
                        m6094boximpl2 = Color.m6094boximpl(colorResource2);
                    }
                    if (m6094boximpl2 == null) {
                        startRestartGroup.startReplaceGroup(1958928027);
                        ComposerKt.sourceInformation(startRestartGroup, "180@6665L6");
                        m6114unboximpl2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU();
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(1958925361);
                        startRestartGroup.endReplaceGroup();
                        m6114unboximpl2 = m6094boximpl2.m6114unboximpl();
                    }
                    final Function0<Unit> infoAction = infoBoxItemModel.getInfoAction();
                    if (infoAction == null) {
                        startRestartGroup.startReplaceGroup(597282742);
                    } else {
                        startRestartGroup.startReplaceGroup(597282743);
                        ComposerKt.sourceInformation(startRestartGroup, "*181@6749L15");
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1961305388, "CC(remember):InformationBoxSectionComponent.kt#9igjgp");
                        boolean changed = startRestartGroup.changed(infoAction);
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit InformationBoxList$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                                    InformationBoxList$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30 = InformationBoxSectionComponentKt.InformationBoxList$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(Function0.this);
                                    return InformationBoxList$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        function0 = (Function0) rememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    }
                    startRestartGroup.endReplaceGroup();
                    InfoBoxKt.m21228InfoBoxEVJuX4I(null, title, value, null, valueSensitive, m6114unboximpl, m6114unboximpl2, function0, startRestartGroup, 0, 9);
                    i5 = i5;
                    companion = modifier3;
                }
                Modifier modifier4 = companion;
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
                modifier2 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InformationBoxList$lambda$35;
                        InformationBoxList$lambda$35 = InformationBoxSectionComponentKt.InformationBoxList$lambda$35(list, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InformationBoxList$lambda$35;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        int i52 = 0;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InformationBoxList$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void PreviewInformationText(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-91592027);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInformationText)191@6907L362:InformationBoxSectionComponent.kt#4ltmz1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-91592027, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PreviewInformationText (InformationBoxSectionComponent.kt:190)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InformationBoxSectionComponentKt.INSTANCE.getLambda$1194194721$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInformationText$lambda$36;
                    PreviewInformationText$lambda$36 = InformationBoxSectionComponentKt.PreviewInformationText$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInformationText$lambda$36;
                }
            });
        }
    }

    private static final void PreviewInformationSegmented(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1396553178);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInformationSegmented)209@7365L1132:InformationBoxSectionComponent.kt#4ltmz1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1396553178, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PreviewInformationSegmented (InformationBoxSectionComponent.kt:208)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InformationBoxSectionComponentKt.INSTANCE.m18998getLambda$2012271830$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInformationSegmented$lambda$37;
                    PreviewInformationSegmented$lambda$37 = InformationBoxSectionComponentKt.PreviewInformationSegmented$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInformationSegmented$lambda$37;
                }
            });
        }
    }

    private static final void PreviewInformationGrid(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-29093826);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInformationGrid)244@8588L422:InformationBoxSectionComponent.kt#4ltmz1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-29093826, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PreviewInformationGrid (InformationBoxSectionComponent.kt:243)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InformationBoxSectionComponentKt.INSTANCE.getLambda$1256692922$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InformationBoxSectionComponentKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInformationGrid$lambda$38;
                    PreviewInformationGrid$lambda$38 = InformationBoxSectionComponentKt.PreviewInformationGrid$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInformationGrid$lambda$38;
                }
            });
        }
    }
}
