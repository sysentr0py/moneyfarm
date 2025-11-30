package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Dropdown.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aC\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0014"}, d2 = {"Dropdown", "", "icon", "Lcom/moneyfarm/ds/components/models/Illustration;", "text", "", "fillMaxWidth", "", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/ds/components/models/Illustration;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview", "(Lcom/moneyfarm/ds/components/models/Illustration;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "DropdownFillMaxWidthWithIconPreview", "(Landroidx/compose/runtime/Composer;I)V", "DropdownFillMaxWidthWithoutIconPreview", "DropdownWrapContentWithIconPreview", "DropdownWrapContentWithoutIconPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DropdownKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Dropdown$lambda$4(Illustration illustration, String str, boolean z, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        Dropdown(illustration, str, z, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownFillMaxWidthWithIconPreview$lambda$10(int i, Composer composer, int i2) {
        DropdownFillMaxWidthWithIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownFillMaxWidthWithoutIconPreview$lambda$11(int i, Composer composer, int i2) {
        DropdownFillMaxWidthWithoutIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownWrapContentWithIconPreview$lambda$12(int i, Composer composer, int i2) {
        DropdownWrapContentWithIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownWrapContentWithoutIconPreview$lambda$13(int i, Composer composer, int i2) {
        DropdownWrapContentWithoutIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9(Illustration illustration, String str, boolean z, int i, Composer composer, int i2) {
        Preview(illustration, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Dropdown(Illustration illustration, final String text, boolean z, Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Illustration illustration2;
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        int i5;
        final Illustration illustration3;
        final boolean z3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        int i6;
        Illustration illustration4;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(386882630);
        ComposerKt.sourceInformation(startRestartGroup, "C(Dropdown)N(icon,text,fillMaxWidth,modifier,onClick)29@1215L6,32@1319L6,33@1372L6,35@1458L6,36@1511L20,27@1149L1795:Dropdown.kt#o4hur0");
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            illustration2 = illustration;
        } else if ((i & 6) == 0) {
            illustration2 = illustration;
            i3 = (startRestartGroup.changed(illustration2) ? 4 : 2) | i;
        } else {
            illustration2 = illustration;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(text) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(onClick) ? 16384 : 8192;
                }
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    illustration3 = illustration2;
                    z3 = z2;
                    modifier3 = modifier2;
                } else {
                    Illustration illustration5 = i7 != 0 ? null : illustration2;
                    boolean z4 = i8 != 0 ? true : z2;
                    Modifier.Companion companion2 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(386882630, i5, -1, "com.moneyfarm.ds.composables.Dropdown (Dropdown.kt:26)");
                    }
                    Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(BorderKt.m658borderxT4_qwU(ClipKt.clip(companion2, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall()), Dp.m8848constructorimpl(1), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1867930758, "CC(remember):Dropdown.kt#9igjgp");
                    boolean z5 = (57344 & i5) == 16384;
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (z5 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Dropdown$lambda$1$lambda$0;
                                Dropdown$lambda$1$lambda$0 = DropdownKt.Dropdown$lambda$1$lambda$0(Function0.this);
                                return Dropdown$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(ClickableKt.m687clickableoSLSa3U$default(m646backgroundbw27NRU$default, false, null, null, null, (Function0) rememberedValue, 15, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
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
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2067199524, "C70@2675L6,71@2737L10,61@2420L343,76@2895L6,73@2772L166:Dropdown.kt#o4hur0");
                    if (illustration5 instanceof Illustration.Drawable) {
                        startRestartGroup.startReplaceGroup(2067221409);
                        ComposerKt.sourceInformation(startRestartGroup, "44@1866L25,43@1829L127");
                        modifier4 = companion2;
                        ImageKt.Image(PainterResources_androidKt.painterResource(((Illustration.Drawable) illustration5).m11297unboximpl(), startRestartGroup, 0), (String) null, (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 48, 124);
                        startRestartGroup.endReplaceGroup();
                        i6 = i5;
                        illustration4 = illustration5;
                    } else {
                        Illustration illustration6 = illustration5;
                        modifier4 = companion2;
                        if (illustration6 instanceof Illustration.Icon) {
                            startRestartGroup.startReplaceGroup(2067422258);
                            ComposerKt.sourceInformation(startRestartGroup, "53@2183L6,54@2272L6,50@2026L302");
                            i6 = i5;
                            illustration4 = illustration6;
                            UniconKt.m12228UniconWithRoundBGlqbfp2Q(((Illustration.Icon) illustration6).m11304unboximpl(), null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 212);
                            startRestartGroup = startRestartGroup;
                            startRestartGroup.endReplaceGroup();
                        } else {
                            i6 = i5;
                            illustration4 = illustration6;
                            if (!(illustration4 instanceof Illustration.Url) && illustration4 != null) {
                                startRestartGroup.startReplaceGroup(-487506000);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-487486170);
                            startRestartGroup.endReplaceGroup();
                        }
                    }
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    if (z4) {
                        companion = RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null);
                    } else {
                        companion = companion3;
                    }
                    int i9 = (i6 >> 3) & 14;
                    Composer composer2 = startRestartGroup;
                    Illustration illustration7 = illustration4;
                    TextKt.m2626Text4IGK_g(text, companion, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody1(), composer2, i9, 0, 65528);
                    startRestartGroup = composer2;
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-down-01"), null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 52);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    modifier3 = modifier4;
                    illustration3 = illustration7;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Dropdown$lambda$4;
                            Dropdown$lambda$4 = DropdownKt.Dropdown$lambda$4(Illustration.this, text, z3, modifier3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Dropdown$lambda$4;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if ((i & 24576) == 0) {
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        modifier2 = modifier;
        if ((i & 24576) == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Dropdown$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void Preview(final Illustration illustration, final String text, final boolean z, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(-1434636326);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(icon,text,fillMaxWidth)83@3060L239,83@3045L254:Dropdown.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(illustration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(text) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1434636326, i2, -1, "com.moneyfarm.ds.composables.Preview (Dropdown.kt:82)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-745427882, true, new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$8;
                    Preview$lambda$8 = DropdownKt.Preview$lambda$8(Illustration.this, text, z, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$8;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9;
                    Preview$lambda$9 = DropdownKt.Preview$lambda$9(Illustration.this, text, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$8(final Illustration illustration, final String str, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3078L215,84@3070L223:Dropdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745427882, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Dropdown.kt:84)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1511716454, true, new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$8$lambda$7;
                    Preview$lambda$8$lambda$7 = DropdownKt.Preview$lambda$8$lambda$7(Illustration.this, str, z, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$8$lambda$7(Illustration illustration, String str, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3281L2,85@3092L191:Dropdown.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1511716454, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (Dropdown.kt:85)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1060559748, "CC(remember):Dropdown.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Dropdown(illustration, str, z, m1221padding3ABfNKs, (Function0) rememberedValue, composer, 27648, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void DropdownFillMaxWidthWithIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(67107986);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownFillMaxWidthWithIconPreview)99@3449L153:Dropdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(67107986, i, -1, "com.moneyfarm.ds.composables.DropdownFillMaxWidthWithIconPreview (Dropdown.kt:98)");
            }
            Preview(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.debug_ic_avatar_placeholder)), "Dropdown label", true, startRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DropdownFillMaxWidthWithIconPreview$lambda$10;
                    DropdownFillMaxWidthWithIconPreview$lambda$10 = DropdownKt.DropdownFillMaxWidthWithIconPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DropdownFillMaxWidthWithIconPreview$lambda$10;
                }
            });
        }
    }

    public static final void DropdownFillMaxWidthWithoutIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(976378008);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownFillMaxWidthWithoutIconPreview)110@3755L96:Dropdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(976378008, i, -1, "com.moneyfarm.ds.composables.DropdownFillMaxWidthWithoutIconPreview (Dropdown.kt:109)");
            }
            Preview(null, "Dropdown label", true, startRestartGroup, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DropdownFillMaxWidthWithoutIconPreview$lambda$11;
                    DropdownFillMaxWidthWithoutIconPreview$lambda$11 = DropdownKt.DropdownFillMaxWidthWithoutIconPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DropdownFillMaxWidthWithoutIconPreview$lambda$11;
                }
            });
        }
    }

    public static final void DropdownWrapContentWithIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1467694010);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownWrapContentWithIconPreview)121@4000L143:Dropdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1467694010, i, -1, "com.moneyfarm.ds.composables.DropdownWrapContentWithIconPreview (Dropdown.kt:120)");
            }
            Preview(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.debug_ic_avatar_placeholder)), "+39", false, startRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DropdownWrapContentWithIconPreview$lambda$12;
                    DropdownWrapContentWithIconPreview$lambda$12 = DropdownKt.DropdownWrapContentWithIconPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DropdownWrapContentWithIconPreview$lambda$12;
                }
            });
        }
    }

    public static final void DropdownWrapContentWithoutIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1911948388);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownWrapContentWithoutIconPreview)132@4295L86:Dropdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1911948388, i, -1, "com.moneyfarm.ds.composables.DropdownWrapContentWithoutIconPreview (Dropdown.kt:131)");
            }
            Preview(null, "+39", false, startRestartGroup, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DropdownWrapContentWithoutIconPreview$lambda$13;
                    DropdownWrapContentWithoutIconPreview$lambda$13 = DropdownKt.DropdownWrapContentWithoutIconPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DropdownWrapContentWithoutIconPreview$lambda$13;
                }
            });
        }
    }
}
