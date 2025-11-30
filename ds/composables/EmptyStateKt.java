package com.moneyfarm.ds.composables;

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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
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

/* compiled from: EmptyState.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u000b\u001a\u0012\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u0013\u001a\u00020\rH\u0007\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u0018\u001a\u00020\u0016H\u0007\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u001a\u001a\u00020\u0016H\u0007\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u001c\u001a\u00020\u0016H\u0007\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\b\u0010\u001e\u001a\u00020\u0016H\u0007\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011¨\u0006 "}, d2 = {"EmptyState", "", "data", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "modifier", "Landroidx/compose/ui/Modifier;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "EmptyState-8iNrtrE", "(Lcom/moneyfarm/ds/composables/EmptyStateData;Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/Composer;II)V", "Preview", "(Lcom/moneyfarm/ds/composables/EmptyStateData;Landroidx/compose/runtime/Composer;I)V", "emptyStateErrorData", "Lcom/moneyfarm/ds/composables/EmptyStateData$Error;", "style", "Lcom/moneyfarm/ds/composables/EmptyStateData$Style;", "EmptyStateErrorPreview", "(Landroidx/compose/runtime/Composer;I)V", "EmptyStateErrorSmallPreview", "emptyStateErrorWithLongTextsData", "EmptyStateErrorWithLongTextsPreview", "emptyStateGenericData", "Lcom/moneyfarm/ds/composables/EmptyStateData$Generic;", "EmptyStateGenericPreview", "emptyStateGenericWithLongTextsData", "EmptyStateGenericWithLongTextsPreview", "emptyStateNoIconData", "EmptyStateNoIconPreview", "emptyStateNoCtaData", "EmptyStateNoCtaPreview", "emptyStateNoIconNoCtaData", "EmptyStateNoIconNoCtaPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EmptyStateKt {

    /* compiled from: EmptyState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EmptyStateData.Style.values().length];
            try {
                iArr[EmptyStateData.Style.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EmptyStateData.Style.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EmptyStateData.Cta.Style.values().length];
            try {
                iArr2[EmptyStateData.Cta.Style.ButtonPrimary.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EmptyStateData.Cta.Style.Link.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateErrorPreview$lambda$8(int i, Composer composer, int i2) {
        EmptyStateErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateErrorSmallPreview$lambda$9(int i, Composer composer, int i2) {
        EmptyStateErrorSmallPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateErrorWithLongTextsPreview$lambda$11(int i, Composer composer, int i2) {
        EmptyStateErrorWithLongTextsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateGenericPreview$lambda$13(int i, Composer composer, int i2) {
        EmptyStateGenericPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateGenericWithLongTextsPreview$lambda$15(int i, Composer composer, int i2) {
        EmptyStateGenericWithLongTextsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateNoCtaPreview$lambda$18(int i, Composer composer, int i2) {
        EmptyStateNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateNoIconNoCtaPreview$lambda$19(int i, Composer composer, int i2) {
        EmptyStateNoIconNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyStateNoIconPreview$lambda$17(int i, Composer composer, int i2) {
        EmptyStateNoIconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyState_8iNrtrE$lambda$3(EmptyStateData emptyStateData, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        m12026EmptyState8iNrtrE(emptyStateData, modifier, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6(EmptyStateData emptyStateData, int i, Composer composer, int i2) {
        Preview(emptyStateData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0195  */
    /* renamed from: EmptyState-8iNrtrE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12026EmptyState8iNrtrE(final EmptyStateData data, Modifier modifier, int i, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        final Modifier modifier3;
        final int i6;
        ScopeUpdateScope endRestartGroup;
        int i7;
        int m8704getCentere0LSkKk;
        int hashCode;
        Composer m5397constructorimpl;
        IconInterface icon;
        float m12333getUniconBgSizeD9Ej5fM;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        TextStyle h4;
        int i14;
        TextStyle body1;
        EmptyStateData.Cta cta;
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-24138761);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyState)N(data,modifier,textAlign:c#ui.text.style.TextAlign)59@2055L2265:EmptyState.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i16 = i3 & 2;
        if (i16 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 384) != 0) {
                if ((i3 & 4) == 0) {
                    i5 = i;
                    if (startRestartGroup.changed(i5)) {
                        i15 = 256;
                        i4 |= i15;
                    }
                } else {
                    i5 = i;
                }
                i15 = 128;
                i4 |= i15;
            } else {
                i5 = i;
            }
            if (!startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    i7 = i4;
                    modifier3 = modifier2;
                } else {
                    Modifier.Companion companion = i16 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i3 & 4) != 0) {
                        Modifier modifier4 = companion;
                        i7 = i4 & (-897);
                        modifier3 = modifier4;
                        m8704getCentere0LSkKk = TextAlign.INSTANCE.m8704getCentere0LSkKk();
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-24138761, i7, -1, "com.moneyfarm.ds.composables.EmptyState (EmptyState.kt:58)");
                        }
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier3);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor);
                        } else {
                            startRestartGroup.useNode();
                        }
                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1635944485, "C87@3142L6,81@2889L323,90@3221L9,97@3493L6,91@3239L328:EmptyState.kt#o4hur0");
                        icon = data.getIcon();
                        if (icon != null) {
                            startRestartGroup.startReplaceGroup(1635910600);
                            startRestartGroup.endReplaceGroup();
                            i8 = i7;
                            i11 = 0;
                            i9 = 1;
                        } else {
                            startRestartGroup.startReplaceGroup(1635910601);
                            ComposerKt.sourceInformation(startRestartGroup, "*68@2394L6,73@2686L6,65@2254L484");
                            IconInterface iconInterface = icon;
                            long m12566getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU();
                            int i17 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                            if (i17 == 1) {
                                m12333getUniconBgSizeD9Ej5fM = Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM();
                            } else {
                                if (i17 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                m12333getUniconBgSizeD9Ej5fM = Dimens.IconSize.INSTANCE.m12334getUniconBgSizeSmallD9Ej5fM();
                            }
                            i8 = i7;
                            i9 = 1;
                            UniconKt.m12228UniconWithRoundBGlqbfp2Q(iconInterface, null, null, m12566getLightest0d7_KjU, m12333getUniconBgSizeD9Ej5fM, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 196);
                            startRestartGroup = startRestartGroup;
                            int i18 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                            if (i18 == 1) {
                                i10 = 0;
                                startRestartGroup.startReplaceGroup(-478062350);
                                ComposerKt.sourceInformation(startRestartGroup, "77@2805L10");
                                SpacersKt.Spacer16(startRestartGroup, 0);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                if (i18 != 2) {
                                    startRestartGroup.startReplaceGroup(-478063938);
                                    startRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                startRestartGroup.startReplaceGroup(-478061007);
                                ComposerKt.sourceInformation(startRestartGroup, "78@2847L9");
                                i10 = 0;
                                SpacersKt.Spacer8(startRestartGroup, 0);
                                startRestartGroup.endReplaceGroup();
                            }
                            startRestartGroup.endReplaceGroup();
                            i11 = i10;
                        }
                        String title = data.getTitle();
                        i12 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                        if (i12 != i9) {
                            i13 = 6;
                            startRestartGroup.startReplaceGroup(-639940497);
                            ComposerKt.sourceInformation(startRestartGroup, "84@3014L10");
                            h4 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getH4();
                            startRestartGroup.endReplaceGroup();
                        } else {
                            if (i12 != 2) {
                                startRestartGroup.startReplaceGroup(-639942868);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-639938573);
                            ComposerKt.sourceInformation(startRestartGroup, "85@3074L10");
                            i13 = 6;
                            h4 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2();
                            startRestartGroup.endReplaceGroup();
                        }
                        int i19 = (i8 << 21) & 1879048192;
                        int i20 = i13;
                        Composer composer2 = startRestartGroup;
                        int i21 = i11;
                        TextKt.m2626Text4IGK_g(title, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i13).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(m8704getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, h4, composer2, i19, 0, 65018);
                        SpacersKt.Spacer4(composer2, i21);
                        String text = data.getText();
                        i14 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                        if (i14 != 1) {
                            composer2.startReplaceGroup(-639929326);
                            ComposerKt.sourceInformation(composer2, "94@3363L10");
                            body1 = MoneyfarmTheme.INSTANCE.getTypography(composer2, i20).getBody1();
                            composer2.endReplaceGroup();
                        } else {
                            if (i14 != 2) {
                                composer2.startReplaceGroup(-639931698);
                                composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer2.startReplaceGroup(-639927310);
                            ComposerKt.sourceInformation(composer2, "95@3426L10");
                            body1 = MoneyfarmTheme.INSTANCE.getTypography(composer2, i20).getBody2();
                            composer2.endReplaceGroup();
                        }
                        TextKt.m2626Text4IGK_g(text, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, i20).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(m8704getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body1, composer2, i19, 0, 65018);
                        startRestartGroup = composer2;
                        cta = data.getCta();
                        if (cta != null) {
                            startRestartGroup.startReplaceGroup(1637260092);
                            startRestartGroup.endReplaceGroup();
                            i6 = m8704getCentere0LSkKk;
                        } else {
                            startRestartGroup.startReplaceGroup(1637260093);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            int i22 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                            if (i22 == 1) {
                                startRestartGroup.startReplaceGroup(-1269504295);
                                ComposerKt.sourceInformation(startRestartGroup, "102@3664L10");
                                SpacersKt.Spacer24(startRestartGroup, i21);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                if (i22 != 2) {
                                    startRestartGroup.startReplaceGroup(-1269505882);
                                    startRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                startRestartGroup.startReplaceGroup(-1269502951);
                                ComposerKt.sourceInformation(startRestartGroup, "103@3706L10");
                                SpacersKt.Spacer16(startRestartGroup, i21);
                                startRestartGroup.endReplaceGroup();
                            }
                            int i23 = WhenMappings.$EnumSwitchMapping$1[cta.getStyle().ordinal()];
                            if (i23 == 1) {
                                i6 = m8704getCentere0LSkKk;
                                startRestartGroup.startReplaceGroup(-699765442);
                                ComposerKt.sourceInformation(startRestartGroup, "107@3821L213");
                                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(cta.getLabel(), null, null, ButtonSimpleSize.Small.INSTANCE, null, TextAlign.m8697boximpl(i6), false, false, cta.getCallback(), startRestartGroup, ((i8 << 9) & 458752) | 3072, 214);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                if (i23 != 2) {
                                    startRestartGroup.startReplaceGroup(-1269501185);
                                    startRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                startRestartGroup.startReplaceGroup(-1269490628);
                                ComposerKt.sourceInformation(startRestartGroup, "114@4085L205");
                                int i24 = m8704getCentere0LSkKk;
                                LinkSimpleKt.m12065LinkSimple64BRcE(cta.getLabel(), null, i24, null, null, LinkSimpleStyle.Small.INSTANCE, null, false, cta.getCallback(), startRestartGroup, (i8 & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 218);
                                i6 = i24;
                                startRestartGroup.endReplaceGroup();
                            }
                            startRestartGroup.endReplaceGroup();
                        }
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
                        Modifier modifier5 = companion;
                        i7 = i4;
                        modifier3 = modifier5;
                    }
                }
                m8704getCentere0LSkKk = i5;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, modifier3);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                }
                startRestartGroup.startReusableNode();
                if (!startRestartGroup.getInserting()) {
                }
                m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!m5397constructorimpl.getInserting()) {
                }
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash2);
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1635944485, "C87@3142L6,81@2889L323,90@3221L9,97@3493L6,91@3239L328:EmptyState.kt#o4hur0");
                icon = data.getIcon();
                if (icon != null) {
                }
                String title2 = data.getTitle();
                i12 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                if (i12 != i9) {
                }
                int i192 = (i8 << 21) & 1879048192;
                int i202 = i13;
                Composer composer22 = startRestartGroup;
                int i212 = i11;
                TextKt.m2626Text4IGK_g(title2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i13).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(m8704getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, h4, composer22, i192, 0, 65018);
                SpacersKt.Spacer4(composer22, i212);
                String text2 = data.getText();
                i14 = WhenMappings.$EnumSwitchMapping$0[data.getStyle().ordinal()];
                if (i14 != 1) {
                }
                TextKt.m2626Text4IGK_g(text2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer22, i202).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(m8704getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body1, composer22, i192, 0, 65018);
                startRestartGroup = composer22;
                cta = data.getCta();
                if (cta != null) {
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                i6 = i5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmptyState_8iNrtrE$lambda$3;
                        EmptyState_8iNrtrE$lambda$3 = EmptyStateKt.EmptyState_8iNrtrE$lambda$3(EmptyStateData.this, modifier3, i6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return EmptyState_8iNrtrE$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i2 & 384) != 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void Preview(final EmptyStateData data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(345126310);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(data)127@4400L220,127@4385L235:EmptyState.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(345126310, i2, -1, "com.moneyfarm.ds.composables.Preview (EmptyState.kt:126)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1880183126, true, new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$5;
                    Preview$lambda$5 = EmptyStateKt.Preview$lambda$5(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$5;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6;
                    Preview$lambda$6 = EmptyStateKt.Preview$lambda$6(EmptyStateData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$5(final EmptyStateData emptyStateData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@4418L196,128@4410L204:EmptyState.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1880183126, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (EmptyState.kt:128)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(865137638, true, new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$5$lambda$4;
                    Preview$lambda$5$lambda$4 = EmptyStateKt.Preview$lambda$5$lambda$4(EmptyStateData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$5$lambda$4(EmptyStateData emptyStateData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@4432L172:EmptyState.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(865137638, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (EmptyState.kt:129)");
            }
            m12026EmptyState8iNrtrE(emptyStateData, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final EmptyStateData.Error emptyStateErrorData(EmptyStateData.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new EmptyStateData.Error(style, "Error state", "Empty page with common error state", "Error state CTA", new Function0() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        });
    }

    public static /* synthetic */ EmptyStateData.Error emptyStateErrorData$default(EmptyStateData.Style style, int i, Object obj) {
        if ((i & 1) != 0) {
            style = EmptyStateData.Style.Default;
        }
        return emptyStateErrorData(style);
    }

    public static final void EmptyStateErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1819157140);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateErrorPreview)151@5001L37:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1819157140, i, -1, "com.moneyfarm.ds.composables.EmptyStateErrorPreview (EmptyState.kt:150)");
            }
            Preview(emptyStateErrorData$default(null, 1, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateErrorPreview$lambda$8;
                    EmptyStateErrorPreview$lambda$8 = EmptyStateKt.EmptyStateErrorPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateErrorPreview$lambda$8;
                }
            });
        }
    }

    public static final void EmptyStateErrorSmallPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-254611567);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateErrorSmallPreview)158@5193L56:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-254611567, i, -1, "com.moneyfarm.ds.composables.EmptyStateErrorSmallPreview (EmptyState.kt:157)");
            }
            Preview(emptyStateErrorData(EmptyStateData.Style.Small), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateErrorSmallPreview$lambda$9;
                    EmptyStateErrorSmallPreview$lambda$9 = EmptyStateKt.EmptyStateErrorSmallPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateErrorSmallPreview$lambda$9;
                }
            });
        }
    }

    public static final EmptyStateData.Error emptyStateErrorWithLongTextsData() {
        return new EmptyStateData.Error(null, "Error state with a very very very very very long title", "Empty page with common error state and a very very very very very very very very very very very very very very long text", "Error state with a very very very very very very very very very very long CTA label", new Function0() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 1, null);
    }

    public static final void EmptyStateErrorWithLongTextsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-238222188);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateErrorWithLongTextsPreview)172@5806L50:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-238222188, i, -1, "com.moneyfarm.ds.composables.EmptyStateErrorWithLongTextsPreview (EmptyState.kt:171)");
            }
            Preview(emptyStateErrorWithLongTextsData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateErrorWithLongTextsPreview$lambda$11;
                    EmptyStateErrorWithLongTextsPreview$lambda$11 = EmptyStateKt.EmptyStateErrorWithLongTextsPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateErrorWithLongTextsPreview$lambda$11;
                }
            });
        }
    }

    public static final EmptyStateData.Generic emptyStateGenericData() {
        return new EmptyStateData.Generic(null, "Generic state", "Empty page with generic state", HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), new EmptyStateData.Cta("Generic state CTA", EmptyStateData.Cta.Style.ButtonPrimary, new Function0() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }), 1, null);
    }

    public static final void EmptyStateGenericPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1543955715);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateGenericPreview)190@6338L39:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1543955715, i, -1, "com.moneyfarm.ds.composables.EmptyStateGenericPreview (EmptyState.kt:189)");
            }
            Preview(emptyStateGenericData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateGenericPreview$lambda$13;
                    EmptyStateGenericPreview$lambda$13 = EmptyStateKt.EmptyStateGenericPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateGenericPreview$lambda$13;
                }
            });
        }
    }

    public static final EmptyStateData.Generic emptyStateGenericWithLongTextsData() {
        return new EmptyStateData.Generic(null, "Generic state with a very very very very very long title", "Empty page with generic state with a very very very very very very very very very very very very very very long text", HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), new EmptyStateData.Cta("Generic state with a very very very very very very very very very very long CTA label", EmptyStateData.Cta.Style.ButtonPrimary, new Function0() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }), 1, null);
    }

    public static final void EmptyStateGenericWithLongTextsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-932177245);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateGenericWithLongTextsPreview)208@7083L52:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-932177245, i, -1, "com.moneyfarm.ds.composables.EmptyStateGenericWithLongTextsPreview (EmptyState.kt:207)");
            }
            Preview(emptyStateGenericWithLongTextsData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateGenericWithLongTextsPreview$lambda$15;
                    EmptyStateGenericWithLongTextsPreview$lambda$15 = EmptyStateKt.EmptyStateGenericWithLongTextsPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateGenericWithLongTextsPreview$lambda$15;
                }
            });
        }
    }

    public static final EmptyStateData.Generic emptyStateNoIconData() {
        return new EmptyStateData.Generic(null, "Generic state", "Empty page with generic state, without icon", null, new EmptyStateData.Cta("Generic state CTA", EmptyStateData.Cta.Style.ButtonPrimary, new Function0() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }), 9, null);
    }

    public static final void EmptyStateNoIconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1426206710);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateNoIconPreview)225@7579L38:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1426206710, i, -1, "com.moneyfarm.ds.composables.EmptyStateNoIconPreview (EmptyState.kt:224)");
            }
            Preview(emptyStateNoIconData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateNoIconPreview$lambda$17;
                    EmptyStateNoIconPreview$lambda$17 = EmptyStateKt.EmptyStateNoIconPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateNoIconPreview$lambda$17;
                }
            });
        }
    }

    public static final EmptyStateData.Generic emptyStateNoCtaData() {
        return new EmptyStateData.Generic(null, "Generic state", "Empty page with generic state, without CTA", HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), null, 17, null);
    }

    public static final void EmptyStateNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1156489157);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateNoCtaPreview)239@7976L37:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1156489157, i, -1, "com.moneyfarm.ds.composables.EmptyStateNoCtaPreview (EmptyState.kt:238)");
            }
            Preview(emptyStateNoCtaData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateNoCtaPreview$lambda$18;
                    EmptyStateNoCtaPreview$lambda$18 = EmptyStateKt.EmptyStateNoCtaPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateNoCtaPreview$lambda$18;
                }
            });
        }
    }

    public static final EmptyStateData.Generic emptyStateNoIconNoCtaData() {
        return new EmptyStateData.Generic(null, "Generic state", "Empty page with generic state, without icon and without CTA", null, null, 25, null);
    }

    public static final void EmptyStateNoIconNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(765546687);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyStateNoIconNoCtaPreview)252@8351L43:EmptyState.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(765546687, i, -1, "com.moneyfarm.ds.composables.EmptyStateNoIconNoCtaPreview (EmptyState.kt:251)");
            }
            Preview(emptyStateNoIconNoCtaData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.EmptyStateKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyStateNoIconNoCtaPreview$lambda$19;
                    EmptyStateNoIconNoCtaPreview$lambda$19 = EmptyStateKt.EmptyStateNoIconNoCtaPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyStateNoIconNoCtaPreview$lambda$19;
                }
            });
        }
    }
}
