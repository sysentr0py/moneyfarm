package com.moneyfarm.sections.signup;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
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
import com.moneyfarm.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.moneyfarm.sections.signup.uimodel.PreSignupAlertUiModel;
import com.moneyfarm.sections.signup.uimodel.PreSignupEntryUiModel;
import com.moneyfarm.sections.signup.uimodel.PreSignupScreenUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreSignupScreen.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\t\u001a \u0010\n\u001a\u00020\u00012\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"PreSignupScreen", "", "data", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupScreenUiModel;", "modifier", "Landroidx/compose/ui/Modifier;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "(Lcom/moneyfarm/sections/signup/uimodel/PreSignupScreenUiModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PreSignupScreenContent", "(Landroidx/compose/runtime/Composer;I)V", "PreSignupScreenPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PreSignupScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreen$lambda$8(PreSignupScreenUiModel preSignupScreenUiModel, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        PreSignupScreen(preSignupScreenUiModel, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreenContent$lambda$14(int i, Composer composer, int i2) {
        PreSignupScreenContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreenPreview$lambda$15(int i, Composer composer, int i2) {
        PreSignupScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$11(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PreSignupScreen(final PreSignupScreenUiModel data, Modifier modifier, final Function1<? super SignupViewModel.SignUpAction, Unit> onAction, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Composer startRestartGroup = composer.startRestartGroup(-1844124273);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreSignupScreen)N(data,modifier,onAction)*39@1729L21,34@1583L1588:PreSignupScreen.kt#5memyb");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(onAction) ? 256 : 128;
            }
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1844124273, i3, -1, "com.moneyfarm.sections.signup.PreSignupScreen (PreSignupScreen.kt:33)");
                }
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m1223paddingVpY3zN4$default(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 164436057, "C41@1768L10,46@1888L10,47@1938L6,43@1788L185,50@1983L9,55@2105L10,56@2158L6,52@2002L191,59@2203L10,73@2614L10:PreSignupScreen.kt#5memyb");
                SpacersKt.Spacer24(startRestartGroup, 0);
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(data.getTitle(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, 48, 0, 65528);
                SpacersKt.Spacer8(startRestartGroup, 0);
                TextKt.m2626Text4IGK_g(data.getSubtitle(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 48, 0, 65528);
                startRestartGroup = startRestartGroup;
                SpacersKt.Spacer16(startRestartGroup, 0);
                startRestartGroup.startReplaceGroup(1252244170);
                ComposerKt.sourceInformation(startRestartGroup, "*69@2554L26,63@2314L280");
                int i5 = 0;
                for (Object obj : data.getEntries()) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final PreSignupEntryUiModel preSignupEntryUiModel = (PreSignupEntryUiModel) obj;
                    if (i5 != 0) {
                        startRestartGroup.startReplaceGroup(-1502264345);
                        ComposerKt.sourceInformation(startRestartGroup, "62@2292L9");
                        SpacersKt.Spacer8(startRestartGroup, 0);
                    } else {
                        startRestartGroup.startReplaceGroup(672170628);
                    }
                    startRestartGroup.endReplaceGroup();
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Illustration icon = preSignupEntryUiModel.getIcon();
                    String title = preSignupEntryUiModel.getTitle();
                    String subtitle = preSignupEntryUiModel.getSubtitle();
                    List<Tag> tags = preSignupEntryUiModel.getTags();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1502255944, "CC(remember):PreSignupScreen.kt#9igjgp");
                    boolean changedInstance = ((i3 & 896) == 256) | startRestartGroup.changedInstance(preSignupEntryUiModel);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PreSignupScreen$lambda$7$lambda$6$lambda$2$lambda$1$lambda$0;
                                PreSignupScreen$lambda$7$lambda$6$lambda$2$lambda$1$lambda$0 = PreSignupScreenKt.PreSignupScreen$lambda$7$lambda$6$lambda$2$lambda$1$lambda$0(Function1.this, preSignupEntryUiModel);
                                return PreSignupScreen$lambda$7$lambda$6$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Composer composer2 = startRestartGroup;
                    StepChoiceKt.StepChoice(fillMaxWidth$default, icon, title, subtitle, null, null, tags, (Function0) rememberedValue, composer2, 6, 48);
                    startRestartGroup = composer2;
                    i5 = i6;
                }
                startRestartGroup.endReplaceGroup();
                SpacersKt.Spacer24(startRestartGroup, 0);
                if (data.getAlerts().isEmpty()) {
                    startRestartGroup.startReplaceGroup(162637901);
                } else {
                    startRestartGroup.startReplaceGroup(165292307);
                    ComposerKt.sourceInformation(startRestartGroup, "89@3145L10");
                    startRestartGroup.startReplaceGroup(1252258616);
                    ComposerKt.sourceInformation(startRestartGroup, "*85@3073L26,78@2771L346");
                    int i7 = 0;
                    for (Object obj2 : data.getAlerts()) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final PreSignupAlertUiModel preSignupAlertUiModel = (PreSignupAlertUiModel) obj2;
                        if (i7 != 0) {
                            startRestartGroup.startReplaceGroup(-2080219476);
                            ComposerKt.sourceInformation(startRestartGroup, "77@2745L9");
                            SpacersKt.Spacer8(startRestartGroup, 0);
                        } else {
                            startRestartGroup.startReplaceGroup(-65018625);
                        }
                        startRestartGroup.endReplaceGroup();
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        String title2 = preSignupAlertUiModel.getTitle();
                        String subtitle2 = preSignupAlertUiModel.getSubtitle();
                        AlertStyle style = preSignupAlertUiModel.getStyle();
                        String linkLabel = preSignupAlertUiModel.getLinkLabel();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2080208963, "CC(remember):PreSignupScreen.kt#9igjgp");
                        boolean changedInstance2 = ((i3 & 896) == 256) | startRestartGroup.changedInstance(preSignupAlertUiModel);
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit PreSignupScreen$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                                    PreSignupScreen$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = PreSignupScreenKt.PreSignupScreen$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1.this, preSignupAlertUiModel);
                                    return PreSignupScreen$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        AlertKt.Alert(title2, subtitle2, fillMaxWidth$default2, style, new AlertCta.Link(linkLabel, null, (Function0) rememberedValue2, 2, null), false, startRestartGroup, 384, 32);
                        i7 = i8;
                    }
                    startRestartGroup.endReplaceGroup();
                    SpacersKt.Spacer24(startRestartGroup, 0);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Unit unit = Unit.INSTANCE;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit PreSignupScreen$lambda$8;
                        PreSignupScreen$lambda$8 = PreSignupScreenKt.PreSignupScreen$lambda$8(PreSignupScreenUiModel.this, modifier3, onAction, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        return PreSignupScreen$lambda$8;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreen$lambda$7$lambda$6$lambda$2$lambda$1$lambda$0(Function1 function1, PreSignupEntryUiModel preSignupEntryUiModel) {
        function1.invoke(preSignupEntryUiModel.getAction());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreen$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1, PreSignupAlertUiModel preSignupAlertUiModel) {
        function1.invoke(preSignupAlertUiModel.getAction());
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(311614341);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)96@3261L57,96@3246L72:PreSignupScreen.kt#5memyb");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(311614341, i2, -1, "com.moneyfarm.sections.signup.Preview (PreSignupScreen.kt:95)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1000822785, true, new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = PreSignupScreenKt.Preview$lambda$10(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$11;
                    Preview$lambda$11 = PreSignupScreenKt.Preview$lambda$11(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@3279L33,97@3271L41:PreSignupScreen.kt#5memyb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1000822785, i, -1, "com.moneyfarm.sections.signup.Preview.<anonymous> (PreSignupScreen.kt:97)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(234534213, true, new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10$lambda$9;
                    Preview$lambda$10$lambda$9 = PreSignupScreenKt.Preview$lambda$10$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10$lambda$9(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@3293L9:PreSignupScreen.kt#5memyb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(234534213, i, -1, "com.moneyfarm.sections.signup.Preview.<anonymous>.<anonymous> (PreSignupScreen.kt:98)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PreSignupScreenContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2138112666);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreSignupScreenContent)148@5777L3,106@3388L2392:PreSignupScreen.kt#5memyb");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2138112666, i, -1, "com.moneyfarm.sections.signup.PreSignupScreenContent (PreSignupScreen.kt:105)");
            }
            PreSignupScreenUiModel preSignupScreenUiModel = new PreSignupScreenUiModel("How do you want to invest?", "Open your first portfolio, you can have more than one", CollectionsKt.listOf((Object[]) new PreSignupEntryUiModel[]{new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("user-account"))), "Invest in a managed portfolio", "We’ll build a managed portfolio tailored to your goals", null, SignupViewModel.SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE, 8, null), new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("preference-horizontal"))), "Invest on my own", "Choose your own assets in total freedom", null, SignupViewModel.SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE, 8, null), new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("telegram"))), "Find and transfer pensions", "Combine your pensions or we can help you Find, Check & Transfer any lost pensions", CollectionsKt.listOf(new Tag(MfTag.Style.Neutral, "New", null, 4, null)), SignupViewModel.SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE), new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_isa_small)), "Stocks and Shares ISA", "Keep your fully managed portfolio tax-free, up to £20,000/year", CollectionsKt.listOf(new Tag(MfTag.Style.Neutral, "Tax efficiency", HugeIcons.INSTANCE.getIcon("coins-01"))), SignupViewModel.SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE)}), CollectionsKt.listOf(new PreSignupAlertUiModel("Get personalised guidance", "Answer a few questions and we'll recommend the best option for you.", "Let’s go", new AlertStyle.Tip(null, 1, null), SignupViewModel.SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1731983101, "CC(remember):PreSignupScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreSignupScreenContent$lambda$13$lambda$12;
                        PreSignupScreenContent$lambda$13$lambda$12 = PreSignupScreenKt.PreSignupScreenContent$lambda$13$lambda$12((SignupViewModel.SignUpAction) obj);
                        return PreSignupScreenContent$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            PreSignupScreen(preSignupScreenUiModel, null, (Function1) rememberedValue, startRestartGroup, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreSignupScreenContent$lambda$14;
                    PreSignupScreenContent$lambda$14 = PreSignupScreenKt.PreSignupScreenContent$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreSignupScreenContent$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreSignupScreenContent$lambda$13$lambda$12(SignupViewModel.SignUpAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void PreSignupScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(216054249);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreSignupScreenPreview)155@5927L36:PreSignupScreen.kt#5memyb");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(216054249, i, -1, "com.moneyfarm.sections.signup.PreSignupScreenPreview (PreSignupScreen.kt:154)");
            }
            Preview(ComposableSingletons$PreSignupScreenKt.INSTANCE.getLambda$255092524$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.signup.PreSignupScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreSignupScreenPreview$lambda$15;
                    PreSignupScreenPreview$lambda$15 = PreSignupScreenKt.PreSignupScreenPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreSignupScreenPreview$lambda$15;
                }
            });
        }
    }
}
