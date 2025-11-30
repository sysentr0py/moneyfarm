package com.moneyfarm.sections.stories.customcontent;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoryScoreBox.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aX\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a \u0010\u0011\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0019"}, d2 = {"StoryScoreBox", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconTint", "Landroidx/compose/ui/graphics/Color;", "title", "", FirebaseAnalytics.Param.SCORE, "description", "modifier", "Landroidx/compose/ui/Modifier;", "footer", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "StoryScoreBox-oC9nPe0", "(Lcom/moneyfarm/ds/IconInterface;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StoryScoreBoxContent", "(Landroidx/compose/runtime/Composer;I)V", "StoryScoreBoxPreview", "StoryScoreBoxWithEsgFooterContent", "StoryScoreBoxWithEsgFooterPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoryScoreBoxKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$7(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBoxContent$lambda$8(int i, Composer composer, int i2) {
        StoryScoreBoxContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBoxPreview$lambda$9(int i, Composer composer, int i2) {
        StoryScoreBoxPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBoxWithEsgFooterContent$lambda$10(int i, Composer composer, int i2) {
        StoryScoreBoxWithEsgFooterContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBoxWithEsgFooterPreview$lambda$11(int i, Composer composer, int i2) {
        StoryScoreBoxWithEsgFooterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBox_oC9nPe0$lambda$3(IconInterface iconInterface, long j, String str, String str2, String str3, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        m20915StoryScoreBoxoC9nPe0(iconInterface, j, str, str2, str3, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a2  */
    /* renamed from: StoryScoreBox-oC9nPe0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m20915StoryScoreBoxoC9nPe0(final IconInterface icon, final long j, final String title, final String score, final String description, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(description, "description");
        Composer startRestartGroup = composer.startRestartGroup(89605556);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoryScoreBox)N(icon,iconTint:c#ui.graphics.Color,title,score,description,modifier,footer)32@1383L1029,28@1275L1137:StoryScoreBox.kt#8p8ory");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(icon) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(title) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(score) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(description) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 131072 : 65536;
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                function22 = function2;
                i3 |= startRestartGroup.changedInstance(function22) ? 1048576 : 524288;
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    function23 = function22;
                } else {
                    Modifier modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function24 = i4 != 0 ? null : function22;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(89605556, i3, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBox (StoryScoreBox.kt:27)");
                    }
                    Function2<? super Composer, ? super Integer, Unit> function25 = function24;
                    composer2 = startRestartGroup;
                    CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), CardBorder.None.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(370049062, true, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit StoryScoreBox_oC9nPe0$lambda$2;
                            StoryScoreBox_oC9nPe0$lambda$2 = StoryScoreBoxKt.StoryScoreBox_oC9nPe0$lambda$2(IconInterface.this, j, title, score, description, function24, (Composer) obj, ((Integer) obj2).intValue());
                            return StoryScoreBox_oC9nPe0$lambda$2;
                        }
                    }, startRestartGroup, 54), composer2, 3120, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function23 = function25;
                    modifier2 = modifier3;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit StoryScoreBox_oC9nPe0$lambda$3;
                            StoryScoreBox_oC9nPe0$lambda$3 = StoryScoreBoxKt.StoryScoreBox_oC9nPe0$lambda$3(IconInterface.this, j, title, score, description, modifier2, function23, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return StoryScoreBox_oC9nPe0$lambda$3;
                        }
                    });
                    return;
                }
                return;
            }
            function22 = function2;
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        function22 = function2;
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoryScoreBox_oC9nPe0$lambda$2(IconInterface iconInterface, long j, String str, String str2, String str3, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1393L1013:StoryScoreBox.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370049062, i, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBox.<anonymous> (StoryScoreBox.kt:33)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1179691961, "C38@1532L195,48@1816L10,49@1870L6,46@1741L168,54@1998L10,55@2052L6,52@1923L168,60@2186L10,61@2243L6,58@2105L181:StoryScoreBox.kt#8p8ory");
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(32)), j, false, 0, composer, 432, 48);
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 0, 0, 65530);
            TextKt.m2626Text4IGK_g(str3, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            if (function2 == null) {
                composer.startReplaceGroup(-1178946227);
            } else {
                composer.startReplaceGroup(-1178946226);
                ComposerKt.sourceInformation(composer, "*65@2340L10,66@2374L8");
                SpacersKt.Spacer16(composer, 0);
                function2.invoke(composer, 0);
            }
            composer.endReplaceGroup();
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

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1378560509);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)74@2502L140,74@2487L155:StoryScoreBox.kt#8p8ory");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1378560509, i2, -1, "com.moneyfarm.sections.stories.customcontent.Preview (StoryScoreBox.kt:73)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1588451073, true, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6;
                    Preview$lambda$6 = StoryScoreBoxKt.Preview$lambda$6(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$7;
                    Preview$lambda$7 = StoryScoreBoxKt.Preview$lambda$7(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@2520L116,75@2512L124:StoryScoreBox.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588451073, i, -1, "com.moneyfarm.sections.stories.customcontent.Preview.<anonymous> (StoryScoreBox.kt:75)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1134352323, true, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6$lambda$5;
                    Preview$lambda$6$lambda$5 = StoryScoreBoxKt.Preview$lambda$6$lambda$5(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6$lambda$5(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@2534L92:StoryScoreBox.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134352323, i, -1, "com.moneyfarm.sections.stories.customcontent.Preview.<anonymous>.<anonymous> (StoryScoreBox.kt:76)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 916016131, "C77@2603L9:StoryScoreBox.kt#8p8ory");
            function2.invoke(composer, 0);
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

    public static final void StoryScoreBoxContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(478236687);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoryScoreBoxContent)87@2781L6,85@2706L195:StoryScoreBox.kt#8p8ory");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(478236687, i, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBoxContent (StoryScoreBox.kt:85)");
            }
            m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("coins-01"), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU(), "Title", "Score", "Description", null, null, startRestartGroup, HugeIcons.$stable | 28032, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoryScoreBoxContent$lambda$8;
                    StoryScoreBoxContent$lambda$8 = StoryScoreBoxKt.StoryScoreBoxContent$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoryScoreBoxContent$lambda$8;
                }
            });
        }
    }

    private static final void StoryScoreBoxPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1510224160);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoryScoreBoxPreview)96@3048L38:StoryScoreBox.kt#8p8ory");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1510224160, i, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBoxPreview (StoryScoreBox.kt:96)");
            }
            Preview(ComposableSingletons$StoryScoreBoxKt.INSTANCE.m20910getLambda$971985923$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoryScoreBoxPreview$lambda$9;
                    StoryScoreBoxPreview$lambda$9 = StoryScoreBoxKt.StoryScoreBoxPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoryScoreBoxPreview$lambda$9;
                }
            });
        }
    }

    public static final void StoryScoreBoxWithEsgFooterContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-958364867);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoryScoreBoxWithEsgFooterContent)104@3236L6,102@3161L245:StoryScoreBox.kt#8p8ory");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958364867, i, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBoxWithEsgFooterContent (StoryScoreBox.kt:102)");
            }
            m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("coins-01"), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU(), "Title", "Score", "Description", null, ComposableSingletons$StoryScoreBoxKt.INSTANCE.m20909getLambda$926763488$app_playStoreRelease(), startRestartGroup, HugeIcons.$stable | 1600896, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoryScoreBoxWithEsgFooterContent$lambda$10;
                    StoryScoreBoxWithEsgFooterContent$lambda$10 = StoryScoreBoxKt.StoryScoreBoxWithEsgFooterContent$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoryScoreBoxWithEsgFooterContent$lambda$10;
                }
            });
        }
    }

    private static final void StoryScoreBoxWithEsgFooterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(73622606);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoryScoreBoxWithEsgFooterPreview)114@3566L51:StoryScoreBox.kt#8p8ory");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73622606, i, -1, "com.moneyfarm.sections.stories.customcontent.StoryScoreBoxWithEsgFooterPreview (StoryScoreBox.kt:114)");
            }
            Preview(ComposableSingletons$StoryScoreBoxKt.INSTANCE.getLambda$979646609$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoryScoreBoxWithEsgFooterPreview$lambda$11;
                    StoryScoreBoxWithEsgFooterPreview$lambda$11 = StoryScoreBoxKt.StoryScoreBoxWithEsgFooterPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoryScoreBoxWithEsgFooterPreview$lambda$11;
                }
            });
        }
    }
}
